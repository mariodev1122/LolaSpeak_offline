package com.lolaspeak.lolaspeak.modules.userloginmodal.interactor

import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.Locale
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class UserLoginModalInteractor(
    private val presenter: UserLoginModalPresenterInput,
    private val localStorage: LocalStorageInput,
    private val remoteConfigService: RemoteConfigServiceInput,
) : UserLoginModalInteractorInput, CoroutineScope by MainScope() {

    private val isLolaSpeakApp: Boolean = true
    private val user: UserInput = User()

    override fun initialize() {
        presenter.presentHeaderUI(isLolaSpeakApp)
    }

    override fun requestAuthorization(email: String, packageName: String) {
        if (!ValidationHelper.INSTANCE.isValidEmail(email)) {
            presenter.presentIncorrectEmail()
            return
        }
        presenter.presentButtonLoader(true, isLolaSpeakApp)
        presenter.presentHideKeyboard()
        val trimmedEmail = email.trim().lowercase(Locale.ROOT)
        val reviewAccount = (remoteConfigService as RemoteConfigService)
            .getReviewAccounts()
            .firstOrNull { account ->
                account.email.lowercase(Locale.ROOT) == trimmedEmail
            }
        if (reviewAccount != null) {
            authorizeReviewAccount(reviewAccount)
            return
        }
        user.sendSignInLink(
            email,
            packageName,
            object : UserInput.AuthorizationCallback {
                override fun success() {
                    localStorage.setEmailLinkAuthorization(email)
                    presenter.presentButtonLoader(false, isLolaSpeakApp)
                    presenter.presentSuccessEmailSent(email)
                }

                override fun failure(e: Exception) {
                    presenter.presentButtonLoader(false, isLolaSpeakApp)
                }
            },
        )
    }

    private fun authorizeReviewAccount(reviewAccount: ReviewAccount) {
        launch(Dispatchers.IO) {
            val success = user.authorize()
            if (success) {
                localStorage.setReviewAccountEmail(reviewAccount.email)
                withContext(Dispatchers.Main) {
                    presenter.presentMainActivity()
                }
            } else {
                withContext(Dispatchers.Main) {
                    presenter.presentButtonLoader(false, isLolaSpeakApp)
                }
            }
        }
    }

    override fun close() {
        presenter.close()
    }
}
