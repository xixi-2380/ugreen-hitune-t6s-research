package p003a4;

import C4.AbstractC0166a;
import C4.D;
import C4.E;
import C4.w;
import G1.d;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.n;
import T3.a;
import X1.b;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7113b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f7114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseIntArray f7115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f7116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f7117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f7118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f7119i;
    public final v j;
    public a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f7120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7122n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public E f7125q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7126r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7127s;

    public B() {
        E e10 = new E(0L);
        this.f7116f = new d(21);
        this.f7113b = 112800;
        this.f7112a = 1;
        this.c = Collections.singletonList(e10);
        this.f7114d = new w(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f7118h = sparseBooleanArray;
        this.f7119i = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f7117g = sparseArray;
        this.f7115e = new SparseIntArray();
        this.j = new v(1);
        this.f7127s = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (E) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new z(new b(this)));
        this.f7125q = null;
    }

    @Override // R3.j
    public final void a(l lVar) {
        this.f7120l = lVar;
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        a aVar;
        long j3;
        SparseArray sparseArray = this.f7117g;
        List list = this.c;
        AbstractC0166a.i(this.f7112a != 2);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            E e10 = (E) list.get(i3);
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
        }
        if (j2 != 0 && (aVar = this.k) != null) {
            aVar.d(j2);
        }
        this.f7114d.x(0);
        this.f7115e.clear();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            ((E) sparseArray.valueAt(i10)).a();
        }
        this.f7126r = 0;
    }

    @Override // R3.j
    public final boolean g(k kVar) throws EOFException, InterruptedIOException {
        byte[] bArr = this.f7114d.f646b;
        g gVar = (g) kVar;
        gVar.d(bArr, 0, 940, false);
        for (int i3 = 0; i3 < 188; i3++) {
            int i10 = 0;
            while (true) {
                if (i10 >= 5) {
                    gVar.m(i3);
                    return true;
                }
                if (bArr[(i10 * 188) + i3] != 71) {
                    break;
                }
                i10++;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v10, types: [int] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [a4.E] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // R3.j
    public final int h(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        int i3;
        int i10;
        ?? r3;
        int i11;
        E e10;
        boolean z10;
        long j = ((g) kVar).c;
        boolean z11 = this.f7122n;
        int i12 = this.f7112a;
        if (z11) {
            long j2 = -9223372036854775807L;
            v vVar = this.j;
            if (j != -1 && i12 != 2 && !vVar.f7323d) {
                int i13 = this.f7127s;
                E e11 = vVar.f7322b;
                w wVar = vVar.c;
                if (i13 <= 0) {
                    vVar.a(kVar);
                    return 0;
                }
                if (vVar.f7325f) {
                    if (vVar.f7327h == -9223372036854775807L) {
                        vVar.a(kVar);
                        return 0;
                    }
                    if (vVar.f7324e) {
                        long j3 = vVar.f7326g;
                        if (j3 == -9223372036854775807L) {
                            vVar.a(kVar);
                            return 0;
                        }
                        vVar.f7328i = e11.b(vVar.f7327h) - e11.b(j3);
                        vVar.a(kVar);
                        return 0;
                    }
                    g gVar = (g) kVar;
                    int iMin = (int) Math.min(112800, gVar.c);
                    long j9 = 0;
                    if (gVar.f4461d != j9) {
                        mVar.f4469a = j9;
                        return 1;
                    }
                    wVar.x(iMin);
                    gVar.f4463f = 0;
                    gVar.d(wVar.f646b, 0, iMin, false);
                    int i14 = wVar.f647d;
                    for (int i15 = wVar.c; i15 < i14; i15++) {
                        if (wVar.f646b[i15] == 71) {
                            long jP = ve.a.P(wVar, i15, i13);
                            if (jP != -9223372036854775807L) {
                                j2 = jP;
                                break;
                            }
                        }
                    }
                    vVar.f7326g = j2;
                    vVar.f7324e = true;
                    return 0;
                }
                g gVar2 = (g) kVar;
                long j10 = gVar2.c;
                int iMin2 = (int) Math.min(112800, j10);
                long j11 = j10 - ((long) iMin2);
                if (gVar2.f4461d != j11) {
                    mVar.f4469a = j11;
                    return 1;
                }
                wVar.x(iMin2);
                gVar2.f4463f = 0;
                gVar2.d(wVar.f646b, 0, iMin2, false);
                int i16 = wVar.c;
                int i17 = wVar.f647d;
                for (int i18 = i17 - 188; i18 >= i16; i18--) {
                    byte[] bArr = wVar.f646b;
                    int i19 = 0;
                    for (int i20 = -4; i20 <= 4; i20++) {
                        int i21 = (i20 * 188) + i18;
                        if (i21 >= i16 && i21 < i17 && bArr[i21] == 71) {
                            i19++;
                            if (i19 == 5) {
                                long jP2 = ve.a.P(wVar, i18, i13);
                                if (jP2 == -9223372036854775807L) {
                                    break;
                                }
                                j2 = jP2;
                                break;
                            }
                        } else {
                            i19 = 0;
                        }
                    }
                }
                vVar.f7327h = j2;
                vVar.f7325f = true;
                return 0;
            }
            if (this.f7123o) {
                i3 = i12;
                i10 = 1;
                z10 = false;
            } else {
                this.f7123o = true;
                long j12 = vVar.f7328i;
                if (j12 != -9223372036854775807L) {
                    i10 = 1;
                    i3 = i12;
                    z10 = false;
                    a aVar = new a(new com.facebook.imagepipeline.cache.g(5), new D(this.f7127s, vVar.f7322b, this.f7113b), j12, 1 + j12, 0L, j, 188L, 940);
                    this.k = aVar;
                    this.f7120l.l(aVar.f4818a);
                } else {
                    i10 = 1;
                    i3 = i12;
                    z10 = false;
                    this.f7120l.l(new n(j12));
                }
            }
            if (this.f7124p) {
                this.f7124p = z10;
                b(0L, 0L);
                if (((g) kVar).f4461d != 0) {
                    mVar.f4469a = 0L;
                    return i10;
                }
            }
            a aVar2 = this.k;
            r3 = z10;
            if (aVar2 != null && aVar2.c != null) {
                r3 = z10;
                return aVar2.b(kVar, mVar);
            }
        } else {
            i3 = i12;
            i10 = 1;
            r3 = 0;
        }
        r3 = z10;
        w wVar2 = this.f7114d;
        byte[] bArr2 = wVar2.f646b;
        if (9400 - wVar2.c < 188) {
            int iB = wVar2.b();
            if (iB > 0) {
                System.arraycopy(bArr2, wVar2.c, bArr2, r3, iB);
            }
            wVar2.y(iB, bArr2);
        }
        while (wVar2.b() < 188) {
            int i22 = wVar2.f647d;
            int i23 = ((g) kVar).read(bArr2, i22, 9400 - i22);
            if (i23 == -1) {
                return -1;
            }
            wVar2.z(i22 + i23);
        }
        int i24 = wVar2.c;
        int i25 = wVar2.f647d;
        byte[] bArr3 = wVar2.f646b;
        int i26 = i24;
        while (i26 < i25 && bArr3[i26] != 71) {
            i26++;
        }
        wVar2.A(i26);
        int i27 = i26 + 188;
        ?? r8 = 0;
        if (i27 > i25) {
            int i28 = (i26 - i24) + this.f7126r;
            this.f7126r = i28;
            i11 = i3;
            if (i11 == 2 && i28 > 376) {
                throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            i11 = i3;
            this.f7126r = r3;
        }
        int i29 = wVar2.f647d;
        if (i27 > i29) {
            return r3;
        }
        int iF = wVar2.f();
        if ((8388608 & iF) != 0) {
            wVar2.A(i27);
            return r3;
        }
        ?? r10 = (4194304 & iF) != 0 ? i10 : r3;
        int i30 = (2096896 & iF) >> 8;
        ?? r11 = (iF & 32) != 0 ? i10 : r3;
        if ((iF & 16) != 0) {
            e10 = (E) this.f7117g.get(i30);
        }
        if (r8 == 0) {
            r8 = e10;
            wVar2.A(i27);
            return r3;
        }
        if (i11 != 2) {
            int i31 = iF & 15;
            SparseIntArray sparseIntArray = this.f7115e;
            int i32 = sparseIntArray.get(i30, i31 - 1);
            sparseIntArray.put(i30, i31);
            if (i32 == i31) {
                r8 = e10;
                wVar2.A(i27);
                return r3;
            }
            if (i31 != ((i32 + 1) & 15)) {
                r8 = e10;
                r8.a();
            }
        }
        if (r11 != 0) {
            int iQ = wVar2.q();
            r10 = (r10 == true ? 1 : 0) | ((wVar2.q() & 64) != 0 ? 2 : r3);
            wVar2.B(iQ - 1);
        }
        boolean z12 = this.f7122n;
        if (i11 == 2 || z12 || !this.f7119i.get(i30, r3)) {
            wVar2.z(i27);
            r8.b(r10, wVar2);
            wVar2.z(i29);
        }
        if (i11 != 2 && !z12 && this.f7122n && j != -1) {
            this.f7124p = i10;
        }
        wVar2.A(i27);
        return r3;
    }

    @Override // R3.j
    public final void release() {
    }
}
