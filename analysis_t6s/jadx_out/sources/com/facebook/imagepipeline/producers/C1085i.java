package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1085i extends AbstractC1095t {
    public final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.a f20171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f20173f;

    public C1085i(InterfaceC1088l interfaceC1088l, com.facebook.imagepipeline.cache.a aVar, com.facebook.imagepipeline.cache.j jVar, boolean z10) {
        super(interfaceC1088l);
        this.f20171d = aVar;
        this.f20173f = jVar;
        this.f20172e = z10;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c2 A[Catch: all -> 0x00ae, TRY_LEAVE, TryCatch #3 {all -> 0x00ae, blocks: (B:25:0x004e, B:29:0x005c, B:31:0x0066, B:33:0x0074, B:37:0x007e, B:44:0x00aa, B:49:0x00b5, B:51:0x00ba, B:52:0x00bd, B:53:0x00be, B:55:0x00c2, B:63:0x00db, B:65:0x00e0, B:66:0x00e3, B:57:0x00c8, B:62:0x00d6, B:39:0x0084, B:41:0x009f, B:48:0x00b0), top: B:75:0x004e, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        p276x2.b bVarB;
        p276x2.b bVar;
        switch (this.c) {
            case 0:
                p276x2.b bVar2 = (p276x2.b) obj;
                com.facebook.imagepipeline.cache.j jVar = ((C1086j) this.f20173f).f20175b;
                try {
                    p058e3.a.s();
                    boolean zA = AbstractC1079c.a(i3);
                    InterfaceC1088l interfaceC1088l = this.f20198b;
                    if (bVar2 != null) {
                        if (AbstractC1079c.l(i3, 8)) {
                            ((AbstractC1079c) interfaceC1088l).g(i3, bVar2);
                        } else {
                            com.facebook.imagepipeline.cache.a aVar = this.f20171d;
                            if (zA || (bVar = jVar.get(aVar)) == null) {
                                bVarB = this.f20172e ? jVar.b(aVar, bVar2) : null;
                                if (zA) {
                                    try {
                                        ((AbstractC1079c) interfaceC1088l).i(1.0f);
                                    } catch (Throwable th) {
                                        p276x2.b.m(bVarB);
                                        throw th;
                                    }
                                }
                                if (bVarB != null) {
                                    bVar2 = bVarB;
                                }
                                ((AbstractC1079c) interfaceC1088l).g(i3, bVar2);
                                p276x2.b.m(bVarB);
                            } else {
                                try {
                                    Z2.k kVarU = ((Z2.b) bVar2.n()).U();
                                    Z2.k kVarU2 = ((Z2.b) bVar.n()).U();
                                    if (((Z2.j) kVarU2).c || ((Z2.j) kVarU2).f6498a >= ((Z2.j) kVarU).f6498a) {
                                        ((AbstractC1079c) interfaceC1088l).g(i3, bVar);
                                        bVar.close();
                                    } else {
                                        bVar.close();
                                        if (this.f20172e) {
                                        }
                                        if (zA) {
                                            ((AbstractC1079c) interfaceC1088l).i(1.0f);
                                        }
                                        if (bVarB != null) {
                                            bVar2 = bVarB;
                                        }
                                        ((AbstractC1079c) interfaceC1088l).g(i3, bVar2);
                                        p276x2.b.m(bVarB);
                                    }
                                } catch (Throwable th2) {
                                    bVar.close();
                                    throw th2;
                                }
                            }
                        }
                    } else if (zA) {
                        ((AbstractC1079c) interfaceC1088l).g(i3, null);
                    }
                    p058e3.a.s();
                    return;
                } catch (Throwable th3) {
                    p058e3.a.s();
                    throw th3;
                }
            default:
                p276x2.b bVar3 = (p276x2.b) obj;
                InterfaceC1088l interfaceC1088l2 = this.f20198b;
                if (bVar3 == null) {
                    if (AbstractC1079c.a(i3)) {
                        ((AbstractC1079c) interfaceC1088l2).g(i3, null);
                        return;
                    }
                    return;
                } else {
                    if (AbstractC1079c.b(i3)) {
                        return;
                    }
                    p276x2.b bVarB2 = this.f20172e ? ((com.facebook.imagepipeline.cache.j) this.f20173f).b(this.f20171d, bVar3) : null;
                    try {
                        ((AbstractC1079c) interfaceC1088l2).i(1.0f);
                        if (bVarB2 != null) {
                            bVar3 = bVarB2;
                        }
                        ((AbstractC1079c) interfaceC1088l2).g(i3, bVar3);
                        return;
                    } finally {
                        p276x2.b.m(bVarB2);
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1085i(C1086j c1086j, InterfaceC1088l interfaceC1088l, com.facebook.imagepipeline.cache.a aVar, boolean z10) {
        super(interfaceC1088l);
        this.f20173f = c1086j;
        this.f20171d = aVar;
        this.f20172e = z10;
    }
}
