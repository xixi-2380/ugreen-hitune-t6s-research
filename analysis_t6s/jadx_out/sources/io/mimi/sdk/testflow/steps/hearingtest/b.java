package io.mimi.sdk.testflow.steps.hearingtest;

import Db.C0178f;
import Db.l0;
import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import androidx.appcompat.widget.d1;
import androidx.fragment.app.M;
import androidx.p011lifecycle.C;
import b3.s;
import com.ugreen.iot.R;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.hte.TestStatusType;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.shared.Interruption;
import io.mimi.sdk.testflow.shared.e;
import io.mimi.sdk.testflow.shared.f;
import io.mimi.sdk.testflow.shared.i;
import io.mimi.sdk.testflow.shared.k;
import io.mimi.sdk.testflow.shared.o;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.StepFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.channels.c;
import kotlinx.coroutines.channels.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends Hb.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final HteStepState[] f32278A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final HteStepState[] f32279B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final p051dc.a f32280C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public HteStepState f32281D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f32282E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final c f32283F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final o[] f32284G;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TestScriptType f32285l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final EarSideType f32286m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p289y3.a f32287n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final io.mimi.sdk.testflow.hte.c f32288o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableInterruptionData f32289p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ib.a f32290q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ib.b f32291r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Ib.b f32292s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Ib.b f32293t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f32294u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e f32295v;
    public k w;
    public final Lazy x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Lazy f32296y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Set f32297z;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final /* synthetic */ y[] f32275I = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(b.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final s f32274H = new s(23);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static boolean f32276J = true;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static boolean f32277K = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(TestScriptType testScriptType, EarSideType earSide, final Boolean bool, final p051dc.a aVar, p289y3.a aVar2, io.mimi.sdk.testflow.hte.c cVar, MutableInterruptionData mutableInterruptionData, q qVar, Ib.a aVar3, Ib.b bVar, Ib.b bVar2, Ib.b bVar3) {
        super(new Hb.b(new n(qVar, null, null, 30)));
        h.g(testScriptType, "testScriptType");
        h.g(earSide, "earSide");
        this.f32285l = testScriptType;
        this.f32286m = earSide;
        this.f32287n = aVar2;
        this.f32288o = cVar;
        this.f32289p = mutableInterruptionData;
        this.f32290q = aVar3;
        this.f32291r = bVar;
        this.f32292s = bVar2;
        this.f32293t = bVar3;
        p031c5.e eVar = Qa.b.f4319b;
        this.x = d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$interruptionListener$2

            /* JADX INFO: renamed from: io.mimi.sdk.testflow.steps.hearingtest.HteStep$interruptionListener$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
                public AnonymousClass1(Object obj) {
                    super(1, obj, b.class, "convertBeforeInterruptionState", "convertBeforeInterruptionState(Lio/mimi/sdk/testflow/steps/hearingtest/HteStepState;)Lio/mimi/sdk/testflow/steps/hearingtest/HteStepState;", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final HteStepState invoke(HteStepState p3) {
                    h.g(p3, "p0");
                    b bVar = (b) this.receiver;
                    s sVar = b.f32274H;
                    bVar.getClass();
                    int i3 = a.f32272a[p3.ordinal()];
                    if (i3 == 1) {
                        p3 = HteStepState.START_PROMPT;
                    } else if (i3 == 2) {
                        p3 = HteStepState.BUTTON_RELEASED;
                    }
                    if (bVar.s().f32156b != HteStepState.INTERRUPTION_PAUSED || p.c0(p3, bVar.f32278A)) {
                        return (b.f32276J && bVar.f32297z.contains(p3)) ? HteStepState.START_PROMPT : p3;
                    }
                    bVar.f32281D = p3;
                    return HteStepState.USER_PAUSED;
                }
            }

            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.testflow.shared.n invoke() {
                return new io.mimi.sdk.testflow.shared.n(HteStepState.INTERRUPTION, this.this$0.s(), new AnonymousClass1(this.this$0));
            }
        });
        this.f32296y = d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$stateMachine$2
            @Override // p051dc.a
            public final f invoke() {
                return new f(HteStepState.UNINITIALIZED);
            }
        });
        HteStepState hteStepState = HteStepState.BUTTON_RELEASED;
        HteStepState hteStepState2 = HteStepState.BUTTON_PRESSED;
        HteStepState hteStepState3 = HteStepState.TOO_SHORT;
        HteStepState hteStepState4 = HteStepState.REVERSAL_DONE;
        this.f32297z = p.U0(new HteStepState[]{hteStepState, hteStepState2, hteStepState3, hteStepState4});
        HteStepState hteStepState5 = HteStepState.USER_PAUSED;
        this.f32278A = new HteStepState[]{hteStepState5, HteStepState.EXIT_CONFIRMATION};
        HteStepState hteStepState6 = HteStepState.INTERRUPTION;
        HteStepState hteStepState7 = HteStepState.INTERRUPTION_PAUSED;
        HteStepState hteStepState8 = HteStepState.HTE_FAILURE;
        this.f32279B = new HteStepState[]{hteStepState6, hteStepState7, hteStepState8};
        this.f32280C = new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$interruptionConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x003e  */
            @Override // p051dc.a
            public final i invoke() {
                boolean z10;
                boolean z11 = ((this.this$0.f32287n instanceof io.mimi.sdk.testflow.flowfactory.a) && h.b(bool, Boolean.TRUE)) ? false : true;
                p289y3.a aVar4 = this.this$0.f32287n;
                boolean z12 = aVar4 instanceof io.mimi.sdk.testflow.flowfactory.a;
                Integer num = (Integer) aVar.invoke();
                TestScriptType testScriptType2 = this.this$0.f32285l;
                if (testScriptType2 == TestScriptType.PTT || testScriptType2 == TestScriptType.PTT_6_OCT) {
                    b.f32274H.getClass();
                    if (b.f32277K) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return new i(z10, z11, z12, aVar4, num);
            }
        };
        this.f32283F = l.a(0, 7, null);
        HteStepState hteStepState9 = HteStepState.UNINITIALIZED;
        HteStepState hteStepState10 = HteStepState.START_PROMPT;
        o[] oVarArr = {new o(hteStepState9, hteStepState10, false), new o(hteStepState9, hteStepState8, false), new o(hteStepState10, hteStepState8, true), new o(hteStepState, hteStepState8, false), new o(hteStepState2, hteStepState8, false), new o(hteStepState10, hteStepState, true), new o(hteStepState, hteStepState2, true), new o(hteStepState, hteStepState4, true), new o(hteStepState4, hteStepState2, false), new o(hteStepState5, HteStepState.ALL_REVERSALS_DONE, false)};
        HteStepState[] hteStepStateArr = {hteStepState2, hteStepState, hteStepState4};
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 3; i3++) {
            HteStepState hteStepState11 = hteStepStateArr[i3];
            kotlin.collections.y.l0(t.b0(new o(hteStepState11, HteStepState.TOO_SHORT, true), new o(hteStepState11, HteStepState.ALL_REVERSALS_DONE, false)), arrayList);
        }
        HteStepState[] hteStepStateArrValues = HteStepState.values();
        ArrayList arrayList2 = new ArrayList();
        for (HteStepState hteStepState12 : hteStepStateArrValues) {
            if (!p.c0(hteStepState12, this.f32279B) && !p.c0(hteStepState12, this.f32278A)) {
                arrayList2.add(hteStepState12);
            }
        }
        ArrayList arrayList3 = new ArrayList(u.h0(arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new o((HteStepState) it.next(), HteStepState.INTERRUPTION, true));
        }
        HteStepState[] hteStepStateArrValues2 = HteStepState.values();
        ArrayList arrayList4 = new ArrayList();
        for (HteStepState hteStepState13 : hteStepStateArrValues2) {
            if (!t.b0(HteStepState.USER_PAUSED, HteStepState.ALL_REVERSALS_DONE).contains(hteStepState13) && !p.c0(hteStepState13, this.f32279B)) {
                arrayList4.add(hteStepState13);
            }
        }
        ArrayList arrayList5 = new ArrayList(u.h0(arrayList4));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(new o((HteStepState) it2.next(), HteStepState.USER_PAUSED, true));
        }
        o[] oVarArr2 = {new o(HteStepState.INTERRUPTION, HteStepState.INTERRUPTION_PAUSED, false)};
        HteStepState[] hteStepStateArr2 = this.f32278A;
        ArrayList arrayList6 = new ArrayList(hteStepStateArr2.length);
        for (HteStepState hteStepState14 : hteStepStateArr2) {
            arrayList6.add(new o(HteStepState.INTERRUPTION_PAUSED, hteStepState14, false));
        }
        o[] oVarArr3 = (o[]) p.I0(oVarArr2, arrayList6);
        HteStepState[] hteStepStateArrValues3 = HteStepState.values();
        ArrayList arrayList7 = new ArrayList();
        for (HteStepState hteStepState15 : hteStepStateArrValues3) {
            if (hteStepState15 != HteStepState.EXIT_CONFIRMATION) {
                arrayList7.add(hteStepState15);
            }
        }
        ArrayList arrayList8 = new ArrayList(u.h0(arrayList7));
        Iterator it3 = arrayList7.iterator();
        while (it3.hasNext()) {
            arrayList8.add(new o((HteStepState) it3.next(), HteStepState.EXIT_CONFIRMATION, true));
        }
        Object[] objArrI0 = p.I0(p.I0(p.I0(oVarArr, arrayList), arrayList3), arrayList5);
        int length = objArrI0.length;
        int length2 = oVarArr3.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArrI0, length + length2);
        System.arraycopy(oVarArr3, 0, objArrCopyOf, length, length2);
        h.d(objArrCopyOf);
        this.f32284G = (o[]) p.I0(objArrCopyOf, arrayList8);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0102, code lost:
    
        if (r9.E(r10, r11, r1) == r2) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0129, code lost:
    
        if (r9.E(r10, r11, r1) == r2) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012b, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object p(io.mimi.sdk.testflow.steps.hearingtest.b r9, io.mimi.sdk.testflow.steps.hearingtest.HteStepState r10, io.mimi.sdk.testflow.steps.hearingtest.HteStepState r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.steps.hearingtest.b.p(io.mimi.sdk.testflow.steps.hearingtest.b, io.mimi.sdk.testflow.steps.hearingtest.HteStepState, io.mimi.sdk.testflow.steps.hearingtest.HteStepState, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void A(boolean z10) {
        if (z10) {
            if (this.f32297z.contains(s().f32156b)) {
                D.A(this, null, null, new HteStep$setPlaying$1(this, null), 3);
                return;
            }
        }
        if (z10) {
            p031c5.e.t(r().f4320a, 4, d1.p(z10 ? "PLAY" : "PAUSE", " but skipping.", new StringBuilder("Requested ")), null);
            return;
        }
        Object objF = this.f32288o.f();
        if (Result.m714isFailureimpl(objF)) {
            p031c5.e.t(r().f4320a, 5, "Failed to stop HTE - e: " + Result.m711exceptionOrNullimpl(objF), null);
        }
        k kVarQ = q();
        p031c5.e.t(kVarQ.c().f4320a, 3, "Stopping Phone Volume Monitor", null);
        io.mimi.sdk.testflow.util.k kVar = kVarQ.k;
        if (kVar != null) {
            kVar.c();
        }
    }

    public final void B(final p051dc.a aVar) {
        J.c.O(c(), R.string.mimi_interruption_absolute_volume_failed_title, R.string.mimi_interruption_absolute_volume_failed_description, R.string.mimi_interruption_absolute_volume_failed_action_confirmation, R.string.mimi_interruption_absolute_volume_failed_exit, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$showHteFailureDialog$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m655invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m655invoke() {
                aVar.invoke();
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$showHteFailureDialog$2
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m656invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m656invoke() {
                b bVar = this.this$0;
                s sVar = b.f32274H;
                bVar.c().finish();
            }
        }, null).show();
    }

    public final void C(HteStepState state) throws IllegalAccessException {
        h.g(state, "state");
        s().b(state);
        p031c5.e.t(r().f4320a, 4, "transitionToState(state: " + state + ')', null);
    }

    public final void D() throws IllegalAccessException {
        HteStepState hteStepState = this.f32281D;
        if (hteStepState == null) {
            h.n("stateBeforePaused");
            throw null;
        }
        int i3 = a.f32272a[hteStepState.ordinal()];
        if (i3 == 1) {
            hteStepState = HteStepState.START_PROMPT;
        } else if (i3 == 2) {
            hteStepState = HteStepState.BUTTON_RELEASED;
        }
        C(hteStepState);
    }

    public abstract Object E(HteStepState hteStepState, HteStepState hteStepState2, Continuation continuation);

    @Override // io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d e() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d f() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) throws Exception {
        io.mimi.sdk.testflow.hte.c cVar = this.f32288o;
        super.h(activity, aVar, aVar2, aVar3);
        f fVarS = s();
        for (o oVar : this.f32284G) {
            fVarS.a(oVar);
        }
        s().f32157d = new Function1() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$onCreate$2

            /* JADX INFO: renamed from: io.mimi.sdk.testflow.steps.hearingtest.HteStep$onCreate$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "io.mimi.sdk.testflow.steps.hearingtest.HteStep$onCreate$2$1", f = "HteStep.kt", l = {150}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ io.mimi.sdk.testflow.shared.p $it;
                int label;
                final /* synthetic */ b this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(b bVar, io.mimi.sdk.testflow.shared.p pVar, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = bVar;
                    this.$it = pVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<m> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$it, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 == 0) {
                        kotlin.f.b(obj);
                        c cVar = this.this$0.f32283F;
                        io.mimi.sdk.testflow.shared.p pVar = this.$it;
                        this.label = 1;
                        if (cVar.s(pVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.f.b(obj);
                    }
                    return m.f33901a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(B b10, Continuation<? super m> continuation) {
                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((io.mimi.sdk.testflow.shared.p) obj);
                return m.f33901a;
            }

            public final void invoke(io.mimi.sdk.testflow.shared.p it) {
                h.g(it, "it");
                b bVar = this.this$0;
                D.A(bVar, null, null, new AnonymousClass1(bVar, it, null), 3);
            }
        };
        u(new HteStep$onCreate$3(this));
        D.A(this, null, null, new HteStep$observeTransitionsQueue$1(this, null), 3);
        try {
            cVar.j((M) activity, this.f32285l, this.f32286m);
            p031c5.e.t(r().f4320a, 3, "Progress after init: " + cVar.i(), null);
            C(HteStepState.START_PROMPT);
        } catch (Exception e10) {
            x();
            throw e10;
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void j() {
        q().l();
        this.f32282E = false;
        f fVarS = s();
        fVarS.f32156b = fVarS.f32155a;
        fVarS.c.clear();
        this.f32288o.shutdown();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [io.mimi.sdk.testflow.steps.hearingtest.HteStep$onFragmentCreated$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.mimi.sdk.testflow.steps.hearingtest.HteStep$onFragmentCreated$1$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v3, types: [io.mimi.sdk.testflow.steps.hearingtest.HteStep$onFragmentCreated$1$3, kotlin.jvm.internal.Lambda] */
    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) throws Throwable {
        M mRequireActivity = stepFragment.requireActivity();
        h.f(mRequireActivity, "fragment.requireActivity()");
        e eVar = new e(mRequireActivity);
        eVar.f32133i = new Function1() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$onFragmentCreated$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                h.g(it, "it");
                this.this$0.f32290q.c(it);
            }
        };
        eVar.j = new Function1() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$onFragmentCreated$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                h.g(it, "it");
                this.this$0.f32291r.a(it);
            }
        };
        eVar.k = new Function1() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$onFragmentCreated$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                h.g(it, "it");
                this.this$0.f32292s.a(it);
            }
        };
        eVar.f32134l = new Function1() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$onFragmentCreated$1$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                h.g(it, "it");
                Ib.b bVar = this.this$0.f32293t;
                bVar.getClass();
                ((io.mimi.sdk.core.internal.analytics.d) bVar.c).a(new C0178f(l0.d(l0.c(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), bVar.f2767b), it), bVar.f2768d)), null);
            }
        };
        this.f32295v = eVar;
        Context contextRequireContext = stepFragment.requireContext();
        h.f(contextRequireContext, "fragment.requireContext()");
        C viewLifecycleOwner = stepFragment.getViewLifecycleOwner();
        h.f(viewLifecycleOwner, "fragment.viewLifecycleOwner");
        e eVar2 = this.f32295v;
        if (eVar2 == null) {
            h.n("bottomDialogManager");
            throw null;
        }
        io.mimi.sdk.testflow.shared.environmentmeter.f fVar = new io.mimi.sdk.testflow.shared.environmentmeter.f();
        p289y3.a aVar = this.f32287n;
        io.mimi.sdk.testflow.flowfactory.a aVar2 = aVar instanceof io.mimi.sdk.testflow.flowfactory.a ? (io.mimi.sdk.testflow.flowfactory.a) aVar : null;
        io.mimi.sdk.testflow.shared.volume.b bVar = aVar2 != null ? new io.mimi.sdk.testflow.shared.volume.b(new io.mimi.sdk.testflow.shared.volume.c(aVar2.k)) : null;
        i iVar = (i) this.f32280C.invoke();
        p031c5.e.t(r().f4320a, 4, "HTEStep with interruption config: " + iVar, null);
        this.w = new k(contextRequireContext, viewLifecycleOwner, eVar2, fVar, bVar, iVar, this.f32289p, (io.mimi.sdk.testflow.shared.n) this.x.getValue());
        q().i();
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final boolean l(MenuItem menuItem) {
        y(menuItem.getItemId());
        return true;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public void m() throws IllegalAccessException {
        q().f();
        A(false);
        HteStepState hteStepState = (HteStepState) s().f32156b;
        if (p.c0(hteStepState, this.f32278A)) {
            return;
        }
        if (p.c0(hteStepState, this.f32279B)) {
            C(HteStepState.INTERRUPTION_PAUSED);
        } else {
            C(HteStepState.USER_PAUSED);
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public void o() throws Throwable {
        this.f32288o.d(new Function1() { // from class: io.mimi.sdk.testflow.steps.hearingtest.HteStep$onResume$1

            /* JADX INFO: renamed from: io.mimi.sdk.testflow.steps.hearingtest.HteStep$onResume$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "io.mimi.sdk.testflow.steps.hearingtest.HteStep$onResume$1$1", f = "HteStep.kt", l = {}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ TestStatusType $it;
                int label;
                final /* synthetic */ b this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(b bVar, TestStatusType testStatusType, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = bVar;
                    this.$it = testStatusType;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<m> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$it, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws IllegalAccessException {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.f.b(obj);
                    b bVar = this.this$0;
                    TestStatusType testStatusType = this.$it;
                    s sVar = b.f32274H;
                    if (bVar.f32297z.contains(bVar.s().f32156b)) {
                        bVar.z(testStatusType, bVar.f32282E);
                    } else {
                        p031c5.e.t(bVar.r().f4320a, 4, "Test status changed to " + testStatusType + " but skipping.", null);
                    }
                    return m.f33901a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(B b10, Continuation<? super m> continuation) {
                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((TestStatusType) obj);
                return m.f33901a;
            }

            public final void invoke(TestStatusType it) {
                h.g(it, "it");
                b bVar = this.this$0;
                Zc.e eVar = L.f35054a;
                D.A(bVar, kotlinx.coroutines.internal.m.f35302a, null, new AnonymousClass1(bVar, it, null), 2);
            }
        });
        q().h();
    }

    public final k q() {
        k kVar = this.w;
        if (kVar != null) {
            return kVar;
        }
        h.n("interruptionManager");
        throw null;
    }

    public final Qa.b r() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f32275I[0]);
    }

    public final f s() {
        return (f) this.f32296y.getValue();
    }

    public final void t(boolean z10) {
        p031c5.e.t(r().f4320a, 4, "hteSetResponding(resp: " + z10 + ')', null);
        if (this.f32297z.contains(s().f32156b)) {
            this.f32282E = z10;
            io.mimi.sdk.testflow.hte.c cVar = this.f32288o;
            cVar.h(z10);
            z(cVar.b(), this.f32282E);
            return;
        }
        p031c5.e.t(r().f4320a, 4, "Responding status changed to " + z10 + " but skipping.", null);
    }

    public abstract void u(Function1 function1);

    public void v() {
        Object objF = this.f32288o.f();
        if (Result.m714isFailureimpl(objF)) {
            p031c5.e.t(r().f4320a, 5, "Failed to stop HTE - e: " + Result.m711exceptionOrNullimpl(objF), null);
        }
        q().f();
        d().j(io.mimi.sdk.ux.flow.i.f32578a);
    }

    public abstract void x();

    public abstract void y(int i3);

    public final void z(TestStatusType testStatusType, boolean z10) throws IllegalAccessException {
        HteStepState hteStepState;
        p031c5.e.t(r().f4320a, 4, "onTestStatusChanged(status: " + testStatusType + ", responding: " + z10 + ") - earSide: " + this.f32286m, null);
        int i3 = a.f32273b[testStatusType.ordinal()];
        if (i3 == 1) {
            hteStepState = z10 ? HteStepState.BUTTON_PRESSED : HteStepState.BUTTON_RELEASED;
        } else if (i3 == 2) {
            hteStepState = HteStepState.TOO_SHORT;
        } else if (i3 != 3) {
            if (i3 == 4) {
                int i10 = this.f32294u;
                this.f32294u = i10 + 1;
                if (i10 >= 1) {
                    p031c5.e.t(r().f4320a, 3, "Ignoring INACTIVITY interruption as limit reached", null);
                } else {
                    p031c5.e.t(r().f4320a, 3, "Requesting INACTIVITY interruption", null);
                    k kVarQ = q();
                    Interruption interruption = Interruption.INACTIVITY;
                    h.g(interruption, "interruption");
                    kVarQ.a(interruption);
                }
            }
            hteStepState = null;
        } else {
            hteStepState = HteStepState.ALL_REVERSALS_DONE;
        }
        if (hteStepState != null) {
            C(hteStepState);
            return;
        }
        p031c5.e.t(r().f4320a, 4, "onTestStatusChanged - No state change action taken for " + testStatusType, null);
    }
}
