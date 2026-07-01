package com.lolaspeak.lolaspeak.helpers;

import java.util.concurrent.ThreadLocalRandom;

/* loaded from: classes3.dex */
public class StringRandomizer {
    public static String getRandom(String[] strArr) {
        return strArr[ThreadLocalRandom.current().nextInt(0, strArr.length)];
    }
}
