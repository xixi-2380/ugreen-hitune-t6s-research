package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.os.ParcelFileDescriptor;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.facebook.common.internal.ImmutableMap;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class L extends b0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f20101f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W f20102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V f20103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f20104i;
    public final /* synthetic */ U j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(InterfaceC1088l interfaceC1088l, W w, V v3, c0 c0Var) {
        super(interfaceC1088l, w, v3, "BackgroundThreadHandoffProducer");
        this.f20104i = interfaceC1088l;
        this.f20102g = w;
        this.f20103h = v3;
        this.j = c0Var;
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final void b(Object obj) {
        switch (this.f20101f) {
            case 0:
                Z2.g.c((Z2.g) obj);
                break;
            case 1:
                p276x2.b.m((p276x2.b) obj);
                break;
        }
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public Map c(Object obj) {
        switch (this.f20101f) {
            case 1:
                return ImmutableMap.of("createdThumbnail", String.valueOf(((p276x2.b) obj) != null));
            default:
                return super.c(obj);
        }
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final Object d() throws Throwable {
        String strA;
        Bitmap bitmapCreateVideoThumbnail;
        MediaMetadataRetriever mediaMetadataRetriever;
        Bitmap frameAtTime;
        int i3 = this.f20101f;
        int i10 = 1;
        Object obj = this.f20104i;
        U u3 = this.j;
        V v3 = this.f20103h;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        switch (i3) {
            case 0:
                M m2 = (M) u3;
                Z2.g gVarD = m2.d((com.facebook.imagepipeline.request.b) obj);
                W w = this.f20102g;
                if (gVarD == null) {
                    w.b(v3, m2.e(), false);
                    ((C1081e) v3).j(TmpStorage.FLAG_LOCAL, "fetch");
                    return null;
                }
                gVarD.r();
                w.b(v3, m2.e(), true);
                C1081e c1081e = (C1081e) v3;
                c1081e.j(TmpStorage.FLAG_LOCAL, "fetch");
                gVarD.C();
                c1081e.h(gVarD.j, "image_color_space");
                return gVarD;
            case 1:
                ContentResolver contentResolver = ((O) u3).c;
                com.facebook.imagepipeline.request.b bVar = (com.facebook.imagepipeline.request.b) obj;
                try {
                    strA = B2.b.a(contentResolver, bVar.getSourceUri());
                    break;
                } catch (IllegalArgumentException unused) {
                    strA = null;
                }
                if (strA != null) {
                    if (bVar.getPreferredWidth() <= 96 && bVar.getPreferredHeight() <= 96) {
                        i10 = 3;
                    }
                    bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strA, i10);
                } else {
                    bitmapCreateVideoThumbnail = null;
                }
                if (bitmapCreateVideoThumbnail == null) {
                    try {
                        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(bVar.getSourceUri(), "r");
                        parcelFileDescriptorOpenFileDescriptor.getClass();
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            frameAtTime = mediaMetadataRetriever.getFrameAtTime(-1L);
                            try {
                                mediaMetadataRetriever.release();
                                break;
                            } catch (IOException unused2) {
                            }
                        } catch (FileNotFoundException unused3) {
                            if (mediaMetadataRetriever != null) {
                                try {
                                    mediaMetadataRetriever.release();
                                    break;
                                } catch (IOException unused4) {
                                }
                            }
                            frameAtTime = null;
                        } catch (Throwable th) {
                            th = th;
                            mediaMetadataRetriever2 = mediaMetadataRetriever;
                            if (mediaMetadataRetriever2 != null) {
                                try {
                                    mediaMetadataRetriever2.release();
                                    break;
                                } catch (IOException unused5) {
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException unused6) {
                        mediaMetadataRetriever = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    bitmapCreateVideoThumbnail = frameAtTime;
                }
                if (bitmapCreateVideoThumbnail == null) {
                    return null;
                }
                p192p2.c cVarG = p192p2.c.g();
                Z2.j jVar = Z2.j.f6497d;
                int i11 = Z2.e.f6479i;
                Z2.e eVar = new Z2.e(bitmapCreateVideoThumbnail, cVarG, jVar);
                C1081e c1081e2 = (C1081e) v3;
                c1081e2.h("thumbnail", "image_format");
                eVar.a(c1081e2.f20155f);
                return p276x2.b.w(eVar);
            default:
                return null;
        }
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public void f(Exception exc) {
        switch (this.f20101f) {
            case 1:
                super.f(exc);
                W w = this.f20102g;
                V v3 = this.f20103h;
                w.b(v3, "VideoThumbnailProducer", false);
                ((C1081e) v3).j(TmpStorage.FLAG_LOCAL, PictureMimeType.MIME_TYPE_PREFIX_VIDEO);
                break;
            default:
                super.f(exc);
                break;
        }
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public void g(Object obj) {
        switch (this.f20101f) {
            case 1:
                p276x2.b bVar = (p276x2.b) obj;
                super.g(bVar);
                boolean z10 = bVar != null;
                W w = this.f20102g;
                V v3 = this.f20103h;
                w.b(v3, "VideoThumbnailProducer", z10);
                ((C1081e) v3).j(TmpStorage.FLAG_LOCAL, PictureMimeType.MIME_TYPE_PREFIX_VIDEO);
                break;
            case 2:
                W w3 = this.f20102g;
                V v8 = this.f20103h;
                w3.i(v8, "BackgroundThreadHandoffProducer", null);
                ((c0) this.j).f20146b.b((InterfaceC1088l) this.f20104i, v8);
                break;
            default:
                super.g(obj);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(M m2, InterfaceC1088l interfaceC1088l, W w, V v3, String str, com.facebook.imagepipeline.request.b bVar, W w3, V v8) {
        super(interfaceC1088l, w, v3, str);
        this.j = m2;
        this.f20104i = bVar;
        this.f20102g = w3;
        this.f20103h = v8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(O o3, InterfaceC1088l interfaceC1088l, W w, V v3, W w3, V v8, com.facebook.imagepipeline.request.b bVar) {
        super(interfaceC1088l, w, v3, "VideoThumbnailProducer");
        this.j = o3;
        this.f20102g = w3;
        this.f20103h = v8;
        this.f20104i = bVar;
    }

    private final void h(Object obj) {
    }
}
