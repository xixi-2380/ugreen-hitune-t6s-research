package io.mimi.sdk.testflow.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class TestFlowInitializationFragment$initializeContent$2$2 extends FunctionReferenceImpl implements p051dc.a {
    public TestFlowInitializationFragment$initializeContent$2$2(Object obj) {
        super(0, obj, TestFlowInitializationFragment.class, "tryAgain", "tryAgain()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m621invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m621invoke() {
        TestFlowInitializationFragment testFlowInitializationFragment = (TestFlowInitializationFragment) this.receiver;
        y[] yVarArr = TestFlowInitializationFragment.f32078h;
        testFlowInitializationFragment.k().f1395d.setVisibility(8);
        ((e) testFlowInitializationFragment.f32079b.getValue()).i();
    }
}
