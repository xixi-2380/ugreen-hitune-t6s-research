package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.facebook.common.internal.ImmutableMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends b0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.facebook.imagepipeline.request.b f20097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K f20098g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K k, InterfaceC1088l interfaceC1088l, W w, V v3, com.facebook.imagepipeline.request.b bVar) {
        super(interfaceC1088l, w, v3, "LocalExifThumbnailProducer");
        this.f20098g = k;
        this.f20097f = bVar;
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final void b(Object obj) {
        Z2.g.c((Z2.g) obj);
    }

    @Override // com.facebook.imagepipeline.producers.b0
    public final Map c(Object obj) {
        return ImmutableMap.of("createdThumbnail", Boolean.toString(((Z2.g) obj) != null));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0011  */
    @Override // com.facebook.imagepipeline.producers.b0
    public final Object d() throws Throwable {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        ExifInterface exifInterface;
        Uri sourceUri = this.f20097f.getSourceUri();
        K k = this.f20098g;
        ContentResolver contentResolver = k.c;
        String strA = B2.b.a(contentResolver, sourceUri);
        Z2.g gVar = null;
        pair = null;
        Pair pair = null;
        gVar = null;
        if (strA == null) {
            exifInterface = null;
        } else {
            try {
                File file = new File(strA);
                if (file.exists() && file.canRead()) {
                    exifInterface = new ExifInterface(strA);
                } else {
                    if ("content".equals(B2.b.b(sourceUri))) {
                        try {
                            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(sourceUri, "r");
                        } catch (FileNotFoundException unused) {
                            assetFileDescriptorOpenAssetFileDescriptor = null;
                        }
                    } else {
                        assetFileDescriptorOpenAssetFileDescriptor = null;
                    }
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        ExifInterface exifInterface2 = new ExifInterface(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                        exifInterface = exifInterface2;
                    } else {
                        exifInterface = null;
                    }
                }
            } catch (IOException unused2) {
            } catch (StackOverflowError unused3) {
                p252u2.a.e(K.class, "StackOverflowError in ExifInterface constructor");
            }
        }
        if (exifInterface != null && exifInterface.hasThumbnail()) {
            byte[] thumbnail = exifInterface.getThumbnail();
            thumbnail.getClass();
            X1.b bVar = k.f20100b;
            bVar.getClass();
            b3.r rVar = new b3.r((b3.p) bVar.f5600b, thumbnail.length);
            try {
                try {
                    rVar.write(thumbnail, 0, thumbnail.length);
                    b3.q qVarC = rVar.c();
                    rVar.close();
                    w2.f fVar = new w2.f(qVarC);
                    Lazy lazy = p095h3.b.f30781a;
                    ByteBuffer byteBufferAllocate = (ByteBuffer) ((androidx.core.util.e) lazy.getValue()).acquire();
                    if (byteBufferAllocate == null) {
                        I1.k kVar = w2.a.f38072a;
                        byteBufferAllocate = ByteBuffer.allocate(16384);
                        kotlin.jvm.internal.h.f(byteBufferAllocate, "allocate(...)");
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    try {
                        options.inTempStorage = byteBufferAllocate.array();
                        BitmapFactory.decodeStream(fVar, null, options);
                        if (options.outWidth != -1 && options.outHeight != -1) {
                            pair = new Pair(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
                        }
                        ((androidx.core.util.e) lazy.getValue()).release(byteBufferAllocate);
                        String attribute = exifInterface.getAttribute("Orientation");
                        attribute.getClass();
                        int iW = p078fc.b.w(Integer.parseInt(attribute));
                        int iIntValue = pair != null ? ((Integer) pair.first).intValue() : -1;
                        int iIntValue2 = pair != null ? ((Integer) pair.second).intValue() : -1;
                        p276x2.c cVarW = p276x2.b.w(qVarC);
                        try {
                            gVar = new Z2.g(cVarW);
                            cVarW.close();
                            gVar.f6488b = Q2.b.f4175a;
                            gVar.c = iW;
                            gVar.f6490e = iIntValue;
                            gVar.f6491f = iIntValue2;
                        } catch (Throwable th) {
                            p276x2.b.m(cVarW);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        ((androidx.core.util.e) p095h3.b.f30781a.getValue()).release(byteBufferAllocate);
                        throw th2;
                    }
                } catch (IOException e10) {
                    p242t2.g.h(e10);
                    throw null;
                }
            } catch (Throwable th3) {
                rVar.close();
                throw th3;
            }
        }
        return gVar;
    }
}
