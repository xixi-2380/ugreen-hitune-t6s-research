package p146l4;

import B4.C;
import B4.l;
import B4.m;
import C4.C0168c;
import C4.G;
import R3.g;
import R3.j;
import X3.c;
import android.net.Uri;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;
import p096h4.b;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f35620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f35621b;
    public final J c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f35622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0168c f35623e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f35625g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f35627i;
    public m j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public G f35628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f35629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ A f35630n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final R3.m f35624f = new R3.m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35626h = true;
    public long k = -1;

    public x(A a2, Uri uri, l lVar, J j, A a10, C0168c c0168c) {
        this.f35630n = a2;
        this.f35620a = uri;
        this.f35621b = new C(lVar);
        this.c = j;
        this.f35622d = a10;
        this.f35623e = c0168c;
        C2144h.f35579b.getAndIncrement();
        this.j = a(0L);
    }

    public final m a(long j) {
        Map map = Collections.EMPTY_MAP;
        Map map2 = A.f35471L;
        Uri uri = this.f35620a;
        if (uri != null) {
            return new m(uri, 1, null, map2, j, -1L, 6);
        }
        throw new IllegalStateException("The uri must be set.");
    }

    public final void b() {
        l c2143g;
        int i3;
        int iH = 0;
        while (iH == 0 && !this.f35625g) {
            try {
                long j = this.f35624f.f4469a;
                m mVarA = a(j);
                this.j = mVarA;
                long jH = this.f35621b.h(mVarA);
                this.k = jH;
                if (jH != -1) {
                    this.k = jH + j;
                }
                this.f35630n.f35497q = b.a(this.f35621b.f211a.e());
                C c = this.f35621b;
                b bVar = this.f35630n.f35497q;
                if (bVar == null || (i3 = bVar.f30793f) == -1) {
                    c2143g = c;
                } else {
                    c2143g = new C2143g(c, i3, this);
                    G gA = this.f35630n.A(new z(0, true));
                    this.f35628l = gA;
                    gA.a(A.f35472M);
                }
                this.c.l(c2143g, this.f35620a, this.f35621b.f211a.e(), j, this.k, this.f35622d);
                if (this.f35630n.f35497q != null) {
                    j jVar = (j) this.c.c;
                    if (jVar instanceof c) {
                        ((c) jVar).f5660o = true;
                    }
                }
                if (this.f35626h) {
                    J j2 = this.c;
                    long j3 = this.f35627i;
                    j jVar2 = (j) j2.c;
                    jVar2.getClass();
                    jVar2.b(j, j3);
                    this.f35626h = false;
                }
                while (iH == 0 && !this.f35625g) {
                    try {
                        C0168c c0168c = this.f35623e;
                        synchronized (c0168c) {
                            while (!c0168c.f591a) {
                                try {
                                    c0168c.wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        J j9 = this.c;
                        R3.m mVar = this.f35624f;
                        j jVar3 = (j) j9.c;
                        jVar3.getClass();
                        g gVar = (g) j9.f30881d;
                        gVar.getClass();
                        iH = jVar3.h(gVar, mVar);
                        g gVar2 = (g) this.c.f30881d;
                        long j10 = gVar2 != null ? gVar2.f4461d : -1L;
                        if (j10 > this.f35630n.f35491i + j) {
                            C0168c c0168c2 = this.f35623e;
                            synchronized (c0168c2) {
                                c0168c2.f591a = false;
                            }
                            A a2 = this.f35630n;
                            a2.f35495o.post(a2.f35494n);
                            j = j10;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iH == 1) {
                    iH = 0;
                } else {
                    g gVar3 = (g) this.c.f30881d;
                    if ((gVar3 != null ? gVar3.f4461d : -1L) != -1) {
                        this.f35624f.f4469a = gVar3 != null ? gVar3.f4461d : -1L;
                    }
                }
                C c10 = this.f35621b;
                if (c10 != null) {
                    try {
                        c10.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (Throwable th2) {
                if (iH != 1) {
                    g gVar4 = (g) this.c.f30881d;
                    if ((gVar4 != null ? gVar4.f4461d : -1L) != -1) {
                        this.f35624f.f4469a = gVar4 != null ? gVar4.f4461d : -1L;
                    }
                }
                C c11 = this.f35621b;
                int i10 = G.f575a;
                if (c11 != null) {
                    try {
                        c11.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th2;
            }
        }
    }
}
