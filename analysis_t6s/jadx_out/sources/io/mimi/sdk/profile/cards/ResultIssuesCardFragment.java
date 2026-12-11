package io.mimi.sdk.profile.cards;

import android.os.Bundle;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.H;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment;
import io.mimi.sdk.profile.results.model.TestResultIssueUiData;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.G0;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/cards/ResultIssuesCardFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResultIssuesCardFragment extends H {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f31721f = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(ResultIssuesCardFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentProfileTestIssuesCardBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f31722b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I2.b f31723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f31724e;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.cards.ResultIssuesCardFragment$onViewCreated$2", f = "ResultIssuesCardFragment.kt", l = {50}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return ResultIssuesCardFragment.this.new AnonymousClass2(this.$view, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                ResultIssuesCardFragment resultIssuesCardFragment = ResultIssuesCardFragment.this;
                y[] yVarArr = ResultIssuesCardFragment.f31721f;
                G0 g3 = ((io.mimi.sdk.profile.onboarding.m) resultIssuesCardFragment.f31723d.getValue()).f31823d;
                j jVar = new j(0, this.$view, ResultIssuesCardFragment.this);
                this.label = 1;
                if (g3.f35163a.c(jVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public ResultIssuesCardFragment() {
        super(R.layout.mimi_fragment_profile_test_issues_card);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f31722b = new I2.b(lVar.b(io.mimi.sdk.ux.flow.l.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$activityViewModels$default$2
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
        p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$mimiSharedProfileViewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                return io.mimi.sdk.profile.k.f31783g;
            }
        };
        this.c = new I2.b(lVar.b(io.mimi.sdk.profile.k.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, aVar2 == null ? new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        } : aVar2, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$activityViewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? AbstractC1141j.c(this, "requireActivity().defaultViewModelCreationExtras") : cVar;
            }
        });
        final p051dc.a aVar3 = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar3.invoke();
            }
        });
        this.f31723d = new I2.b(lVar.b(io.mimi.sdk.profile.onboarding.m.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$viewModels$default$5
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
                kotlin.jvm.internal.h.f(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar4 = aVar;
                if (aVar4 != null && (cVar = (C0.c) aVar4.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                C0.c defaultViewModelCreationExtras = interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? C0.a.f521b : defaultViewModelCreationExtras;
            }
        });
        this.f31724e = com.facebook.imagepipeline.nativecode.b.o0(this, ResultIssuesCardFragment$binding$2.INSTANCE);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(final View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        view.setVisibility(8);
        p186ob.k kVar = (p186ob.k) this.f31724e.k(this, f31721f[0]);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        CardView cardView = kVar.c.f36348b;
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$onViewCreated$1$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m583invoke();
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v9, types: [java.io.Serializable, java.lang.Object[]] */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m583invoke() {
                ResultIssuesCardFragment resultIssuesCardFragment = this.this$0;
                y[] yVarArr = ResultIssuesCardFragment.f31721f;
                p258ub.a aVar2 = (p258ub.a) ((io.mimi.sdk.profile.onboarding.m) resultIssuesCardFragment.f31723d.getValue()).f31823d.f35163a.getValue();
                if (aVar2 != null) {
                    List issues = p258ub.b.a(aVar2);
                    kotlin.jvm.internal.h.g(issues, "issues");
                    TestResultIssuesDialogFragment testResultIssuesDialogFragment = new TestResultIssuesDialogFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putSerializable("issues", issues.toArray(new TestResultIssueUiData[0]));
                    testResultIssuesDialogFragment.setArguments(bundle2);
                    testResultIssuesDialogFragment.show(resultIssuesCardFragment.getParentFragmentManager(), "io.mimi.sdk.profile.personalized.TEST_ISSUES_DIALOG");
                    R5.a.R(resultIssuesCardFragment);
                }
            }
        };
        R3.m mVar = io.mimi.sdk.profile.l.f31788a;
        io.mimi.sdk.ux.util.e.b(cardView, mVar, aVar);
        io.mimi.sdk.ux.util.e.b(kVar.f36345b, mVar, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.ResultIssuesCardFragment$onViewCreated$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final Object invoke() {
                view.setVisibility(8);
                io.mimi.sdk.profile.k kVar2 = (io.mimi.sdk.profile.k) this.c.getValue();
                p258ub.a aVar2 = (p258ub.a) ((io.mimi.sdk.profile.onboarding.m) this.f31723d.getValue()).f31823d.f35163a.getValue();
                kVar2.f31784b.f31934a.setLastHiddenTestResultIssuesTimestamp(aVar2 != null ? Long.valueOf(aVar2.f37838b) : null);
                return null;
            }
        });
        io.mimi.sdk.profile.o.d(this, Lifecycle$State.CREATED, new AnonymousClass2(view, null));
    }
}
