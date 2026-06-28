package com.lolaspeak.lolaspeak.modules.practice.services;

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/* loaded from: classes5.dex */
public class ShuffleRandomizer {
    private final List<PracticeMode> arr;
    private final List<PracticeMode> modes;

    public ShuffleRandomizer() {
        List<PracticeMode> asList = Arrays.asList(PracticeMode.READ_SPEAK, PracticeMode.HIDDEN_WORDS, PracticeMode.LISTEN_SPEAK);
        this.modes = asList;
        ArrayList arrayList = new ArrayList();
        this.arr = arrayList;
        arrayList.addAll(asList);
    }

    public PracticeMode next() {
        if (this.arr.isEmpty()) {
            this.arr.addAll(this.modes);
        }
        int nextInt = ThreadLocalRandom.current().nextInt(0, this.arr.size());
        PracticeMode practiceMode = this.arr.get(nextInt);
        this.arr.remove(nextInt);
        return practiceMode;
    }
}
