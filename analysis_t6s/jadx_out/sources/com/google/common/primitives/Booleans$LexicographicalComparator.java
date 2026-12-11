package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Booleans$LexicographicalComparator implements Comparator<boolean[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Booleans.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(boolean[] zArr, boolean[] zArr2) {
        int iMin = Math.min(zArr.length, zArr2.length);
        for (int i3 = 0; i3 < iMin; i3++) {
            int iCompare = Boolean.compare(zArr[i3], zArr2[i3]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return zArr.length - zArr2.length;
    }
}
