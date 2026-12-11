package com.bumptech.glide.load.resource.bitmap;

import android.graphics.ImageDecoder;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements N1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V1.b f19527b;

    public g(int i3) {
        this.f19526a = i3;
        switch (i3) {
            case 1:
                this.f19527b = new V1.b();
                break;
            default:
                this.f19527b = new V1.b();
                break;
        }
    }

    @Override // N1.h
    public final com.bumptech.glide.load.engine.A a(Object obj, int i3, int i10, N1.g gVar) {
        switch (this.f19526a) {
            case 0:
                return this.f19527b.c(ImageDecoder.createSource((ByteBuffer) obj), i3, i10, gVar);
            default:
                return this.f19527b.c(ImageDecoder.createSource(p071f2.a.b((InputStream) obj)), i3, i10, gVar);
        }
    }

    @Override // N1.h
    public final /* bridge */ /* synthetic */ boolean b(Object obj, N1.g gVar) {
        switch (this.f19526a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }
}
