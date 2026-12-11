package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.MemoryLruHelper;
import com.bumptech.glide.load.resource.bitmap.w;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements g {
    public static final U1.a c = new U1.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19322b;

    public h() {
        this.f19321a = 0;
        this.f19322b = new HashMap();
    }

    @Override // com.bumptech.glide.load.data.g
    public void a() {
        switch (this.f19321a) {
            case 1:
            case 2:
                break;
            default:
                ((w) this.f19322b).c();
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.g
    public Object c() {
        switch (this.f19321a) {
            case 1:
                return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f19322b).rewind();
            case 2:
                return this.f19322b;
            default:
                w wVar = (w) this.f19322b;
                wVar.reset();
                return wVar;
        }
    }

    public ParcelFileDescriptor e() {
        return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f19322b).rewind();
    }

    public h(InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        this.f19321a = 3;
        w wVar = new w(inputStream, fVar);
        this.f19322b = wVar;
        wVar.mark(MemoryLruHelper.MAX_LRU_SIZE);
    }

    public h(ParcelFileDescriptor parcelFileDescriptor) {
        this.f19321a = 1;
        this.f19322b = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public h(Object obj) {
        this.f19321a = 2;
        this.f19322b = obj;
    }

    private final void b() {
    }

    private final void d() {
    }
}
