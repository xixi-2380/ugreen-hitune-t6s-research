package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.common.collect.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1233j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object[] f21890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f21891b;
    public transient int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f21892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f21893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient long[] f21894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient float f21895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f21896h;

    public C1233j3(int i3, int i10) {
        g(i3);
    }

    public void a() {
        this.f21892d++;
        Arrays.fill(this.f21890a, 0, this.c, (Object) null);
        Arrays.fill(this.f21891b, 0, this.c, 0);
        Arrays.fill(this.f21893e, -1);
        Arrays.fill(this.f21894f, -1L);
        this.c = 0;
    }

    public final void b(int i3) {
        if (i3 > this.f21894f.length) {
            o(i3);
        }
        if (i3 >= this.f21896h) {
            p(Math.max(2, Integer.highestOneBit(i3 - 1) << 1));
        }
    }

    public int c() {
        return this.c == 0 ? -1 : 0;
    }

    public final int d(Object obj) {
        int iF = f(obj);
        if (iF == -1) {
            return 0;
        }
        return this.f21891b[iF];
    }

    public final int e(int i3) {
        com.google.common.base.y.k(i3, this.c);
        return this.f21891b[i3];
    }

    public final int f(Object obj) {
        int iE0 = AbstractC1187a2.e0(obj);
        int[] iArr = this.f21893e;
        int i3 = iArr[(iArr.length - 1) & iE0];
        while (i3 != -1) {
            long j = this.f21894f[i3];
            if (((int) (j >>> 32)) == iE0 && com.google.common.base.y.u(obj, this.f21890a[i3])) {
                return i3;
            }
            i3 = (int) j;
        }
        return -1;
    }

    public void g(int i3) {
        com.google.common.base.y.g(i3 >= 0, "Initial capacity must be non-negative");
        int iT = AbstractC1187a2.t(1.0f, i3);
        int[] iArr = new int[iT];
        Arrays.fill(iArr, -1);
        this.f21893e = iArr;
        this.f21895g = 1.0f;
        this.f21890a = new Object[i3];
        this.f21891b = new int[i3];
        long[] jArr = new long[i3];
        Arrays.fill(jArr, -1L);
        this.f21894f = jArr;
        this.f21896h = Math.max(1, (int) (iT * 1.0f));
    }

    public void h(int i3, Object obj, int i10, int i11) {
        this.f21894f[i3] = (((long) i11) << 32) | 4294967295L;
        this.f21890a[i3] = obj;
        this.f21891b[i3] = i10;
    }

    public void i(int i3) {
        int i10 = this.c - 1;
        if (i3 >= i10) {
            this.f21890a[i3] = null;
            this.f21891b[i3] = 0;
            this.f21894f[i3] = -1;
            return;
        }
        Object[] objArr = this.f21890a;
        objArr[i3] = objArr[i10];
        int[] iArr = this.f21891b;
        iArr[i3] = iArr[i10];
        objArr[i10] = null;
        iArr[i10] = 0;
        long[] jArr = this.f21894f;
        long j = jArr[i10];
        jArr[i3] = j;
        jArr[i10] = -1;
        int[] iArr2 = this.f21893e;
        int length = ((int) (j >>> 32)) & (iArr2.length - 1);
        int i11 = iArr2[length];
        if (i11 == i10) {
            iArr2[length] = i3;
            return;
        }
        while (true) {
            long[] jArr2 = this.f21894f;
            long j2 = jArr2[i11];
            int i12 = (int) j2;
            if (i12 == i10) {
                jArr2[i11] = (j2 & (-4294967296L)) | (4294967295L & ((long) i3));
                return;
            }
            i11 = i12;
        }
    }

    public int j(int i3) {
        int i10 = i3 + 1;
        if (i10 < this.c) {
            return i10;
        }
        return -1;
    }

    public int k(int i3, int i10) {
        return i3 - 1;
    }

    public final int l(int i3, Object obj) {
        AbstractC1187a2.q(i3, "count");
        long[] jArr = this.f21894f;
        Object[] objArr = this.f21890a;
        int[] iArr = this.f21891b;
        int iE0 = AbstractC1187a2.e0(obj);
        int[] iArr2 = this.f21893e;
        int length = (iArr2.length - 1) & iE0;
        int i10 = this.c;
        int i11 = iArr2[length];
        if (i11 == -1) {
            iArr2[length] = i10;
        } else {
            while (true) {
                long j = jArr[i11];
                if (((int) (j >>> 32)) == iE0 && com.google.common.base.y.u(obj, objArr[i11])) {
                    int i12 = iArr[i11];
                    iArr[i11] = i3;
                    return i12;
                }
                int i13 = (int) j;
                if (i13 == -1) {
                    jArr[i11] = ((-4294967296L) & j) | (4294967295L & ((long) i10));
                    break;
                }
                i11 = i13;
            }
        }
        if (i10 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i14 = i10 + 1;
        int length2 = this.f21894f.length;
        if (i14 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            int i15 = iMax >= 0 ? iMax : Integer.MAX_VALUE;
            if (i15 != length2) {
                o(i15);
            }
        }
        h(i10, obj, i3, iE0);
        this.c = i14;
        if (i10 >= this.f21896h) {
            p(this.f21893e.length * 2);
        }
        this.f21892d++;
        return 0;
    }

    public final int m(Object obj, int i3) {
        int[] iArr = this.f21893e;
        int length = (iArr.length - 1) & i3;
        int i10 = iArr[length];
        if (i10 == -1) {
            return 0;
        }
        int i11 = -1;
        while (true) {
            if (((int) (this.f21894f[i10] >>> 32)) == i3 && com.google.common.base.y.u(obj, this.f21890a[i10])) {
                int i12 = this.f21891b[i10];
                if (i11 == -1) {
                    this.f21893e[length] = (int) this.f21894f[i10];
                } else {
                    long[] jArr = this.f21894f;
                    jArr[i11] = (jArr[i11] & (-4294967296L)) | (((long) ((int) jArr[i10])) & 4294967295L);
                }
                i(i10);
                this.c--;
                this.f21892d++;
                return i12;
            }
            int i13 = (int) this.f21894f[i10];
            if (i13 == -1) {
                return 0;
            }
            i11 = i10;
            i10 = i13;
        }
    }

    public final int n(int i3) {
        return m(this.f21890a[i3], (int) (this.f21894f[i3] >>> 32));
    }

    public void o(int i3) {
        this.f21890a = Arrays.copyOf(this.f21890a, i3);
        this.f21891b = Arrays.copyOf(this.f21891b, i3);
        long[] jArr = this.f21894f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i3);
        if (i3 > length) {
            Arrays.fill(jArrCopyOf, length, i3, -1L);
        }
        this.f21894f = jArrCopyOf;
    }

    public final void p(int i3) {
        if (this.f21893e.length >= 1073741824) {
            this.f21896h = Integer.MAX_VALUE;
            return;
        }
        int i10 = ((int) (i3 * this.f21895g)) + 1;
        int[] iArr = new int[i3];
        Arrays.fill(iArr, -1);
        long[] jArr = this.f21894f;
        int i11 = i3 - 1;
        for (int i12 = 0; i12 < this.c; i12++) {
            int i13 = (int) (jArr[i12] >>> 32);
            int i14 = i13 & i11;
            int i15 = iArr[i14];
            iArr[i14] = i12;
            jArr[i12] = (((long) i13) << 32) | (((long) i15) & 4294967295L);
        }
        this.f21896h = i10;
        this.f21893e = iArr;
    }
}
