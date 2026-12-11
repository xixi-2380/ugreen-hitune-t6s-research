package io.mimi.sdk.authflow.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import com.ugreen.iot.R;
import io.mimi.sdk.authflow.fragment.connectdevice.ScanExplanationFragment;
import io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/authflow/fragment/a;", "Lio/mimi/sdk/ux/widget/BaseBottomSheetDialogFragment;", "<init>", "()V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends BaseBottomSheetDialogFragment {
    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        super.onViewCreated(view, bundle);
        if (getChildFragmentManager().c.f().isEmpty()) {
            ScanExplanationFragment.c.getClass();
            ScanExplanationFragment scanExplanationFragment = new ScanExplanationFragment();
            AbstractC0924k0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            C0903a c0903a = new C0903a(childFragmentManager);
            c0903a.e(R.id.frameContainer, scanExplanationFragment, null);
            c0903a.i();
        }
    }
}
