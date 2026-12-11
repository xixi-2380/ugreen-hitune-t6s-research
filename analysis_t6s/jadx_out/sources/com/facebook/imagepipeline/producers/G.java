package com.facebook.imagepipeline.producers;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class G extends M {
    public final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20091d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Executor executor, X1.b pooledByteBufferFactory, AssetManager assetManager) {
        super(executor, pooledByteBufferFactory);
        kotlin.jvm.internal.h.g(executor, "executor");
        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
        kotlin.jvm.internal.h.g(assetManager, "assetManager");
        this.f20091d = assetManager;
    }

    @Override // com.facebook.imagepipeline.producers.M
    public final Z2.g d(com.facebook.imagepipeline.request.b imageRequest) throws IOException {
        int length;
        int length2;
        switch (this.c) {
            case 0:
                kotlin.jvm.internal.h.g(imageRequest, "imageRequest");
                AssetManager assetManager = (AssetManager) this.f20091d;
                String path = imageRequest.getSourceUri().getPath();
                kotlin.jvm.internal.h.d(path);
                String strSubstring = path.substring(1);
                kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                InputStream inputStreamOpen = assetManager.open(strSubstring, 2);
                AssetFileDescriptor assetFileDescriptorOpenFd = null;
                try {
                    String path2 = imageRequest.getSourceUri().getPath();
                    kotlin.jvm.internal.h.d(path2);
                    String strSubstring2 = path2.substring(1);
                    kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
                    assetFileDescriptorOpenFd = assetManager.openFd(strSubstring2);
                    length = (int) assetFileDescriptorOpenFd.getLength();
                    try {
                        assetFileDescriptorOpenFd.close();
                        break;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                            break;
                        } catch (IOException unused3) {
                        }
                    }
                    length = -1;
                } catch (Throwable th) {
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                            break;
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
                return c(inputStreamOpen, length);
            default:
                kotlin.jvm.internal.h.g(imageRequest, "imageRequest");
                Resources resources = (Resources) this.f20091d;
                InputStream inputStreamOpenRawResource = resources.openRawResource(p192p2.c.e(imageRequest));
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = null;
                try {
                    assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(p192p2.c.e(imageRequest));
                    length2 = (int) assetFileDescriptorOpenRawResourceFd.getLength();
                    try {
                        assetFileDescriptorOpenRawResourceFd.close();
                        break;
                    } catch (IOException unused5) {
                    }
                } catch (Resources.NotFoundException unused6) {
                    if (assetFileDescriptorOpenRawResourceFd != null) {
                        try {
                            assetFileDescriptorOpenRawResourceFd.close();
                            break;
                        } catch (IOException unused7) {
                        }
                    }
                    length2 = -1;
                } catch (Throwable th2) {
                    if (assetFileDescriptorOpenRawResourceFd != null) {
                        try {
                            assetFileDescriptorOpenRawResourceFd.close();
                            break;
                        } catch (IOException unused8) {
                        }
                    }
                    throw th2;
                }
                return c(inputStreamOpenRawResource, length2);
        }
    }

    @Override // com.facebook.imagepipeline.producers.M
    public final String e() {
        switch (this.c) {
            case 0:
                return "LocalAssetFetchProducer";
            default:
                return "LocalResourceFetchProducer";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Executor executor, X1.b pooledByteBufferFactory, Resources resources) {
        super(executor, pooledByteBufferFactory);
        kotlin.jvm.internal.h.g(executor, "executor");
        kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
        kotlin.jvm.internal.h.g(resources, "resources");
        this.f20091d = resources;
    }
}
