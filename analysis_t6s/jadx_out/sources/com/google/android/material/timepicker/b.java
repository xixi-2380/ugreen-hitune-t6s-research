package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f21494a;

    public b(ClockFaceView clockFaceView) {
        this.f21494a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f21494a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f21476t.f21483d) - clockFaceView.f21469B;
        if (height != clockFaceView.f21497r) {
            clockFaceView.f21497r = height;
            clockFaceView.g();
            ClockHandView clockHandView = clockFaceView.f21476t;
            clockHandView.f21489l = clockFaceView.f21497r;
            clockHandView.invalidate();
        }
        return true;
    }
}
