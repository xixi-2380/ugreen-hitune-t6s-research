package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends O3.a {
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22202d;

    public j(int i3, int i10, int i11) throws FormatException {
        super(i3, 3);
        if (i10 < 0 || i10 > 10 || i11 < 0 || i11 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.c = i10;
        this.f22202d = i11;
    }
}
