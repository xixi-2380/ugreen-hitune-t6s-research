package com.facebook.drawee.drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f19981a;

    static {
        int[] iArr = new int[RoundedCornersDrawable$Type.values().length];
        f19981a = iArr;
        try {
            iArr[RoundedCornersDrawable$Type.CLIPPING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f19981a[RoundedCornersDrawable$Type.OVERLAY_COLOR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
