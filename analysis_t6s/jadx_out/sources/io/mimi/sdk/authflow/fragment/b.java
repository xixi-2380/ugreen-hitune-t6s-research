package io.mimi.sdk.authflow.fragment;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import io.mimi.sdk.ux.flow.e;
import io.mimi.sdk.ux.flow.f;
import io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/authflow/fragment/b;", "Lio/mimi/sdk/ux/widget/BaseBottomSheetDialogFragment;", "<init>", "()V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class b extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p082g1.a f31186d = new p082g1.a(this, 4);

    public abstract io.mimi.sdk.ux.flow.d m();

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onSaveInstanceState(Bundle outState) {
        h.g(outState, "outState");
        super.onSaveInstanceState(outState);
        HashMap map = f.f32573b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (h.b(((WeakReference) entry.getValue()).get(), this)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        e eVar = (e) s.B0(linkedHashMap.keySet());
        HashMap map2 = f.f32572a;
        outState.putString("coordinator_id", (String) eVar.c.getValue());
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        HashMap map = f.f32573b;
        Application application = requireActivity().getApplication();
        h.f(application, "fragment.requireActivity().application");
        e eVarB = f.b(this, bundle, map, application);
        this.f32616b = new FlowedBottomSheetDialogFragment$onViewCreated$1(eVarB);
        io.mimi.sdk.ux.flow.d dVarM = m();
        boolean zIsEmpty = eVarB.f32570b.f32587a.isEmpty();
        p082g1.a aVar = this.f31186d;
        if (zIsEmpty) {
            eVarB.n(dVarM, aVar);
        } else {
            eVarB.f32571d = aVar;
        }
    }
}
