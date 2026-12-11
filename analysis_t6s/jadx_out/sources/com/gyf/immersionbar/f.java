package com.gyf.immersionbar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22278a;

    static {
        int[] iArr = new int[BarHide.values().length];
        f22278a = iArr;
        try {
            iArr[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22278a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22278a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f22278a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
