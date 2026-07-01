package com.lolaspeak.lolaspeak.listeners;

import android.os.SystemClock;
import android.view.View;

/* loaded from: classes3.dex */
public abstract class DoubleClickListener implements View.OnClickListener {
    private final long doubleClickQualificationSpanInMillis = 300;
    private long timestampLastClick = 0;
    private boolean waitingForSecond = false;

    public abstract void onDoubleClick();

    public abstract void onSingleClick();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (SystemClock.elapsedRealtime() - this.timestampLastClick < 300) {
            this.waitingForSecond = false;
            onDoubleClick();
        } else {
            this.waitingForSecond = true;
            setTimeout(new Runnable() { // from class: com.lolaspeak.lolaspeak.listeners.DoubleClickListener.1
                @Override // java.lang.Runnable
                public void run() {
                    if (DoubleClickListener.this.waitingForSecond) {
                        DoubleClickListener.this.onSingleClick();
                    }
                    DoubleClickListener.this.waitingForSecond = false;
                }
            });
        }
        this.timestampLastClick = SystemClock.elapsedRealtime();
    }

    private void setTimeout(final Runnable runnable) {
        new Thread(new Runnable() { // from class: com.lolaspeak.lolaspeak.listeners.DoubleClickListener$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DoubleClickListener.this.m881xf5880d6f(runnable);
            }
        }).start();
    }

    /* renamed from: lambda$setTimeout$0$com-lolaspeak-lolaspeak-listeners-DoubleClickListener, reason: not valid java name */
    /* synthetic */ void m881xf5880d6f(Runnable runnable) {
        try {
            Thread.sleep(305L);
            runnable.run();
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
