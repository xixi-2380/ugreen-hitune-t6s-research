package com.google.android.exoplayer2;

import android.os.Handler;
import com.journeyapps.barcodescanner.CaptureActivity;

/* JADX INFO: renamed from: com.google.android.exoplayer2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1140i implements C4.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20825b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f20828f;

    public C1140i(CaptureActivity captureActivity, com.journeyapps.barcodescanner.h hVar) {
        this.f20824a = false;
        this.c = captureActivity;
        this.f20828f = hVar;
        this.f20826d = new B6.a(this, 19);
        this.f20827e = new Handler();
    }

    public void a() {
        ((Handler) this.f20827e).removeCallbacksAndMessages(null);
        if (this.f20824a) {
            ((CaptureActivity) this.c).unregisterReceiver((B6.a) this.f20826d);
            this.f20824a = false;
        }
    }

    @Override // C4.o
    public O b() {
        C4.o oVar = (C4.o) this.f20828f;
        return oVar != null ? oVar.b() : (O) ((C4.z) this.c).f661e;
    }

    @Override // C4.o
    public long c() {
        if (this.f20824a) {
            return ((C4.z) this.c).c();
        }
        C4.o oVar = (C4.o) this.f20828f;
        oVar.getClass();
        return oVar.c();
    }

    @Override // C4.o
    public void d(O o3) {
        C4.o oVar = (C4.o) this.f20828f;
        if (oVar != null) {
            oVar.d(o3);
            o3 = ((C4.o) this.f20828f).b();
        }
        ((C4.z) this.c).d(o3);
    }

    public C1140i(C1152v c1152v, C4.A a2) {
        this.f20826d = c1152v;
        C4.z zVar = new C4.z();
        zVar.f660d = a2;
        zVar.f661e = O.f20689d;
        this.c = zVar;
        this.f20824a = true;
    }
}
