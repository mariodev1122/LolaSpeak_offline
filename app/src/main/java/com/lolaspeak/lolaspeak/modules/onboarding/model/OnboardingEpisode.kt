package com.lolaspeak.lolaspeak.modules.onboarding.model;

import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class OnboardingEpisode {
    public String backgroundImage;
    public String courseId;
    public String description;
    public Map<String, String> description_localized_strings;
    public float duration;
    public String episodeCoverImage_80_124;
    public String id;
    public String name;
    public String nativeVideo;
    public String nextEpisodeImage;
    public String originalSoundTrack;
    public String originalSoundtrackWithoutNative;
    public List<OnboardingSegment> timeline;
    public Map<String, List<String>> timeline_localized_strings;
    public int tipsCount;
    public int tipsWithProgress;
    public String todayImageCover;
    public String video;
    public String videoCover;
    public Boolean availableForFree = false;
    public boolean pronunciationPassed = false;
    public int pronunciationScore = 0;
    public boolean readAndSpeakOnly = false;

    public OnboardingEpisode localize(String str) {
        return localize(str, false);
    }

    public OnboardingEpisode localize(String str, boolean z) {
        List<String> list;
        String str2 = this.description_localized_strings.get(str);
        if (str2 != null) {
            this.description = str2;
        }
        Map<String, List<String>> map = this.timeline_localized_strings;
        if (map != null && (list = map.get(str)) != null && list.size() == this.timeline.size()) {
            for (int i = 0; i < this.timeline.size(); i++) {
                this.timeline.get(i).subtitlesTarget = list.get(i);
                if (z) {
                    this.timeline.get(i).subtitlesSource = list.get(i);
                }
            }
        }
        return this;
    }
}
