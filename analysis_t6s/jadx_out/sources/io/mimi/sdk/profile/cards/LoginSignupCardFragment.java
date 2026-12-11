package io.mimi.sdk.profile.cards;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.H;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.NavigationEvent;
import java.util.regex.Pattern;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.G0;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/cards/LoginSignupCardFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LoginSignupCardFragment extends H {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f31709f = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(LoginSignupCardFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentLoginSignupCardBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f31710b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I2.b f31711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f31712e;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.cards.LoginSignupCardFragment$onViewCreated$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.cards.LoginSignupCardFragment$onViewCreated$1", f = "LoginSignupCardFragment.kt", l = {36}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return LoginSignupCardFragment.this.new AnonymousClass1(this.$view, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                G0 g3 = ((io.mimi.sdk.profile.personalized.g) LoginSignupCardFragment.this.c.getValue()).f31868o;
                a aVar = new a(2, this.$view);
                this.label = 1;
                if (g3.f35163a.c(aVar, this) == coroutineSingletons) {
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
            return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public LoginSignupCardFragment() {
        super(R.layout.mimi_fragment_login_signup_card);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f31710b = new I2.b(lVar.b(io.mimi.sdk.ux.flow.l.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$activityViewModels$default$2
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
        this.c = new I2.b(lVar.b(io.mimi.sdk.profile.personalized.g.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$activityViewModels$default$5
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
        final p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar2.invoke();
            }
        });
        this.f31711d = new I2.b(lVar.b(io.mimi.sdk.profile.onboarding.e.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$viewModels$default$5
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
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$special$$inlined$viewModels$default$4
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
        this.f31712e = com.facebook.imagepipeline.nativecode.b.o0(this, LoginSignupCardFragment$binding$2.INSTANCE);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        io.mimi.sdk.profile.o.d(this, Lifecycle$State.CREATED, new AnonymousClass1(view, null));
        p186ob.g gVar = (p186ob.g) this.f31712e.k(this, f31709f[0]);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        Button button = gVar.f36337e;
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$onViewCreated$2$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m578invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m578invoke() {
                ((io.mimi.sdk.profile.onboarding.e) this.this$0.f31711d.getValue()).f31808b.h("LoginSignupCardFragment");
                ((io.mimi.sdk.ux.flow.l) this.this$0.f31710b.getValue()).i(NavigationEvent.SIGNUP_FLOW);
            }
        };
        R3.m mVar = io.mimi.sdk.profile.l.f31788a;
        io.mimi.sdk.ux.util.e.b(button, mVar, aVar);
        io.mimi.sdk.ux.util.e.b(gVar.f36336d, mVar, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LoginSignupCardFragment$onViewCreated$2$2
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m579invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m579invoke() {
                io.mimi.sdk.profile.onboarding.e eVar = (io.mimi.sdk.profile.onboarding.e) this.this$0.f31711d.getValue();
                Na.c cVar = eVar.c;
                cVar.getClass();
                ((io.mimi.sdk.core.internal.analytics.d) cVar.f3825a).a(new p200pb.b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
                eVar.f31808b.g("LoginSignupCardFragment");
                ((io.mimi.sdk.ux.flow.l) this.this$0.f31710b.getValue()).i(NavigationEvent.AUTH_FLOW);
            }
        });
    }
}
