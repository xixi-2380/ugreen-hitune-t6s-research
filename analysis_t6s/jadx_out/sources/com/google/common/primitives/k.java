package com.google.common.primitives;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f22044a = new long[37];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f22045b = new int[37];
    public static final int[] c = new int[37];

    static {
        BigInteger bigInteger = new BigInteger("10000000000000000", 16);
        for (int i3 = 2; i3 <= 36; i3++) {
            long j = i3;
            f22044a[i3] = h.d(-1L, j);
            f22045b[i3] = (int) h.g(-1L, j);
            c[i3] = bigInteger.toString(i3).length() - 1;
        }
    }
}
