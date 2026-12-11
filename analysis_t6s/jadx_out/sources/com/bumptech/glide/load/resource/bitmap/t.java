package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f19552b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(N1.d.f3511a);

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f19552b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    public final Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.a aVar, Bitmap bitmap, int i3, int i10) {
        return A.b(aVar, bitmap, i3, i10);
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        return obj instanceof t;
    }

    @Override // N1.d
    public final int hashCode() {
        return 1572326941;
    }
}
