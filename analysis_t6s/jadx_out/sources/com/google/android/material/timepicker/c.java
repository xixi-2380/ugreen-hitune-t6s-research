package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.C0863b;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends C0863b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f21495a;

    public c(ClockFaceView clockFaceView) {
        this.f21495a = clockFaceView;
    }

    @Override // androidx.core.view.C0863b
    public final void onInitializeAccessibilityNodeInfo(View view, o0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            eVar.f36228a.setTraversalAfter((View) this.f21495a.x.get(iIntValue - 1));
        }
        eVar.s(we.h.a(0, 1, iIntValue, 1, view.isSelected()));
        eVar.q(true);
        eVar.b(o0.d.f36211g);
    }

    @Override // androidx.core.view.C0863b
    public final boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
        if (i3 != 16) {
            return super.performAccessibilityAction(view, i3, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f21495a;
        view.getHitRect(clockFaceView.f21477u);
        float fCenterX = clockFaceView.f21477u.centerX();
        float fCenterY = clockFaceView.f21477u.centerY();
        clockFaceView.f21476t.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
        clockFaceView.f21476t.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
        return true;
    }
}
