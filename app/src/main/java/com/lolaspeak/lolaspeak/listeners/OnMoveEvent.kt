package com.lolaspeak.lolaspeak.listeners;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes3.dex */
public class OnMoveEvent implements View.OnTouchListener {
    private final Callback callback;
    private Float startPositionX;
    private Float startPositionY;

    public interface Callback {
        void onMove(float f, float f2);

        void onMoveEnd(float f, float f2);
    }

    public OnMoveEvent(Callback callback) {
        this.callback = callback;
    }

    public void breakMotion() {
        this.startPositionY = null;
        this.startPositionX = null;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.startPositionY = Float.valueOf(motionEvent.getY());
            this.startPositionX = Float.valueOf(motionEvent.getX());
        } else if (action == 1) {
            this.startPositionY = null;
            this.startPositionX = null;
            this.callback.onMoveEnd(motionEvent.getX(), motionEvent.getY());
        } else if (action == 2 && this.startPositionY != null && this.startPositionX != null) {
            float y = motionEvent.getY();
            float x = motionEvent.getX();
            this.callback.onMove(this.startPositionX.floatValue() - x, this.startPositionY.floatValue() - y);
            this.startPositionX = Float.valueOf(x);
            this.startPositionY = Float.valueOf(y);
        }
        return true;
    }
}
