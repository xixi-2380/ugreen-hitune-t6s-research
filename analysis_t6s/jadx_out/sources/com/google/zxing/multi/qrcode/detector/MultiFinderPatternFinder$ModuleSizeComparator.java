package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.qrcode.detector.c;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class MultiFinderPatternFinder$ModuleSizeComparator implements Comparator<c>, Serializable {
    private MultiFinderPatternFinder$ModuleSizeComparator() {
    }

    @Override // java.util.Comparator
    public int compare(c cVar, c cVar2) {
        double d10 = cVar2.c - cVar.c;
        if (d10 < 0.0d) {
            return -1;
        }
        return d10 > 0.0d ? 1 : 0;
    }
}
