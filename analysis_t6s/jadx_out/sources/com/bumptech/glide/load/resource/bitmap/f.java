package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements N1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19525b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f19524a = i3;
        this.f19525b = obj;
    }

    @Override // N1.h
    public final com.bumptech.glide.load.engine.A a(Object obj, int i3, int i10, N1.g gVar) {
        switch (this.f19524a) {
            case 0:
                o oVar = (o) this.f19525b;
                return oVar.a(new com.google.common.reflect.x(16, (ByteBuffer) obj, oVar.f19548d, oVar.c), i3, i10, gVar, o.k);
            case 1:
                o oVar2 = (o) this.f19525b;
                return oVar2.a(new com.google.common.reflect.x((ParcelFileDescriptor) obj, oVar2.f19548d, oVar2.c), i3, i10, gVar, o.k);
            default:
                return C1042d.b(((M1.d) obj).b(), (com.bumptech.glide.load.engine.bitmap_recycle.a) this.f19525b);
        }
    }

    @Override // N1.h
    public final boolean b(Object obj, N1.g gVar) {
        switch (this.f19524a) {
            case 0:
                ((o) this.f19525b).getClass();
                return true;
            case 1:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
            default:
                return true;
        }
    }
}
