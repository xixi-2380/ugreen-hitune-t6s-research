package io.mimi.sdk.testflow.activity;

import Cb.h;
import Db.C0176d;
import Db.C0177e;
import Db.j0;
import Db.l0;
import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.activity.L;
import androidx.activity.M;
import androidx.activity.q;
import androidx.activity.r;
import androidx.activity.s;
import androidx.activity.t;
import androidx.activity.u;
import androidx.activity.v;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import com.facebook.imagepipeline.cache.g;
import com.google.android.exoplayer2.P;
import com.google.android.material.appbar.AppBarLayout;
import com.swmansion.rnscreens.Y;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.flowfactory.i;
import io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment;
import io.mimi.sdk.testflow.internal.debug.DebugOptions;
import io.mimi.sdk.testflow.steps.hearingtest.HteStepState;
import io.mimi.sdk.ux.flow.d;
import io.mimi.sdk.ux.flow.e;
import io.mimi.sdk.ux.flow.p;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.U0;
import p107i.AbstractActivityC1757j;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/testflow/activity/TestFlowActivity;", "Li/j;", "<init>", "()V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TestFlowActivity extends AbstractActivityC1757j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f32030g = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f32031b;
    public Eb.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f32032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f32033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public DialogInterfaceC1755h f32034f;

    /* JADX INFO: renamed from: io.mimi.sdk.testflow.activity.TestFlowActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.testflow.activity.TestFlowActivity$onCreate$1", f = "TestFlowActivity.kt", l = {137}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: io.mimi.sdk.testflow.activity.TestFlowActivity$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
        @Wb.c(c = "io.mimi.sdk.testflow.activity.TestFlowActivity$onCreate$1$1", f = "TestFlowActivity.kt", l = {138}, m = "invokeSuspend")
        public static final class C01561 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ TestFlowActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01561(TestFlowActivity testFlowActivity, Continuation<? super C01561> continuation) {
                super(2, continuation);
                this.this$0 = testFlowActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<m> create(Object obj, Continuation<?> continuation) {
                return new C01561(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i3 = this.label;
                if (i3 == 0) {
                    f.b(obj);
                    TestFlowActivity testFlowActivity = this.this$0;
                    int i10 = TestFlowActivity.f32030g;
                    C2114y0 c2114y0 = testFlowActivity.g().k;
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (c2114y0.c(aVar, this) == coroutineSingletons) {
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
                return ((C01561) create(b10, continuation)).invokeSuspend(m.f33901a);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return TestFlowActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                f.b(obj);
                AbstractC0960s lifecycle = TestFlowActivity.this.getLifecycle();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                C01561 c01561 = new C01561(TestFlowActivity.this, null);
                this.label = 1;
                if (A.k(lifecycle, lifecycle$State, c01561, this) == coroutineSingletons) {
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

    public TestFlowActivity() {
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$viewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                c.f32037l.getClass();
                return c.f32039n;
            }
        };
        final p051dc.a aVar2 = null;
        this.f32031b = new I2.b(k.f33897a.b(c.class), new p051dc.a() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, aVar == null ? new p051dc.a() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        } : aVar, new p051dc.a() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.f32032d = new b(this);
    }

    public final d f(h hVar, io.mimi.sdk.testflow.flowfactory.f fVar) {
        List list = i.f32075a;
        return (d) i.a(this, hVar, fVar, A.h(this), new P(new Y(this), 19), new com.ugreen.unisdk.h6magic.utlis.f(new p082g1.a(io.mimi.sdk.core.d.f31337b.d()), 12)).f638b;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        c cVarG = g();
        h hVar = ((Cb.i) ((U0) cVarG.f32040b).getValue()).f718a;
        if (hVar != null) {
            j0 j0Var = cVarG.f32045h;
            TestType testType = hVar.f716a;
            j0Var.getClass();
            Map mapQ0 = com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J());
            if (testType != null) {
                mapQ0 = l0.e(mapQ0, testType);
            }
            ((io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a).a(new C0176d(mapQ0), null);
        }
        TestFlowBroadcast.ACTION_FINISH.send(this);
    }

    public final c g() {
        return (c) this.f32031b.getValue();
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        F0.a sVar;
        Object serializableExtra;
        int intExtra = getIntent().getIntExtra("theme_id", -1);
        Integer numValueOf = Integer.valueOf(intExtra);
        if (intExtra <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setTheme(numValueOf.intValue());
        }
        int i3 = q.f7480a;
        M mA = L.a(0, 0);
        M mA2 = L.a(q.f7480a, q.f7481b);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        Function1 function1 = mA.c;
        Resources resources = decorView.getResources();
        kotlin.jvm.internal.h.f(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) function1.invoke(resources)).booleanValue();
        Function1 function2 = mA2.c;
        Resources resources2 = decorView.getResources();
        kotlin.jvm.internal.h.f(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) function2.invoke(resources2)).booleanValue();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            sVar = new v();
        } else if (i10 >= 29) {
            sVar = new u();
        } else if (i10 >= 28) {
            sVar = new t();
        } else {
            sVar = i10 >= 26 ? new s() : new r();
        }
        Window window = getWindow();
        kotlin.jvm.internal.h.f(window, "window");
        sVar.c0(mA, mA2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        kotlin.jvm.internal.h.f(window2, "window");
        sVar.i(window2);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.mimi_activity_testflow, (ViewGroup) null, false);
        int i11 = R.id.appBarLayout;
        AppBarLayout appBarLayout = (AppBarLayout) p095h3.d.t(R.id.appBarLayout, viewInflate);
        if (appBarLayout != null) {
            i11 = R.id.containerCoordinatorLayout;
            if (((CoordinatorLayout) p095h3.d.t(R.id.containerCoordinatorLayout, viewInflate)) != null) {
                i11 = R.id.frameContainer;
                FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.frameContainer, viewInflate);
                if (frameLayout != null) {
                    i11 = R.id.toolbar;
                    Toolbar toolbar = (Toolbar) p095h3.d.t(R.id.toolbar, viewInflate);
                    if (toolbar != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                        this.c = new Eb.a(relativeLayout, appBarLayout, frameLayout, toolbar, 0);
                        setContentView(relativeLayout);
                        Eb.a aVar = this.c;
                        if (aVar == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        setSupportActionBar((Toolbar) aVar.f1356e);
                        Eb.a aVar2 = this.c;
                        if (aVar2 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        RelativeLayout relativeLayout2 = (RelativeLayout) aVar2.f1354b;
                        com.facebook.react.views.safeareaview.a aVar3 = new com.facebook.react.views.safeareaview.a(this, 3);
                        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                        W.m(relativeLayout2, aVar3);
                        D.A(A.h(this), null, null, new AnonymousClass1(null), 3);
                        HashMap map = io.mimi.sdk.ux.flow.f.f32572a;
                        Application application = getApplication();
                        kotlin.jvm.internal.h.f(application, "activity.application");
                        this.f32033e = io.mimi.sdk.ux.flow.f.b(this, bundle, map, application);
                        Intent intent = getIntent();
                        kotlin.jvm.internal.h.f(intent, "intent");
                        if (i10 >= 33) {
                            serializableExtra = intent.getSerializableExtra("debug_options", DebugOptions.class);
                        } else {
                            Object serializableExtra2 = intent.getSerializableExtra("debug_options");
                            if (!(serializableExtra2 instanceof DebugOptions)) {
                                serializableExtra2 = null;
                            }
                            serializableExtra = (DebugOptions) serializableExtra2;
                        }
                        DebugOptions debugOptions = serializableExtra instanceof DebugOptions ? (DebugOptions) serializableExtra : null;
                        if (debugOptions == null) {
                            debugOptions = new DebugOptions(false, false, false, false, false, null, null, 127, null);
                        }
                        g gVar = io.mimi.sdk.testflow.util.f.f32539l;
                        boolean zIsMockedHeadphones = debugOptions.isMockedHeadphones();
                        gVar.getClass();
                        io.mimi.sdk.testflow.util.f.f32541n = zIsMockedHeadphones;
                        b3.s sVar2 = io.mimi.sdk.testflow.steps.hearingtest.b.f32274H;
                        debugOptions.getIgnoreInactivityWarnings();
                        sVar2.getClass();
                        io.mimi.sdk.testflow.steps.hearingtest.b.f32276J = debugOptions.isInterruptionCountdownEnabled();
                        io.mimi.sdk.testflow.steps.hearingtest.b.f32277K = debugOptions.isEnvironmentLoudnessInterruptionEnabled();
                        p031c5.e eVar = io.mimi.sdk.testflow.steps.volumeadjustment.b.f32494D;
                        boolean allowSkippingVolumeAdjustmentRamp = debugOptions.getAllowSkippingVolumeAdjustmentRamp();
                        eVar.getClass();
                        io.mimi.sdk.testflow.steps.volumeadjustment.b.f32496F = allowSkippingVolumeAdjustmentRamp;
                        J.c.h(getOnBackPressedDispatcher(), this, new Function1() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$addOnBackPressedCallback$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.activity.A) obj);
                                return m.f33901a;
                            }

                            public final void invoke(androidx.activity.A addCallback) {
                                kotlin.jvm.internal.h.g(addCallback, "$this$addCallback");
                                final TestFlowActivity testFlowActivity = this.this$0;
                                e eVar2 = testFlowActivity.f32033e;
                                if (eVar2 == null) {
                                    testFlowActivity.setResult(0);
                                    testFlowActivity.finish();
                                    return;
                                }
                                try {
                                    eVar2.c().getClass();
                                    if (eVar2.h()) {
                                        return;
                                    }
                                    if (eVar2.i()) {
                                        testFlowActivity.setResult(0);
                                        testFlowActivity.finish();
                                        return;
                                    }
                                    e eVar3 = testFlowActivity.f32033e;
                                    p pVarC = eVar3 != null ? eVar3.c() : null;
                                    final io.mimi.sdk.testflow.steps.hearingtest.b bVar = pVarC instanceof io.mimi.sdk.testflow.steps.hearingtest.b ? (io.mimi.sdk.testflow.steps.hearingtest.b) pVarC : null;
                                    if (bVar != null) {
                                        bVar.C(HteStepState.EXIT_CONFIRMATION);
                                        DialogInterfaceC1755h dialogInterfaceC1755hP = J.c.P(testFlowActivity, R.string.mimi_interruption_pause_option_exit_confirmation_title, R.string.mimi_interruption_pause_option_all_confirmation_message, R.string.mimi_interruption_pause_option_exit_confirmation_action, 0, new p051dc.a() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$displayExitConfirmationDialog$1$1
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m618invoke();
                                                return m.f33901a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m618invoke() {
                                                TestFlowActivity testFlowActivity2 = testFlowActivity;
                                                int i12 = TestFlowActivity.f32030g;
                                                testFlowActivity2.setResult(0);
                                                testFlowActivity2.finish();
                                            }
                                        }, new p051dc.a() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$displayExitConfirmationDialog$1$2
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException {
                                                m619invoke();
                                                return m.f33901a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m619invoke() throws IllegalAccessException {
                                                bVar.D();
                                            }
                                        }, 144);
                                        testFlowActivity.f32034f = dialogInterfaceC1755hP;
                                        dialogInterfaceC1755hP.show();
                                    }
                                } catch (Exception unused) {
                                    testFlowActivity.setResult(0);
                                    testFlowActivity.finish();
                                }
                            }
                        });
                        if (bundle == null) {
                            AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
                            kotlin.jvm.internal.h.f(supportFragmentManager, "supportFragmentManager");
                            C0903a c0903a = new C0903a(supportFragmentManager);
                            Eb.a aVar4 = this.c;
                            if (aVar4 == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            c0903a.d(((FrameLayout) aVar4.f1355d).getId(), new TestFlowInitializationFragment(), "io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment", 1);
                            c0903a.i();
                            TestFlowBroadcast.ACTION_START.send(this);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        kotlin.jvm.internal.h.g(menuItem, "menuItem");
        if (menuItem.getItemId() == 16908332) {
            getOnBackPressedDispatcher().c();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onPause() {
        super.onPause();
        c cVarG = g();
        D.A(cVarG.c, null, null, new TestFlowViewModel$restoreMimiProcessing$1(cVarG, null), 3);
        io.mimi.sdk.testflow.util.b.a(this, false);
        DialogInterfaceC1755h dialogInterfaceC1755h = this.f32034f;
        if (dialogInterfaceC1755h != null) {
            dialogInterfaceC1755h.dismiss();
        }
        TestFlowBroadcast.ACTION_PAUSE.send(this);
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        c cVarG = g();
        Db.k0 k0Var = cVarG.f32044g;
        Object systemService = ((Application) cVarG.f32043f.f161b).getSystemService("accessibility");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        boolean zIsTouchExplorationEnabled = ((AccessibilityManager) systemService).isTouchExplorationEnabled();
        k0Var.getClass();
        C0177e c0177e = new C0177e(E.Q(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), E.N(new Pair("accessibility_talkback_enabled", Boolean.valueOf(zIsTouchExplorationEnabled)))));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) k0Var.f1021a;
        dVar.getClass();
        dVar.a(c0177e, c0177e.c);
        c cVarG2 = g();
        D.A(A.j(cVarG2), null, null, new TestFlowViewModel$disableMimiProcessing$1(cVarG2, null), 3);
        io.mimi.sdk.testflow.util.b.a(this, true);
        TestFlowBroadcast.ACTION_RESUME.send(this);
    }
}
