package io.mimi.sdk.testflow.steps.setup.phone;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/testflow/steps/setup/phone/c;", "Lio/mimi/sdk/ux/widget/BaseBottomSheetDialogFragment;", "<init>", "()V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32435d = true;

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment
    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getF32435d() {
        return this.f32435d;
    }

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment
    /* JADX INFO: renamed from: l */
    public final boolean getC() {
        return false;
    }

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        h.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        ViewGroup viewGroup2 = (ViewGroup) viewOnCreateView;
        View viewInflate = inflater.inflate(R.layout.mimi_do_not_disturb_explainer_bottomsheetdialog_fragment, viewGroup2, false);
        viewGroup2.addView(viewInflate);
        int i3 = R.id.closeBtn;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.closeBtn, viewInflate);
        if (imageView != null) {
            i3 = R.id.dialogContent;
            View viewT = p095h3.d.t(R.id.dialogContent, viewInflate);
            if (viewT != null) {
                i3 = R.id.dialogTitle;
                if (((TextView) p095h3.d.t(R.id.dialogTitle, viewInflate)) != null) {
                    imageView.setOnClickListener(new J7.b(this, 24));
                    return viewOnCreateView;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
