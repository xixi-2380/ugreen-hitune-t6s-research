package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import b3.m;
import b3.q;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import p242t2.c;
import p276x2.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(19)
@c
public class KitKatPurgeableDecoder extends DalvikPurgeableDecoder {
    @c
    public KitKatPurgeableDecoder(m mVar) {
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap c(b bVar, BitmapFactory.Options options) {
        ((q) bVar.n()).l();
        throw null;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap d(b bVar, int i3, BitmapFactory.Options options) {
        DalvikPurgeableDecoder.e(bVar, i3);
        if (i3 <= ((q) bVar.n()).l()) {
            throw null;
        }
        throw new IllegalArgumentException();
    }
}
