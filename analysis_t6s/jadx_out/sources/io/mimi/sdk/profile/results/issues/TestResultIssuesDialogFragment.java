package io.mimi.sdk.profile.results.issues;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.o;
import io.mimi.sdk.profile.results.model.TestResultIssueUiData;
import io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/results/issues/TestResultIssuesDialogFragment;", "Lio/mimi/sdk/ux/widget/BaseBottomSheetDialogFragment;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TestResultIssuesDialogFragment extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I2.b f31936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I2.b f31937e;

    public TestResultIssuesDialogFragment() {
        l lVar = k.f33897a;
        final p051dc.a aVar = null;
        this.f31936d = new I2.b(lVar.b(io.mimi.sdk.ux.flow.l.class), new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? AbstractC1141j.c(this, "requireActivity().defaultViewModelCreationExtras") : cVar;
            }
        });
        final p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar2.invoke();
            }
        });
        this.f31937e = new I2.b(lVar.b(f.class), new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                k0 defaultViewModelProviderFactory;
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                if (interfaceC0956n == null || (defaultViewModelProviderFactory = interfaceC0956n.getDefaultViewModelProviderFactory()) == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                h.f(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar;
                if (aVar3 != null && (cVar = (C0.c) aVar3.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                C0.c defaultViewModelCreationExtras = interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? C0.a.f521b : defaultViewModelCreationExtras;
            }
        });
    }

    public final f m() {
        return (f) this.f31937e.getValue();
    }

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        h.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        inflater.inflate(R.layout.mimi_fragment_dialog_test_issues, (ViewGroup) viewOnCreateView, true);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        super.onPause();
        Na.a aVar = m().c;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f3822a).a(new p295yb.b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        f fVarM = m();
        List list = fVarM.f31944e;
        int i3 = 0;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((TestResultIssueUiData) it.next()).getIsError() && (i3 = i3 + 1) < 0) {
                    t.f0();
                    throw null;
                }
            }
        }
        int size = fVarM.f31944e.size() - i3;
        Db.k0 k0Var = fVarM.f31942b;
        k0Var.getClass();
        p295yb.a aVar = new p295yb.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.O(new Pair("warnings", Integer.valueOf(size)), new Pair("errors", Integer.valueOf(i3)))));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) k0Var.f1021a;
        dVar.getClass();
        dVar.a(aVar, aVar.c);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        Object serializable = requireArguments().getSerializable("issues");
        h.e(serializable, "null cannot be cast to non-null type kotlin.Array<io.mimi.sdk.profile.results.model.TestResultIssueUiData>");
        List resultIssues = p.Q0((TestResultIssueUiData[]) serializable);
        View viewFindViewById = view.findViewById(R.id.testIssuesContentRoot);
        int i3 = R.id.actionBtn;
        Button button = (Button) p095h3.d.t(R.id.actionBtn, viewFindViewById);
        if (button != null) {
            i3 = R.id.issuesCountTv;
            TextView textView = (TextView) p095h3.d.t(R.id.issuesCountTv, viewFindViewById);
            if (textView != null) {
                i3 = R.id.recyclerView;
                RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.recyclerView, viewFindViewById);
                if (recyclerView != null) {
                    p186ob.c cVar = new p186ob.c((LinearLayout) viewFindViewById, button, textView, recyclerView);
                    f fVarM = m();
                    h.g(resultIssues, "resultIssues");
                    D.A(A.j(fVarM), null, null, new TestResultIssuesDialogViewModel$initialize$1(fVarM, resultIssues, null), 3);
                    textView.setText(getResources().getQuantityString(R.plurals.mimi_result_issues_bulletin_subtitle_format, m().f31944e.size(), Integer.valueOf(m().f31944e.size())));
                    if (!m().f31944e.isEmpty()) {
                        recyclerView.setAdapter(new b(m().f31944e));
                        recyclerView.smoothScrollToPosition(0);
                    }
                    io.mimi.sdk.ux.widget.adapter.b.b(recyclerView);
                    Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
                    o.d(this, lifecycle$State, new TestResultIssuesDialogFragment$onViewCreated$1$2(this, cVar, null));
                    Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
                    io.mimi.sdk.ux.util.e.b(button, io.mimi.sdk.profile.l.f31788a, new p051dc.a() { // from class: io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$onViewCreated$1$3
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Object invoke() {
                            f fVarM2 = this.this$0.m();
                            return D.A(A.j(fVarM2), null, null, new TestResultIssuesDialogViewModel$retakeTest$1(fVarM2, TestResultIssuesDialogFragment.class.getSimpleName(), null), 3);
                        }
                    });
                    o.d(this, lifecycle$State, new TestResultIssuesDialogFragment$onViewCreated$1$4(this, cVar, null));
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i3)));
    }
}
