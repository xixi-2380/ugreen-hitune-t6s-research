package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r extends AbstractC1095t {
    public final V c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W f20185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T2.b f20186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F f20188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20189i;
    public final /* synthetic */ C1094s j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1094s c1094s, InterfaceC1088l consumer, V v3, int i3) {
        super(consumer);
        kotlin.jvm.internal.h.g(consumer, "consumer");
        this.j = c1094s;
        this.c = v3;
        this.f20184d = "ProgressiveDecoder";
        C1081e c1081e = (C1081e) v3;
        this.f20185e = c1081e.c;
        T2.b imageDecodeOptions = c1081e.f20151a.getImageDecodeOptions();
        kotlin.jvm.internal.h.f(imageDecodeOptions, "getImageDecodeOptions(...)");
        this.f20186f = imageDecodeOptions;
        this.f20188h = new F(c1094s.f20191b, new C1092p(this, c1094s, i3, 0));
        c1081e.a(new C1093q(this, 0));
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void d() {
        r(true);
        ((AbstractC1079c) this.f20198b).c();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void f(Throwable t3) {
        kotlin.jvm.internal.h.g(t3, "t");
        p(t3);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        Z2.g gVar = (Z2.g) obj;
        p058e3.a.s();
        boolean zA = AbstractC1079c.a(i3);
        V v3 = this.c;
        if (zA) {
            if (gVar == null) {
                C1081e c1081e = (C1081e) v3;
                kotlin.jvm.internal.h.b(c1081e.f20155f.get("cached_value_found"), Boolean.TRUE);
                c1081e.f20159l.f5128u.getClass();
                p(new ExceptionWithNoStacktrace("Encoded image is null."));
                return;
            }
            if (!gVar.w()) {
                p(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                return;
            }
        }
        if (t(gVar, i3)) {
            boolean zL = AbstractC1079c.l(i3, 4);
            if (zA || zL || ((C1081e) v3).f()) {
                this.f20188h.c();
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void j(float f10) {
        super.j(f10 * 0.99f);
    }

    public final ImmutableMap m(Z2.b bVar, long j, Z2.k kVar, boolean z10, String str, String str2, String str3, String str4) {
        HashMap map;
        Object obj;
        String string = null;
        if (!this.f20185e.e(this.c, "DecodeProducer")) {
            return null;
        }
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(((Z2.j) kVar).f6499b);
        String strValueOf3 = String.valueOf(z10);
        if (bVar != null && (map = ((Z2.a) bVar).f6477a) != null && (obj = map.get("non_fatal_decode_error")) != null) {
            string = obj.toString();
        }
        if (!(bVar instanceof Z2.c)) {
            String str5 = string;
            HashMap map2 = new HashMap(7);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            if (str5 != null) {
                map2.put("non_fatal_decode_error", str5);
            }
            return ImmutableMap.copyOf((Map) map2);
        }
        String str6 = string;
        Bitmap bitmap = ((Z2.e) ((Z2.c) bVar)).f6481e;
        kotlin.jvm.internal.h.f(bitmap, "getUnderlyingBitmap(...)");
        String str7 = bitmap.getWidth() + "x" + bitmap.getHeight();
        HashMap map3 = new HashMap(8);
        map3.put("bitmapSize", str7);
        map3.put("queueTime", strValueOf);
        map3.put("hasGoodQuality", strValueOf2);
        map3.put("isFinal", strValueOf3);
        map3.put("encodedImageSize", str2);
        map3.put("imageFormat", str);
        map3.put("requestedImageSize", str3);
        map3.put("sampleSize", str4);
        int byteCount = bitmap.getByteCount();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(byteCount);
        map3.put("byteCount", sb2.toString());
        if (str6 != null) {
            map3.put("non_fatal_decode_error", str6);
        }
        return ImmutableMap.copyOf((Map) map3);
    }

    public abstract int n(Z2.g gVar);

    public abstract Z2.j o();

    public final void p(Throwable th) {
        r(true);
        ((AbstractC1079c) this.f20198b).e(th);
    }

    public final void q(Z2.b bVar, int i3) {
        G1.d dVar = (G1.d) this.j.f20197i.f161b;
        p276x2.c cVar = null;
        if (bVar != null) {
            dVar.g();
            cVar = new p276x2.c(bVar, p276x2.b.f38361e, dVar, null, true);
        }
        try {
            r(AbstractC1079c.a(i3));
            ((AbstractC1079c) this.f20198b).g(i3, cVar);
        } finally {
            p276x2.b.m(cVar);
        }
    }

    public final void r(boolean z10) {
        Z2.g gVar;
        synchronized (this) {
            if (z10) {
                if (!this.f20187g) {
                    ((AbstractC1079c) this.f20198b).i(1.0f);
                    this.f20187g = true;
                    F f10 = this.f20188h;
                    synchronized (f10) {
                        gVar = f10.f20086e;
                        f10.f20086e = null;
                        f10.f20087f = 0;
                    }
                    Z2.g.c(gVar);
                }
            }
        }
    }

    public final void s(Z2.g gVar, Z2.b bVar, int i3) {
        V v3 = this.c;
        gVar.C();
        ((C1081e) v3).h(Integer.valueOf(gVar.f6490e), "encoded_width");
        V v8 = this.c;
        gVar.C();
        ((C1081e) v8).h(Integer.valueOf(gVar.f6491f), "encoded_height");
        ((C1081e) this.c).h(Integer.valueOf(gVar.n()), "encoded_size");
        V v10 = this.c;
        gVar.C();
        ((C1081e) v10).h(gVar.j, "image_color_space");
        if (bVar instanceof Z2.c) {
            Bitmap.Config config = ((Z2.e) ((Z2.c) bVar)).f6481e.getConfig();
            ((C1081e) this.c).h(String.valueOf(config), "bitmap_config");
        }
        if (bVar != null) {
            ((Z2.a) bVar).a(((C1081e) this.c).f20155f);
        }
        ((C1081e) this.c).h(Integer.valueOf(i3), "last_scan_num");
    }

    public abstract boolean t(Z2.g gVar, int i3);
}
