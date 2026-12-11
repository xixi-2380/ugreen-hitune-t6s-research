package p146l4;

import B4.C0161a;
import B4.n;
import B5.b;
import C4.AbstractC0166a;
import C4.p;
import C4.q;
import C4.w;
import C4.z;
import N3.AbstractC0236a;
import Q3.d;
import Q3.f;
import Q3.h;
import R3.u;
import R3.v;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;
import com.reactnativecommunity.webview.i;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.EOFException;
import java.util.ArrayList;
import org.bouncycastle.jcajce.util.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class G implements v {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C1155y f35523A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f35524B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f35525C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f35526a;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f35528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f35529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Looper f35530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A f35531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1155y f35532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f35533i;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35539q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f35540r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f35541s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f35542t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f35543u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f35544v;
    public long w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f35545y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f35546z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final He.b f35527b = new He.b(3);
    public int j = 1000;
    public int[] k = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f35534l = new long[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long[] f35537o = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f35536n = new int[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f35535m = new int[1000];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public u[] f35538p = new u[1000];

    public G(n nVar, Looper looper, h hVar, f fVar) {
        this.f35530f = looper;
        this.f35528d = hVar;
        this.f35529e = fVar;
        this.f35526a = new E(nVar);
        i iVar = new i(21);
        b bVar = new b();
        bVar.f320b = new SparseArray();
        bVar.c = iVar;
        bVar.f319a = -1;
        this.c = bVar;
        this.f35543u = Long.MIN_VALUE;
        this.f35544v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.f35546z = true;
        this.f35545y = true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:4:0x0002, B:8:0x000f, B:13:0x0021, B:15:0x003a, B:19:0x0055, B:81:0x010b, B:73:0x00f6, B:76:0x00fe, B:18:0x0053), top: B:91:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    @Override // R3.v
    public final void a(C1155y c1155y) {
        boolean z10;
        boolean z11;
        p pVarC;
        int iD;
        synchronized (this) {
            z10 = false;
            try {
                this.f35546z = false;
                if (!C4.G.a(c1155y, this.f35523A)) {
                    if (((SparseArray) this.c.f320b).size() == 0) {
                        this.f35523A = c1155y;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.c.f320b;
                        if (((F) sparseArray.valueAt(sparseArray.size() - 1)).f35521a.equals(c1155y)) {
                            SparseArray sparseArray2 = (SparseArray) this.c.f320b;
                            this.f35523A = ((F) sparseArray2.valueAt(sparseArray2.size() - 1)).f35521a;
                        } else {
                            this.f35523A = c1155y;
                        }
                    }
                    C1155y c1155y2 = this.f35523A;
                    String str = c1155y2.f20969l;
                    String str2 = c1155y2.f20968i;
                    ArrayList arrayList = q.f620a;
                    if (str != null) {
                        switch (str) {
                            case "audio/eac3-joc":
                            case "audio/mpeg-L1":
                            case "audio/mpeg-L2":
                            case "audio/ac3":
                            case "audio/raw":
                            case "audio/eac3":
                            case "audio/flac":
                            case "audio/mpeg":
                            case "audio/g711-alaw":
                            case "audio/g711-mlaw":
                                z11 = true;
                                break;
                            case "audio/mp4a-latm":
                                if (str2 != null && (pVarC = q.c(str2)) != null && (iD = AbstractC0236a.d(pVarC.c)) != 0 && iD != 16) {
                                    z11 = true;
                                    break;
                                } else {
                                    z11 = false;
                                    break;
                                }
                                break;
                            default:
                                z11 = false;
                                break;
                        }
                    } else {
                        z11 = false;
                    }
                    this.f35524B = z11;
                    this.f35525C = false;
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        A a2 = this.f35531g;
        if (a2 == null || !z10) {
            return;
        }
        a2.f35495o.post(a2.f35493m);
    }

    @Override // R3.v
    public final int b(B4.i iVar, int i3, boolean z10) throws EOFException {
        E e10 = this.f35526a;
        int iB = e10.b(i3);
        z zVar = e10.f35519f;
        C0161a c0161a = (C0161a) zVar.f660d;
        int i10 = iVar.read(c0161a.f222a, ((int) (e10.f35520g - zVar.f658a)) + c0161a.f223b, iB);
        if (i10 == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        long j = e10.f35520g + ((long) i10);
        e10.f35520g = j;
        z zVar2 = e10.f35519f;
        if (j == zVar2.f659b) {
            e10.f35519f = (z) zVar2.f661e;
        }
        return i10;
    }

    @Override // R3.v
    public final void c(int i3, w wVar) {
        while (true) {
            E e10 = this.f35526a;
            if (i3 <= 0) {
                e10.getClass();
                return;
            }
            int iB = e10.b(i3);
            z zVar = e10.f35519f;
            C0161a c0161a = (C0161a) zVar.f660d;
            wVar.e(((int) (e10.f35520g - zVar.f658a)) + c0161a.f223b, iB, c0161a.f222a);
            i3 -= iB;
            long j = e10.f35520g + ((long) iB);
            e10.f35520g = j;
            z zVar2 = e10.f35519f;
            if (j == zVar2.f659b) {
                e10.f35519f = (z) zVar2.f661e;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cf A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:23:0x0052, B:25:0x0056, B:29:0x006c, B:32:0x0073, B:36:0x007b, B:41:0x00b4, B:64:0x012f, B:66:0x0138, B:43:0x00cf, B:45:0x00d3, B:47:0x00db, B:49:0x00f5, B:53:0x00fe, B:54:0x0103, B:56:0x0109, B:60:0x0117, B:62:0x011c, B:63:0x012c, B:46:0x00d9), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:23:0x0052, B:25:0x0056, B:29:0x006c, B:32:0x0073, B:36:0x007b, B:41:0x00b4, B:64:0x012f, B:66:0x0138, B:43:0x00cf, B:45:0x00d3, B:47:0x00db, B:49:0x00f5, B:53:0x00fe, B:54:0x0103, B:56:0x0109, B:60:0x0117, B:62:0x011c, B:63:0x012c, B:46:0x00d9), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:23:0x0052, B:25:0x0056, B:29:0x006c, B:32:0x0073, B:36:0x007b, B:41:0x00b4, B:64:0x012f, B:66:0x0138, B:43:0x00cf, B:45:0x00d3, B:47:0x00db, B:49:0x00f5, B:53:0x00fe, B:54:0x0103, B:56:0x0109, B:60:0x0117, B:62:0x011c, B:63:0x012c, B:46:0x00d9), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:23:0x0052, B:25:0x0056, B:29:0x006c, B:32:0x0073, B:36:0x007b, B:41:0x00b4, B:64:0x012f, B:66:0x0138, B:43:0x00cf, B:45:0x00d3, B:47:0x00db, B:49:0x00f5, B:53:0x00fe, B:54:0x0103, B:56:0x0109, B:60:0x0117, B:62:0x011c, B:63:0x012c, B:46:0x00d9), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0109 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:23:0x0052, B:25:0x0056, B:29:0x006c, B:32:0x0073, B:36:0x007b, B:41:0x00b4, B:64:0x012f, B:66:0x0138, B:43:0x00cf, B:45:0x00d3, B:47:0x00db, B:49:0x00f5, B:53:0x00fe, B:54:0x0103, B:56:0x0109, B:60:0x0117, B:62:0x011c, B:63:0x012c, B:46:0x00d9), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:23:0x0052, B:25:0x0056, B:29:0x006c, B:32:0x0073, B:36:0x007b, B:41:0x00b4, B:64:0x012f, B:66:0x0138, B:43:0x00cf, B:45:0x00d3, B:47:0x00db, B:49:0x00f5, B:53:0x00fe, B:54:0x0103, B:56:0x0109, B:60:0x0117, B:62:0x011c, B:63:0x012c, B:46:0x00d9), top: B:71:0x0052 }] */
    @Override // R3.v
    public final void d(long j, int i3, int i10, int i11, u uVar) {
        h hVar;
        Q3.i iVar;
        b bVar;
        int i12;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z10;
        boolean z11;
        int i13 = i3 & 1;
        boolean z12 = i13 != 0;
        if (this.f35545y) {
            if (!z12) {
                return;
            } else {
                this.f35545y = false;
            }
        }
        if (this.f35524B) {
            if (j < this.f35543u) {
                return;
            }
            if (i13 == 0) {
                if (!this.f35525C) {
                    String strValueOf = String.valueOf(this.f35523A);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50);
                    sb2.append("Overriding unexpected non-sync sample for format: ");
                    sb2.append(strValueOf);
                    Log.w("SampleQueue", sb2.toString());
                    this.f35525C = true;
                }
                i3 |= 1;
            }
        }
        long j2 = (this.f35526a.f35520g - ((long) i10)) - ((long) i11);
        synchronized (this) {
            try {
                int i14 = this.f35539q;
                if (i14 > 0) {
                    int iH = h(i14 - 1);
                    AbstractC0166a.e(this.f35534l[iH] + ((long) this.f35535m[iH]) <= j2);
                }
                this.x = (536870912 & i3) != 0;
                this.w = Math.max(this.w, j);
                int iH2 = h(this.f35539q);
                this.f35537o[iH2] = j;
                this.f35534l[iH2] = j2;
                this.f35535m[iH2] = i10;
                this.f35536n[iH2] = i3;
                this.f35538p[iH2] = uVar;
                this.k[iH2] = 0;
                if (((SparseArray) this.c.f320b).size() == 0) {
                    hVar = this.f35528d;
                    if (hVar != null) {
                        hVar.getClass();
                        iVar = Q3.i.f4203a;
                    } else {
                        iVar = Q3.i.f4203a;
                    }
                    bVar = this.c;
                    i12 = this.f35540r + this.f35539q;
                    C1155y c1155y = this.f35523A;
                    c1155y.getClass();
                    F f10 = new F(c1155y, iVar);
                    sparseArray = (SparseArray) bVar.f320b;
                    if (bVar.f319a == -1) {
                        if (sparseArray.size() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        AbstractC0166a.i(z11);
                        bVar.f319a = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i12 >= iKeyAt) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        AbstractC0166a.e(z10);
                        if (iKeyAt == i12) {
                            ((i) bVar.c).a(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i12, f10);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.c.f320b;
                    if (!((F) sparseArray2.valueAt(sparseArray2.size() - 1)).f35521a.equals(this.f35523A)) {
                        hVar = this.f35528d;
                        if (hVar != null) {
                            hVar.getClass();
                            iVar = Q3.i.f4203a;
                        } else {
                            iVar = Q3.i.f4203a;
                        }
                        bVar = this.c;
                        i12 = this.f35540r + this.f35539q;
                        C1155y c1155y2 = this.f35523A;
                        c1155y2.getClass();
                        F f11 = new F(c1155y2, iVar);
                        sparseArray = (SparseArray) bVar.f320b;
                        if (bVar.f319a == -1) {
                            if (sparseArray.size() == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            AbstractC0166a.i(z11);
                            bVar.f319a = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i12 >= iKeyAt) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            AbstractC0166a.e(z10);
                            if (iKeyAt == i12) {
                                ((i) bVar.c).a(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i12, f11);
                    }
                }
                int i15 = this.f35539q + 1;
                this.f35539q = i15;
                int i16 = this.j;
                if (i15 == i16) {
                    int i17 = i16 + 1000;
                    int[] iArr = new int[i17];
                    long[] jArr = new long[i17];
                    long[] jArr2 = new long[i17];
                    int[] iArr2 = new int[i17];
                    int[] iArr3 = new int[i17];
                    u[] uVarArr = new u[i17];
                    int i18 = this.f35541s;
                    int i19 = i16 - i18;
                    System.arraycopy(this.f35534l, i18, jArr, 0, i19);
                    System.arraycopy(this.f35537o, this.f35541s, jArr2, 0, i19);
                    System.arraycopy(this.f35536n, this.f35541s, iArr2, 0, i19);
                    System.arraycopy(this.f35535m, this.f35541s, iArr3, 0, i19);
                    System.arraycopy(this.f35538p, this.f35541s, uVarArr, 0, i19);
                    System.arraycopy(this.k, this.f35541s, iArr, 0, i19);
                    int i20 = this.f35541s;
                    System.arraycopy(this.f35534l, 0, jArr, i19, i20);
                    System.arraycopy(this.f35537o, 0, jArr2, i19, i20);
                    System.arraycopy(this.f35536n, 0, iArr2, i19, i20);
                    System.arraycopy(this.f35535m, 0, iArr3, i19, i20);
                    System.arraycopy(this.f35538p, 0, uVarArr, i19, i20);
                    System.arraycopy(this.k, 0, iArr, i19, i20);
                    this.f35534l = jArr;
                    this.f35537o = jArr2;
                    this.f35536n = iArr2;
                    this.f35535m = iArr3;
                    this.f35538p = uVarArr;
                    this.k = iArr;
                    this.f35541s = 0;
                    this.j = i17;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final long e(int i3) {
        long j = this.f35544v;
        long jMax = Long.MIN_VALUE;
        if (i3 != 0) {
            int iH = h(i3 - 1);
            for (int i10 = 0; i10 < i3; i10++) {
                jMax = Math.max(jMax, this.f35537o[iH]);
                if ((this.f35536n[iH] & 1) != 0) {
                    break;
                }
                iH--;
                if (iH == -1) {
                    iH = this.j - 1;
                }
            }
        }
        this.f35544v = Math.max(j, jMax);
        this.f35539q -= i3;
        int i11 = this.f35540r + i3;
        this.f35540r = i11;
        int i12 = this.f35541s + i3;
        this.f35541s = i12;
        int i13 = this.j;
        if (i12 >= i13) {
            this.f35541s = i12 - i13;
        }
        int i14 = this.f35542t - i3;
        this.f35542t = i14;
        int i15 = 0;
        if (i14 < 0) {
            this.f35542t = 0;
        }
        b bVar = this.c;
        SparseArray sparseArray = (SparseArray) bVar.f320b;
        while (i15 < sparseArray.size() - 1) {
            int i16 = i15 + 1;
            if (i11 < sparseArray.keyAt(i16)) {
                break;
            }
            ((i) bVar.c).a(sparseArray.valueAt(i15));
            sparseArray.removeAt(i15);
            int i17 = bVar.f319a;
            if (i17 > 0) {
                bVar.f319a = i17 - 1;
            }
            i15 = i16;
        }
        if (this.f35539q != 0) {
            return this.f35534l[this.f35541s];
        }
        int i18 = this.f35541s;
        if (i18 == 0) {
            i18 = this.j;
        }
        int i19 = i18 - 1;
        return this.f35534l[i19] + ((long) this.f35535m[i19]);
    }

    public final void f() {
        long jE;
        E e10 = this.f35526a;
        synchronized (this) {
            int i3 = this.f35539q;
            jE = i3 == 0 ? -1L : e(i3);
        }
        e10.a(jE);
    }

    public final int g(int i3, long j, int i10, boolean z10) {
        int i11 = -1;
        for (int i12 = 0; i12 < i10; i12++) {
            long j2 = this.f35537o[i3];
            if (j2 > j) {
                break;
            }
            if (!z10 || (this.f35536n[i3] & 1) != 0) {
                if (j2 == j) {
                    return i12;
                }
                i11 = i12;
            }
            i3++;
            if (i3 == this.j) {
                i3 = 0;
            }
        }
        return i11;
    }

    public final int h(int i3) {
        int i10 = this.f35541s + i3;
        int i11 = this.j;
        return i10 < i11 ? i10 : i10 - i11;
    }

    public final synchronized boolean i(boolean z10) {
        C1155y c1155y;
        int i3 = this.f35542t;
        boolean z11 = false;
        if (i3 != this.f35539q) {
            if (((F) this.c.k(this.f35540r + i3)).f35521a != this.f35532h) {
                return true;
            }
            return j(h(this.f35542t));
        }
        if (z10 || this.x || ((c1155y = this.f35523A) != null && c1155y != this.f35532h)) {
            z11 = true;
        }
        return z11;
    }

    public final boolean j(int i3) {
        a aVar = this.f35533i;
        if (aVar == null || aVar.F() == 4) {
            return true;
        }
        if ((this.f35536n[i3] & Pow2.MAX_POW2) != 0) {
            return false;
        }
        this.f35533i.getClass();
        return false;
    }

    public final void k(C1155y c1155y, y yVar) {
        C1155y c1155y2;
        C1155y c1155y3 = this.f35532h;
        boolean z10 = c1155y3 == null;
        d dVar = z10 ? null : c1155y3.f20972o;
        this.f35532h = c1155y;
        d dVar2 = c1155y.f20972o;
        h hVar = this.f35528d;
        if (hVar != null) {
            Class clsA = hVar.a(c1155y);
            C1154x c1154xA = c1155y.a();
            c1154xA.f20933D = clsA;
            c1155y2 = new C1155y(c1154xA);
        } else {
            c1155y2 = c1155y;
        }
        yVar.c = c1155y2;
        yVar.f19568b = this.f35533i;
        if (hVar == null) {
            return;
        }
        if (z10 || !C4.G.a(dVar, dVar2)) {
            a aVar = this.f35533i;
            hVar.getClass();
            a aVar2 = c1155y.f20972o == null ? null : new a(new DrmSession$DrmSessionException(new UnsupportedDrmException(1), 6001), 10);
            this.f35533i = aVar2;
            yVar.f19568b = aVar2;
            if (aVar != null) {
                aVar.getClass();
            }
        }
    }

    public final void l(boolean z10) {
        E e10 = this.f35526a;
        n nVar = e10.f35515a;
        int i3 = e10.f35516b;
        z zVar = e10.f35517d;
        if (zVar.c) {
            z zVar2 = e10.f35519f;
            int i10 = (((int) (zVar2.f658a - zVar.f658a)) / i3) + (zVar2.c ? 1 : 0);
            C0161a[] c0161aArr = new C0161a[i10];
            int i11 = 0;
            while (i11 < i10) {
                c0161aArr[i11] = (C0161a) zVar.f660d;
                zVar.f660d = null;
                z zVar3 = (z) zVar.f661e;
                zVar.f661e = null;
                i11++;
                zVar = zVar3;
            }
            nVar.a(c0161aArr);
        }
        z zVar4 = new z(0L, i3);
        e10.f35517d = zVar4;
        e10.f35518e = zVar4;
        e10.f35519f = zVar4;
        e10.f35520g = 0L;
        nVar.c();
        this.f35539q = 0;
        this.f35540r = 0;
        this.f35541s = 0;
        this.f35542t = 0;
        this.f35545y = true;
        this.f35543u = Long.MIN_VALUE;
        this.f35544v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.x = false;
        b bVar = this.c;
        SparseArray sparseArray = (SparseArray) bVar.f320b;
        for (int i12 = 0; i12 < sparseArray.size(); i12++) {
            ((i) bVar.c).a(sparseArray.valueAt(i12));
        }
        bVar.f319a = -1;
        sparseArray.clear();
        if (z10) {
            this.f35523A = null;
            this.f35546z = true;
        }
    }

    public final synchronized boolean m(long j, boolean z10) throws Throwable {
        try {
            try {
                synchronized (this) {
                    try {
                        this.f35542t = 0;
                        E e10 = this.f35526a;
                        e10.f35518e = e10.f35517d;
                        int iH = h(0);
                        int i3 = this.f35542t;
                        int i10 = this.f35539q;
                        if (!(i3 != i10) || j < this.f35537o[iH] || (j > this.w && !z10)) {
                            return false;
                        }
                        int iG = g(iH, j, i10 - i3, true);
                        if (iG == -1) {
                            return false;
                        }
                        this.f35543u = j;
                        this.f35542t += iG;
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }
}
