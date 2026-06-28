package com.lolaspeak.lolaspeak.modules.onboarding.model;

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.revenuecat.purchases.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class OnboardingSegmentItem {
    public String endTime;
    public String hiddenWords;
    public String id;
    public String listenAndSpeak;
    public boolean recognition;
    public String startTime;
    public String subtitleAudio;
    public String subtitlesSource;
    public String subtitlesTarget;
    public String wizardID;
    public int startMilliseconds = getMillisecondsOfStartTime();
    public int endMilliseconds = getMillisecondsOfEndTime();

    public OnboardingSegmentItem(OnboardingSegment onboardingSegment) {
        this.id = onboardingSegment.id;
        this.startTime = onboardingSegment.startTime;
        this.endTime = onboardingSegment.endTime;
        this.recognition = onboardingSegment.recognition;
        this.subtitlesSource = onboardingSegment.subtitlesSource;
        this.subtitlesTarget = onboardingSegment.subtitlesTarget;
        this.wizardID = onboardingSegment.wizardID;
        if (onboardingSegment.listenAndSpeak != null) {
            this.listenAndSpeak = onboardingSegment.listenAndSpeak;
        } else {
            this.listenAndSpeak = "";
        }
        if (onboardingSegment.hiddenWords != null) {
            this.hiddenWords = onboardingSegment.hiddenWords;
        } else {
            this.hiddenWords = "";
        }
        if (onboardingSegment.subtitleAudio == null) {
            this.subtitleAudio = "";
        } else {
            this.subtitleAudio = onboardingSegment.subtitleAudio;
        }
    }

    public static List<OnboardingSegmentItem> createList(List<OnboardingSegment> list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<OnboardingSegment> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new OnboardingSegmentItem(it.next()));
        }
        return arrayList;
    }

    private int getMillisecondsOfStartTime() throws IllegalArgumentException {
        String str = this.startTime;
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Start time must not be null.");
        }
        String[] split = this.startTime.split(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        if (split.length != 3) {
            throw new IllegalArgumentException("Illegal format on start time.");
        }
        String[] split2 = split[2].split(",");
        if (split2.length != 2) {
            split2 = split[2].split("\\.");
        }
        if (split2.length != 2) {
            throw new IllegalArgumentException("Illegal format on start time.");
        }
        return (Integer.parseInt(split[0]) * 3600000) + (Integer.parseInt(split[1]) * 60000) + (Integer.parseInt(split2[0]) * 1000) + Integer.parseInt(split2[1]);
    }

    private int getMillisecondsOfEndTime() throws IllegalArgumentException {
        String str = this.endTime;
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("End time must not be null.");
        }
        String[] split = this.endTime.split(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        if (split.length != 3) {
            throw new IllegalArgumentException("Illegal format on end time.");
        }
        String[] split2 = split[2].split(",");
        if (split2.length != 2) {
            split2 = split[2].split("\\.");
        }
        if (split2.length != 2) {
            throw new IllegalArgumentException("Illegal format on end time.");
        }
        return (Integer.parseInt(split[0]) * 3600000) + (Integer.parseInt(split[1]) * 60000) + (Integer.parseInt(split2[0]) * 1000) + Integer.parseInt(split2[1]);
    }

    public List<WordIndex> getHiddenWordsIndexes(PracticeMode practiceMode) {
        String[] split;
        int length;
        ArrayList arrayList = new ArrayList();
        if (practiceMode == PracticeMode.LISTEN_SPEAK) {
            split = this.listenAndSpeak.toLowerCase().replaceAll("’", "'").split(",");
        } else {
            split = this.hiddenWords.toLowerCase().replaceAll("’", "'").split(",");
        }
        String[] split2 = this.subtitlesSource.toLowerCase().replaceAll("’", "'").split(" ");
        for (String str : split) {
            Pattern compile = Pattern.compile("(\\W|^)(" + str.trim() + ")(\\W|$)");
            int i = 0;
            for (int i2 = 0; i2 < split2.length; i2++) {
                if (compile.matcher(split2[i2]).matches()) {
                    if (this.subtitlesSource.length() > split2[i2].length() + i) {
                        arrayList.add(new WordIndex(i, split2[i2].length() + i + 1));
                    } else if (this.subtitlesSource.length() == split2[i2].length() + i) {
                        arrayList.add(new WordIndex(i, split2[i2].length() + i));
                    }
                }
                if (i2 == 0) {
                    length = split2[i2].length();
                } else {
                    length = split2[i2].length() + 1;
                }
                i += length;
            }
        }
        return arrayList;
    }
}
