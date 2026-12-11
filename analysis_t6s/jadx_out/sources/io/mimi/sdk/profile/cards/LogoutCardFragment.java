package io.mimi.sdk.profile.cards;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.C2074e;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/cards/LogoutCardFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LogoutCardFragment extends H {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f31713e = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(LogoutCardFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentLogoutCardBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f31714b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f31715d;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.cards.LogoutCardFragment$onViewCreated$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.cards.LogoutCardFragment$onViewCreated$1", f = "LogoutCardFragment.kt", l = {37}, m = "invokeSuspend")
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
            return LogoutCardFragment.this.new AnonymousClass1(this.$view, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                io.mimi.sdk.profile.onboarding.g gVar = ((io.mimi.sdk.profile.onboarding.h) LogoutCardFragment.this.c.getValue()).c;
                a aVar = new a(3, this.$view);
                this.label = 1;
                if (gVar.c(aVar, this) == coroutineSingletons) {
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
            return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.profile.cards.LogoutCardFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.cards.LogoutCardFragment$onViewCreated$2", f = "LogoutCardFragment.kt", l = {43}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return LogoutCardFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                C2074e c2074e = ((io.mimi.sdk.profile.personalized.g) LogoutCardFragment.this.f31714b.getValue()).f31865l;
                c cVar = new c(LogoutCardFragment.this, 5);
                this.label = 1;
                if (c2074e.c(cVar, this) == coroutineSingletons) {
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
            return ((AnonymousClass2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public LogoutCardFragment() {
        super(R.layout.mimi_fragment_logout_card);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f31714b = new I2.b(lVar.b(io.mimi.sdk.profile.personalized.g.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment$special$$inlined$activityViewModels$default$2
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
        final p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar2.invoke();
            }
        });
        this.c = new I2.b(lVar.b(io.mimi.sdk.profile.onboarding.h.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment$special$$inlined$viewModels$default$5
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
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment$special$$inlined$viewModels$default$4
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
        this.f31715d = com.facebook.imagepipeline.nativecode.b.o0(this, LogoutCardFragment$binding$2.INSTANCE);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
        io.mimi.sdk.profile.o.d(this, lifecycle$State, new AnonymousClass1(view, null));
        io.mimi.sdk.profile.o.d(this, lifecycle$State, new AnonymousClass2(null));
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.b(view, io.mimi.sdk.profile.l.f31788a, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.LogoutCardFragment.onViewCreated.3
            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m580invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m580invoke() {
                LogoutCardFragment logoutCardFragment = LogoutCardFragment.this;
                y[] yVarArr = LogoutCardFragment.f31713e;
                logoutCardFragment.getClass();
                R5.a.R(logoutCardFragment);
                D.A(A.h(logoutCardFragment), null, null, new LogoutCardFragment$logOut$1(logoutCardFragment, null), 3);
            }
        });
    }
}
