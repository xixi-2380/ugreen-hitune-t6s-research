package io.mimi.sdk.testflow.fragment;

import Eb.j;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import java.util.regex.Pattern;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.C2072d;
import kotlinx.coroutines.flow.G0;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/testflow/fragment/TestFlowInitializationFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TestFlowInitializationFragment extends H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ y[] f32078h = {k.f33897a.h(new PropertyReference1Impl(TestFlowInitializationFragment.class, "binding", "getBinding()Lio/mimi/sdk/testflow/databinding/MimiFragmentTestFlowInitializationBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f32079b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f32080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.mimi.sdk.ux.util.d f32081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1.e f32082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J7.c f32083g;

    /* JADX INFO: renamed from: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$onViewCreated$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$onViewCreated$1", f = "TestFlowInitializationFragment.kt", l = {62}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
        @Wb.c(c = "io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$onViewCreated$1$1", f = "TestFlowInitializationFragment.kt", l = {}, m = "invokeSuspend")
        public static final class C01571 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TestFlowInitializationFragment this$0;

            /* JADX INFO: renamed from: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$onViewCreated$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$onViewCreated$1$1$1", f = "TestFlowInitializationFragment.kt", l = {64}, m = "invokeSuspend")
            public static final class C01581 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ TestFlowInitializationFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01581(TestFlowInitializationFragment testFlowInitializationFragment, Continuation<? super C01581> continuation) {
                    super(2, continuation);
                    this.this$0 = testFlowInitializationFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<m> create(Object obj, Continuation<?> continuation) {
                    return new C01581(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 == 0) {
                        f.b(obj);
                        TestFlowInitializationFragment testFlowInitializationFragment = this.this$0;
                        y[] yVarArr = TestFlowInitializationFragment.f32078h;
                        G0 g3 = ((e) testFlowInitializationFragment.f32079b.getValue()).f32092f;
                        d dVar = new d(this.this$0, 0);
                        this.label = 1;
                        if (g3.f35163a.c(dVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        f.b(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(B b10, Continuation<? super m> continuation) {
                    return ((C01581) create(b10, continuation)).invokeSuspend(m.f33901a);
                }
            }

            /* JADX INFO: renamed from: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$onViewCreated$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$onViewCreated$1$1$2", f = "TestFlowInitializationFragment.kt", l = {75}, m = "invokeSuspend")
            public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ TestFlowInitializationFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(TestFlowInitializationFragment testFlowInitializationFragment, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = testFlowInitializationFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<m> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    int i10 = 1;
                    if (i3 == 0) {
                        f.b(obj);
                        TestFlowInitializationFragment testFlowInitializationFragment = this.this$0;
                        y[] yVarArr = TestFlowInitializationFragment.f32078h;
                        C2072d c2072d = ((e) testFlowInitializationFragment.f32079b.getValue()).f32094h;
                        d dVar = new d(this.this$0, i10);
                        this.label = 1;
                        if (c2072d.c(dVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        f.b(obj);
                    }
                    return m.f33901a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(B b10, Continuation<? super m> continuation) {
                    return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01571(TestFlowInitializationFragment testFlowInitializationFragment, Continuation<? super C01571> continuation) {
                super(2, continuation);
                this.this$0 = testFlowInitializationFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<m> create(Object obj, Continuation<?> continuation) {
                C01571 c01571 = new C01571(this.this$0, continuation);
                c01571.L$0 = obj;
                return c01571;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
                B b10 = (B) this.L$0;
                D.A(b10, null, null, new C01581(this.this$0, null), 3);
                D.A(b10, null, null, new AnonymousClass2(this.this$0, null), 3);
                return m.f33901a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B b10, Continuation<? super m> continuation) {
                return ((C01571) create(b10, continuation)).invokeSuspend(m.f33901a);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return TestFlowInitializationFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                f.b(obj);
                C viewLifecycleOwner = TestFlowInitializationFragment.this.getViewLifecycleOwner();
                h.f(viewLifecycleOwner, "viewLifecycleOwner");
                Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
                C01571 c01571 = new C01571(TestFlowInitializationFragment.this, null);
                this.label = 1;
                if (A.l(viewLifecycleOwner, lifecycle$State, c01571, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    public TestFlowInitializationFragment() {
        super(R.layout.mimi_fragment_test_flow_initialization);
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$initViewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                e.f32088i.getClass();
                return e.k;
            }
        };
        final p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar2.invoke();
            }
        });
        l lVar = k.f33897a;
        final p051dc.a aVar3 = null;
        this.f32079b = new I2.b(lVar.b(e.class), new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, aVar == null ? new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$special$$inlined$viewModels$default$5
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
        } : aVar, new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar4 = aVar3;
                if (aVar4 != null && (cVar = (C0.c) aVar4.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                C0.c defaultViewModelCreationExtras = interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? C0.a.f521b : defaultViewModelCreationExtras;
            }
        });
        p051dc.a aVar4 = new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$activityViewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                io.mimi.sdk.testflow.activity.c.f32037l.getClass();
                return io.mimi.sdk.testflow.activity.c.f32039n;
            }
        };
        this.c = new I2.b(lVar.b(io.mimi.sdk.testflow.activity.c.class), new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, aVar4 == null ? new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        } : aVar4, new p051dc.a() { // from class: io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar5 = aVar3;
                return (aVar5 == null || (cVar = (C0.c) aVar5.invoke()) == null) ? AbstractC1141j.c(this, "requireActivity().defaultViewModelCreationExtras") : cVar;
            }
        });
        this.f32080d = com.facebook.imagepipeline.nativecode.b.o0(this, TestFlowInitializationFragment$binding$2.INSTANCE);
        this.f32082f = new C1.e("**");
        this.f32083g = new J7.c(this, 4);
    }

    public static final void i(TestFlowInitializationFragment testFlowInitializationFragment, ActivityIndicator$State activityIndicator$State) {
        J7.c cVar = testFlowInitializationFragment.f32083g;
        io.mimi.sdk.ux.util.d dVar = testFlowInitializationFragment.f32081e;
        if (dVar == null) {
            h.n("indicatorView");
            throw null;
        }
        dVar.b(activityIndicator$State, false);
        if (activityIndicator$State == ActivityIndicator$State.FAILURE) {
            io.mimi.sdk.ux.util.d dVar2 = testFlowInitializationFragment.f32081e;
            if (dVar2 != null) {
                dVar2.f32611a.f14580e.f14693b.addUpdateListener(cVar);
                return;
            } else {
                h.n("indicatorView");
                throw null;
            }
        }
        io.mimi.sdk.ux.util.d dVar3 = testFlowInitializationFragment.f32081e;
        if (dVar3 != null) {
            dVar3.f32611a.f14580e.f14693b.removeUpdateListener(cVar);
        } else {
            h.n("indicatorView");
            throw null;
        }
    }

    public final j k() {
        return (j) this.f32080d.k(this, f32078h[0]);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        super.onViewCreated(view, bundle);
        this.f32081e = new io.mimi.sdk.ux.util.d(k().f1396e, 6);
        Eb.b bVar = k().c;
        ((TextView) bVar.f1359d).setText(R.string.mimi_profile_state_onboarding_error_start_test_title);
        ((TextView) bVar.c).setText(R.string.mimi_profile_state_onboarding_error_start_test_message);
        Eb.b bVar2 = k().f1394b;
        Button button = (Button) bVar2.f1359d;
        button.setText(R.string.mimi_flow_complete_failure_action_exit);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.c(button, new TestFlowInitializationFragment$initializeContent$2$1(this));
        Button button2 = (Button) bVar2.c;
        button2.setText(R.string.mimi_generic_action_retry);
        io.mimi.sdk.ux.util.e.c(button2, new TestFlowInitializationFragment$initializeContent$2$2(this));
        D.A(A.h(this), null, null, new AnonymousClass1(null), 3);
    }
}
