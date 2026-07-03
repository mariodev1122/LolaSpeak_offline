package com.lolaspeak.lolaspeak.modules.studybuddy.model


data class StudyBuddyWordResult(
    val answerId: Int,
    val answerText: String,
    val hintViewed: Boolean,
    val isCorrect: Boolean,
    val numberOfAttempts: Int,
    val originalWordId: Int
)
