package com.lolaspeak.lolaspeak.modules.practice.model;

import com.lolaspeak.lolaspeak.R;

/* loaded from: classes5.dex */
public enum PracticeMode {
    READ_SPEAK,
    LISTEN_SPEAK,
    HIDDEN_WORDS;

    public int backgroundResource(boolean z, boolean z2) {
        if (z) {
            return R.drawable.button_mode_active;
        }
        return R.drawable.button_mode;
    }

    public static PracticeMode getItem(int i) {
        if (i == 0) {
            return READ_SPEAK;
        }
        if (i == 1) {
            return LISTEN_SPEAK;
        }
        return HIDDEN_WORDS;
    }

    /* renamed from: com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode;

        static {
            int[] iArr = new int[PracticeMode.values().length];
            $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode = iArr;
            try {
                iArr[PracticeMode.READ_SPEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[PracticeMode.LISTEN_SPEAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[PracticeMode.HIDDEN_WORDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public int getModeIndex() {
        int i = AnonymousClass1.$SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[ordinal()];
        if (i != 1) {
            return i != 2 ? 2 : 1;
        }
        return 0;
    }

    public int getStringResource() {
        int i = AnonymousClass1.$SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[ordinal()];
        if (i == 1) {
            return R.string.screen_practice_header_mode_read_and_speak;
        }
        if (i == 2) {
            return R.string.screen_practice_header_mode_listen_and_speak;
        }
        if (i == 3) {
            return R.string.screen_practice_header_mode_hidden_words;
        }
        return R.string.screen_practice_header_mode_read_and_speak;
    }

    public int imageResource(boolean z) {
        int i = AnonymousClass1.$SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[ordinal()];
        if (i == 1) {
            if (z) {
                return R.drawable.ic_read_speak_active;
            }
            return R.drawable.ic_read_speak;
        }
        if (i == 2) {
            if (z) {
                return R.drawable.ic_listen_speak_active;
            }
            return R.drawable.ic_listen_speak;
        }
        if (i != 3) {
            return 0;
        }
        if (z) {
            return R.drawable.ic_hidden_words_active;
        }
        return R.drawable.ic_hidden_words;
    }
}
