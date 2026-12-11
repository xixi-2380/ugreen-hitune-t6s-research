package io.mimi.sdk.profile.introduction;

import I2.b;
import R1.z;
import Wb.c;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import androidx.fragment.app.H;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.facebook.react.devsupport.t;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import io.mimi.sdk.profile.o;
import io.mimi.sdk.profile.onboarding.p;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.reflect.y;
import p031c5.e;
import p107i.J;
import p192p2.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/mimi/sdk/profile/introduction/IntroductionFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "p2/d", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IntroductionFragment extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f31773b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f31774d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f31771f = {k.f33897a.h(new PropertyReference1Impl(IntroductionFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentIntroductionBinding;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f31770e = new d(22);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f31772g = IntroductionFragment.class.getName();

    /* JADX INFO: renamed from: io.mimi.sdk.profile.introduction.IntroductionFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @c(c = "io.mimi.sdk.profile.introduction.IntroductionFragment$onViewCreated$2", f = "IntroductionFragment.kt", l = {52}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ io.mimi.sdk.profile.b $forcedLogoutViewController;
        int label;
        final /* synthetic */ IntroductionFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(io.mimi.sdk.profile.b bVar, IntroductionFragment introductionFragment, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$forcedLogoutViewController = bVar;
            this.this$0 = introductionFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$forcedLogoutViewController, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            m mVar = m.f33901a;
            if (i3 == 0) {
                f.b(obj);
                io.mimi.sdk.profile.b bVar = this.$forcedLogoutViewController;
                final IntroductionFragment introductionFragment = this.this$0;
                p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment.onViewCreated.2.1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m594invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m594invoke() {
                        IntroductionFragment introductionFragment2 = introductionFragment;
                        d dVar = IntroductionFragment.f31770e;
                        ((p) introductionFragment2.f31774d.getValue()).i();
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
                f.b(obj);
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(m.f33901a);
        }
    }

    public IntroductionFragment() {
        super(R.layout.mimi_fragment_introduction);
        this.f31773b = com.facebook.imagepipeline.nativecode.b.o0(this, IntroductionFragment$binding$2.INSTANCE);
        final p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        l lVar = k.f33897a;
        final p051dc.a aVar2 = null;
        this.c = new b(lVar.b(a.class), new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment$special$$inlined$viewModels$default$5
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
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment$special$$inlined$viewModels$default$4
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
        this.f31774d = new b(lVar.b(p.class), new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.introduction.IntroductionFragment$special$$inlined$activityViewModels$default$2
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
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        a aVar = (a) this.c.getValue();
        if (aVar.f31776b) {
            aVar.c.c(true);
        } else {
            e eVar = Qa.b.f4319b;
            e.t(e.y(aVar, a.f31775d[0]).f4320a, 5, "Introduction screen tracking should not occur when showProfileOnboardingIntroduction=false", null);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        y[] yVarArr = f31771f;
        y yVar = yVarArr[0];
        J j = this.f31773b;
        ConstraintLayout constraintLayout = ((p186ob.e) j.k(this, yVar)).f36328a;
        t tVar = new t(1);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(constraintLayout, tVar);
        super.onViewCreated(view, bundle);
        ((p186ob.e) j.k(this, yVarArr[0])).c.setOnClickListener(new J7.b(this, 20));
        C1834b c1834b = ((p) this.f31774d.getValue()).f31828d;
        Context contextRequireContext = requireContext();
        h.f(contextRequireContext, "requireContext()");
        o.d(this, Lifecycle$State.RESUMED, new AnonymousClass2(new io.mimi.sdk.profile.b(c1834b, new z(contextRequireContext, 4)), this, null));
    }
}
