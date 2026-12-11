package org.conscrypt;

import androidx.media3.common.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ArrayUtils {
    private ArrayUtils() {
    }

    public static void checkOffsetAndCount(int i3, int i10, int i11) {
        if ((i10 | i11) < 0 || i10 > i3 || i3 - i10 < i11) {
            StringBuilder sbL = d.l(i3, i10, "length=", "; regionStart=", "; regionLength=");
            sbL.append(i11);
            throw new ArrayIndexOutOfBoundsException(sbL.toString());
        }
    }
}
