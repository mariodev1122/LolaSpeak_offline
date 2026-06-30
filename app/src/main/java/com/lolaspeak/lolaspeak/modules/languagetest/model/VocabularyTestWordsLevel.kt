package com.lolaspeak.lolaspeak.modules.languagetest.model

import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class VocabularyTestWordsLevel(@StringRes val titleRes: Int) {
    A1_A2(R.string.words_test_select_screen_subtitle_beginner),
    B1_B2(R.string.words_test_select_screen_subtitle_intermediate),
    C1_C2(R.string.words_test_select_screen_subtitle_advanced)
}
