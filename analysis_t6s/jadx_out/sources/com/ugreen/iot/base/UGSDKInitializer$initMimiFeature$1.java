package com.ugreen.iot.base;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class UGSDKInitializer$initMimiFeature$1 extends FunctionReferenceImpl implements p051dc.a {
    public UGSDKInitializer$initMimiFeature$1(Object obj) {
        super(0, obj, com.ugreen.iot.utils.r.class, "audioFocusLostNotify", "audioFocusLostNotify()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m489invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m489invoke() {
        com.ugreen.rnmodule.ear.controller.n nVar;
        ((com.ugreen.iot.utils.r) this.receiver).getClass();
        if (com.th3rdwave.safeareacontext.g.f26798e == null) {
            com.th3rdwave.safeareacontext.g.f26798e = new He.d();
        }
        He.d dVar = com.th3rdwave.safeareacontext.g.f26798e;
        if (dVar == null || (nVar = (com.ugreen.rnmodule.ear.controller.n) dVar.f2555e) == null) {
            return;
        }
        nVar.invoke();
    }
}
