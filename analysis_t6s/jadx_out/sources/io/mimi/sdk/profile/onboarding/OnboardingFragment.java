package io.mimi.sdk.profile.onboarding;

import R1.z;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import io.mimi.sdk.ux.widget.StyledNumberPicker;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/onboarding/OnboardingFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OnboardingFragment extends H {
    public static final /* synthetic */ y[] k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f31792b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I2.b f31793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CardView f31794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CardView f31795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Button f31796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public StyledNumberPicker f31797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f31798i;
    public final p085g5.j j;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.onboarding.OnboardingFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.onboarding.OnboardingFragment$onViewCreated$2", f = "OnboardingFragment.kt", l = {139}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ io.mimi.sdk.profile.b $forcedLogoutViewController;
        int label;
        final /* synthetic */ OnboardingFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(io.mimi.sdk.profile.b bVar, OnboardingFragment onboardingFragment, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$forcedLogoutViewController = bVar;
            this.this$0 = onboardingFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$forcedLogoutViewController, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            if (i3 == 0) {
                kotlin.f.b(obj);
                io.mimi.sdk.profile.b bVar = this.$forcedLogoutViewController;
                final OnboardingFragment onboardingFragment = this.this$0;
                p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment.onViewCreated.2.1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m596invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m596invoke() {
                        OnboardingFragment onboardingFragment2 = onboardingFragment;
                        y[] yVarArr = OnboardingFragment.k;
                        ((p) onboardingFragment2.f31793d.getValue()).i();
                    }
                };
                this.label = 1;
                Object objC = bVar.f31692a.c(new io.mimi.sdk.profile.a(bVar, aVar), this);
                if (objC != coroutineSingletons) {
                    objC = mVar;
                }
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OnboardingFragment.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        k = new y[]{lVar.h(propertyReference1Impl), lVar.h(new PropertyReference1Impl(OnboardingFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentOnboardingBinding;", 0))};
    }

    public OnboardingFragment() {
        super(R.layout.mimi_fragment_onboarding);
        p031c5.e eVar = Qa.b.f4319b;
        this.f31792b = com.facebook.imagepipeline.nativecode.b.o0(this, OnboardingFragment$binding$2.INSTANCE);
        final p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar2 = null;
        this.c = new I2.b(lVar.b(i.class), new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$special$$inlined$viewModels$default$5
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
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                if (aVar3 != null && (cVar = (C0.c) aVar3.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                C0.c defaultViewModelCreationExtras = interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? C0.a.f521b : defaultViewModelCreationExtras;
            }
        });
        this.f31793d = new I2.b(lVar.b(p.class), new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$special$$inlined$activityViewModels$default$2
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
        this.j = new p085g5.j(this, 1);
    }

    public static final void i(OnboardingFragment onboardingFragment) {
        CardView cardView = onboardingFragment.f31794e;
        if (cardView == null) {
            kotlin.jvm.internal.h.n("createHearingIdCard");
            throw null;
        }
        cardView.setAlpha(1.0f);
        CardView cardView2 = onboardingFragment.f31795f;
        if (cardView2 == null) {
            kotlin.jvm.internal.h.n("estimateHearingCard");
            throw null;
        }
        cardView2.setAlpha(1.0f);
        Button button = onboardingFragment.f31796g;
        if (button == null) {
            kotlin.jvm.internal.h.n("testEarsBtn");
            throw null;
        }
        button.setClickable(true);
        StyledNumberPicker styledNumberPicker = onboardingFragment.f31797h;
        if (styledNumberPicker == null) {
            kotlin.jvm.internal.h.n("numberPicker");
            throw null;
        }
        styledNumberPicker.setEnabled(true);
        Button button2 = onboardingFragment.f31798i;
        if (button2 != null) {
            button2.setClickable(true);
        } else {
            kotlin.jvm.internal.h.n("saveEstimateQuickly");
            throw null;
        }
    }

    public static final void k(OnboardingFragment onboardingFragment) {
        CardView cardView = onboardingFragment.f31794e;
        if (cardView == null) {
            kotlin.jvm.internal.h.n("createHearingIdCard");
            throw null;
        }
        cardView.setAlpha(1.0f);
        CardView cardView2 = onboardingFragment.f31795f;
        if (cardView2 == null) {
            kotlin.jvm.internal.h.n("estimateHearingCard");
            throw null;
        }
        cardView2.setAlpha(0.3f);
        StyledNumberPicker styledNumberPicker = onboardingFragment.f31797h;
        if (styledNumberPicker == null) {
            kotlin.jvm.internal.h.n("numberPicker");
            throw null;
        }
        styledNumberPicker.setEnabled(false);
        onboardingFragment.l().c.setOnScrollChangeListener(onboardingFragment.j);
    }

    public final p186ob.i l() {
        return (p186ob.i) this.f31792b.k(this, k[1]);
    }

    public final i m() {
        return (i) this.c.getValue();
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        i iVarM = m();
        if (!iVarM.c) {
            iVarM.f31814d.c(false);
        }
        Na.a aVar = m().f31815e;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f3822a).a(new p200pb.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        NestedScrollView nestedScrollView = l().f36340a;
        com.facebook.react.devsupport.t tVar = new com.facebook.react.devsupport.t(2);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(nestedScrollView, tVar);
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.createHearingIdCard);
        kotlin.jvm.internal.h.f(viewFindViewById, "view.findViewById(R.id.createHearingIdCard)");
        this.f31794e = (CardView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.estimateHearingCard);
        kotlin.jvm.internal.h.f(viewFindViewById2, "view.findViewById(R.id.estimateHearingCard)");
        this.f31795f = (CardView) viewFindViewById2;
        CardView cardView = this.f31794e;
        if (cardView == null) {
            kotlin.jvm.internal.h.n("createHearingIdCard");
            throw null;
        }
        View viewFindViewById3 = cardView.findViewById(R.id.testEarsBtn);
        kotlin.jvm.internal.h.f(viewFindViewById3, "createHearingIdCard.findViewById(R.id.testEarsBtn)");
        this.f31796g = (Button) viewFindViewById3;
        CardView cardView2 = this.f31795f;
        if (cardView2 == null) {
            kotlin.jvm.internal.h.n("estimateHearingCard");
            throw null;
        }
        View viewFindViewById4 = cardView2.findViewById(R.id.numberPicker);
        kotlin.jvm.internal.h.f(viewFindViewById4, "estimateHearingCard.find…ewById(R.id.numberPicker)");
        this.f31797h = (StyledNumberPicker) viewFindViewById4;
        CardView cardView3 = this.f31795f;
        if (cardView3 == null) {
            kotlin.jvm.internal.h.n("estimateHearingCard");
            throw null;
        }
        View viewFindViewById5 = cardView3.findViewById(R.id.saveEstimateQuickly);
        kotlin.jvm.internal.h.f(viewFindViewById5, "estimateHearingCard.find…R.id.saveEstimateQuickly)");
        this.f31798i = (Button) viewFindViewById5;
        View viewRequireView = requireView();
        kotlin.jvm.internal.h.f(viewRequireView, "requireView()");
        int i3 = 3;
        if (!viewRequireView.isLaidOut() || viewRequireView.isLayoutRequested()) {
            viewRequireView.addOnLayoutChangeListener(new K4.a(this, i3));
        } else {
            NestedScrollView nestedScrollView2 = l().c;
            boolean z10 = nestedScrollView2.getChildAt(0).getHeight() > nestedScrollView2.getHeight();
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(this, k[0]).f4320a, 3, "OnboardingFragment: useScrollableBehavior: " + z10, null);
            if (z10) {
                k(this);
            } else {
                i(this);
            }
        }
        Button button = l().f36341b;
        button.setVisibility(m().f31813b ? 8 : 0);
        if (button.getVisibility() == 0) {
            Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
            io.mimi.sdk.ux.util.e.b(button, io.mimi.sdk.profile.l.f31788a, new p051dc.a() { // from class: io.mimi.sdk.profile.onboarding.OnboardingFragment$onViewCreated$1$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m595invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m595invoke() {
                    OnboardingFragment onboardingFragment = this.this$0;
                    y[] yVarArr = OnboardingFragment.k;
                    Na.c cVar = onboardingFragment.m().f31816f;
                    cVar.getClass();
                    ((io.mimi.sdk.core.internal.analytics.d) cVar.f3825a).a(new p200pb.b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
                    i iVarM = this.this$0.m();
                    iVarM.f31817g.g(OnboardingFragment.class.getSimpleName());
                    M mRequireActivity = this.this$0.requireActivity();
                    kotlin.jvm.internal.h.f(mRequireActivity, "requireActivity()");
                    Ia.a.a(mRequireActivity);
                }
            });
        }
        C1834b c1834b = ((p) this.f31793d.getValue()).f31828d;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext()");
        io.mimi.sdk.profile.o.d(this, Lifecycle$State.RESUMED, new AnonymousClass2(new io.mimi.sdk.profile.b(c1834b, new z(contextRequireContext, 4)), this, null));
    }
}
