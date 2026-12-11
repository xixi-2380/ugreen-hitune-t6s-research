package io.mimi.sdk.profile;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.C0920i0;
import androidx.fragment.app.H;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.introduction.IntroductionFragment;
import io.mimi.sdk.profile.onboarding.OnboardingFragment;
import io.mimi.sdk.profile.personalized.PersonalizedProfileFragment;
import io.mimi.sdk.profile.testflow.VisualizationResultViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lio/mimi/sdk/profile/MimiProfileFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "Lio/mimi/sdk/profile/g;", "screen", "Lkotlin/m;", "handleProfileRootScreenEvent", "(Lio/mimi/sdk/profile/g;)V", "handleTestFlowNavigationEvent", "popIntroductionStack", "fragment", "navigateToScreen", "(Landroidx/fragment/app/H;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "containerId", "I", "Lio/mimi/sdk/profile/k;", "mimiSharedProfileViewModel$delegate", "Lkotlin/Lazy;", "getMimiSharedProfileViewModel", "()Lio/mimi/sdk/profile/k;", "mimiSharedProfileViewModel", "Lio/mimi/sdk/profile/testflow/VisualizationResultViewModel;", "visualizationResultViewModel$delegate", "getVisualizationResultViewModel", "()Lio/mimi/sdk/profile/testflow/VisualizationResultViewModel;", "visualizationResultViewModel", "Lio/mimi/sdk/profile/j;", "mimiProfileRootNavigationViewModel$delegate", "getMimiProfileRootNavigationViewModel", "()Lio/mimi/sdk/profile/j;", "mimiProfileRootNavigationViewModel", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MimiProfileFragment extends H {
    private final int containerId;

    /* JADX INFO: renamed from: mimiProfileRootNavigationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mimiProfileRootNavigationViewModel;

    /* JADX INFO: renamed from: mimiSharedProfileViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mimiSharedProfileViewModel;

    /* JADX INFO: renamed from: visualizationResultViewModel$delegate, reason: from kotlin metadata */
    private final Lazy visualizationResultViewModel;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.MimiProfileFragment$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.MimiProfileFragment$onViewCreated$1", f = "MimiProfileFragment.kt", l = {43}, m = "invokeSuspend")
    public static final class C18511 extends SuspendLambda implements Function1 {
        int label;

        public C18511(Continuation<? super C18511> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return MimiProfileFragment.this.new C18511(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                C2114y0 c2114y0 = MimiProfileFragment.this.getMimiProfileRootNavigationViewModel().f31782e;
                c cVar = new c(MimiProfileFragment.this, 0);
                this.label = 1;
                if (c2114y0.c(cVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super kotlin.m> continuation) {
            return ((C18511) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.profile.MimiProfileFragment$onViewCreated$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.MimiProfileFragment$onViewCreated$2", f = "MimiProfileFragment.kt", l = {50}, m = "invokeSuspend")
    public static final class C18522 extends SuspendLambda implements Function1 {
        int label;

        public C18522(Continuation<? super C18522> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return MimiProfileFragment.this.new C18522(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                L0 l3 = MimiProfileFragment.this.getMimiSharedProfileViewModel().f31785d;
                c cVar = new c(MimiProfileFragment.this, 1);
                this.label = 1;
                l3.getClass();
                if (L0.l(l3, cVar, this) == coroutineSingletons) {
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
            return ((C18522) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public MimiProfileFragment() {
        super(R.layout.mimi_fragment_mimi_fullscreen);
        this.containerId = R.id.mimiFullscreenContainer;
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$mimiSharedProfileViewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                return k.f31783g;
            }
        };
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar2 = null;
        this.mimiSharedProfileViewModel = new I2.b(lVar.b(k.class), new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, aVar == null ? new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        } : aVar, new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$activityViewModels$default$2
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
        this.visualizationResultViewModel = new I2.b(lVar.b(VisualizationResultViewModel.class), new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$activityViewModels$default$5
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
        p051dc.a aVar3 = new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$mimiProfileRootNavigationViewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                j.f31777f.getClass();
                return j.f31779h;
            }
        };
        final p051dc.a aVar4 = new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar4.invoke();
            }
        });
        this.mimiProfileRootNavigationViewModel = new I2.b(lVar.b(j.class), new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, aVar3 == null ? new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$viewModels$default$5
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
        } : aVar3, new p051dc.a() { // from class: io.mimi.sdk.profile.MimiProfileFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar5 = aVar2;
                if (aVar5 != null && (cVar = (C0.c) aVar5.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                C0.c defaultViewModelCreationExtras = interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? C0.a.f521b : defaultViewModelCreationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j getMimiProfileRootNavigationViewModel() {
        return (j) this.mimiProfileRootNavigationViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k getMimiSharedProfileViewModel() {
        return (k) this.mimiSharedProfileViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VisualizationResultViewModel getVisualizationResultViewModel() {
        return (VisualizationResultViewModel) this.visualizationResultViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleProfileRootScreenEvent(g screen) {
        if (screen instanceof d) {
            navigateToScreen(new IntroductionFragment());
            return;
        }
        if (screen instanceof e) {
            navigateToScreen(new OnboardingFragment());
        } else if (screen instanceof f) {
            if (((f) screen).f31765a) {
                popIntroductionStack();
            }
            navigateToScreen(new PersonalizedProfileFragment());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTestFlowNavigationEvent() {
        io.mimi.sdk.profile.testflow.b.a(this, new Function1() { // from class: io.mimi.sdk.profile.MimiProfileFragment.handleTestFlowNavigationEvent.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Oa.e) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(Oa.e loadingState) {
                kotlin.jvm.internal.h.g(loadingState, "loadingState");
                U0 u3 = MimiProfileFragment.this.getMimiSharedProfileViewModel().f31786e;
                u3.getClass();
                u3.l(null, loadingState);
            }
        }, new Function1() { // from class: io.mimi.sdk.profile.MimiProfileFragment.handleTestFlowNavigationEvent.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((sb.c) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(sb.c visualization) {
                kotlin.jvm.internal.h.g(visualization, "visualization");
                VisualizationResultViewModel visualizationResultViewModel = MimiProfileFragment.this.getVisualizationResultViewModel();
                visualizationResultViewModel.getClass();
                Object objG = visualizationResultViewModel.f32010b.g(visualization);
                if (objG instanceof kotlinx.coroutines.channels.i) {
                    p031c5.e eVar = Qa.b.f4319b;
                    p031c5.e.t(p031c5.e.y(visualizationResultViewModel, VisualizationResultViewModel.f32009d[0]).f4320a, 5, "Failed to send visualization result: " + ((Object) kotlinx.coroutines.channels.j.c(objG)), null);
                }
            }
        });
    }

    private final void navigateToScreen(H fragment) {
        AbstractC0924k0 parentFragmentManager = getParentFragmentManager();
        kotlin.jvm.internal.h.f(parentFragmentManager, "parentFragmentManager");
        C0903a c0903a = new C0903a(parentFragmentManager);
        c0903a.f(android.R.anim.fade_in, android.R.anim.fade_out);
        c0903a.e(this.containerId, fragment, null);
        c0903a.i();
    }

    private final void popIntroductionStack() {
        AbstractC0924k0 parentFragmentManager = getParentFragmentManager();
        IntroductionFragment.f31770e.getClass();
        String str = IntroductionFragment.f31772g;
        parentFragmentManager.getClass();
        parentFragmentManager.x(new C0920i0(parentFragmentManager, str, -1, 1), false);
    }

    @Override // androidx.fragment.app.H
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
        o.d(this, lifecycle$State, new C18511(null));
        o.d(this, lifecycle$State, new C18522(null));
    }
}
