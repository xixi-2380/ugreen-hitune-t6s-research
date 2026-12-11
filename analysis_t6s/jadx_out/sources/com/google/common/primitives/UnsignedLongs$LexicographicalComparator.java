package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum UnsignedLongs$LexicographicalComparator implements Comparator<long[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedLongs.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(long[] jArr, long[] jArr2) {
        int iMin = Math.min(jArr.length, jArr2.length);
        for (int i3 = 0; i3 < iMin; i3++) {
            long j = jArr[i3];
            long j2 = jArr2[i3];
            if (j != j2) {
                return h.b(j, j2);
            }
        }
        return jArr.length - jArr2.length;
    }
}
