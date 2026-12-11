package p146l4;

import B4.C;
import B4.n;
import B4.x;
import B4.y;
import C4.AbstractC0166a;
import C4.C0168c;
import C4.G;
import C4.q;
import Q3.f;
import Q3.h;
import R3.l;
import R3.r;
import R3.s;
import R3.v;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Z;
import com.jieli.jl_bt_ota.impl.e;
import com.luck.picture.lib.config.PictureMimeType;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import p044d4.c;
import p096h4.b;
import p107i.J;
import p183o6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements o, l, y {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Map f35471L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C1155y f35472M;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f35474B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f35475C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f35476D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f35478F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f35480H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f35481I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f35482J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f35483K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f35484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B4.l f35485b;
    public final h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f35486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f35487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f35488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D f35489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f35490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f35491i;
    public final J k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f35493m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w f35494n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public n f35496p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f35497q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f35500t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f35501u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f35502v;
    public i w;
    public s x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f35504z;
    public final B4.A j = new B4.A();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0168c f35492l = new C0168c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Handler f35495o = G.i(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public z[] f35499s = new z[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public G[] f35498r = new G[0];

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f35479G = -9223372036854775807L;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f35477E = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f35503y = -9223372036854775807L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f35473A = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        f35471L = Collections.unmodifiableMap(map);
        C1154x c1154x = new C1154x();
        c1154x.f20934a = "icy";
        c1154x.k = "application/x-icy";
        f35472M = new C1155y(c1154x);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [l4.w] */
    /* JADX WARN: Type inference failed for: r1v5, types: [l4.w] */
    public A(Uri uri, B4.l lVar, J j, h hVar, f fVar, a aVar, f fVar2, D d10, n nVar, int i3) {
        this.f35484a = uri;
        this.f35485b = lVar;
        this.c = hVar;
        this.f35488f = fVar;
        this.f35486d = aVar;
        this.f35487e = fVar2;
        this.f35489g = d10;
        this.f35490h = nVar;
        this.f35491i = i3;
        this.k = j;
        final int i10 = 0;
        this.f35493m = new Runnable(this) { // from class: l4.w

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ A f35619b;

            {
                this.f35619b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f35619b.u();
                        break;
                    default:
                        A a2 = this.f35619b;
                        if (!a2.f35483K) {
                            n nVar2 = a2.f35496p;
                            nVar2.getClass();
                            nVar2.l(a2);
                        }
                        break;
                }
            }
        };
        final int i11 = 1;
        this.f35494n = new Runnable(this) { // from class: l4.w

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ A f35619b;

            {
                this.f35619b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        this.f35619b.u();
                        break;
                    default:
                        A a2 = this.f35619b;
                        if (!a2.f35483K) {
                            n nVar2 = a2.f35496p;
                            nVar2.getClass();
                            nVar2.l(a2);
                        }
                        break;
                }
            }
        };
    }

    public final G A(z zVar) {
        int length = this.f35498r.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (zVar.equals(this.f35499s[i3])) {
                return this.f35498r[i3];
            }
        }
        Looper looper = this.f35495o.getLooper();
        looper.getClass();
        h hVar = this.c;
        hVar.getClass();
        G g3 = new G(this.f35490h, looper, hVar, this.f35488f);
        g3.f35531g = this;
        int i10 = length + 1;
        z[] zVarArr = (z[]) Arrays.copyOf(this.f35499s, i10);
        zVarArr[length] = zVar;
        int i11 = G.f575a;
        this.f35499s = zVarArr;
        G[] gArr = (G[]) Arrays.copyOf(this.f35498r, i10);
        gArr[length] = g3;
        this.f35498r = gArr;
        return g3;
    }

    public final void B() {
        x xVar = new x(this, this.f35484a, this.f35485b, this.k, this, this.f35492l);
        if (this.f35501u) {
            AbstractC0166a.i(t());
            long j = this.f35503y;
            if (j != -9223372036854775807L && this.f35479G > j) {
                this.f35482J = true;
                this.f35479G = -9223372036854775807L;
                return;
            }
            s sVar = this.x;
            sVar.getClass();
            long j2 = sVar.c(this.f35479G).f4486a.f4489b;
            long j3 = this.f35479G;
            xVar.f35624f.f4469a = j2;
            xVar.f35627i = j3;
            xVar.f35626h = true;
            xVar.f35629m = false;
            for (G g3 : this.f35498r) {
                g3.f35543u = this.f35479G;
            }
            this.f35479G = -9223372036854775807L;
        }
        this.f35481I = r();
        int i3 = this.f35473A;
        this.f35486d.getClass();
        int i10 = i3 == 7 ? 6 : 3;
        B4.A a2 = this.j;
        a2.getClass();
        Looper looperMyLooper = Looper.myLooper();
        AbstractC0166a.j(looperMyLooper);
        a2.c = null;
        x xVar2 = new x(a2, looperMyLooper, xVar, this, i10, SystemClock.elapsedRealtime());
        AbstractC0166a.i(a2.f205b == null);
        a2.f205b = xVar2;
        xVar2.f307d = null;
        a2.f204a.execute(xVar2);
        Uri uri = xVar.j.f247a;
        C2144h c2144h = new C2144h(Collections.EMPTY_MAP);
        long j9 = xVar.f35627i;
        long j10 = this.f35503y;
        f fVar = this.f35487e;
        fVar.f(c2144h, new m(-1, null, fVar.a(j9), fVar.a(j10)));
    }

    public final boolean C() {
        return this.f35475C || t();
    }

    @Override // p146l4.o
    public final boolean a() {
        boolean z10;
        if (this.j.f205b == null) {
            return false;
        }
        C0168c c0168c = this.f35492l;
        synchronized (c0168c) {
            z10 = c0168c.f591a;
        }
        return z10;
    }

    @Override // p146l4.o
    public final long b() {
        if (this.f35476D == 0) {
            return Long.MIN_VALUE;
        }
        return o();
    }

    @Override // p146l4.o
    public final void c(n nVar, long j) {
        this.f35496p = nVar;
        this.f35492l.c();
        B();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055 A[LOOP:1: B:25:0x0053->B:26:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f A[LOOP:2: B:30:0x006d->B:31:0x006f, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x004f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0066, please report this as an issue */
    @Override // p146l4.o
    public final long d(long j) {
        B4.A a2;
        int i3;
        int i10;
        q();
        boolean[] zArr = (boolean[]) this.w.f34682b;
        if (!this.x.e()) {
            j = 0;
        }
        this.f35475C = false;
        this.f35478F = j;
        if (t()) {
            this.f35479G = j;
            return j;
        }
        if (this.f35473A == 7) {
            this.f35480H = false;
            this.f35479G = j;
            this.f35482J = false;
            a2 = this.j;
            if (a2.f205b != null) {
                a2.c = null;
                for (G g3 : this.f35498r) {
                    g3.l(false);
                }
                break;
                break;
            }
            for (G g10 : this.f35498r) {
                g10.f();
            }
            x xVar = a2.f205b;
            AbstractC0166a.j(xVar);
            xVar.a(false);
            return j;
        }
        int length = this.f35498r.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (!this.f35498r[i11].m(j, false) && (zArr[i11] || !this.f35502v)) {
                this.f35480H = false;
                this.f35479G = j;
                this.f35482J = false;
                a2 = this.j;
                if (a2.f205b != null) {
                    a2.c = null;
                    while (i3 < r2) {
                        g3.l(false);
                    }
                    break;
                }
                while (i10 < r3) {
                    g10.f();
                }
                x xVar2 = a2.f205b;
                AbstractC0166a.j(xVar2);
                xVar2.a(false);
                return j;
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[RETURN] */
    @Override // p146l4.o
    public final long e(long j, Z z10) {
        q();
        if (!this.x.e()) {
            return 0L;
        }
        r rVarC = this.x.c(j);
        long j2 = rVarC.f4486a.f4488a;
        long j3 = rVarC.f4487b.f4488a;
        long j9 = z10.f20720b;
        long j10 = z10.f20719a;
        if (j10 == 0 && j9 == 0) {
            return j;
        }
        int i3 = G.f575a;
        long j11 = j - j10;
        if (((j10 ^ j) & (j ^ j11)) < 0) {
            j11 = Long.MIN_VALUE;
        }
        long j12 = j + j9;
        if (((j9 ^ j12) & (j ^ j12)) < 0) {
            j12 = Long.MAX_VALUE;
        }
        boolean z11 = false;
        boolean z12 = j11 <= j2 && j2 <= j12;
        if (j11 <= j3 && j3 <= j12) {
            z11 = true;
        }
        if (z12 && z11) {
            if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
            return j3;
        }
        if (!z12) {
            if (z11) {
                return j3;
            }
            return j11;
        }
        return j2;
    }

    @Override // p146l4.o
    public final long f() {
        if (!this.f35475C) {
            return -9223372036854775807L;
        }
        if (!this.f35482J && r() <= this.f35481I) {
            return -9223372036854775807L;
        }
        this.f35475C = false;
        return this.f35478F;
    }

    @Override // p146l4.o
    public final void g() throws IOException {
        x();
        if (this.f35482J && !this.f35501u) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    @Override // p146l4.o
    public final void h(long j) {
        long jE;
        long j2;
        int i3;
        q();
        if (t()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.w.c;
        int length = this.f35498r.length;
        int i10 = 0;
        while (i10 < length) {
            G g3 = this.f35498r[i10];
            boolean z10 = zArr[i10];
            E e10 = g3.f35526a;
            synchronized (g3) {
                try {
                    int i11 = g3.f35539q;
                    jE = -1;
                    if (i11 != 0) {
                        long[] jArr = g3.f35537o;
                        int i12 = g3.f35541s;
                        if (j < jArr[i12]) {
                            j2 = j;
                        } else {
                            j2 = j;
                            int iG = g3.g(i12, j2, (!z10 || (i3 = g3.f35542t) == i11) ? i11 : i3 + 1, false);
                            if (iG != -1) {
                                jE = g3.e(iG);
                            }
                        }
                    } else {
                        j2 = j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            e10.a(jE);
            i10++;
            j = j2;
        }
    }

    @Override // p146l4.o
    public final boolean i(long j) {
        if (this.f35482J) {
            return false;
        }
        B4.A a2 = this.j;
        if (a2.c != null || this.f35480H) {
            return false;
        }
        if (this.f35501u && this.f35476D == 0) {
            return false;
        }
        boolean zC = this.f35492l.c();
        if (a2.f205b != null) {
            return zC;
        }
        B();
        return true;
    }

    @Override // p146l4.o
    public final long j(p301z4.b[] bVarArr, boolean[] zArr, H[] hArr, boolean[] zArr2, long j) {
        p301z4.b bVar;
        q();
        i iVar = this.w;
        L l3 = (L) iVar.f34681a;
        boolean[] zArr3 = (boolean[]) iVar.c;
        int i3 = this.f35476D;
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            H h10 = hArr[i10];
            if (h10 != null && (bVarArr[i10] == null || !zArr[i10])) {
                int i11 = ((y) h10).f35631a;
                AbstractC0166a.i(zArr3[i11]);
                this.f35476D--;
                zArr3[i11] = false;
                hArr[i10] = null;
            }
        }
        boolean z10 = !this.f35474B ? j == 0 : i3 != 0;
        for (int i12 = 0; i12 < bVarArr.length; i12++) {
            if (hArr[i12] == null && (bVar = bVarArr[i12]) != null) {
                int[] iArr = bVar.c;
                AbstractC0166a.i(iArr.length == 1);
                AbstractC0166a.i(iArr[0] == 0);
                K k = bVar.f39493a;
                int i13 = 0;
                while (true) {
                    if (i13 >= l3.f35557a) {
                        i13 = -1;
                        break;
                    }
                    if (l3.f35558b[i13] == k) {
                        break;
                    }
                    i13++;
                }
                AbstractC0166a.i(!zArr3[i13]);
                this.f35476D++;
                zArr3[i13] = true;
                hArr[i12] = new y(this, i13);
                zArr2[i12] = true;
                if (!z10) {
                    G g3 = this.f35498r[i13];
                    z10 = (g3.m(j, true) || g3.f35540r + g3.f35542t == 0) ? false : true;
                }
            }
        }
        if (this.f35476D == 0) {
            this.f35480H = false;
            this.f35475C = false;
            B4.A a2 = this.j;
            if (a2.f205b != null) {
                for (G g10 : this.f35498r) {
                    g10.f();
                }
                x xVar = a2.f205b;
                AbstractC0166a.j(xVar);
                xVar.a(false);
            } else {
                for (G g11 : this.f35498r) {
                    g11.l(false);
                }
            }
        } else if (z10) {
            j = d(j);
            for (int i14 = 0; i14 < hArr.length; i14++) {
                if (hArr[i14] != null) {
                    zArr2[i14] = true;
                }
            }
        }
        this.f35474B = true;
        return j;
    }

    @Override // R3.l
    public final void k() {
        this.f35500t = true;
        this.f35495o.post(this.f35493m);
    }

    @Override // R3.l
    public final void l(s sVar) {
        this.f35495o.post(new e(13, this, sVar));
    }

    @Override // p146l4.o
    public final L m() {
        q();
        return (L) this.w.f34681a;
    }

    @Override // R3.l
    public final v n(int i3, int i10) {
        return A(new z(i3, false));
    }

    @Override // p146l4.o
    public final long o() {
        long jS;
        boolean z10;
        long j;
        q();
        boolean[] zArr = (boolean[]) this.w.f34682b;
        if (this.f35482J) {
            return Long.MIN_VALUE;
        }
        if (t()) {
            return this.f35479G;
        }
        if (this.f35502v) {
            int length = this.f35498r.length;
            jS = Long.MAX_VALUE;
            for (int i3 = 0; i3 < length; i3++) {
                if (zArr[i3]) {
                    G g3 = this.f35498r[i3];
                    synchronized (g3) {
                        z10 = g3.x;
                    }
                    if (z10) {
                        continue;
                    } else {
                        G g10 = this.f35498r[i3];
                        synchronized (g10) {
                            j = g10.w;
                        }
                        jS = Math.min(jS, j);
                    }
                }
            }
        } else {
            jS = Long.MAX_VALUE;
        }
        if (jS == Long.MAX_VALUE) {
            jS = s();
        }
        return jS == Long.MIN_VALUE ? this.f35478F : jS;
    }

    public final void q() {
        AbstractC0166a.i(this.f35501u);
        this.w.getClass();
        this.x.getClass();
    }

    public final int r() {
        int i3 = 0;
        for (G g3 : this.f35498r) {
            i3 += g3.f35540r + g3.f35539q;
        }
        return i3;
    }

    public final long s() {
        long j;
        long jMax = Long.MIN_VALUE;
        for (G g3 : this.f35498r) {
            synchronized (g3) {
                j = g3.w;
            }
            jMax = Math.max(jMax, j);
        }
        return jMax;
    }

    public final boolean t() {
        return this.f35479G != -9223372036854775807L;
    }

    public final void u() {
        C1155y c1155y;
        if (this.f35483K || this.f35501u || !this.f35500t || this.x == null) {
            return;
        }
        G[] gArr = this.f35498r;
        int length = gArr.length;
        int i3 = 0;
        while (true) {
            C1155y c1155y2 = null;
            if (i3 >= length) {
                C0168c c0168c = this.f35492l;
                synchronized (c0168c) {
                    c0168c.f591a = false;
                }
                int length2 = this.f35498r.length;
                K[] kArr = new K[length2];
                boolean[] zArr = new boolean[length2];
                for (int i10 = 0; i10 < length2; i10++) {
                    G g3 = this.f35498r[i10];
                    synchronized (g3) {
                        c1155y = g3.f35546z ? null : g3.f35523A;
                    }
                    c1155y.getClass();
                    String str = c1155y.f20969l;
                    boolean zEquals = "audio".equals(q.d(str));
                    boolean z10 = zEquals || PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str));
                    zArr[i10] = z10;
                    this.f35502v = z10 | this.f35502v;
                    b bVar = this.f35497q;
                    if (bVar != null) {
                        int i11 = bVar.f30789a;
                        if (zEquals || this.f35499s[i10].f35634b) {
                            c cVar = c1155y.j;
                            c cVar2 = cVar == null ? new c(bVar) : cVar.a(bVar);
                            C1154x c1154xA = c1155y.a();
                            c1154xA.f20941i = cVar2;
                            c1155y = new C1155y(c1154xA);
                        }
                        if (zEquals && c1155y.f20965f == -1 && c1155y.f20966g == -1 && i11 != -1) {
                            C1154x c1154xA2 = c1155y.a();
                            c1154xA2.f20938f = i11;
                            c1155y = new C1155y(c1154xA2);
                        }
                    }
                    Class clsA = this.c.a(c1155y);
                    C1154x c1154xA3 = c1155y.a();
                    c1154xA3.f20933D = clsA;
                    kArr[i10] = new K(new C1155y(c1154xA3));
                }
                this.w = new i(new L(kArr), zArr);
                this.f35501u = true;
                n nVar = this.f35496p;
                nVar.getClass();
                nVar.k(this);
                return;
            }
            G g10 = gArr[i3];
            synchronized (g10) {
                if (!g10.f35546z) {
                    c1155y2 = g10.f35523A;
                }
            }
            if (c1155y2 == null) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void v(int i3) {
        q();
        i iVar = this.w;
        boolean[] zArr = (boolean[]) iVar.f34683d;
        if (zArr[i3]) {
            return;
        }
        C1155y c1155y = ((L) iVar.f34681a).f35558b[i3].f35555b[0];
        int iE = q.e(c1155y.f20969l);
        long j = this.f35478F;
        f fVar = this.f35487e;
        fVar.b(new m(iE, c1155y, fVar.a(j), -9223372036854775807L));
        zArr[i3] = true;
    }

    public final void w(int i3) {
        q();
        boolean[] zArr = (boolean[]) this.w.f34682b;
        if (this.f35480H && zArr[i3] && !this.f35498r[i3].i(false)) {
            this.f35479G = 0L;
            this.f35480H = false;
            this.f35475C = true;
            this.f35478F = 0L;
            this.f35481I = 0;
            for (G g3 : this.f35498r) {
                g3.l(false);
            }
            n nVar = this.f35496p;
            nVar.getClass();
            nVar.l(this);
        }
    }

    public final void x() throws IOException {
        IOException iOException;
        int i3 = this.f35473A;
        this.f35486d.getClass();
        int i10 = i3 == 7 ? 6 : 3;
        B4.A a2 = this.j;
        IOException iOException2 = a2.c;
        if (iOException2 != null) {
            throw iOException2;
        }
        x xVar = a2.f205b;
        if (xVar != null && (iOException = xVar.f307d) != null && xVar.f308e > i10) {
            throw iOException;
        }
    }

    public final void y(x xVar, long j, long j2, boolean z10) {
        C c = xVar.f35621b;
        Uri uri = c.c;
        C2144h c2144h = new C2144h(c.f213d);
        this.f35486d.getClass();
        long j3 = xVar.f35627i;
        long j9 = this.f35503y;
        f fVar = this.f35487e;
        fVar.c(c2144h, new m(-1, null, fVar.a(j3), fVar.a(j9)));
        if (z10) {
            return;
        }
        if (this.f35477E == -1) {
            this.f35477E = xVar.k;
        }
        for (G g3 : this.f35498r) {
            g3.l(false);
        }
        if (this.f35476D > 0) {
            n nVar = this.f35496p;
            nVar.getClass();
            nVar.l(this);
        }
    }

    public final void z(x xVar, long j, long j2) {
        s sVar;
        if (this.f35503y == -9223372036854775807L && (sVar = this.x) != null) {
            boolean zE = sVar.e();
            long jS = s();
            long j3 = jS == Long.MIN_VALUE ? 0L : jS + OkHttpUtils.DEFAULT_MILLISECONDS;
            this.f35503y = j3;
            this.f35489g.p(j3, zE, this.f35504z);
        }
        C c = xVar.f35621b;
        Uri uri = c.c;
        C2144h c2144h = new C2144h(c.f213d);
        this.f35486d.getClass();
        long j9 = xVar.f35627i;
        long j10 = this.f35503y;
        f fVar = this.f35487e;
        fVar.d(c2144h, new m(-1, null, fVar.a(j9), fVar.a(j10)));
        if (this.f35477E == -1) {
            this.f35477E = xVar.k;
        }
        this.f35482J = true;
        n nVar = this.f35496p;
        nVar.getClass();
        nVar.l(this);
    }

    @Override // p146l4.o
    public final void p(long j) {
    }
}
