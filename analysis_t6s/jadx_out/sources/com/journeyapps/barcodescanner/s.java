package com.journeyapps.barcodescanner;

import C4.w;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f23672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23673b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f23674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23675e;

    public s(int i3, int i10, int i11, int i12, byte[] bArr) {
        this.f23672a = new w(i3, i10, 1, bArr);
        this.c = i12;
        this.f23673b = i11;
        if (i3 * i10 <= bArr.length) {
            return;
        }
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "Image data does not match the resolution. ", "x", " > ");
        sbL.append(bArr.length);
        throw new IllegalArgumentException(sbL.toString());
    }
}
