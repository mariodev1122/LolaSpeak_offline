package com.lolaspeak.lolaspeak.modules.practice.services;

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;

/* loaded from: classes5.dex */
public interface UIServiceInput {
    void setMode(PracticeMode practiceMode);

    void setNonePauseMode(boolean z);

    void setState(PracticeState practiceState);

    void setSubtitlesState(TitleState titleState, TitleState titleState2);
}
