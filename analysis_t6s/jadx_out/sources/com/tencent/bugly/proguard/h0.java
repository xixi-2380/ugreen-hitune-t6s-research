package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26721a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26722b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f26723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1428w f26724e;

    public h0(C1428w c1428w) {
        this.f26724e = c1428w;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (this.f26721a != 4) {
            return;
        }
        this.f26724e.a(this.f26722b, this.c, this.f26723d, (InterfaceC1427v) null);
    }
}
