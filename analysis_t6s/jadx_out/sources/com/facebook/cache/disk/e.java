package com.facebook.cache.disk;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19889b;
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p192p2.d f19893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p192p2.c f19894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p192p2.d f19895i;
    public final Context j;

    public e(b bVar) {
        p192p2.c cVar;
        p192p2.d dVar;
        Context context = (Context) bVar.c;
        this.j = context;
        d dVar2 = (d) bVar.f19879a;
        if (!((dVar2 == null && context == null) ? false : true)) {
            throw new IllegalStateException("Either a non-null context or a base directory path or supplier must be provided.");
        }
        if (dVar2 == null && context != null) {
            bVar.f19879a = new d(this);
        }
        this.f19888a = 1;
        this.f19889b = "image_cache";
        d dVar3 = (d) bVar.f19879a;
        dVar3.getClass();
        this.c = dVar3;
        this.f19890d = 41943040L;
        this.f19891e = 10485760L;
        this.f19892f = 2097152L;
        this.f19893g = (p192p2.d) bVar.f19880b;
        synchronized (p192p2.c.class) {
            try {
                if (p192p2.c.f36969a == null) {
                    p192p2.c.f36969a = new p192p2.c();
                }
                cVar = p192p2.c.f36969a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f19894h = cVar;
        synchronized (p192p2.d.class) {
            try {
                if (p192p2.d.f36971b == null) {
                    p192p2.d.f36971b = new p192p2.d(0);
                }
                dVar = p192p2.d.f36971b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f19895i = dVar;
        synchronized (p206q2.a.class) {
            if (p206q2.a.f37356b == null) {
                p206q2.a.f37356b = new p206q2.a(0);
            }
        }
    }
}
