package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.common.collect.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1238k3 extends C1233j3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient long[] f21906i;
    public transient int j;
    public transient int k;

    @Override // com.google.common.collect.C1233j3
    public final void a() {
        super.a();
        this.j = -2;
        this.k = -2;
    }

    @Override // com.google.common.collect.C1233j3
    public final int c() {
        int i3 = this.j;
        if (i3 == -2) {
            return -1;
        }
        return i3;
    }

    @Override // com.google.common.collect.C1233j3
    public final void g(int i3) {
        super.g(i3);
        this.j = -2;
        this.k = -2;
        long[] jArr = new long[i3];
        this.f21906i = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.C1233j3
    public final void h(int i3, Object obj, int i10, int i11) {
        super.h(i3, obj, i10, i11);
        q(this.k, i3);
        q(i3, -2);
    }

    @Override // com.google.common.collect.C1233j3
    public final void i(int i3) {
        int i10 = this.c - 1;
        long j = this.f21906i[i3];
        q((int) (j >>> 32), (int) j);
        if (i3 < i10) {
            q((int) (this.f21906i[i10] >>> 32), i3);
            q(i3, (int) this.f21906i[i10]);
        }
        super.i(i3);
    }

    @Override // com.google.common.collect.C1233j3
    public final int j(int i3) {
        int i10 = (int) this.f21906i[i3];
        if (i10 == -2) {
            return -1;
        }
        return i10;
    }

    @Override // com.google.common.collect.C1233j3
    public final int k(int i3, int i10) {
        return i3 == this.c ? i10 : i3;
    }

    @Override // com.google.common.collect.C1233j3
    public final void o(int i3) {
        super.o(i3);
        long[] jArr = this.f21906i;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i3);
        this.f21906i = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i3, -1L);
    }

    public final void q(int i3, int i10) {
        if (i3 == -2) {
            this.j = i10;
        } else {
            long[] jArr = this.f21906i;
            jArr[i3] = (jArr[i3] & (-4294967296L)) | (((long) i10) & 4294967295L);
        }
        if (i10 == -2) {
            this.k = i3;
        } else {
            long[] jArr2 = this.f21906i;
            jArr2[i10] = (4294967295L & jArr2[i10]) | (((long) i3) << 32);
        }
    }
}
