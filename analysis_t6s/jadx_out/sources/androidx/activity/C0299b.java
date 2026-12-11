package androidx.activity;

import android.window.BackEvent;

/* JADX INFO: renamed from: androidx.activity.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0299b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7444b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7445d;

    public C0299b(BackEvent backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
        float fH = AbstractC0298a.h(backEvent);
        float fI = AbstractC0298a.i(backEvent);
        float fE = AbstractC0298a.e(backEvent);
        int iG = AbstractC0298a.g(backEvent);
        this.f7443a = fH;
        this.f7444b = fI;
        this.c = fE;
        this.f7445d = iG;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat{touchX=");
        sb2.append(this.f7443a);
        sb2.append(", touchY=");
        sb2.append(this.f7444b);
        sb2.append(", progress=");
        sb2.append(this.c);
        sb2.append(", swipeEdge=");
        return D0.c.m(sb2, this.f7445d, '}');
    }
}
