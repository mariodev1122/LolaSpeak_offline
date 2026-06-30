package com.lolaspeak.lolaspeak.modules.achievement.activity

import android.os.Bundle
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityAchievementBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.achievement.AchievementConfigurator
import com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractorInput
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.router.AchievementRouterInput

class AchievementActivity : LocalizedActivity(), AchievementActivityInput {

    private lateinit var interactor: AchievementInteractorInput
    private lateinit var router: AchievementRouterInput
    private lateinit var binding: ActivityAchievementBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAchievementBinding.inflate(layoutInflater)
        setContentView(binding.root)
        AchievementConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: AchievementInteractorInput, router: AchievementRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.noThanksTextView.setOnClickListener {
            binding.noThanksTextView.performHapticFeedback()
            interactor.close()
        }
        binding.shareButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 24f, 1f)
        binding.shareButton.setOnClickListener {
            binding.shareButton.performHapticFeedback()
            interactor.share()
        }
        binding.achievementComponent.showShareButton(false)
    }

    override fun close() {
        router.close()
    }

    override fun displayTitle(isNewAchievement: Boolean) {
        binding.achievementComponent.showTitle(isNewAchievement)
    }

    override fun displayLogo(image: String) {
        binding.achievementComponent.setLogo(image)
    }

    override fun displayLogo(resId: Int) {
        binding.achievementComponent.setLogo(resId)
    }

    override fun displayKind(kind: AchievementKind) {
        binding.achievementComponent.setKind(kind)
    }

    override fun displayLevel(level: Int) {
        binding.achievementComponent.setLevel(level)
    }

    override fun displayCourseLogo(image: String) {
        binding.achievementComponent.setCourseLogo(image)
    }

    override fun displayResult(kind: AchievementKind, totalAmount: Int) {
        binding.achievementComponent.setResult(kind, totalAmount)
    }

    override fun displayResult(resId: Int) {
        binding.achievementComponent.setResult(resId)
    }

    override fun shareAchievement(shareImage: String) {
        router.openShareAchievement(shareImage)
    }

    companion object {
        const val ACHIEVEMENT_ITEM_EXTRA = "ACHIEVEMENT_ITEM_EXTRA"
        const val IS_NEW_ACHIEVEMENT_EXTRA = "IS_NEW_ACHIEVEMENT_EXTRA"
    }
}
