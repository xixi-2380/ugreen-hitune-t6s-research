package Z3;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import R3.l;
import R3.m;
import R3.s;
import R3.v;
import com.baidu.mapapi.UIMsg;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements R3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f6515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f6516b;
    public boolean c;

    @Override // R3.j
    public final void a(l lVar) {
        this.f6515a = lVar;
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        j jVar = this.f6516b;
        if (jVar != null) {
            f fVar = jVar.f6529a;
            g gVar = fVar.f6517a;
            gVar.f6521a = 0;
            gVar.f6522b = 0L;
            gVar.c = 0;
            gVar.f6523d = 0;
            gVar.f6524e = 0;
            fVar.f6518b.x(0);
            fVar.c = -1;
            fVar.f6520e = false;
            if (j == 0) {
                jVar.d(!jVar.f6537l);
                return;
            }
            if (jVar.f6535h != 0) {
                long j3 = (((long) jVar.f6536i) * j2) / 1000000;
                jVar.f6532e = j3;
                h hVar = jVar.f6531d;
                int i3 = G.f575a;
                hVar.f(j3);
                jVar.f6535h = 2;
            }
        }
    }

    public final boolean c(R3.k kVar) {
        boolean zY;
        boolean zEquals;
        g gVar = new g();
        if (gVar.a(kVar, true) && (gVar.f6521a & 2) == 2) {
            int iMin = Math.min(gVar.f6524e, 8);
            w wVar = new w(iMin);
            kVar.a(0, iMin, wVar.f646b);
            wVar.A(0);
            if (wVar.b() >= 5 && wVar.q() == 127 && wVar.r() == 1179402563) {
                this.f6516b = new d();
                return true;
            }
            wVar.A(0);
            try {
                zY = G2.a.Y(1, wVar, true);
            } catch (ParserException unused) {
                zY = false;
            }
            if (zY) {
                this.f6516b = new k();
            } else {
                wVar.A(0);
                if (wVar.b() < 8) {
                    zEquals = false;
                } else {
                    byte[] bArr = new byte[8];
                    wVar.e(0, 8, bArr);
                    zEquals = Arrays.equals(bArr, i.f6527o);
                }
                if (zEquals) {
                    this.f6516b = new i();
                }
            }
            return true;
        }
        return false;
    }

    @Override // R3.j
    public final boolean g(R3.k kVar) {
        try {
            return c(kVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    @Override // R3.j
    public final int h(R3.k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        byte[] bArr;
        AbstractC0166a.j(this.f6515a);
        if (this.f6516b == null) {
            if (!c(kVar)) {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            ((R3.g) kVar).f4463f = 0;
        }
        if (!this.c) {
            v vVarN = this.f6515a.n(0, 1);
            this.f6515a.k();
            j jVar = this.f6516b;
            jVar.c = this.f6515a;
            jVar.f6530b = vVarN;
            jVar.d(true);
            this.c = true;
        }
        j jVar2 = this.f6516b;
        f fVar = jVar2.f6529a;
        AbstractC0166a.j(jVar2.f6530b);
        int i3 = G.f575a;
        int i10 = jVar2.f6535h;
        long j = -1;
        if (i10 != 0) {
            if (i10 == 1) {
                ((R3.g) kVar).m((int) jVar2.f6533f);
                jVar2.f6535h = 2;
                return 0;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            long jC = jVar2.f6531d.c(kVar);
            if (jC >= 0) {
                mVar.f4469a = jC;
                return 1;
            }
            if (jC < -1) {
                jVar2.a(-(jC + 2));
            }
            if (!jVar2.f6537l) {
                s sVarE = jVar2.f6531d.e();
                AbstractC0166a.j(sVarE);
                jVar2.c.l(sVarE);
                jVar2.f6537l = true;
            }
            if (jVar2.k <= 0 && !fVar.b(kVar)) {
                jVar2.f6535h = 3;
                return -1;
            }
            jVar2.k = 0L;
            w wVar = fVar.f6518b;
            long jB = jVar2.b(wVar);
            if (jB >= 0) {
                long j2 = jVar2.f6534g;
                if (j2 + jB >= jVar2.f6532e) {
                    long j3 = (j2 * 1000000) / ((long) jVar2.f6536i);
                    jVar2.f6530b.c(wVar.f647d, wVar);
                    jVar2.f6530b.d(j3, 1, wVar.f647d, 0, null);
                    jVar2.f6532e = -1L;
                }
            }
            jVar2.f6534g += jB;
            return 0;
        }
        while (true) {
            boolean zB = fVar.b(kVar);
            w wVar2 = fVar.f6518b;
            if (!zB) {
                jVar2.f6535h = 3;
                return -1;
            }
            long j9 = ((R3.g) kVar).f4461d;
            long j10 = j;
            long j11 = jVar2.f6533f;
            jVar2.k = j9 - j11;
            if (!jVar2.c(wVar2, j11, jVar2.j)) {
                C1155y c1155y = (C1155y) jVar2.j.f5600b;
                jVar2.f6536i = c1155y.f20981z;
                if (!jVar2.f6538m) {
                    jVar2.f6530b.a(c1155y);
                    jVar2.f6538m = true;
                }
                c cVar = (c) jVar2.j.c;
                if (cVar == null) {
                    long j12 = ((R3.g) kVar).c;
                    if (j12 == j10) {
                        jVar2.f6531d = new b3.s(8);
                    } else {
                        g gVar = fVar.f6517a;
                        jVar2.f6531d = new b(jVar2, jVar2.f6533f, j12, gVar.f6523d + gVar.f6524e, gVar.f6522b, (gVar.f6521a & 4) != 0);
                    }
                    jVar2.f6535h = 2;
                    bArr = wVar2.f646b;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    wVar2.y(wVar2.f647d, Arrays.copyOf(bArr, Math.max(UIMsg.m_AppUI.V_WM_WIFISTATECHANGE, wVar2.f647d)));
                    return 0;
                }
                jVar2.f6531d = cVar;
                jVar2.f6535h = 2;
                bArr = wVar2.f646b;
                if (bArr.length == 65025) {
                    return 0;
                }
                wVar2.y(wVar2.f647d, Arrays.copyOf(bArr, Math.max(UIMsg.m_AppUI.V_WM_WIFISTATECHANGE, wVar2.f647d)));
                return 0;
            }
            jVar2.f6533f = ((R3.g) kVar).f4461d;
            j = j10;
        }
    }

    @Override // R3.j
    public final void release() {
    }
}
