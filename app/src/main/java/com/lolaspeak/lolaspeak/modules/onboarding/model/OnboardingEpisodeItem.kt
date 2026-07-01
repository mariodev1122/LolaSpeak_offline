package com.lolaspeak.lolaspeak.modules.onboarding.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class OnboardingEpisodeItem {
    public String backgroundImage;
    public String courseId;
    public String description;
    public float duration;
    public String episodeCoverImage_80_124;
    public String id;
    public String name;
    public String nextEpisodeImage;
    public String originalSoundTrack;
    public String originalSoundtrackWithoutNative;
    public boolean pronunciationPassed;
    public int pronunciationScore;
    public boolean readAndSpeakOnly;
    public List<OnboardingSegmentItem> timeline;
    public int tipsCount;
    public int tipsWithProgress;
    public String video;
    public boolean finished = false;
    public int quality = -1;
    public boolean tipsPassed = false;
    public boolean hasRecordingFiles = false;

    public OnboardingEpisodeItem(OnboardingEpisode onboardingEpisode) {
        this.timeline = new ArrayList();
        this.pronunciationPassed = false;
        this.pronunciationScore = 0;
        this.readAndSpeakOnly = false;
        this.video = onboardingEpisode.video;
        this.id = onboardingEpisode.id;
        this.name = onboardingEpisode.name;
        this.backgroundImage = onboardingEpisode.backgroundImage;
        this.courseId = onboardingEpisode.courseId;
        this.duration = onboardingEpisode.duration;
        this.timeline = OnboardingSegmentItem.createList(onboardingEpisode.timeline);
        this.originalSoundTrack = onboardingEpisode.originalSoundTrack;
        this.description = onboardingEpisode.description;
        this.episodeCoverImage_80_124 = onboardingEpisode.episodeCoverImage_80_124;
        this.nextEpisodeImage = onboardingEpisode.nextEpisodeImage;
        this.originalSoundtrackWithoutNative = onboardingEpisode.originalSoundtrackWithoutNative;
        this.tipsCount = onboardingEpisode.tipsCount;
        this.tipsWithProgress = onboardingEpisode.tipsWithProgress;
        this.pronunciationPassed = onboardingEpisode.pronunciationPassed;
        this.pronunciationScore = onboardingEpisode.pronunciationScore;
        this.readAndSpeakOnly = onboardingEpisode.readAndSpeakOnly;
    }

    public int getPhrasesOffset(String str) {
        OnboardingSegmentItem onboardingSegmentItem;
        Iterator<OnboardingSegmentItem> it = this.timeline.iterator();
        while (true) {
            if (!it.hasNext()) {
                onboardingSegmentItem = null;
                break;
            }
            onboardingSegmentItem = it.next();
            if (onboardingSegmentItem.wizardID.equals(str)) {
                break;
            }
        }
        if (onboardingSegmentItem != null) {
            return this.timeline.indexOf(onboardingSegmentItem);
        }
        return 0;
    }
}
