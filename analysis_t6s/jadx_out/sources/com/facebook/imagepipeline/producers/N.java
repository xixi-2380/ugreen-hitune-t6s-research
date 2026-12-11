package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.CancellationSignal;
import android.util.Size;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.facebook.common.internal.ImmutableMap;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class N extends b0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W f20107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ V f20108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.facebook.imagepipeline.request.b f20109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f20110i;
    public final /* synthetic */ O j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(O o3, InterfaceC1088l interfaceC1088l, W w, V v3, W w3, V v8, com.facebook.imagepipeline.request.b bVar, CancellationSignal cancellationSignal) {
        super(interfaceC1088l, w, v3, "LocalThumbnailBitmapSdk29Producer");
        this.j = o3;
        this.f20107f = w3;
        this.f20108g = v8;
        this.f20109h = bVar;
        this.f20110i = cancellationSignal;
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final void b(Object obj) {
        p276x2.b.m((p276x2.b) obj);
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final Map c(Object obj) {
        return ImmutableMap.of("createdThumbnail", String.valueOf(((p276x2.b) obj) != null));
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final Object d() throws IOException {
        String strA;
        Bitmap bitmapLoadThumbnail;
        ContentResolver contentResolver = this.j.c;
        com.facebook.imagepipeline.request.b bVar = this.f20109h;
        Size size = new Size(bVar.getPreferredWidth(), bVar.getPreferredHeight());
        try {
            strA = B2.b.a(contentResolver, bVar.getSourceUri());
        } catch (IllegalArgumentException unused) {
            strA = null;
        }
        CancellationSignal cancellationSignal = this.f20110i;
        if (strA != null) {
            String strA2 = p260v2.a.a(strA);
            bitmapLoadThumbnail = strA2 != null ? kotlin.text.x.v0(strA2, "video/", false) : false ? ThumbnailUtils.createVideoThumbnail(new File(strA), size, cancellationSignal) : ThumbnailUtils.createImageThumbnail(new File(strA), size, cancellationSignal);
        } else {
            bitmapLoadThumbnail = null;
        }
        if (bitmapLoadThumbnail == null) {
            bitmapLoadThumbnail = contentResolver.loadThumbnail(bVar.getSourceUri(), size, cancellationSignal);
        }
        if (bitmapLoadThumbnail == null) {
            return null;
        }
        p192p2.c cVarG = p192p2.c.g();
        Z2.j jVar = Z2.j.f6497d;
        int i3 = Z2.e.f6479i;
        Z2.e eVar = new Z2.e(bitmapLoadThumbnail, cVarG, jVar);
        C1081e c1081e = (C1081e) this.f20108g;
        c1081e.h("thumbnail", "image_format");
        eVar.a(c1081e.f20155f);
        return p276x2.b.w(eVar);
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final void e() {
        super.e();
        this.f20110i.cancel();
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final void f(Exception exc) {
        super.f(exc);
        W w = this.f20107f;
        V v3 = this.f20108g;
        w.b(v3, "LocalThumbnailBitmapSdk29Producer", false);
        ((C1081e) v3).j(TmpStorage.FLAG_LOCAL, "thumbnail_bitmap");
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final void g(Object obj) {
        p276x2.b bVar = (p276x2.b) obj;
        super.g(bVar);
        boolean z10 = bVar != null;
        W w = this.f20107f;
        V v3 = this.f20108g;
        w.b(v3, "LocalThumbnailBitmapSdk29Producer", z10);
        ((C1081e) v3).j(TmpStorage.FLAG_LOCAL, "thumbnail_bitmap");
    }
}
