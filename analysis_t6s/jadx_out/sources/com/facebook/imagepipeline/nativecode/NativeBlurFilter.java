package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p242t2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public class NativeBlurFilter {
    static {
        p289y3.a.L("native-filters");
    }

    public static void a(Bitmap bitmap, int i3, int i10) {
        bitmap.getClass();
        if (!(i3 > 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i10 > 0)) {
            throw new IllegalArgumentException();
        }
        nativeIterativeBoxBlur(bitmap, i3, i10);
    }

    @c
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i3, int i10);
}
