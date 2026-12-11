package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import java.util.List;
import p242t2.c;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public class Bitmaps {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f20066a = 0;

    static {
        List list = a.f20073a;
        p289y3.a.L("imagepipeline");
    }

    @c
    public static void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        g.a(Boolean.valueOf(bitmap2.getConfig() == bitmap.getConfig()));
        g.a(Boolean.valueOf(bitmap.isMutable()));
        g.a(Boolean.valueOf(bitmap.getWidth() == bitmap2.getWidth()));
        g.a(Boolean.valueOf(bitmap.getHeight() == bitmap2.getHeight()));
        nativeCopyBitmap(bitmap, bitmap.getRowBytes(), bitmap2, bitmap2.getRowBytes(), bitmap.getHeight());
    }

    @c
    private static native void nativeCopyBitmap(Bitmap bitmap, int i3, Bitmap bitmap2, int i10, int i11);
}
