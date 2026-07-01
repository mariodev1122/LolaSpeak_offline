package com.lolaspeak.lolaspeak.modules.onboarding.model

class OnboardingEpisodeItem(
    episode: OnboardingEpisode,
) {
    var backgroundImage: String? = episode.backgroundImage
    var courseId: String? = episode.courseId
    var description: String? = episode.description
    var duration: Float = episode.duration
    var episodeCoverImage_80_124: String? = episode.episodeCoverImage_80_124
    var id: String? = episode.id
    var name: String? = episode.name
    var nextEpisodeImage: String? = episode.nextEpisodeImage
    var originalSoundTrack: String? = episode.originalSoundTrack
    var originalSoundtrackWithoutNative: String? = episode.originalSoundtrackWithoutNative
    var timeline: List<OnboardingSegmentItem> = OnboardingSegmentItem.createList(episode.timeline)
    var tipsCount: Int = episode.tipsCount
    var tipsWithProgress: Int = episode.tipsWithProgress
    var video: String? = episode.video
    var finished: Boolean = false
    var quality: Int = -1
    var tipsPassed: Boolean = false
    var hasRecordingFiles: Boolean = false
    var pronunciationPassed: Boolean = episode.pronunciationPassed
    var pronunciationScore: Int = episode.pronunciationScore
    var readAndSpeakOnly: Boolean = episode.readAndSpeakOnly

    fun getPhrasesOffset(wizardId: String): Int {
        val segment = timeline.find { it.wizardID == wizardId } ?: return 0
        return timeline.indexOf(segment)
    }
}
