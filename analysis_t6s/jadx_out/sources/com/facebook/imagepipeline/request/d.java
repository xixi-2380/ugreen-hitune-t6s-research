package com.facebook.imagepipeline.request;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface d {
    String getName();

    p192p2.a getPostprocessorCacheKey();

    p276x2.b process(Bitmap bitmap, S2.b bVar);
}
