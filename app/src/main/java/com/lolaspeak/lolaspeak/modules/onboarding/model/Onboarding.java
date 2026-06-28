package com.lolaspeak.lolaspeak.modules.onboarding.model;

import com.lolaspeak.lolaspeak.R;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes5.dex */
public enum Onboarding {
    INTRO,
    REVIEW;

    private OnboardingEpisodeItem episodeItem;

    public void setData(OnboardingEpisodeItem onboardingEpisodeItem) {
        this.episodeItem = onboardingEpisodeItem;
    }

    public OnboardingEpisodeItem getData() {
        return this.episodeItem;
    }

    public int fullDuration() {
        return (int) ((INTRO.getData().duration + REVIEW.getData().duration) * 1000.0f);
    }

    /* renamed from: com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lolaspeak$lolaspeak$modules$onboarding$model$Onboarding;

        static {
            int[] iArr = new int[Onboarding.values().length];
            $SwitchMap$com$lolaspeak$lolaspeak$modules$onboarding$model$Onboarding = iArr;
            try {
                iArr[Onboarding.INTRO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lolaspeak$lolaspeak$modules$onboarding$model$Onboarding[Onboarding.REVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public int getTimeOffset() {
        if (AnonymousClass1.$SwitchMap$com$lolaspeak$lolaspeak$modules$onboarding$model$Onboarding[ordinal()] != 2) {
            return 0;
        }
        return (int) (INTRO.getData().duration * 1000.0f);
    }

    public int getFileName() {
        int i = AnonymousClass1.$SwitchMap$com$lolaspeak$lolaspeak$modules$onboarding$model$Onboarding[ordinal()];
        if (i == 1) {
            return R.raw.onboarding_intro;
        }
        if (i != 2) {
            return 0;
        }
        return R.raw.onboarding_review;
    }

    public static HashMap<Integer, String> introMapToReview(HashMap<Integer, String> hashMap, int i) {
        HashMap<Integer, String> hashMap2 = new HashMap<>();
        Iterator<Integer> it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            int intValue = it.next().intValue();
            hashMap2.put(Integer.valueOf(intValue - i), hashMap.get(Integer.valueOf(intValue)));
        }
        return hashMap2;
    }
}
