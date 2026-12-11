package p003a4;

import C4.AbstractC0166a;
import C4.E;
import C4.v;
import C4.w;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.n;
import T3.a;
import X1.b;
import android.util.SparseArray;
import com.luck.picture.lib.config.FileSizeUnit;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class x implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f7342i;
    public l j;
    public boolean k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f7335a = new E(0);
    public final w c = new w(4096);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f7336b = new SparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f7337d = new v(0);

    @Override // R3.j
    public final void a(l lVar) {
        this.j = lVar;
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        long j3;
        SparseArray sparseArray = this.f7336b;
        E e10 = this.f7335a;
        synchronized (e10) {
            j3 = e10.f571b;
        }
        boolean z10 = j3 == -9223372036854775807L;
        if (!z10) {
            long jC = e10.c();
            z10 = (jC == -9223372036854775807L || jC == 0 || jC == j2) ? false : true;
        }
        if (z10) {
            e10.d(j2);
        }
        a aVar = this.f7342i;
        if (aVar != null) {
            aVar.d(j2);
        }
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            w wVar = (w) sparseArray.valueAt(i3);
            wVar.f7333f = false;
            wVar.f7329a.a();
        }
    }

    @Override // R3.j
    public final boolean g(k kVar) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        g gVar = (g) kVar;
        gVar.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            gVar.k(bArr[13] & 7, false);
            gVar.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0205  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // R3.j
    public final int h(k kVar, m mVar) throws EOFException, InterruptedIOException {
        ?? r3;
        g iVar;
        long j;
        AbstractC0166a.j(this.j);
        long j2 = ((g) kVar).c;
        long j3 = -9223372036854775807L;
        v vVar = this.f7337d;
        if (j2 != -1 && !vVar.f7323d) {
            E e10 = vVar.f7322b;
            w wVar = vVar.c;
            if (!vVar.f7325f) {
                g gVar = (g) kVar;
                long j9 = gVar.c;
                int iMin = (int) Math.min(20000L, j9);
                long j10 = j9 - ((long) iMin);
                if (gVar.f4461d != j10) {
                    mVar.f4469a = j10;
                    return 1;
                }
                wVar.x(iMin);
                gVar.f4463f = 0;
                gVar.d(wVar.f646b, 0, iMin, false);
                int i3 = wVar.c;
                for (int i10 = wVar.f647d - 4; i10 >= i3; i10--) {
                    if (v.b(i10, wVar.f646b) == 442) {
                        wVar.A(i10 + 4);
                        long jC = v.c(wVar);
                        if (jC != -9223372036854775807L) {
                            j3 = jC;
                            break;
                        }
                    }
                }
                vVar.f7327h = j3;
                vVar.f7325f = true;
                return 0;
            }
            if (vVar.f7327h == -9223372036854775807L) {
                vVar.a(kVar);
                return 0;
            }
            if (vVar.f7324e) {
                long j11 = vVar.f7326g;
                if (j11 == -9223372036854775807L) {
                    vVar.a(kVar);
                    return 0;
                }
                vVar.f7328i = e10.b(vVar.f7327h) - e10.b(j11);
                vVar.a(kVar);
                return 0;
            }
            g gVar2 = (g) kVar;
            int iMin2 = (int) Math.min(20000L, gVar2.c);
            long j12 = 0;
            if (gVar2.f4461d != j12) {
                mVar.f4469a = j12;
                return 1;
            }
            wVar.x(iMin2);
            gVar2.f4463f = 0;
            gVar2.d(wVar.f646b, 0, iMin2, false);
            int i11 = wVar.f647d;
            for (int i12 = wVar.c; i12 < i11 - 3; i12++) {
                if (v.b(i12, wVar.f646b) == 442) {
                    wVar.A(i12 + 4);
                    long jC2 = v.c(wVar);
                    if (jC2 != -9223372036854775807L) {
                        j = jC2;
                        vVar.f7326g = j;
                        vVar.f7324e = true;
                        return 0;
                    }
                }
            }
            j = -9223372036854775807L;
            vVar.f7326g = j;
            vVar.f7324e = true;
            return 0;
        }
        if (this.k) {
            r3 = 0;
        } else {
            this.k = true;
            long j13 = vVar.f7328i;
            if (j13 != -9223372036854775807L) {
                r3 = 0;
                a aVar = new a(new com.facebook.imagepipeline.cache.g(5), new b(vVar.f7322b), j13, j13 + 1, 0L, j2, 188L, 1000);
                this.f7342i = aVar;
                this.j.l(aVar.f4818a);
            } else {
                r3 = 0;
                this.j.l(new n(j13));
            }
        }
        a aVar2 = this.f7342i;
        if (aVar2 != null && aVar2.c != null) {
            return aVar2.b(kVar, mVar);
        }
        g gVar3 = (g) kVar;
        gVar3.f4463f = r3;
        long jI = j2 != -1 ? j2 - gVar3.i() : -1L;
        if (jI != -1 && jI < 4) {
            return -1;
        }
        w wVar2 = this.c;
        if (!gVar3.d(wVar2.f646b, r3, 4, true)) {
            return -1;
        }
        wVar2.A(r3);
        int iF = wVar2.f();
        if (iF == 441) {
            return -1;
        }
        if (iF == 442) {
            gVar3.d(wVar2.f646b, r3, 10, r3);
            wVar2.A(9);
            gVar3.m((wVar2.q() & 7) + 14);
            return r3;
        }
        if (iF == 443) {
            gVar3.d(wVar2.f646b, r3, 2, r3);
            wVar2.A(r3);
            gVar3.m(wVar2.v() + 6);
            return r3;
        }
        if (((iF & (-256)) >> 8) != 1) {
            gVar3.m(1);
            return r3;
        }
        int i13 = iF & 255;
        SparseArray sparseArray = this.f7336b;
        w wVar3 = (w) sparseArray.get(i13);
        if (!this.f7338e) {
            if (wVar3 == null) {
                g gVar4 = null;
                if (i13 == 189) {
                    iVar = new C0294b(null, 0);
                    this.f7339f = true;
                    this.f7341h = gVar3.f4461d;
                } else if ((iF & 224) == 192) {
                    iVar = new s(null);
                    this.f7339f = true;
                    this.f7341h = gVar3.f4461d;
                } else if ((iF & 240) == 224) {
                    iVar = new i(null);
                    this.f7340g = true;
                    this.f7341h = gVar3.f4461d;
                } else if (gVar4 != null) {
                    gVar4.c(this.j, new D(i13, 256));
                    wVar3 = new w(gVar4, this.f7335a);
                    sparseArray.put(i13, wVar3);
                }
                gVar4 = iVar;
                if (gVar4 != null) {
                    gVar4.c(this.j, new D(i13, 256));
                    wVar3 = new w(gVar4, this.f7335a);
                    sparseArray.put(i13, wVar3);
                }
            }
            if (gVar3.f4461d > ((this.f7339f && this.f7340g) ? this.f7341h + Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE : FileSizeUnit.MB)) {
                this.f7338e = true;
                this.j.k();
            }
        }
        gVar3.d(wVar2.f646b, r3, 2, r3);
        wVar2.A(r3);
        int iV = wVar2.v() + 6;
        if (wVar3 == null) {
            gVar3.m(iV);
            return r3;
        }
        wVar2.x(iV);
        gVar3.g(wVar2.f646b, r3, iV, r3);
        wVar2.A(6);
        g gVar5 = wVar3.f7329a;
        v vVar2 = wVar3.c;
        wVar2.e(r3, 3, vVar2.f642b);
        vVar2.n(r3);
        vVar2.q(8);
        wVar3.f7331d = vVar2.g();
        wVar3.f7332e = vVar2.g();
        vVar2.q(6);
        wVar2.e(r3, vVar2.h(8), vVar2.f642b);
        vVar2.n(r3);
        E e11 = wVar3.f7330b;
        wVar3.f7334g = 0L;
        if (wVar3.f7331d) {
            vVar2.q(4);
            long jH = ((long) vVar2.h(3)) << 30;
            vVar2.q(1);
            long jH2 = jH | ((long) (vVar2.h(15) << 15));
            vVar2.q(1);
            long jH3 = jH2 | ((long) vVar2.h(15));
            vVar2.q(1);
            if (!wVar3.f7333f && wVar3.f7332e) {
                vVar2.q(4);
                long jH4 = ((long) vVar2.h(3)) << 30;
                vVar2.q(1);
                long jH5 = jH4 | ((long) (vVar2.h(15) << 15));
                vVar2.q(1);
                long jH6 = ((long) vVar2.h(15)) | jH5;
                vVar2.q(1);
                e11.b(jH6);
                wVar3.f7333f = true;
            }
            wVar3.f7334g = e11.b(jH3);
        }
        gVar5.e(4, wVar3.f7334g);
        gVar5.b(wVar2);
        gVar5.d();
        wVar2.z(wVar2.f646b.length);
        return r3;
    }

    @Override // R3.j
    public final void release() {
    }
}
