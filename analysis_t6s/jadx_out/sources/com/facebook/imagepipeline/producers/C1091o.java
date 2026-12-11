package com.facebook.imagepipeline.producers;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1091o extends r {
    public final X2.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final G1.d f20178l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1091o(C1094s c1094s, InterfaceC1088l consumer, V v3, X2.b bVar, G1.d progressiveJpegConfig, int i3) {
        super(c1094s, consumer, v3, i3);
        kotlin.jvm.internal.h.g(consumer, "consumer");
        kotlin.jvm.internal.h.g(progressiveJpegConfig, "progressiveJpegConfig");
        this.k = bVar;
        this.f20178l = progressiveJpegConfig;
        this.f20189i = 0;
    }

    @Override // com.facebook.imagepipeline.producers.r
    public final int n(Z2.g encodedImage) {
        kotlin.jvm.internal.h.g(encodedImage, "encodedImage");
        return this.k.f5639f;
    }

    @Override // com.facebook.imagepipeline.producers.r
    public final Z2.j o() {
        int i3 = this.k.f5638e;
        Object obj = this.f20178l.f2105b;
        boolean z10 = i3 >= 0;
        Z2.j jVar = new Z2.j();
        jVar.f6498a = i3;
        jVar.f6499b = z10;
        jVar.c = false;
        return jVar;
    }

    @Override // com.facebook.imagepipeline.producers.r
    public final synchronized boolean t(Z2.g gVar, int i3) {
        int iIntValue;
        if (gVar == null) {
            return false;
        }
        try {
            boolean zE = this.f20188h.e(gVar, i3);
            if (AbstractC1079c.b(i3) || AbstractC1079c.l(i3, 8)) {
                if (!AbstractC1079c.l(i3, 4) && Z2.g.B(gVar)) {
                    gVar.C();
                    if (gVar.f6488b == Q2.b.f4175a) {
                        if (!this.k.b(gVar)) {
                            return false;
                        }
                        int i10 = this.k.f5638e;
                        int i11 = this.f20189i;
                        if (i10 <= i11) {
                            return false;
                        }
                        Object obj = this.f20178l.f2105b;
                        List list = Collections.EMPTY_LIST;
                        if (list != null && !list.isEmpty()) {
                            int i12 = 0;
                            while (true) {
                                if (i12 >= list.size()) {
                                    iIntValue = Integer.MAX_VALUE;
                                    break;
                                }
                                if (((Integer) list.get(i12)).intValue() > i11) {
                                    iIntValue = ((Integer) list.get(i12)).intValue();
                                    break;
                                }
                                i12++;
                            }
                        } else {
                            iIntValue = i11 + 1;
                        }
                        if (i10 < iIntValue && !this.k.f5640g) {
                            return false;
                        }
                        this.f20189i = i10;
                    }
                }
            }
            return zE;
        } catch (Throwable th) {
            throw th;
        }
    }
}
