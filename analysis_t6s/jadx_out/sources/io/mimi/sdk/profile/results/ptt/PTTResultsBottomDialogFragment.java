package io.mimi.sdk.profile.results.ptt;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.squareup.moshi.z;
import com.ugreen.iot.R;
import com.ugreen.unisdk.h6magic.custom.ota.e;
import io.mimi.sdk.core.j;
import io.mimi.sdk.core.model.tests.MimiTestResult;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.profile.k;
import io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment;
import io.mimi.sdk.profile.results.model.TestResultIssueUiData;
import io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/results/ptt/PTTResultsBottomDialogFragment;", "Lio/mimi/sdk/ux/widget/BaseBottomSheetDialogFragment;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PTTResultsBottomDialogFragment extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p051dc.a f31980d = new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment$onDismissFun$1
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m606invoke() {
        }

        @Override // p051dc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m606invoke();
            return m.f33901a;
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I2.b f31981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Eb.b f31982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f31983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31984h;

    public PTTResultsBottomDialogFragment() {
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment$mimiSharedProfileViewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                return k.f31783g;
            }
        };
        final p051dc.a aVar2 = null;
        this.f31981e = new I2.b(kotlin.jvm.internal.k.f33897a.b(k.class), new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, aVar == null ? new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        } : aVar, new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? AbstractC1141j.c(this, "requireActivity().defaultViewModelCreationExtras") : cVar;
            }
        });
        z zVar = j.f31635a;
        this.f31983g = new b(new e(zVar.a(MimiTestResults.MimiPTTTestResult.class), 12), new p082g1.a(zVar.a(MimiTestResults.MimiPTTTestResult.class), 7));
        this.f31984h = true;
    }

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment
    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getF32340d() {
        return this.f31984h;
    }

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        h.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        inflater.inflate(R.layout.mimi_fragment_dialog_bottom_ptt_results, (ViewGroup) viewOnCreateView, true);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        h.g(dialog, "dialog");
        this.f31980d.invoke();
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        if (!isRemoving()) {
            Eb.b bVar = this.f31982f;
            if (bVar == null) {
                h.n("binding");
                throw null;
            }
            ((PTTResultsView) bVar.f1359d).f31986b.f36389i.c();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        MimiTestResults.MimiPTTTestResult mimiPTTTestResult;
        h.g(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) view;
        if (!(viewGroup.getChildCount() > 0)) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = R.id.closeBtn;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.closeBtn, childAt);
        if (imageView != null) {
            i3 = R.id.dialogTitle;
            TextView textView = (TextView) p095h3.d.t(R.id.dialogTitle, childAt);
            if (textView != null) {
                i3 = R.id.pttResultsView;
                PTTResultsView pTTResultsView = (PTTResultsView) p095h3.d.t(R.id.pttResultsView, childAt);
                if (pTTResultsView != null) {
                    Eb.b bVar = new Eb.b((LinearLayout) childAt, imageView, textView, pTTResultsView);
                    Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
                    io.mimi.sdk.ux.util.e.c(imageView, new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment$onViewCreated$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m607invoke();
                            return m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m607invoke() {
                            this.this$0.dismiss();
                        }
                    });
                    Bundle bundleRequireArguments = requireArguments();
                    h.f(bundleRequireArguments, "requireArguments()");
                    b bVar2 = this.f31983g;
                    bVar2.getClass();
                    String string = bundleRequireArguments.getString("extra_ptt_test_results");
                    if (string == null || (mimiPTTTestResult = (MimiTestResults.MimiPTTTestResult) ((MimiTestResult) ((com.squareup.moshi.k) bVar2.f32001b.f30455b).b(string))) == null) {
                        throw new IllegalStateException("No valid PTT JSON in bundle: " + bundleRequireArguments + " for key: extra_ptt_test_results");
                    }
                    pTTResultsView.setPttResult(mimiPTTTestResult);
                    pTTResultsView.setTestAgainRequestDispatcher$libprofile_release(new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment$onViewCreated$1$2
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m608invoke();
                            return m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m608invoke() {
                            ((k) this.this$0.f31981e.getValue()).i();
                        }
                    });
                    pTTResultsView.setOnTestIssuesClicked$libprofile_release(new Function1() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment$onViewCreated$1$3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((p258ub.a) obj);
                            return m.f33901a;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Serializable, java.lang.Object[]] */
                        public final void invoke(p258ub.a it) {
                            h.g(it, "it");
                            PTTResultsBottomDialogFragment pTTResultsBottomDialogFragment = this.this$0;
                            pTTResultsBottomDialogFragment.getClass();
                            List issues = p258ub.b.a(it);
                            h.g(issues, "issues");
                            TestResultIssuesDialogFragment testResultIssuesDialogFragment = new TestResultIssuesDialogFragment();
                            Bundle bundle2 = new Bundle();
                            bundle2.putSerializable("issues", issues.toArray(new TestResultIssueUiData[0]));
                            testResultIssuesDialogFragment.setArguments(bundle2);
                            testResultIssuesDialogFragment.show(pTTResultsBottomDialogFragment.getParentFragmentManager(), "io.mimi.sdk.profile.personalized.TEST_ISSUES_DIALOG");
                        }
                    });
                    this.f31982f = bVar;
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(childAt.getResources().getResourceName(i3)));
    }
}
