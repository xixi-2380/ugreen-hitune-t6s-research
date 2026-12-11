package io.mimi.sdk.authflow.fragment.connectdevice;

import androidx.fragment.app.H;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class ScanExplanationFragment$onViewCreated$1$1$1 extends FunctionReferenceImpl implements p051dc.a {
    public ScanExplanationFragment$onViewCreated$1$1$1(Object obj) {
        super(0, obj, ScanExplanationFragment.class, "close", "close()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m540invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m540invoke() {
        ScanExplanationFragment scanExplanationFragment = (ScanExplanationFragment) this.receiver;
        p192p2.c cVar = ScanExplanationFragment.c;
        H parentFragment = scanExplanationFragment.getParentFragment();
        kotlin.jvm.internal.h.e(parentFragment, "null cannot be cast to non-null type io.mimi.sdk.authflow.fragment.ConnectDeviceDialogFragment");
        ((io.mimi.sdk.authflow.fragment.a) parentFragment).dismissAllowingStateLoss();
    }
}
