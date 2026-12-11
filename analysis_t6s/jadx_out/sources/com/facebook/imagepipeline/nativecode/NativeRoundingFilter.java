package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p242t2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public class NativeRoundingFilter {
    static {
        p289y3.a.L("native-filters");
    }

    @c
    private static native void nativeAddRoundedCornersFilter(Bitmap bitmap, int i3, int i10, int i11, int i12);

    @c
    private static native void nativeToCircleFastFilter(Bitmap bitmap, boolean z10);

    @c
    private static native void nativeToCircleFilter(Bitmap bitmap, boolean z10);

    @c
    private static native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i3, int i10, boolean z10);

    @c
    public static void toCircle(Bitmap bitmap, boolean z10) {
        bitmap.getClass();
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFilter(bitmap, z10);
    }

    @c
    public static void toCircleFast(Bitmap bitmap, boolean z10) {
        bitmap.getClass();
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFastFilter(bitmap, z10);
    }
}
