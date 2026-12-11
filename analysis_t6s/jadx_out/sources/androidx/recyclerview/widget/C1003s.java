package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1003s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f13529b;
    public final int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0974d f13530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13533g;

    public C1003s(AbstractC0974d abstractC0974d, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i3;
        int i10;
        this.f13528a = arrayList;
        this.f13529b = iArr;
        this.c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f13530d = abstractC0974d;
        int iK = abstractC0974d.k();
        this.f13531e = iK;
        int iJ = abstractC0974d.j();
        this.f13532f = iJ;
        this.f13533g = true;
        r rVar = arrayList.isEmpty() ? null : (r) arrayList.get(0);
        if (rVar == null || rVar.f13523a != 0 || rVar.f13524b != 0) {
            arrayList.add(0, new r(0, 0, 0));
        }
        arrayList.add(new r(iK, iJ, 0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            r rVar2 = (r) it.next();
            for (int i11 = 0; i11 < rVar2.c; i11++) {
                int i12 = rVar2.f13523a + i11;
                int i13 = rVar2.f13524b + i11;
                int i14 = abstractC0974d.a(i12, i13) ? 1 : 2;
                iArr[i12] = (i13 << 4) | i14;
                iArr2[i13] = (i12 << 4) | i14;
            }
        }
        if (this.f13533g) {
            Iterator it2 = arrayList.iterator();
            int i15 = 0;
            while (it2.hasNext()) {
                r rVar3 = (r) it2.next();
                while (true) {
                    i3 = rVar3.f13523a;
                    if (i15 < i3) {
                        if (iArr[i15] == 0) {
                            int size = arrayList.size();
                            int i16 = 0;
                            for (int i17 = 0; i17 < size; i17++) {
                                r rVar4 = (r) arrayList.get(i17);
                                while (true) {
                                    i10 = rVar4.f13524b;
                                    if (i16 < i10) {
                                        if (iArr2[i16] == 0 && abstractC0974d.c(i15, i16)) {
                                            int i18 = abstractC0974d.a(i15, i16) ? 8 : 4;
                                            iArr[i15] = (i16 << 4) | i18;
                                            iArr2[i16] = i18 | (i15 << 4);
                                            break;
                                        }
                                        i16++;
                                    }
                                }
                                i16 = rVar4.c + i10;
                            }
                        }
                        i15++;
                    }
                }
                i15 = rVar3.c + i3;
            }
        }
    }

    public static C1005t b(ArrayDeque arrayDeque, int i3, boolean z10) {
        C1005t c1005t;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                c1005t = null;
                break;
            }
            c1005t = (C1005t) it.next();
            if (c1005t.f13534a == i3 && c1005t.c == z10) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            C1005t c1005t2 = (C1005t) it.next();
            if (z10) {
                c1005t2.f13535b--;
            } else {
                c1005t2.f13535b++;
            }
        }
        return c1005t;
    }

    public final void a(C0972c c0972c) {
        int[] iArr;
        AbstractC0974d abstractC0974d;
        int i3;
        int i10;
        ArrayList arrayList;
        C1003s c1003s = this;
        C0982h c0982h = new C0982h(c0972c);
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList2 = c1003s.f13528a;
        boolean z10 = true;
        int size = arrayList2.size() - 1;
        int i11 = c1003s.f13531e;
        int i12 = c1003s.f13532f;
        int i13 = i11;
        while (size >= 0) {
            r rVar = (r) arrayList2.get(size);
            int i14 = rVar.f13523a;
            int i15 = rVar.c;
            int i16 = i14 + i15;
            int i17 = rVar.f13524b;
            int i18 = i17 + i15;
            while (true) {
                iArr = c1003s.f13529b;
                boolean z11 = z10;
                abstractC0974d = c1003s.f13530d;
                i3 = 0;
                if (i13 <= i16) {
                    break;
                }
                i13--;
                int i19 = iArr[i13];
                if ((i19 & 12) != 0) {
                    arrayList = arrayList2;
                    int i20 = i19 >> 4;
                    C1005t c1005tB = b(arrayDeque, i20, false);
                    if (c1005tB != null) {
                        int i21 = (i11 - c1005tB.f13535b) - 1;
                        c0982h.d(i13, i21);
                        if ((i19 & 4) != 0) {
                            abstractC0974d.i(i13, i20);
                            c0982h.c(i21, z11 ? 1 : 0, null);
                        }
                    } else {
                        arrayDeque.add(new C1005t(i13, (i11 - i13) - (z11 ? 1 : 0), z11));
                    }
                } else {
                    arrayList = arrayList2;
                    c0982h.b(i13, z11 ? 1 : 0);
                    i11--;
                }
                arrayList2 = arrayList;
                z10 = true;
            }
            ArrayList arrayList3 = arrayList2;
            while (i12 > i18) {
                i12--;
                int i22 = c1003s.c[i12];
                if ((i22 & 12) != 0) {
                    int i23 = i22 >> 4;
                    C1005t c1005tB2 = b(arrayDeque, i23, true);
                    if (c1005tB2 == null) {
                        arrayDeque.add(new C1005t(i12, i11 - i13, false));
                        i10 = 0;
                    } else {
                        i10 = 0;
                        c0982h.d((i11 - c1005tB2.f13535b) - 1, i13);
                        if ((i22 & 4) != 0) {
                            abstractC0974d.i(i23, i12);
                            c0982h.c(i13, 1, null);
                        }
                    }
                } else {
                    i10 = i3;
                    c0982h.a(i13, 1);
                    i11++;
                }
                c1003s = this;
                i3 = i10;
            }
            int i24 = i17;
            int i25 = i14;
            while (i3 < i15) {
                if ((iArr[i25] & 15) == 2) {
                    abstractC0974d.i(i25, i24);
                    c0982h.c(i25, 1, null);
                }
                i25++;
                i24++;
                i3++;
            }
            size--;
            c1003s = this;
            z10 = true;
            i12 = i17;
            i13 = i14;
            arrayList2 = arrayList3;
        }
        c0982h.e();
    }
}
