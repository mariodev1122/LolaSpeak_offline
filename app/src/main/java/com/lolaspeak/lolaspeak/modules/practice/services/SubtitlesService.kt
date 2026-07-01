package com.lolaspeak.lolaspeak.modules.practice.services;

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class SubtitlesService {
    private final Callback callback;
    private final String language;
    private boolean subtitlesEnabled = false;
    private boolean translationSubtitlesEnabled = false;
    private PracticeMode practiceMode = PracticeMode.READ_SPEAK;
    private Subtitles subtitles = Subtitles.empty();

    public interface Callback {
        void onVisibleSubtitlesUpdate(Subtitles subtitles);
    }

    @Deprecated
    private List<WordIndex> getFullPhraseIndices() {
        int length;
        ArrayList arrayList = new ArrayList();
        String[] split = this.subtitles.original.toLowerCase().replaceAll(",", "").replaceAll("\\.", "").replaceAll("!", "").replaceAll("’", "'").replaceAll("\\?", "").replaceAll("\\(", "").replaceAll("\\)", "").split(" ");
        String[] split2 = this.subtitles.original.toLowerCase().replaceAll("’", "'").split(" ");
        for (String str : split) {
            Pattern compile = Pattern.compile("(\\W|^)(" + str.trim() + ")(\\W|$)");
            int i = 0;
            for (int i2 = 0; i2 < split2.length; i2++) {
                if (compile.matcher(split2[i2]).matches()) {
                    if (this.subtitles.original.length() > split2[i2].length() + i) {
                        arrayList.add(new WordIndex(i, split2[i2].length() + i + 1));
                    } else if (this.subtitles.original.length() == split2[i2].length() + i) {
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

    public void setSubtitles(Subtitles subtitles) {
        if (subtitles.equals(this.subtitles)) {
            return;
        }
        this.subtitles = subtitles;
        this.callback.onVisibleSubtitlesUpdate(getVisibleSubtitles());
    }

    public Subtitles getVisibleSubtitles() {
        String str;
        if (this.translationSubtitlesEnabled && !Objects.equals(this.language, UserLanguageHelper.ENG_LANG_CODE)) {
            str = this.subtitles.translation;
        } else {
            str = "";
        }
        String str2 = str;
        int i = AnonymousClass1.$SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[this.practiceMode.ordinal()];
        if (i == 1) {
            return new Subtitles(this.subtitles.original, str2, this.subtitles.isInteractive, this.subtitles.audioTrack, this.subtitles.hiddenIndexes);
        }
        if (i == 2) {
            if (this.subtitles.isInteractive || this.subtitlesEnabled) {
                return new Subtitles(this.subtitles.original, str2, this.subtitles.isInteractive, "", this.subtitles.hiddenIndexes);
            }
            return new Subtitles("", str2, this.subtitles.isInteractive, "", this.subtitles.hiddenIndexes);
        }
        if (i == 3) {
            if (this.subtitles.isInteractive || this.subtitlesEnabled) {
                return new Subtitles(this.subtitles.original, str2, this.subtitles.isInteractive, "", new ArrayList());
            }
            return new Subtitles("", str2, this.subtitles.isInteractive, "", new ArrayList());
        }
        return new Subtitles("", str2, this.subtitles.isInteractive, "", new ArrayList());
    }

    /* renamed from: com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode;

        static {
            int[] iArr = new int[PracticeMode.values().length];
            $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode = iArr;
            try {
                iArr[PracticeMode.LISTEN_SPEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[PracticeMode.HIDDEN_WORDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[PracticeMode.READ_SPEAK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void setActorSubtitlesEnabledSetting(boolean z) {
        this.subtitlesEnabled = z;
        this.callback.onVisibleSubtitlesUpdate(getVisibleSubtitles());
    }

    public void setTranslationSubtitlesEnabledSetting(boolean z) {
        this.translationSubtitlesEnabled = z;
        this.callback.onVisibleSubtitlesUpdate(getVisibleSubtitles());
    }

    public boolean isSubtitlesEnabled() {
        return this.subtitlesEnabled;
    }

    public boolean isTranslationSubtitlesEnabled() {
        return this.translationSubtitlesEnabled;
    }

    public void setMode(PracticeMode practiceMode) {
        this.practiceMode = practiceMode;
        this.callback.onVisibleSubtitlesUpdate(getVisibleSubtitles());
    }

    public SubtitlesService(String str, Callback callback) {
        this.callback = callback;
        this.language = str;
    }

    public static class Subtitles {
        public String audioTrack;
        public List<WordIndex> hiddenIndexes;
        public boolean isInteractive;
        public String original;
        public String translation;

        public Subtitles(String str, String str2, boolean z, String str3, List<WordIndex> list) {
            this.original = "";
            this.translation = "";
            this.audioTrack = "";
            this.isInteractive = false;
            new ArrayList();
            this.original = str;
            this.translation = str2;
            this.isInteractive = z;
            this.audioTrack = str3;
            this.hiddenIndexes = list;
        }

        public static Subtitles empty() {
            return new Subtitles("", "", false, "", new ArrayList());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                Subtitles subtitles = (Subtitles) obj;
                if (this.isInteractive == subtitles.isInteractive && this.original.equals(subtitles.original) && this.translation.equals(subtitles.translation)) {
                    return true;
                }
            }
            return false;
        }
    }
}
