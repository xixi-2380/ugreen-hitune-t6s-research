package io.mimi.sdk.testflow.steps.testcompleted;

import Db.f0;
import Db.l0;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.M;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.mapapi.SDKInitializer;
import com.quick.qt.analytics.pro.j;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.tests.HearingTest;
import io.mimi.sdk.core.model.tests.MimiTestResult;
import io.mimi.sdk.core.model.tests.MimiTestResultData;
import io.mimi.sdk.core.model.tests.MimiTestResultIssue;
import io.mimi.sdk.core.model.tests.response.MimiSubmitHearingTestResponse;
import io.mimi.sdk.processing.o;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.activity.TestFlowBroadcast;
import io.mimi.sdk.testflow.activity.usecase.g;
import io.mimi.sdk.testflow.flowfactory.f;
import io.mimi.sdk.testflow.shared.p;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Hb.c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ y[] f32479u = {k.f33897a.h(new PropertyReference1Impl(c.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f32480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G1.d f32481i;
    public final Ib.a j;
    public final Ib.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Ib.d f32482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ib.c f32483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC1944d f32484n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final io.mimi.sdk.testflow.shared.f f32485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public M f32486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CompletedContentSection f32487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f32488r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Lazy f32489s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Lazy f32490t;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(TestFlowActivity testFlowActivity, f fVar, G1.d dVar, Ib.a aVar, Ib.c cVar, Ib.d dVar2, Ib.c cVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_complete_title);
        h.f(string, "ctx.getString(R.string.mimi_flow_complete_title)");
        super(new q(string, 6));
        this.f32480h = fVar;
        this.f32481i = dVar;
        this.j = aVar;
        this.k = cVar;
        this.f32482l = dVar2;
        this.f32483m = cVar2;
        this.f32484n = k.f33897a.b(CompletedContentSection.class);
        e eVar = Qa.b.f4319b;
        this.f32485o = new io.mimi.sdk.testflow.shared.f(CompletedStep$TestCompletedState.INITIAL);
        this.f32489s = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.testcompleted.CompletedStep$submitTestDataUseCase$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final d invoke() {
                c cVar3 = this.this$0;
                y[] yVarArr = c.f32479u;
                cVar3.getClass();
                return new d(io.mimi.sdk.core.d.f31337b.d());
            }
        });
        this.f32490t = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.testcompleted.CompletedStep$restoreMimiProcessingUseCase$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.testflow.activity.usecase.f invoke() {
                c cVar3 = this.this$0;
                y[] yVarArr = c.f32479u;
                cVar3.getClass();
                return new g((o) ((Oa.a) ((io.mimi.sdk.core.internal.processing.a) io.mimi.sdk.core.d.f31337b.c()).f31440b.f31322a.getValue()).f3916a);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0209  */
    /* JADX WARN: Code duplicated, block: B:78:0x020c  */
    /* JADX WARN: Code duplicated, block: B:81:0x022c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0252 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0253  */
    /* JADX WARN: Code duplicated, block: B:87:0x0259  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e9, code lost:
    
        if (r(r0, com.ugreen.iot.R.string.mimi_flow_complete_failure_header, com.ugreen.iot.R.string.mimi_flow_complete_failure_message, r3, r0.f32488r, r5) == r6) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0104, code lost:
    
        if (r(r0, com.ugreen.iot.R.string.mimi_flow_complete_failure_header, com.ugreen.iot.R.string.mimi_flow_complete_failure_message, r3, r0.f32488r, r5) == r6) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011f, code lost:
    
        if (r(r0, com.ugreen.iot.R.string.mimi_flow_complete_failure_header, com.ugreen.iot.R.string.mimi_flow_submission_results_error, r3, r0.f32488r, r5) == r6) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016c, code lost:
    
        if (kotlinx.coroutines.D.m(2000, r5) == r6) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object p(io.mimi.sdk.testflow.steps.testcompleted.c r20, io.mimi.sdk.testflow.shared.p r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.steps.testcompleted.c.p(io.mimi.sdk.testflow.steps.testcompleted.c, io.mimi.sdk.testflow.shared.p, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Enum q(c cVar, HearingTest hearingTest, ContinuationImpl continuationImpl) {
        CompletedStep$submitResults$1 completedStep$submitResults$1;
        cVar.getClass();
        if (continuationImpl instanceof CompletedStep$submitResults$1) {
            completedStep$submitResults$1 = (CompletedStep$submitResults$1) continuationImpl;
            int i3 = completedStep$submitResults$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                completedStep$submitResults$1.label = i3 - Integer.MIN_VALUE;
            } else {
                completedStep$submitResults$1 = new CompletedStep$submitResults$1(cVar, continuationImpl);
            }
        } else {
            completedStep$submitResults$1 = new CompletedStep$submitResults$1(cVar, continuationImpl);
        }
        Object objA = completedStep$submitResults$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = completedStep$submitResults$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            d dVar = (d) cVar.f32489s.getValue();
            completedStep$submitResults$1.L$0 = cVar;
            completedStep$submitResults$1.label = 1;
            objA = ((fb.a) dVar.f32491a).f30392b.a(hearingTest, completedStep$submitResults$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (c) completedStep$submitResults$1.L$0;
            kotlin.f.b(objA);
        }
        MimiSubmitHearingTestResponse mimiSubmitHearingTestResponse = (MimiSubmitHearingTestResponse) objA;
        cVar.f32480h.f32071d = mimiSubmitHearingTestResponse;
        MimiTestResult testResult = mimiSubmitHearingTestResponse.getTestResult();
        Lazy lazy = io.mimi.sdk.testflow.util.d.f32536a;
        h.g(testResult, "<this>");
        List<MimiTestResultData> results = testResult.getResults();
        if (results == null || !results.isEmpty()) {
            Iterator<T> it = results.iterator();
            while (it.hasNext()) {
                if (((MimiTestResultData) it.next()).getError() != null) {
                    MimiTestResult testResult2 = mimiSubmitHearingTestResponse.getTestResult();
                    h.g(testResult2, "<this>");
                    List<MimiTestResultData> results2 = testResult2.getResults();
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it2 = results2.iterator();
                    while (it2.hasNext()) {
                        MimiTestResultIssue error = ((MimiTestResultData) it2.next()).getError();
                        Integer numValueOf = error != null ? Integer.valueOf(error.getCode()) : null;
                        if (numValueOf != null) {
                            arrayList.add(numValueOf);
                        }
                    }
                    cVar.f32488r = s.I0(arrayList, null, null, null, null, 63);
                    Ib.d dVar2 = cVar.f32482l;
                    MimiTestResult mimiTestResult = mimiSubmitHearingTestResponse.getTestResult();
                    dVar2.getClass();
                    h.g(mimiTestResult, "mimiTestResult");
                    List<MimiTestResultData> results3 = mimiTestResult.getResults();
                    ArrayList<MimiTestResultIssue> arrayList2 = new ArrayList();
                    Iterator<T> it3 = results3.iterator();
                    while (it3.hasNext()) {
                        MimiTestResultIssue error2 = ((MimiTestResultData) it3.next()).getError();
                        if (error2 != null) {
                            arrayList2.add(error2);
                        }
                    }
                    for (MimiTestResultIssue mimiTestResultIssue : arrayList2) {
                        e eVar = Qa.b.f4319b;
                        e.t(e.y(dVar2, Ib.d.c[0]).f4320a, 3, "MimiTestResultIssue: " + mimiTestResultIssue, null);
                        h.g(mimiTestResultIssue, "mimiTestResultIssue");
                        Map mapQ0 = com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.N(new Pair("allows_retry", Boolean.FALSE)), dVar2.f2771a));
                        LinkedHashMap linkedHashMapS = androidx.media3.common.d.s(j.ai, "Mimi Test Result Error");
                        linkedHashMapS.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(mimiTestResultIssue.getCode()));
                        linkedHashMapS.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_MESSAGE, mimiTestResultIssue.getMessage());
                        ((io.mimi.sdk.core.internal.analytics.d) dVar2.f2772b).a(new f0(E.Q(mapQ0, linkedHashMapS)), null);
                    }
                    return CompletedStep$TestCompletedState.BAD_RESULT;
                }
            }
        }
        cVar.f32488r = null;
        return CompletedStep$TestCompletedState.SUCCESS;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object r(c cVar, int i3, int i10, ActivityIndicator$State activityIndicator$State, String str, ContinuationImpl continuationImpl) {
        CompletedStep$onTransition$updateContentSection$1 completedStep$onTransition$updateContentSection$1;
        if (continuationImpl instanceof CompletedStep$onTransition$updateContentSection$1) {
            completedStep$onTransition$updateContentSection$1 = (CompletedStep$onTransition$updateContentSection$1) continuationImpl;
            int i11 = completedStep$onTransition$updateContentSection$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                completedStep$onTransition$updateContentSection$1.label = i11 - Integer.MIN_VALUE;
            } else {
                completedStep$onTransition$updateContentSection$1 = new CompletedStep$onTransition$updateContentSection$1(continuationImpl);
            }
        } else {
            completedStep$onTransition$updateContentSection$1 = new CompletedStep$onTransition$updateContentSection$1(continuationImpl);
        }
        Object obj = completedStep$onTransition$updateContentSection$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = completedStep$onTransition$updateContentSection$1.label;
        if (i12 == 0) {
            kotlin.f.b(obj);
            CompletedStep$onTransition$updateContentSection$block$1 completedStep$onTransition$updateContentSection$block$1 = new CompletedStep$onTransition$updateContentSection$block$1(cVar, activityIndicator$State, null);
            if (activityIndicator$State == ActivityIndicator$State.RUNNING) {
                D.A(cVar, null, null, new CompletedStep$onTransition$updateContentSection$2(completedStep$onTransition$updateContentSection$block$1, null), 3);
            } else {
                completedStep$onTransition$updateContentSection$1.L$0 = cVar;
                completedStep$onTransition$updateContentSection$1.L$1 = str;
                completedStep$onTransition$updateContentSection$1.I$0 = i3;
                completedStep$onTransition$updateContentSection$1.I$1 = i10;
                completedStep$onTransition$updateContentSection$1.label = 1;
                if (completedStep$onTransition$updateContentSection$block$1.invoke((Object) completedStep$onTransition$updateContentSection$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = completedStep$onTransition$updateContentSection$1.I$1;
            i3 = completedStep$onTransition$updateContentSection$1.I$0;
            str = (String) completedStep$onTransition$updateContentSection$1.L$1;
            cVar = (c) completedStep$onTransition$updateContentSection$1.L$0;
            kotlin.f.b(obj);
        }
        Activity activityC = cVar.c();
        String message = activityC.getString(i10);
        h.f(message, "getString(message)");
        Lazy lazy = io.mimi.sdk.testflow.util.d.f32536a;
        if (str != null && !kotlin.text.q.N0(str)) {
            message = message + "\n[" + str + ']';
        }
        CompletedContentSection completedContentSection = cVar.f32487q;
        if (completedContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        String string = activityC.getString(i3);
        h.f(string, "getString(header)");
        h.g(message, "message");
        Eb.b bVar = completedContentSection.f32473f;
        if (bVar == null) {
            h.n("headerTitleSubtitleBinding");
            throw null;
        }
        ((TextView) bVar.f1359d).setText(string);
        ((TextView) bVar.c).setText(message);
        return m.f33901a;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32484n;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) throws IllegalAccessException {
        super.h(activity, aVar, aVar2, aVar3);
        this.f32486p = (M) activity;
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.testcompleted.CompletedContentSection");
        CompletedContentSection completedContentSection = (CompletedContentSection) aVar2;
        this.f32487q = completedContentSection;
        View viewB = completedContentSection.b();
        int i3 = R.id.include_bottomButtons;
        View viewT = p095h3.d.t(R.id.include_bottomButtons, viewB);
        if (viewT != null) {
            Eb.b bVarB = Eb.b.b(viewT);
            View viewT2 = p095h3.d.t(R.id.include_title_subtitle, viewB);
            if (viewT2 != null) {
                Eb.b bVarA = Eb.b.a(viewT2);
                ConstraintLayout constraintLayout = (ConstraintLayout) viewB;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.statusImage, viewB);
                if (lottieAnimationView != null) {
                    completedContentSection.f32472e = new Eb.c(constraintLayout, bVarB, bVarA, lottieAnimationView);
                    completedContentSection.f32473f = bVarA;
                    completedContentSection.f32474g = bVarB;
                    CompletedContentSection completedContentSection2 = this.f32487q;
                    if (completedContentSection2 == null) {
                        h.n("contentSection");
                        throw null;
                    }
                    CompletedStep$onCreate$1 completedStep$onCreate$1 = new CompletedStep$onCreate$1(this);
                    CompletedStep$onCreate$2 completedStep$onCreate$2 = new CompletedStep$onCreate$2(this);
                    completedContentSection2.c = completedStep$onCreate$1;
                    completedContentSection2.f32471d = completedStep$onCreate$2;
                    CompletedContentSection completedContentSection3 = this.f32487q;
                    if (completedContentSection3 == null) {
                        h.n("contentSection");
                        throw null;
                    }
                    int i10 = 0;
                    completedContentSection3.d(false);
                    completedContentSection3.e(false);
                    CompletedStep$TestCompletedState completedStep$TestCompletedState = CompletedStep$TestCompletedState.INITIAL;
                    CompletedStep$TestCompletedState completedStep$TestCompletedState2 = CompletedStep$TestCompletedState.SUBMIT_MEASUREMENTS;
                    io.mimi.sdk.testflow.shared.o oVar = new io.mimi.sdk.testflow.shared.o(completedStep$TestCompletedState, completedStep$TestCompletedState2, false);
                    io.mimi.sdk.testflow.shared.o oVar2 = new io.mimi.sdk.testflow.shared.o(completedStep$TestCompletedState2, CompletedStep$TestCompletedState.SUCCESS, false);
                    CompletedStep$TestCompletedState completedStep$TestCompletedState3 = CompletedStep$TestCompletedState.FAILURE;
                    io.mimi.sdk.testflow.shared.o[] oVarArr = {oVar, oVar2, new io.mimi.sdk.testflow.shared.o(completedStep$TestCompletedState2, completedStep$TestCompletedState3, true), new io.mimi.sdk.testflow.shared.o(completedStep$TestCompletedState2, CompletedStep$TestCompletedState.NETWORK_FAILURE, true), new io.mimi.sdk.testflow.shared.o(completedStep$TestCompletedState2, CompletedStep$TestCompletedState.BAD_RESULT, false), new io.mimi.sdk.testflow.shared.o(completedStep$TestCompletedState3, CompletedStep$TestCompletedState.EDIT_DIALOG, true)};
                    while (true) {
                        io.mimi.sdk.testflow.shared.f fVar = this.f32485o;
                        if (i10 >= 6) {
                            fVar.f32157d = new Function1() { // from class: io.mimi.sdk.testflow.steps.testcompleted.CompletedStep$onCreate$3

                                /* JADX INFO: renamed from: io.mimi.sdk.testflow.steps.testcompleted.CompletedStep$onCreate$3$1, reason: invalid class name */
                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                @Wb.c(c = "io.mimi.sdk.testflow.steps.testcompleted.CompletedStep$onCreate$3$1", f = "CompletedStep.kt", l = {118}, m = "invokeSuspend")
                                public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                    final /* synthetic */ p $it;
                                    int label;
                                    final /* synthetic */ c this$0;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(c cVar, p pVar, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.this$0 = cVar;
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
                                            c cVar = this.this$0;
                                            p pVar = this.$it;
                                            this.label = 1;
                                            if (c.p(cVar, pVar, this) == coroutineSingletons) {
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
                                    invoke((p) obj);
                                    return m.f33901a;
                                }

                                public final void invoke(p it) {
                                    h.g(it, "it");
                                    c cVar = this.this$0;
                                    D.A(cVar, null, null, new AnonymousClass1(cVar, it, null), 3);
                                }
                            };
                            fVar.b(CompletedStep$TestCompletedState.SUBMIT_MEASUREMENTS);
                            return;
                        } else {
                            fVar.a(oVarArr[i10]);
                            i10++;
                        }
                    }
                } else {
                    i3 = R.id.statusImage;
                }
            } else {
                i3 = R.id.include_title_subtitle;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void i() {
        super.i();
        io.mimi.sdk.testflow.shared.f fVar = this.f32485o;
        fVar.f32156b = fVar.f32155a;
        fVar.c.clear();
        this.f32488r = null;
    }

    public final void s() {
        CompletedContentSection completedContentSection = this.f32487q;
        if (completedContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        completedContentSection.d(true);
        CompletedContentSection completedContentSection2 = this.f32487q;
        if (completedContentSection2 == null) {
            h.n("contentSection");
            throw null;
        }
        completedContentSection2.e(true);
        CompletedContentSection completedContentSection3 = this.f32487q;
        if (completedContentSection3 == null) {
            h.n("contentSection");
            throw null;
        }
        completedContentSection3.c(new CompletedStep$setupNetworkFailureButtons$1(this));
        CompletedContentSection completedContentSection4 = this.f32487q;
        if (completedContentSection4 == null) {
            h.n("contentSection");
            throw null;
        }
        CompletedStep$setupNetworkFailureButtons$2 completedStep$setupNetworkFailureButtons$2 = new CompletedStep$setupNetworkFailureButtons$2(this);
        Eb.b bVar = completedContentSection4.f32474g;
        if (bVar == null) {
            h.n("bottomButtonsBinding");
            throw null;
        }
        Button button = (Button) bVar.f1359d;
        button.setText(R.string.mimi_interruption_troubleshoot_sound_action);
        io.mimi.sdk.ux.util.e.a(button, completedStep$setupNetworkFailureButtons$2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(HearingTest hearingTest, ContinuationImpl continuationImpl) throws Throwable {
        CompletedStep$submitHearingTest$1 completedStep$submitHearingTest$1;
        c cVar;
        if (continuationImpl instanceof CompletedStep$submitHearingTest$1) {
            completedStep$submitHearingTest$1 = (CompletedStep$submitHearingTest$1) continuationImpl;
            int i3 = completedStep$submitHearingTest$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                completedStep$submitHearingTest$1.label = i3 - Integer.MIN_VALUE;
            } else {
                completedStep$submitHearingTest$1 = new CompletedStep$submitHearingTest$1(this, continuationImpl);
            }
        } else {
            completedStep$submitHearingTest$1 = new CompletedStep$submitHearingTest$1(this, continuationImpl);
        }
        Object objN = completedStep$submitHearingTest$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = completedStep$submitHearingTest$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            Zc.d dVar = L.f35055b;
            CompletedStep$submitHearingTest$state$1 completedStep$submitHearingTest$state$1 = new CompletedStep$submitHearingTest$state$1(this, hearingTest, null);
            completedStep$submitHearingTest$1.L$0 = this;
            completedStep$submitHearingTest$1.label = 1;
            objN = D.N(dVar, completedStep$submitHearingTest$state$1, completedStep$submitHearingTest$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (c) completedStep$submitHearingTest$1.L$0;
            kotlin.f.b(objN);
        }
        CompletedStep$TestCompletedState completedStep$TestCompletedState = (CompletedStep$TestCompletedState) objN;
        if (b.f32478a[completedStep$TestCompletedState.ordinal()] == 2) {
            TestFlowBroadcast testFlowBroadcast = TestFlowBroadcast.ACTION_TEST_SUBMITTED;
            M m2 = cVar.f32486p;
            if (m2 == null) {
                h.n("parentActivity");
                throw null;
            }
            testFlowBroadcast.send(m2);
        } else {
            TestFlowBroadcast testFlowBroadcast2 = TestFlowBroadcast.ACTION_TEST_SUBMISSION_FAILED;
            M m3 = cVar.f32486p;
            if (m3 == null) {
                h.n("parentActivity");
                throw null;
            }
            testFlowBroadcast2.send(m3);
        }
        cVar.f32485o.b(completedStep$TestCompletedState);
        return m.f33901a;
    }
}
