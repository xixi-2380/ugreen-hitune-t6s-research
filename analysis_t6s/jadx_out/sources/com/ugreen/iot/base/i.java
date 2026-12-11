package com.ugreen.iot.base;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p015b1.a f28362i;

    public abstract void A(Bundle bundle);

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y();
        this.f28362i = w();
        setContentView(x().getRoot());
        A(bundle);
        z();
    }

    public abstract p015b1.a w();

    public final p015b1.a x() {
        p015b1.a aVar = this.f28362i;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.h.n("binding");
        throw null;
    }

    public abstract void z();

    public void y() {
    }
}
