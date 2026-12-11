package com.ReactNativeBlobUtil;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14528a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14529b = 0;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14531e;

    public o(int i3, int i10) {
        this.c = -1;
        this.f14530d = -1;
        this.f14531e = false;
        ReactNativeBlobUtilProgressConfig$ReportType reactNativeBlobUtilProgressConfig$ReportType = ReactNativeBlobUtilProgressConfig$ReportType.Upload;
        this.f14531e = true;
        this.f14530d = i3;
        this.c = i10;
    }

    public final boolean a(float f10) {
        boolean z10 = false;
        int i3 = this.c;
        boolean z11 = i3 <= 0 || f10 <= CropImageView.DEFAULT_ASPECT_RATIO || Math.floor((double) (f10 * ((float) i3))) > ((double) this.f14529b);
        if (System.currentTimeMillis() - this.f14528a > this.f14530d && this.f14531e && z11) {
            z10 = true;
        }
        if (z10) {
            this.f14529b++;
            this.f14528a = System.currentTimeMillis();
        }
        return z10;
    }
}
