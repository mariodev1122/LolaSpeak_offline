package com.lolaspeak.lolaspeak.modules.dailywords.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ListenableWorker
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalytics
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.TimeUnit

class DailyWordsWidget : AppWidgetProvider() {
    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            DailyWordsWidgetUpdateWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE,
            PeriodicWorkRequest.Builder(
                DailyWordsWidgetUpdateWorker::class.java,
                15,
                TimeUnit.MINUTES,
            )
                .setConstraints(
                    Constraints.Builder()
                        .setRequiredNetworkType(NetworkType.CONNECTED)
                        .setRequiresBatteryNotLow(true)
                        .build(),
                )
                .build(),
        )
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        WorkManager.getInstance(context).cancelUniqueWork(DailyWordsWidgetUpdateWorker.WORK_NAME)
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        setWidgetsData(context, appWidgetManager, appWidgetIds)
    }

    override fun onReceive(context: Context?, intent: Intent?) {
        super.onReceive(context, intent)
        if (context != null && intent?.action == ACTION_SKIP_WORD) {
            skipWordAndUpdateAllWidgets(context)
        }
    }

    private fun setWidgetsData(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        val localStorage = getLocalStorage(context)
        val isEnglish = localStorage.currentLanguage == UserLanguageHelper.ENG_LANG_CODE
        for (widgetId in appWidgetIds) {
            val remoteViews = RemoteViews(context.packageName, R.layout.daily_words_widget)
            remoteViews.setOnClickPendingIntent(R.id.skipButton, getSkipWordIntent(context))
            remoteViews.setOnClickPendingIntent(
                R.id.streakButton,
                getMainActivityIntentWithExtra(context, MainActivity.OPEN_JOURNEY_TAB_EXTRA, REQUEST_CODE_JOURNEY_TAB),
            )
            remoteViews.setOnClickPendingIntent(
                R.id.practiceButton,
                getMainActivityIntentWithExtra(context, MainActivity.OPEN_WORDS_TO_LEARN_EXTRA, REQUEST_CODE_WORDS_TO_LEARN),
            )
            remoteViews.setTextViewText(R.id.wordTextView, localStorage.dailyWordsWidgetWordText)
            val translationText = if (isEnglish) {
                localStorage.dailyWordsWidgetWordDescription
            } else {
                localStorage.dailyWordsWidgetWordTranslation
            }
            remoteViews.setTextViewText(R.id.translationTextView, translationText)
            if (localStorage.dailyWordsWidgetTodayStreakActivated) {
                remoteViews.setImageViewResource(R.id.streakButtonIcon, R.drawable.ic_flame_40)
                remoteViews.setTextColor(R.id.streakButtonText, context.getColor(R.color.text_label01))
            } else {
                remoteViews.setImageViewResource(R.id.streakButtonIcon, R.drawable.ic_flame_gray_40)
                remoteViews.setTextColor(R.id.streakButtonText, context.getColor(R.color.interface_int04))
            }
            remoteViews.setTextViewText(R.id.streakButtonText, localStorage.dailyWordsWidgetStreaksCount.toString())
            appWidgetManager.updateAppWidget(widgetId, remoteViews)
        }
    }

    private fun skipWordAndUpdateAllWidgets(context: Context) {
        widgetScope.launch {
            val localStorage = getLocalStorage(context)
            getNetworking().saveSelectedWords(
                listOf(WordSelectionAnswer(localStorage.dailyWordsWidgetWordId, true)),
                false,
            )
            updateWidgetsData(localStorage)
            withContext(Dispatchers.Main) {
                redrawWidgets(context)
            }
            MixpanelAnalytics.INSTANCE.createInstance(context).WIDGET_WORD_SKIP()
        }
    }

    companion object {
        private const val ACTION_SKIP_WORD = "com.lolaspeak.lolaspeak.modules.dailywords.widget.action.SKIP_WORD"
        private const val REQUEST_CODE_SKIP = 0
        private const val REQUEST_CODE_JOURNEY_TAB = 1
        private const val REQUEST_CODE_WORDS_TO_LEARN = 2
        private const val PENDING_INTENT_FLAGS = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE

        private val widgetScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

        private fun getNetworking() = WordsToLearnNetworking(NetworkApi.INSTANCE.service)

        private fun getLocalStorage(context: Context): LocalStorageInput =
            LocalStorage.createInstance(context)

        fun canShowWidgetPicker(context: Context): Boolean {
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val widgetIds = appWidgetManager.getAppWidgetIds(
                ComponentName(context, DailyWordsWidget::class.java),
            )
            return widgetIds.isEmpty() && appWidgetManager.isRequestPinAppWidgetSupported
        }

        @JvmOverloads
        fun showWidgetPicker(context: Context, ignoreWidgetAdded: Boolean = false) {
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val componentName = ComponentName(context, DailyWordsWidget::class.java)
            val widgetIds = appWidgetManager.getAppWidgetIds(componentName)
            if ((widgetIds.isEmpty() || ignoreWidgetAdded) && appWidgetManager.isRequestPinAppWidgetSupported) {
                appWidgetManager.requestPinAppWidget(componentName, null, null)
            }
        }

        fun redrawWidgets(context: Context) {
            val widgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(
                ComponentName(context, DailyWordsWidget::class.java),
            )
            val intent = Intent(context, DailyWordsWidget::class.java).apply {
                action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, widgetIds)
            }
            context.sendBroadcast(intent)
        }

        suspend fun updateWidgetsData(localStorage: LocalStorageInput) {
            val data = getNetworking().getDailyWordsWidgetData() as? DailyWordsWidgetDataResponse ?: return
            localStorage.dailyWordsWidgetWordId = data.word.id
            localStorage.dailyWordsWidgetWordText = data.word.word
            localStorage.dailyWordsWidgetWordTranslation = data.word.translation
            localStorage.dailyWordsWidgetWordDescription = data.word.description?.joinToString("\n") ?: ""
            localStorage.dailyWordsWidgetStreaksCount = data.streaksCount
            localStorage.dailyWordsWidgetTodayStreakActivated = data.todayStreakActivated
        }

        private fun getSkipWordIntent(context: Context): PendingIntent {
            val intent = Intent(context, DailyWordsWidget::class.java).apply {
                action = ACTION_SKIP_WORD
            }
            return PendingIntent.getBroadcast(context, REQUEST_CODE_SKIP, intent, PENDING_INTENT_FLAGS)
        }

        private fun getMainActivityIntentWithExtra(
            context: Context,
            extraName: String,
            requestCode: Int,
        ): PendingIntent {
            val intent = Intent(context, MainActivity::class.java).apply {
                putExtra(extraName, true)
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            return PendingIntent.getActivity(context, requestCode, intent, PENDING_INTENT_FLAGS)
        }
    }
}
