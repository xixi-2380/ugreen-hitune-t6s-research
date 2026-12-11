package com.google.android.exoplayer2;

import C4.AbstractC0166a;

/* JADX INFO: renamed from: com.google.android.exoplayer2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1139h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B4.n f20802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20803b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f20805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f20807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20809i;

    public C1139h() {
        B4.n nVar = new B4.n();
        a(2500, 0, "bufferForPlaybackMs", "0");
        a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        a(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(50000, 50000, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.f20802a = nVar;
        long j = 50000;
        this.f20803b = AbstractC1137f.b(j);
        this.c = AbstractC1137f.b(j);
        this.f20804d = AbstractC1137f.b(2500);
        this.f20805e = AbstractC1137f.b(5000);
        this.f20806f = -1;
        this.f20808h = 13107200;
        this.f20807g = AbstractC1137f.b(0);
    }

    public static void a(int i3, int i10, String str, String str2) {
        boolean z10 = i3 >= i10;
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 21);
        sb2.append(str);
        sb2.append(" cannot be less than ");
        sb2.append(str2);
        AbstractC0166a.f(z10, sb2.toString());
    }

    public final void b(boolean z10) {
        int i3 = this.f20806f;
        if (i3 == -1) {
            i3 = 13107200;
        }
        this.f20808h = i3;
        this.f20809i = false;
        if (z10) {
            B4.n nVar = this.f20802a;
            synchronized (nVar) {
                if (nVar.f253a) {
                    nVar.b(0);
                }
            }
        }
    }
}
