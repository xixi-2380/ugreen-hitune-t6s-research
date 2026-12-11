package com.ugreen.mimi.api;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DefaultMimiFeatureFacade$gateway$1 extends FunctionReferenceImpl implements p051dc.a {
    public DefaultMimiFeatureFacade$gateway$1(Object obj) {
        super(0, obj, f.class, "requestExclusiveAudio", "requestExclusiveAudio$mimi_release()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m503invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m503invoke() {
        m mVar;
        ((f) this.receiver).getClass();
        try {
            p051dc.a aVar = f.c;
            if (aVar != null) {
                aVar.invoke();
                mVar = m.f33901a;
            } else {
                mVar = null;
            }
            Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            Result.m708constructorimpl(kotlin.f.a(th));
        }
    }
}
