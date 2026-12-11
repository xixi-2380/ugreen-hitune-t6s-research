package io.mimi.sdk.authflow.fragment.connectdevice;

import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import androidx.p011lifecycle.C;
import kotlin.Metadata;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/authflow/fragment/connectdevice/p;", "Landroidx/fragment/app/w;", "<init>", "()V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class p extends DialogInterfaceOnCancelListenerC0938w {
    public p() {
        setCancelable(true);
    }

    public final o k() {
        C parentFragment = getParentFragment();
        kotlin.jvm.internal.h.e(parentFragment, "null cannot be cast to non-null type io.mimi.sdk.authflow.fragment.connectdevice.ScanDialogCallback");
        return (o) parentFragment;
    }

    public final void l() {
        ((ScanCodeFragment) k()).l().f31225q = false;
        ScanCodeFragment scanCodeFragment = (ScanCodeFragment) k();
        Na.c cVar = (Na.c) scanCodeFragment.l().f31218h.f26121b;
        cVar.getClass();
        d dVar = new d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J()));
        io.mimi.sdk.core.internal.analytics.d dVar2 = (io.mimi.sdk.core.internal.analytics.d) cVar.f3825a;
        dVar2.getClass();
        dVar2.a(dVar, dVar.a());
        scanCodeFragment.k().k.a(scanCodeFragment);
    }
}
