package com.google.android.exoplayer2;

import N3.C0237b;
import android.content.Context;
import android.os.Looper;
import com.google.common.collect.ImmutableListMultimap;
import java.util.HashMap;
import p146l4.C2141e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R1.z f20724b;
    public final C4.A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p301z4.j f20725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1139h f20726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B4.p f20727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M3.b f20728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Looper f20729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0237b f20730i;
    public final int j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Z f20731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1138g f20732m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f20733n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f20734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f20735p;

    public a0(Context context) {
        B4.p pVar;
        R1.z zVar = new R1.z(context, 2);
        R3.h hVar = new R3.h();
        p301z4.j jVar = new p301z4.j(context);
        new C2141e(context, hVar);
        C1139h c1139h = new C1139h();
        ImmutableListMultimap immutableListMultimap = B4.p.f260n;
        synchronized (B4.p.class) {
            try {
                if (B4.p.f267u == null) {
                    Me.a aVar = new Me.a(context);
                    B4.p.f267u = new B4.p((Context) aVar.c, (HashMap) aVar.f3486d, aVar.f3484a, (C4.A) aVar.f3487e, aVar.f3485b);
                }
                pVar = B4.p.f267u;
            } catch (Throwable th) {
                throw th;
            }
        }
        C4.A a2 = C4.A.f562a;
        M3.b bVar = new M3.b();
        this.f20723a = context;
        this.f20724b = zVar;
        this.f20725d = jVar;
        this.f20726e = c1139h;
        this.f20727f = pVar;
        this.f20728g = bVar;
        Looper looperMyLooper = Looper.myLooper();
        this.f20729h = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.f20730i = C0237b.f3579b;
        this.j = 1;
        this.k = true;
        this.f20731l = Z.c;
        this.f20732m = new C1138g(AbstractC1137f.b(20L), AbstractC1137f.b(500L));
        this.c = a2;
        this.f20733n = 500L;
        this.f20734o = 2000L;
    }
}
