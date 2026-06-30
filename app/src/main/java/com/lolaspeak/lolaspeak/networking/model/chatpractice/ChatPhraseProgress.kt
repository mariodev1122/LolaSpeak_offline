package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

data class ChatPhraseProgress(
    @SerializedName("phrase_id")
    val phraseId: Int,
    @SerializedName("recognized_text")
    val recognizedText: String?,
    val quality: Float,
    @SerializedName("audio_source")
    val audioSource: String,
    @SerializedName("video_source")
    val videoSource: String?,
    val preview: String?,
    @SerializedName(MixpanelDbKeys.KEY_CREATED_AT)
    val createdAt: String,
    @SerializedName("pronunciation_result")
    val pronunciationResult: List<PronunciationResult>?,
    @SerializedName("phonemes_probabilities")
    val phonemesProbabilities: List<Float>?,
    @SerializedName("guided_speaking_corrected_text")
    val guidedSpeakingCorrectedText: String?,
    @SerializedName("guided_speaking_similarity")
    val guidedSpeakingSimilarity: Float?,
    @SerializedName("guided_speaking_inserts")
    val guidedSpeakingInserts: List<GrammarResult.Insert>?,
    @SerializedName("guided_speaking_deletions")
    val guidedSpeakingDeletions: List<GrammarResult.Deletion>?,
    @SerializedName("guided_speaking_replaces")
    val guidedSpeakingReplaces: List<GrammarResult.Replace>?,
    @SerializedName("guided_speaking_equals")
    val guidedSpeakingEquals: List<GrammarResult.Equal>?,
    @SerializedName("guided_speaking_recognized_sentence_list")
    val guidedSpeakingRecognizedSentenceList: List<String>?,
    @SerializedName("guided_speaking_improved_sentence_list")
    val guidedSpeakingImprovedSentenceList: List<String>?,
)
