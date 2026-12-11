package V3;

import C4.w;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.n;
import R3.v;
import Y3.m;
import android.util.Log;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.InterruptedIOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f5288b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5290e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p124j4.b f5292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f5293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Gb.a f5294i;
    public m j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f5287a = new w(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5291f = -1;

    @Override // R3.j
    public final void a(l lVar) {
        this.f5288b = lVar;
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            m mVar = this.j;
            mVar.getClass();
            mVar.b(j, j2);
        }
    }

    public final void c() {
        d(new p044d4.b[0]);
        l lVar = this.f5288b;
        lVar.getClass();
        lVar.k();
        this.f5288b.l(new n(-9223372036854775807L));
        this.c = 6;
    }

    public final void d(p044d4.b... bVarArr) {
        l lVar = this.f5288b;
        lVar.getClass();
        v vVarN = lVar.n(1024, 4);
        C1154x c1154x = new C1154x();
        c1154x.j = "image/jpeg";
        c1154x.f20941i = new p044d4.c(bVarArr);
        vVarN.a(new C1155y(c1154x));
    }

    @Override // R3.j
    public final boolean g(k kVar) throws EOFException, InterruptedIOException {
        g gVar = (g) kVar;
        w wVar = this.f5287a;
        wVar.x(2);
        gVar.d(wVar.f646b, 0, 2, false);
        if (wVar.v() == 65496) {
            wVar.x(2);
            gVar.d(wVar.f646b, 0, 2, false);
            int iV = wVar.v();
            this.f5289d = iV;
            if (iV == 65504) {
                wVar.x(2);
                gVar.d(wVar.f646b, 0, 2, false);
                gVar.k(wVar.v() - 2, false);
                wVar.x(2);
                gVar.d(wVar.f646b, 0, 2, false);
                this.f5289d = wVar.v();
            }
            if (this.f5289d == 65505) {
                gVar.k(2, false);
                wVar.x(6);
                gVar.d(wVar.f646b, 0, 6, false);
                if (wVar.r() == 1165519206 && wVar.v() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // R3.j
    public final int h(k kVar, R3.m mVar) throws EOFException, InterruptedIOException {
        String strM;
        Gb.a aVarA;
        p124j4.b bVar;
        long j;
        int i3 = this.c;
        long j2 = -1;
        w wVar = this.f5287a;
        if (i3 == 0) {
            wVar.x(2);
            ((g) kVar).g(wVar.f646b, 0, 2, false);
            int iV = wVar.v();
            this.f5289d = iV;
            if (iV == 65498) {
                if (this.f5291f != -1) {
                    this.c = 4;
                    return 0;
                }
                c();
                return 0;
            }
            if ((iV < 65488 || iV > 65497) && iV != 65281) {
                this.c = 1;
            }
            return 0;
        }
        if (i3 == 1) {
            wVar.x(2);
            ((g) kVar).g(wVar.f646b, 0, 2, false);
            this.f5290e = wVar.v() - 2;
            this.c = 2;
            return 0;
        }
        if (i3 != 2) {
            if (i3 != 4) {
                if (i3 != 5) {
                    if (i3 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.f5294i == null || kVar != this.f5293h) {
                    this.f5293h = kVar;
                    this.f5294i = new Gb.a(kVar, this.f5291f);
                }
                m mVar2 = this.j;
                mVar2.getClass();
                int iH = mVar2.h(this.f5294i, mVar);
                if (iH == 1) {
                    mVar.f4469a += this.f5291f;
                }
                return iH;
            }
            long j3 = ((g) kVar).f4461d;
            long j9 = this.f5291f;
            if (j3 != j9) {
                mVar.f4469a = j9;
                return 1;
            }
            g gVar = (g) kVar;
            if (!gVar.d(wVar.f646b, 0, 1, true)) {
                c();
                return 0;
            }
            gVar.f4463f = 0;
            if (this.j == null) {
                this.j = new m(0);
            }
            Gb.a aVar = new Gb.a(kVar, this.f5291f);
            this.f5294i = aVar;
            this.j.getClass();
            if (!Y3.k.h(aVar, false, false)) {
                c();
                return 0;
            }
            m mVar3 = this.j;
            long j10 = this.f5291f;
            l lVar = this.f5288b;
            lVar.getClass();
            mVar3.f6133q = new Gb.a(j10, 4, lVar);
            p124j4.b bVar2 = this.f5292g;
            bVar2.getClass();
            d(bVar2);
            this.c = 5;
            return 0;
        }
        if (this.f5289d == 65505) {
            w wVar2 = new w(this.f5290e);
            ((g) kVar).g(wVar2.f646b, 0, this.f5290e, false);
            if (this.f5292g == null && "http://ns.adobe.com/xap/1.0/".equals(wVar2.m()) && (strM = wVar2.m()) != null) {
                long j11 = ((g) kVar).c;
                if (j11 == -1) {
                    bVar = null;
                } else {
                    try {
                        aVarA = d.a(strM);
                    } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
                        Log.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        aVarA = null;
                    }
                    if (aVarA == null) {
                        bVar = null;
                    } else {
                        ImmutableList immutableList = (ImmutableList) aVarA.c;
                        if (immutableList.size() < 2) {
                            bVar = null;
                        } else {
                            int size = immutableList.size() - 1;
                            long j12 = -1;
                            long j13 = -1;
                            long j14 = -1;
                            long j15 = -1;
                            boolean z10 = false;
                            while (size >= 0) {
                                b bVar3 = (b) immutableList.get(size);
                                long j16 = j2;
                                boolean zEquals = "video/mp4".equals(bVar3.f5295a) | z10;
                                if (size == 0) {
                                    j11 -= bVar3.c;
                                    j = 0;
                                } else {
                                    j = j11 - bVar3.f5296b;
                                }
                                long j17 = j11;
                                j11 = j;
                                if (!zEquals || j11 == j17) {
                                    z10 = zEquals;
                                } else {
                                    j15 = j17 - j11;
                                    j14 = j11;
                                    z10 = false;
                                }
                                if (size == 0) {
                                    j13 = j17;
                                    j12 = j11;
                                }
                                size--;
                                j2 = j16;
                            }
                            long j18 = j2;
                            if (j14 == j18 || j15 == j18 || j12 == j18 || j13 == j18) {
                                bVar = null;
                            } else {
                                bVar = new p124j4.b(j12, j13, aVarA.f2323b, j14, j15);
                            }
                        }
                    }
                }
                this.f5292g = bVar;
                if (bVar != null) {
                    this.f5291f = bVar.f33438d;
                }
            }
        } else {
            ((g) kVar).m(this.f5290e);
        }
        this.c = 0;
        return 0;
    }

    @Override // R3.j
    public final void release() {
        m mVar = this.j;
        if (mVar != null) {
            mVar.getClass();
        }
    }
}
