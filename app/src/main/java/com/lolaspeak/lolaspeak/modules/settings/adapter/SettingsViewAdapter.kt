package com.lolaspeak.lolaspeak.modules.settings.adapter

import android.animation.ObjectAnimator
import android.content.res.Resources
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CompoundButton
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.TimePicker
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.AppEventsConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SettingCellAuthorizationBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellButtonBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellNotificationBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellToggleButtonBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellVersionBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime

class SettingsViewAdapter(
    private val data: List<SettingsItem>,
    private val packageName: String,
    private val listener: Listener,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var authorizationButtonIsLoading = false

    interface AuthorizationListener {
        fun onSubmit(email: String)
        fun onLogout()
    }

    interface NotificationListener {
        fun onNotificationToggleChanged(value: Boolean)
        fun onNotificationTimeChanged(time: DailyNotificationTime)
    }

    interface Listener {
        fun onFamilyPlanButtonClicked()
        fun onFamilyPlanToggleButtonClicked()
        fun onGiveAGiftButtonClicked()
        fun onPurchasedGiftsButtonClicked()
        fun onGiftActivationButtonClicked()
        fun onChangeDifficultyButtonClicked()
        fun onChangeLanguageButtonClicked()
        fun onJourneySettingsButtonClicked()
        fun onAddWidgetButtonClicked()
        fun onIssueButtonClicked()
        fun onInviteFriendButtonClicked()
        fun onLeaveReviewButtonClicked()
        fun onFaqButtonClicked()
        fun onTermsButtonClicked()
        fun onCancelSubscriptionButtonClicked()
        fun onDeleteAccountButtonClicked()
        fun onAuthorizeButtonClicked(email: String, packageName: String)
        fun onLogoutButtonClicked()
        fun onNotificationToggleChanged(value: Boolean)
        fun onNotificationTimeChanged(time: DailyNotificationTime)
        fun onVersionClicked(text: String)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            SettingsItem.ItemType.AUTHORIZATION.intValue ->
                AuthorizationViewHolder(SettingCellAuthorizationBinding.inflate(inflater, parent, false))
            SettingsItem.ItemType.BUTTON.intValue ->
                ButtonViewHolder(SettingCellButtonBinding.inflate(inflater, parent, false))
            SettingsItem.ItemType.TOGGLE_BUTTON.intValue ->
                ToggleButtonViewHolder(SettingCellToggleButtonBinding.inflate(inflater, parent, false))
            SettingsItem.ItemType.NOTIFICATION.intValue ->
                PushNotificationHolder(SettingCellNotificationBinding.inflate(inflater, parent, false))
            SettingsItem.ItemType.VERSION.intValue ->
                VersionViewHolder(SettingCellVersionBinding.inflate(inflater, parent, false))
            else -> throw IllegalStateException("viewType $viewType does not satisfy SettingsItem.ItemType enum")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val settingsItem = data[position]
        when {
            holder is AuthorizationViewHolder && settingsItem is SettingsItem.Authorization ->
                holder.bind(
                    settingsItem,
                    authorizationButtonIsLoading,
                    object : AuthorizationListener {
                        override fun onSubmit(email: String) {
                            listener.onAuthorizeButtonClicked(email, packageName)
                        }

                        override fun onLogout() {
                            listener.onLogoutButtonClicked()
                        }
                    },
                )
            holder is ButtonViewHolder && settingsItem is SettingsItem.Button ->
                holder.bind(settingsItem) { action -> handleButtonAction(action) }
            holder is ToggleButtonViewHolder && settingsItem is SettingsItem.ToggleButton ->
                holder.bind(settingsItem) { action, _ -> handleToggleAction(action) }
            holder is PushNotificationHolder && settingsItem is SettingsItem.PushNotification ->
                holder.bind(
                    settingsItem,
                    object : NotificationListener {
                        override fun onNotificationToggleChanged(value: Boolean) {
                            listener.onNotificationToggleChanged(value)
                        }

                        override fun onNotificationTimeChanged(time: DailyNotificationTime) {
                            listener.onNotificationTimeChanged(time)
                        }
                    },
                )
            holder is VersionViewHolder && settingsItem is SettingsItem.Version ->
                holder.bind(
                    settingsItem.versionCode,
                    settingsItem.versionName,
                    settingsItem.userID,
                ) {
                    listener.onVersionClicked(
                        "Application version: ${settingsItem.versionName}. \n" +
                            "Version code: ${settingsItem.versionCode} \n" +
                            "User ID: ${settingsItem.userID}",
                    )
                }
        }
    }

    private fun handleButtonAction(action: SettingsItem.ButtonAction) {
        when (action) {
            SettingsItem.ButtonAction.FAMILY_PLAN -> listener.onFamilyPlanButtonClicked()
            SettingsItem.ButtonAction.GIVE_A_GIFT -> listener.onGiveAGiftButtonClicked()
            SettingsItem.ButtonAction.PURCHASED_GIFTS -> listener.onPurchasedGiftsButtonClicked()
            SettingsItem.ButtonAction.GIFT_ACTIVATION -> listener.onGiftActivationButtonClicked()
            SettingsItem.ButtonAction.DIFFICULTY -> listener.onChangeDifficultyButtonClicked()
            SettingsItem.ButtonAction.LANGUAGE -> listener.onChangeLanguageButtonClicked()
            SettingsItem.ButtonAction.JOURNEY_SETTINGS -> listener.onJourneySettingsButtonClicked()
            SettingsItem.ButtonAction.WIDGET -> listener.onAddWidgetButtonClicked()
            SettingsItem.ButtonAction.FAQ -> listener.onFaqButtonClicked()
            SettingsItem.ButtonAction.TERMS -> listener.onTermsButtonClicked()
            SettingsItem.ButtonAction.ISSUE -> listener.onIssueButtonClicked()
            SettingsItem.ButtonAction.INVITE -> listener.onInviteFriendButtonClicked()
            SettingsItem.ButtonAction.LEAVE_REVIEW -> listener.onLeaveReviewButtonClicked()
            SettingsItem.ButtonAction.CANCEL_SUBSCRIPTION -> listener.onCancelSubscriptionButtonClicked()
            SettingsItem.ButtonAction.DELETE_ACCOUNT -> listener.onDeleteAccountButtonClicked()
        }
    }

    private fun handleToggleAction(action: SettingsItem.ToggleButtonAction) {
        when (action) {
            SettingsItem.ToggleButtonAction.FAMILY_PLAN -> listener.onFamilyPlanToggleButtonClicked()
        }
    }

    override fun getItemCount(): Int = data.size

    override fun getItemViewType(position: Int): Int = data[position].type.intValue

    fun displayAuthorizationButtonLoader(isLoading: Boolean) {
        authorizationButtonIsLoading = isLoading
        val index = data.indexOfFirst { it.type == SettingsItem.ItemType.AUTHORIZATION }
        notifyItemChanged(index)
    }

    class VersionViewHolder(
        private val binding: SettingCellVersionBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(versionCode: Int, versionName: String, userId: String, onClick: () -> Unit) {
            itemView.setOnClickListener { onClick() }
            binding.userIDLabel.text = "ID $userId"
            binding.versionCodeLabel.text = "Version $versionName ($versionCode)"
        }
    }

    class AuthorizationViewHolder(
        private val binding: SettingCellAuthorizationBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private var logoutOpened = false

        init {
            itemView.context?.let { context ->
                binding.continueButton.background = BackgroundFactory.INSTANCE.primaryButton(context, 0f, 0f)
                binding.textEdit.background = BackgroundFactory.INSTANCE.textInput(context, 0f, 0f)
            }
        }

        fun bind(data: SettingsItem.Authorization, isLoading: Boolean, listener: AuthorizationListener) {
            if (binding.textEdit.isFocused) {
                binding.textEdit.clearFocus()
            }
            binding.logoutButton.setOnClickListener { listener.onLogout() }
            binding.authorizedButton.setOnClickListener {
                val sign = itemView.resources.layoutDirectionSign.toFloat()
                if (logoutOpened) {
                    ObjectAnimator.ofFloat(
                        binding.authorizedButton,
                        "translationX",
                        -binding.logoutButton.width * sign,
                        0f,
                    ).start()
                    ObjectAnimator.ofFloat(
                        binding.logoutButton,
                        "translationX",
                        -binding.logoutButton.width * sign,
                        0f,
                    ).start()
                } else {
                    ObjectAnimator.ofFloat(
                        binding.authorizedButton,
                        "translationX",
                        0f,
                        -binding.logoutButton.width * sign,
                    ).start()
                    ObjectAnimator.ofFloat(
                        binding.logoutButton,
                        "translationX",
                        0f,
                        -binding.logoutButton.width * sign,
                    ).start()
                }
                logoutOpened = !logoutOpened
            }
            binding.continueButton.setOnClickListener { onSubmitEmail(listener) }
            binding.textEdit.setOnEditorActionListener { _, actionId, _ ->
                if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                    onSubmitEmail(listener)
                    true
                } else {
                    false
                }
            }
            if (data.isAuthorized) {
                val email = data.email ?: return
                binding.authorizationContainer.visibility = View.GONE
                binding.authorizedContainer.visibility = View.VISIBLE
                binding.emailText.text = email
                return
            }
            binding.authorizationContainer.visibility = View.VISIBLE
            binding.authorizedContainer.visibility = View.GONE
            if (isLoading) {
                itemView.context?.let { context ->
                    binding.continueButton.background =
                        BackgroundFactory.INSTANCE.primaryButtonLoading(context, 0f, 0f)
                }
                binding.progressButton.visibility = View.VISIBLE
                binding.continueButton.isEnabled = false
                binding.continueButton.text = ""
            } else {
                itemView.context?.let { context ->
                    binding.continueButton.background = BackgroundFactory.INSTANCE.primaryButton(context, 0f, 0f)
                }
                binding.progressButton.visibility = View.GONE
                binding.continueButton.isEnabled = true
                binding.continueButton.setText(R.string.common_continue)
            }
        }

        private fun onSubmitEmail(listener: AuthorizationListener) {
            listener.onSubmit(binding.textEdit.text.toString())
            itemView.hideKeyboard()
        }
    }

    class ButtonViewHolder(
        private val binding: SettingCellButtonBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(data: SettingsItem.Button, onClick: (SettingsItem.ButtonAction) -> Unit) {
            binding.buttonLabelWhite.visibility = if (data.gradient) View.GONE else View.VISIBLE
            binding.buttonLabelGradient.visibility = if (data.gradient) View.VISIBLE else View.GONE
            binding.buttonLabelWhite.text = data.title
            binding.buttonLabelGradient.text = data.title
            itemView.setOnClickListener { onClick(data.action) }
        }
    }

    class ToggleButtonViewHolder(
        private val binding: SettingCellToggleButtonBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(
            data: SettingsItem.ToggleButton,
            onToggleButtonChanged: (SettingsItem.ToggleButtonAction, Boolean) -> Unit,
        ) {
            binding.buttonSwitch.text = data.title
            binding.buttonSwitch.isChecked = data.isChecked
            binding.buttonSwitch.setOnCheckedChangeListener { _, isChecked ->
                onToggleButtonChanged(data.action, isChecked)
            }
        }
    }

    class PushNotificationHolder(
        private val binding: SettingCellNotificationBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.timePicker.setIs24HourView(true)
            setupHoursAndMinutes()
        }

        fun bind(data: SettingsItem.PushNotification, listener: NotificationListener) {
            val hoursText = if (data.time.hours > 9) {
                data.time.hours.toString()
            } else {
                AppEventsConstants.EVENT_PARAM_VALUE_NO + data.time.hours
            }
            val minutesText = if (data.time.minutes > 9) {
                data.time.minutes.toString()
            } else {
                AppEventsConstants.EVENT_PARAM_VALUE_NO + data.time.minutes
            }
            binding.timeLabel.text = "$hoursText:$minutesText"
            binding.timePicker.hour = data.time.hours
            binding.timePicker.minute = data.time.minutes / MINUTES_INTERVAL
            binding.timePicker.setOnTimeChangedListener { _, hour, minuteIndex ->
                val minutes = minuteIndex * MINUTES_INTERVAL
                val hourLabel = if (hour > 9) hour.toString() else AppEventsConstants.EVENT_PARAM_VALUE_NO + hour
                val minuteLabel = if (minutes > 9) minutes.toString() else AppEventsConstants.EVENT_PARAM_VALUE_NO + minutes
                binding.timeLabel.text = "$hourLabel:$minuteLabel"
                listener.onNotificationTimeChanged(DailyNotificationTime(hour, minutes))
            }
            binding.notificationSwitch.isChecked = data.isEnabled
            binding.notificationSwitch.setOnCheckedChangeListener { _, isChecked ->
                listener.onNotificationToggleChanged(isChecked)
                updatePushTimeSettingVisibility(isChecked)
            }
            binding.pushTimeSetting.setOnClickListener {
                binding.timePicker.visibility =
                    if (binding.timePicker.visibility == View.GONE) View.VISIBLE else View.GONE
            }
            updatePushTimeSettingVisibility(data.isEnabled)
        }

        private fun setupHoursAndMinutes() {
            val hourPicker = binding.timePicker.findViewById<NumberPicker>(
                Resources.getSystem().getIdentifier("hour", "id", "android"),
            )
            hourPicker?.apply {
                minValue = 0
                maxValue = 23
                displayedValues = HOURS.toTypedArray()
            }
            val minutePicker = binding.timePicker.findViewById<NumberPicker>(
                Resources.getSystem().getIdentifier("minute", "id", "android"),
            )
            minutePicker?.apply {
                minValue = 0
                maxValue = 3
                displayedValues = MINUTES.toTypedArray()
            }
        }

        private fun updatePushTimeSettingVisibility(isEnabled: Boolean) {
            if (isEnabled) {
                binding.pushTimeSetting.visibility = View.VISIBLE
            } else {
                binding.pushTimeSetting.visibility = View.GONE
                binding.timePicker.visibility = View.GONE
            }
        }

        companion object {
            const val MINUTES_INTERVAL = 15
            val MINUTES = listOf("00", "15", "30", "45")
            val HOURS = listOf(
                "00", "01", "02", "03", "04", "05", "06", "07", "08", "09",
                "10", "11", "12", "13", "14", "15", "16", "17", "18", "19",
                "20", "21", "22", "23",
            )
        }
    }
}
