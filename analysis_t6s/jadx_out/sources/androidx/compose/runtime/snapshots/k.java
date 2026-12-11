package androidx.compose.runtime.snapshots;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f10932e = new k(0, 0, 0, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10934b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f10935d;

    public k(long j, long j2, int i3, int[] iArr) {
        this.f10933a = j;
        this.f10934b = j2;
        this.c = i3;
        this.f10935d = iArr;
    }

    public final k a(k kVar) {
        k kVarB;
        int[] iArr;
        k kVar2 = f10932e;
        if (kVar == kVar2) {
            return this;
        }
        if (this == kVar2) {
            return kVar2;
        }
        int i3 = kVar.c;
        int i10 = kVar.c;
        int[] iArr2 = kVar.f10935d;
        long j = kVar.f10934b;
        long j2 = kVar.f10933a;
        int i11 = this.c;
        if (i3 == i11 && iArr2 == (iArr = this.f10935d)) {
            return new k(this.f10933a & (~j2), this.f10934b & (~j), i11, iArr);
        }
        if (iArr2 != null) {
            kVarB = this;
            for (int i12 : iArr2) {
                kVarB = kVarB.b(i12);
            }
        } else {
            kVarB = this;
        }
        if (j != 0) {
            for (int i13 = 0; i13 < 64; i13++) {
                if (((1 << i13) & j) != 0) {
                    kVarB = kVarB.b(i13 + i10);
                }
            }
        }
        if (j2 != 0) {
            for (int i14 = 0; i14 < 64; i14++) {
                if (((1 << i14) & j2) != 0) {
                    kVarB = kVarB.b(i14 + 64 + i10);
                }
            }
        }
        return kVarB;
    }

    public final k b(int i3) {
        int[] iArr;
        int iB;
        int i10 = this.c;
        int i11 = i3 - i10;
        if (i11 >= 0 && i11 < 64) {
            long j = 1 << i11;
            long j2 = this.f10934b;
            if ((j2 & j) != 0) {
                return new k(this.f10933a, j2 & (~j), i10, this.f10935d);
            }
        } else if (i11 >= 64 && i11 < 128) {
            long j3 = 1 << (i11 - 64);
            long j9 = this.f10933a;
            if ((j9 & j3) != 0) {
                return new k((~j3) & j9, this.f10934b, i10, this.f10935d);
            }
        } else if (i11 < 0 && (iArr = this.f10935d) != null && (iB = q.b(i3, iArr)) >= 0) {
            int length = iArr.length;
            int i12 = length - 1;
            if (i12 == 0) {
                return new k(this.f10933a, this.f10934b, this.c, null);
            }
            int[] iArr2 = new int[i12];
            if (iB > 0) {
                kotlin.collections.p.f0(0, 0, iArr, iArr2, iB);
            }
            if (iB < i12) {
                kotlin.collections.p.f0(iB, iB + 1, iArr, iArr2, length);
            }
            return new k(this.f10933a, this.f10934b, this.c, iArr2);
        }
        return this;
    }

    public final boolean d(int i3) {
        int[] iArr;
        int i10 = i3 - this.c;
        if (i10 >= 0 && i10 < 64) {
            return ((1 << i10) & this.f10934b) != 0;
        }
        if (i10 < 64 || i10 >= 128) {
            return i10 <= 0 && (iArr = this.f10935d) != null && q.b(i3, iArr) >= 0;
        }
        return ((1 << (i10 - 64)) & this.f10933a) != 0;
    }

    public final k e(k kVar) {
        k kVarF;
        int[] iArr;
        k kVarF2 = kVar;
        k kVar2 = f10932e;
        if (kVarF2 == kVar2) {
            return this;
        }
        if (this == kVar2) {
            return kVarF2;
        }
        int i3 = kVarF2.c;
        int i10 = kVarF2.c;
        int[] iArr2 = kVarF2.f10935d;
        long j = kVarF2.f10934b;
        long j2 = kVarF2.f10933a;
        long j3 = this.f10934b;
        long j9 = this.f10933a;
        int i11 = this.c;
        if (i3 == i11 && iArr2 == (iArr = this.f10935d)) {
            return new k(j9 | j2, j3 | j, i11, iArr);
        }
        int i12 = 0;
        int[] iArr3 = this.f10935d;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i13 : iArr3) {
                    kVarF2 = kVarF2.f(i13);
                }
            }
            int i14 = this.c;
            if (j3 != 0) {
                for (int i15 = 0; i15 < 64; i15++) {
                    if (((1 << i15) & j3) != 0) {
                        kVarF2 = kVarF2.f(i15 + i14);
                    }
                }
            }
            if (j9 != 0) {
                while (i12 < 64) {
                    if (((1 << i12) & j9) != 0) {
                        kVarF2 = kVarF2.f(i12 + 64 + i14);
                    }
                    i12++;
                }
            }
            return kVarF2;
        }
        if (iArr2 != null) {
            kVarF = this;
            for (int i16 : iArr2) {
                kVarF = kVarF.f(i16);
            }
        } else {
            kVarF = this;
        }
        if (j != 0) {
            for (int i17 = 0; i17 < 64; i17++) {
                if (((1 << i17) & j) != 0) {
                    kVarF = kVarF.f(i17 + i10);
                }
            }
        }
        if (j2 != 0) {
            while (i12 < 64) {
                if (((1 << i12) & j2) != 0) {
                    kVarF = kVarF.f(i12 + 64 + i10);
                }
                i12++;
            }
        }
        return kVarF;
    }

    public final k f(int i3) {
        long j;
        int i10;
        long j2;
        int i11 = this.c;
        int i12 = i3 - i11;
        long j3 = this.f10933a;
        long j9 = this.f10934b;
        int[] iArr = this.f10935d;
        long j10 = 1;
        if (i12 >= 0 && i12 < 64) {
            long j11 = 1 << i12;
            if ((j9 & j11) == 0) {
                return new k(j3, j9 | j11, i11, iArr);
            }
        } else if (i12 >= 64 && i12 < 128) {
            long j12 = 1 << (i12 - 64);
            if ((j3 & j12) == 0) {
                return new k(j12 | j3, j9, i11, iArr);
            }
        } else if (i12 < 128) {
            if (iArr == null) {
                return new k(j3, j9, i11, new int[]{i3});
            }
            int iB = q.b(i3, iArr);
            if (iB < 0) {
                int i13 = -(iB + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                kotlin.collections.p.f0(0, 0, iArr, iArr2, i13);
                kotlin.collections.p.f0(i13 + 1, i13, iArr, iArr2, length);
                iArr2[i13] = i3;
                return new k(this.f10933a, this.f10934b, this.c, iArr2);
            }
        } else if (!d(i3)) {
            int i14 = ((i3 + 1) / 64) * 64;
            int i15 = this.c;
            ArrayList arrayList = null;
            long j13 = j3;
            while (true) {
                if (i15 >= i14) {
                    j = j9;
                    i10 = i15;
                    break;
                }
                if (j9 != 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        if (iArr != null) {
                            int length2 = iArr.length;
                            int i16 = 0;
                            while (i16 < length2) {
                                arrayList.add(Integer.valueOf(iArr[i16]));
                                i16++;
                                j10 = j10;
                            }
                        }
                    }
                    j2 = j10;
                    for (int i17 = 0; i17 < 64; i17++) {
                        if (((j2 << i17) & j9) != 0) {
                            arrayList.add(Integer.valueOf(i17 + i15));
                        }
                    }
                } else {
                    j2 = j10;
                }
                if (j13 == 0) {
                    i10 = i14;
                    j = 0;
                    break;
                }
                i15 += 64;
                j9 = j13;
                j10 = j2;
                j13 = 0;
            }
            return new k(j13, j, i10, arrayList != null ? kotlin.collections.s.d1(arrayList) : iArr).f(i3);
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return p289y3.a.I(new SnapshotIdSet$iterator$1(this, null));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(this));
        Iterator it = iterator();
        while (true) {
            kotlin.sequences.k kVar = (kotlin.sequences.k) it;
            if (!kVar.hasNext()) {
                break;
            }
            arrayList.add(String.valueOf(((Number) kVar.next()).intValue()));
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append((CharSequence) "");
        int size = arrayList.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            i3++;
            if (i3 > 1) {
                sb3.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb3.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb3.append(((Character) obj).charValue());
            } else {
                sb3.append((CharSequence) String.valueOf(obj));
            }
        }
        sb3.append((CharSequence) "");
        sb2.append(sb3.toString());
        sb2.append(']');
        return sb2.toString();
    }
}
