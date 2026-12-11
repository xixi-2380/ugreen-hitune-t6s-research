package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum SignedBytes$LexicographicalComparator implements Comparator<byte[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "SignedBytes.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i3 = 0; i3 < iMin; i3++) {
            int iCompare = Byte.compare(bArr[i3], bArr2[i3]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return bArr.length - bArr2.length;
    }
}
