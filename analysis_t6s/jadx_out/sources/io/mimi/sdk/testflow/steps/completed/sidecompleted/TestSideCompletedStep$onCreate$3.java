package io.mimi.sdk.testflow.steps.completed.sidecompleted;

import io.mimi.hte.EarSideType;
import io.mimi.sdk.ux.flow.h;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class TestSideCompletedStep$onCreate$3 extends FunctionReferenceImpl implements p051dc.a {
    public TestSideCompletedStep$onCreate$3(Object obj) {
        super(0, obj, b.class, "dialogPositiveButtonClicked", "dialogPositiveButtonClicked()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m652invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m652invoke() {
        b bVar = (b) this.receiver;
        Ib.a aVar = bVar.f32245q;
        EarSideType earSideType = bVar.f32243o;
        aVar.b(1, earSideType);
        bVar.f32244p.remove(earSideType);
        bVar.d().j(h.c);
    }
}
