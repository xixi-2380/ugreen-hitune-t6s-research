package com.facebook.imagepipeline.producers;

import com.facebook.common.internal.ImmutableMap;
import com.facebook.hermes.intl.Constants;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1086j implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.j f20175b;
    public final com.facebook.imagepipeline.cache.g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U f20176d;

    public /* synthetic */ C1086j(com.bumptech.glide.load.resource.bitmap.y yVar, com.facebook.imagepipeline.cache.g gVar, U u3, int i3) {
        this.f20174a = i3;
        this.f20175b = yVar;
        this.c = gVar;
        this.f20176d = u3;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0186 A[Catch: all -> 0x011b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x011b, blocks: (B:47:0x00e8, B:49:0x0114, B:56:0x0125, B:58:0x0145, B:60:0x0153, B:62:0x015b, B:63:0x0177, B:66:0x0186, B:69:0x0199, B:71:0x01a7, B:73:0x01ad, B:74:0x01c7, B:76:0x01e3, B:77:0x01e7), top: B:86:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0199 A[Catch: all -> 0x011b, TRY_ENTER, TryCatch #3 {all -> 0x011b, blocks: (B:47:0x00e8, B:49:0x0114, B:56:0x0125, B:58:0x0145, B:60:0x0153, B:62:0x015b, B:63:0x0177, B:66:0x0186, B:69:0x0199, B:71:0x01a7, B:73:0x01ad, B:74:0x01c7, B:76:0x01e3, B:77:0x01e7), top: B:86:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a7 A[Catch: all -> 0x011b, TryCatch #3 {all -> 0x011b, blocks: (B:47:0x00e8, B:49:0x0114, B:56:0x0125, B:58:0x0145, B:60:0x0153, B:62:0x015b, B:63:0x0177, B:66:0x0186, B:69:0x0199, B:71:0x01a7, B:73:0x01ad, B:74:0x01c7, B:76:0x01e3, B:77:0x01e7), top: B:86:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c7 A[Catch: all -> 0x011b, TryCatch #3 {all -> 0x011b, blocks: (B:47:0x00e8, B:49:0x0114, B:56:0x0125, B:58:0x0145, B:60:0x0153, B:62:0x015b, B:63:0x0177, B:66:0x0186, B:69:0x0199, B:71:0x01a7, B:73:0x01ad, B:74:0x01c7, B:76:0x01e3, B:77:0x01e7), top: B:86:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e3 A[Catch: all -> 0x011b, TryCatch #3 {all -> 0x011b, blocks: (B:47:0x00e8, B:49:0x0114, B:56:0x0125, B:58:0x0145, B:60:0x0153, B:62:0x015b, B:63:0x0177, B:66:0x0186, B:69:0x0199, B:71:0x01a7, B:73:0x01ad, B:74:0x01c7, B:76:0x01e3, B:77:0x01e7), top: B:86:0x00e8 }] */
    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l interfaceC1088l, V v3) {
        Map mapOf;
        switch (this.f20174a) {
            case 0:
                try {
                    p058e3.a.s();
                    W w = ((C1081e) v3).c;
                    w.c(v3, d());
                    com.facebook.imagepipeline.cache.a aVarH = this.c.h(((C1081e) v3).f20151a, ((C1081e) v3).f20153d);
                    p276x2.b bVar = ((C1081e) v3).f20151a.isCacheEnabled(1) ? this.f20175b.get(aVarH) : null;
                    if (bVar != null) {
                        ((C1081e) v3).i(((Z2.h) bVar.n()).getExtras());
                        boolean z10 = ((Z2.j) ((Z2.b) bVar.n()).U()).c;
                        if (z10) {
                            w.i(v3, d(), w.e(v3, d()) ? ImmutableMap.of("cached_value_found", "true") : null);
                            w.b(v3, d(), true);
                            ((C1081e) v3).j("memory_bitmap", c());
                            ((AbstractC1079c) interfaceC1088l).i(1.0f);
                        }
                        ((AbstractC1079c) interfaceC1088l).g(z10 ? 1 : 0, bVar);
                        bVar.close();
                        if (!z10) {
                            if (((C1081e) v3).f20154e.getValue() >= ImageRequest$RequestLevel.BITMAP_MEMORY_CACHE.getValue()) {
                                String strD = d();
                                if (w.e(v3, d())) {
                                    mapOf = ImmutableMap.of("cached_value_found", Constants.CASEFIRST_FALSE);
                                } else {
                                    mapOf = null;
                                }
                                w.i(v3, strD, mapOf);
                                w.b(v3, d(), false);
                                ((C1081e) v3).j("memory_bitmap", c());
                                ((AbstractC1079c) interfaceC1088l).g(1, null);
                            } else {
                                InterfaceC1088l interfaceC1088lE = e(interfaceC1088l, aVarH, ((C1081e) v3).f20151a.isCacheEnabled(2));
                                w.i(v3, d(), w.e(v3, d()) ? ImmutableMap.of("cached_value_found", Constants.CASEFIRST_FALSE) : null);
                                p058e3.a.s();
                                this.f20176d.b(interfaceC1088lE, v3);
                                p058e3.a.s();
                            }
                        }
                    } else if (((C1081e) v3).f20154e.getValue() >= ImageRequest$RequestLevel.BITMAP_MEMORY_CACHE.getValue()) {
                        String strD2 = d();
                        if (w.e(v3, d())) {
                            mapOf = ImmutableMap.of("cached_value_found", Constants.CASEFIRST_FALSE);
                        } else {
                            mapOf = null;
                        }
                        w.i(v3, strD2, mapOf);
                        w.b(v3, d(), false);
                        ((C1081e) v3).j("memory_bitmap", c());
                        ((AbstractC1079c) interfaceC1088l).g(1, null);
                    } else {
                        InterfaceC1088l interfaceC1088lE2 = e(interfaceC1088l, aVarH, ((C1081e) v3).f20151a.isCacheEnabled(2));
                        w.i(v3, d(), w.e(v3, d()) ? ImmutableMap.of("cached_value_found", Constants.CASEFIRST_FALSE) : null);
                        p058e3.a.s();
                        this.f20176d.b(interfaceC1088lE2, v3);
                        p058e3.a.s();
                    }
                    return;
                } finally {
                    p058e3.a.s();
                }
            default:
                try {
                    p058e3.a.s();
                    W w3 = ((C1081e) v3).c;
                    w3.c(v3, "EncodedMemoryCacheProducer");
                    p192p2.e eVarI = this.c.i(((C1081e) v3).f20151a, ((C1081e) v3).f20153d);
                    boolean zIsCacheEnabled = ((C1081e) v3).f20151a.isCacheEnabled(4);
                    com.facebook.imagepipeline.cache.j jVar = this.f20175b;
                    p276x2.b bVar2 = zIsCacheEnabled ? jVar.get(eVarI) : null;
                    try {
                        if (bVar2 != null) {
                            Z2.g gVar = new Z2.g(bVar2);
                            try {
                                w3.i(v3, "EncodedMemoryCacheProducer", w3.e(v3, "EncodedMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", "true") : null);
                                w3.b(v3, "EncodedMemoryCacheProducer", true);
                                ((C1081e) v3).j("memory_encoded", "default");
                                AbstractC1079c abstractC1079c = (AbstractC1079c) interfaceC1088l;
                                abstractC1079c.i(1.0f);
                                abstractC1079c.g(1, gVar);
                                gVar.close();
                                bVar2.close();
                            } catch (Throwable th) {
                                gVar.close();
                                throw th;
                            }
                        } else {
                            if (((C1081e) v3).f20154e.getValue() >= ImageRequest$RequestLevel.ENCODED_MEMORY_CACHE.getValue()) {
                                w3.i(v3, "EncodedMemoryCacheProducer", w3.e(v3, "EncodedMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", Constants.CASEFIRST_FALSE) : null);
                                w3.b(v3, "EncodedMemoryCacheProducer", false);
                                ((C1081e) v3).j("memory_encoded", "nil-result");
                                ((AbstractC1079c) interfaceC1088l).g(1, null);
                            } else {
                                boolean zIsCacheEnabled2 = ((C1081e) v3).f20151a.isCacheEnabled(8);
                                ((C1081e) v3).f20159l.f5128u.getClass();
                                C1099x c1099x = new C1099x(interfaceC1088l, jVar, eVarI, zIsCacheEnabled2);
                                w3.i(v3, "EncodedMemoryCacheProducer", w3.e(v3, "EncodedMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", Constants.CASEFIRST_FALSE) : null);
                                this.f20176d.b(c1099x, v3);
                            }
                            p276x2.b.m(bVar2);
                        }
                        p058e3.a.s();
                        return;
                    } catch (Throwable th2) {
                        p276x2.b.m(bVar2);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    p058e3.a.s();
                    throw th3;
                }
        }
    }

    public String c() {
        return "pipe_bg";
    }

    public String d() {
        return "BitmapMemoryCacheProducer";
    }

    public InterfaceC1088l e(InterfaceC1088l interfaceC1088l, com.facebook.imagepipeline.cache.a aVar, boolean z10) {
        return new C1085i(this, interfaceC1088l, aVar, z10);
    }
}
