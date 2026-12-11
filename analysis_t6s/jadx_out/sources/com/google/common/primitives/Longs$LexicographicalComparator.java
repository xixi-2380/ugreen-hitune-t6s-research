package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Longs$LexicographicalComparator implements Comparator<long[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Longs.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(long[] jArr, long[] jArr2) {
        int iMin = Math.min(jArr.length, jArr2.length);
        for (int i3 = 0; i3 < iMin; i3++) {
            int iCompare = Long.compare(jArr[i3], jArr2[i3]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return jArr.length - jArr2.length;
    }
}
