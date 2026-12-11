package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Shorts$LexicographicalComparator implements Comparator<short[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Shorts.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(short[] sArr, short[] sArr2) {
        int iMin = Math.min(sArr.length, sArr2.length);
        for (int i3 = 0; i3 < iMin; i3++) {
            int iCompare = Short.compare(sArr[i3], sArr2[i3]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return sArr.length - sArr2.length;
    }
}
