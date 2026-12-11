package com.ugreen.iot.ui.user;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnTouchListenerC1581a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28979b;

    public /* synthetic */ ViewOnTouchListenerC1581a(Object obj, int i3) {
        this.f28978a = i3;
        this.f28979b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i3 = this.f28978a;
        Object obj = this.f28979b;
        int i10 = 0;
        switch (i3) {
            case 0:
                AboutActivity aboutActivity = (AboutActivity) obj;
                int i11 = AboutActivity.f28843v;
                if (motionEvent.getAction() == 0 && !view.onTouchEvent(motionEvent)) {
                    com.ugreen.iot.utils.l.a(new C1582b(aboutActivity, 0));
                }
                break;
            case 1:
                ConnectUsActivity connectUsActivity = (ConnectUsActivity) obj;
                int i12 = ConnectUsActivity.f28870r;
                if (motionEvent.getAction() == 0 && !view.onTouchEvent(motionEvent)) {
                    com.ugreen.iot.utils.l.a(new r(connectUsActivity, i10));
                }
                break;
            default:
                C1603x c1603x = (C1603x) obj;
                if (motionEvent.getActionMasked() == 0) {
                    c1603x.b();
                }
                break;
        }
        return false;
    }
}
