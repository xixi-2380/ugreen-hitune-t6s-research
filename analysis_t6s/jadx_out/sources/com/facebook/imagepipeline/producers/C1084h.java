package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.facebook.common.util.TriState;
import java.io.Closeable;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1084h implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f20166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f20167b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.g f20170f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1084h(com.facebook.imagepipeline.cache.g gVar, C1086j c1086j) {
        this(c1086j, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt");
        this.f20169e = 0;
        this.f20170f = gVar;
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l interfaceC1088l, V v3) {
        P p3;
        boolean z10;
        try {
            p058e3.a.s();
            ((C1081e) v3).c.c(v3, this.c);
            Pair pairD = d(v3);
            do {
                synchronized (this) {
                    synchronized (this) {
                        p3 = (P) this.f20166a.get(pairD);
                    }
                }
                if (p3 == null) {
                    synchronized (this) {
                        p3 = new P(this, pairD);
                        this.f20166a.put(pairD, p3);
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } while (!p3.a(interfaceC1088l, v3));
            if (z10) {
                p3.i(TriState.valueOf(((C1081e) v3).g()));
            }
            p058e3.a.s();
        } catch (Throwable th) {
            p058e3.a.s();
            throw th;
        }
    }

    public final Closeable c(Closeable closeable) {
        switch (this.f20169e) {
            case 0:
                return p276x2.b.l((p276x2.b) closeable);
            default:
                return Z2.g.a((Z2.g) closeable);
        }
    }

    public final Pair d(V v3) {
        switch (this.f20169e) {
            case 0:
                C1081e c1081e = (C1081e) v3;
                return Pair.create(this.f20170f.h(c1081e.f20151a, c1081e.f20153d), c1081e.f20154e);
            default:
                C1081e c1081e2 = (C1081e) v3;
                return Pair.create(this.f20170f.i(c1081e2.f20151a, c1081e2.f20153d), c1081e2.f20154e);
        }
    }

    public final synchronized void e(Object obj, P p3) {
        if (this.f20166a.get(obj) == p3) {
            this.f20166a.remove(obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1084h(com.facebook.imagepipeline.cache.g gVar, U u3) {
        this(u3, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt");
        this.f20169e = 1;
        this.f20170f = gVar;
    }

    public C1084h(U u3, String str, String str2) {
        this.f20167b = u3;
        this.f20166a = new HashMap();
        this.c = str;
        this.f20168d = str2;
    }
}
