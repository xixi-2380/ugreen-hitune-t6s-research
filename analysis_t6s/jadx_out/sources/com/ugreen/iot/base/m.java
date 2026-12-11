package com.ugreen.iot.base;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28370b;

    public /* synthetic */ m(Object obj, int i3) {
        this.f28369a = i3;
        this.f28370b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f28369a) {
            case 0:
                ((o) this.f28370b).getOnBackPressedDispatcher().c();
                break;
            case 1:
                ((p051dc.a) this.f28370b).invoke();
                break;
            default:
                ((p) this.f28370b).r();
                break;
        }
    }
}
