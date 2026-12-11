package com.google.common.primitives;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f22040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22041b = 0;

    public g(int i3) {
        this.f22040a = new long[i3];
    }

    public final void a(int i3) {
        int i10 = this.f22041b + i3;
        long[] jArr = this.f22040a;
        if (i10 > jArr.length) {
            int length = jArr.length;
            if (i10 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = length + (length >> 1) + 1;
            if (iHighestOneBit < i10) {
                iHighestOneBit = Integer.highestOneBit(i10 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                iHighestOneBit = Integer.MAX_VALUE;
            }
            this.f22040a = Arrays.copyOf(jArr, iHighestOneBit);
        }
    }
}
