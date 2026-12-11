package io.mimi.sdk.testflow.steps.setup.absvol.greylist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0896t;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.util.e;
import io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.m;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/testflow/steps/setup/absvol/greylist/a;", "Lio/mimi/sdk/ux/widget/BaseBottomSheetDialogFragment;", "<init>", "()V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32340d = true;

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment
    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getF32340d() {
        return this.f32340d;
    }

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        h.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        inflater.inflate(R.layout.mimi_fragment_dialog_bottom_absvol_greylist_explainer, (ViewGroup) viewOnCreateView, true);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        super.onViewCreated(view, bundle);
        C0896t c0896t = new C0896t((ViewGroup) view, 1);
        if (!c0896t.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        View view2 = (View) c0896t.next();
        int i3 = R.id.closeBtn;
        ImageView imageView = (ImageView) d.t(R.id.closeBtn, view2);
        if (imageView != null) {
            i3 = R.id.dialogHeader;
            if (((LinearLayout) d.t(R.id.dialogHeader, view2)) != null) {
                i3 = R.id.dialogTitle;
                if (((TextView) d.t(R.id.dialogTitle, view2)) != null) {
                    i3 = R.id.explainerMessageTv;
                    if (((TextView) d.t(R.id.explainerMessageTv, view2)) != null) {
                        i3 = R.id.explainerTitleTv;
                        if (((TextView) d.t(R.id.explainerTitleTv, view2)) != null) {
                            Pattern pattern = e.f32615a;
                            e.c(imageView, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.absvol.greylist.GreylistExplainerBottomDialogFragment$onViewCreated$1$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m667invoke();
                                    return m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m667invoke() {
                                    this.this$0.dismiss();
                                }
                            });
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view2.getResources().getResourceName(i3)));
    }
}
