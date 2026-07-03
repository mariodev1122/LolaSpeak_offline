package com.lolaspeak.lolaspeak.modules.languages.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest
import com.lolaspeak.lolaspeak.networking.model.languages.SecondLanguageRequest
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse

class LanguagesNetworking(
    private val apiService: NetworkApiService,
) : LanguagesNetworkingInput {

    override suspend fun deleteSecondLanguage() =
        try {
            apiService.deleteSecondLanguage()
        } catch (e: Exception) {
            null
        }

    override suspend fun getSelectedLanguages(): SelectedLanguagesResponse? {
        return (try {
            apiService.getSelectedLanguages()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getSupportedLanguages(): SupportedLanguagesResponse? {
        return (try {
            apiService.getSupportedLanguages()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveLanguage(currentLanguageId: Int, isFirstStart: Boolean) {
        try {
            apiService.saveLanguage(
                LanguageRequest(
                    language = currentLanguageId,
                    setOnboardingFinished = isFirstStart,
                ),
            )
        } catch (e: Exception) {
        }
    }

    override suspend fun saveSecondLanguage(currentLanguageId: Int) {
        try {
            apiService.saveSecondLanguage(SecondLanguageRequest(secondLanguage = currentLanguageId))
        } catch (e: Exception) {
        }
    }
}
