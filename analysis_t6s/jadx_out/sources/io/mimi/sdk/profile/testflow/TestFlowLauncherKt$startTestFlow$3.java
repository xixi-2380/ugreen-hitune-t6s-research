package io.mimi.sdk.profile.testflow;

import Oa.d;
import Wb.c;
import androidx.activity.result.j;
import androidx.activity.result.k;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import io.mimi.sdk.profile.o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.profile.testflow.TestFlowLauncherKt$startTestFlow$3", f = "TestFlowLauncher.kt", l = {33}, m = "invokeSuspend")
final class TestFlowLauncherKt$startTestFlow$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onHearingTestResultsAvailable;
    final /* synthetic */ Function1 $onLoadingStateChanged;
    final /* synthetic */ H $this_startTestFlow;
    int label;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.testflow.TestFlowLauncherKt$startTestFlow$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @c(c = "io.mimi.sdk.profile.testflow.TestFlowLauncherKt$startTestFlow$3$1", f = "TestFlowLauncher.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function1 $onHearingTestResultsAvailable;
        final /* synthetic */ Function1 $onLoadingStateChanged;
        final /* synthetic */ H $this_startTestFlow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(H h10, Function1 function1, Function1 function2, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$this_startTestFlow = h10;
            this.$onHearingTestResultsAvailable = function1;
            this.$onLoadingStateChanged = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_startTestFlow, this.$onHearingTestResultsAvailable, this.$onLoadingStateChanged, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            H h10 = this.$this_startTestFlow;
            final Function1 function1 = this.$onHearingTestResultsAvailable;
            M mRequireActivity = h10.requireActivity();
            h.f(mRequireActivity, "requireActivity()");
            k activityResultRegistry = mRequireActivity.getActivityResultRegistry();
            h.g(activityResultRegistry, "activityResultRegistry");
            j jVarD = activityResultRegistry.d("io.mimi.sdk.profile.LAUNCH_TEST_FLOW", new a(mRequireActivity), new p085g5.j(new Function1() { // from class: io.mimi.sdk.profile.testflow.TestFlowLauncherKt$launchForTestFlowResult$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return m.f33901a;
                }

                public final void invoke(String str) {
                    if (str != null) {
                        Function1 function2 = function1;
                        TestFlowResultData testFlowResultData = (TestFlowResultData) io.mimi.sdk.core.j.f31635a.a(TestFlowResultData.class).b(str);
                        if (testFlowResultData != null) {
                            function2.invoke(testFlowResultData);
                        }
                    }
                }
            }, 2));
            m mVar = m.f33901a;
            jVarD.a(mVar);
            this.$onLoadingStateChanged.invoke(Oa.b.f3918a);
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestFlowLauncherKt$startTestFlow$3(Function1 function1, H h10, Function1 function2, Continuation<? super TestFlowLauncherKt$startTestFlow$3> continuation) {
        super(2, continuation);
        this.$onLoadingStateChanged = function1;
        this.$this_startTestFlow = h10;
        this.$onHearingTestResultsAvailable = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TestFlowLauncherKt$startTestFlow$3(this.$onLoadingStateChanged, this.$this_startTestFlow, this.$onHearingTestResultsAvailable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                f.b(obj);
                this.$onLoadingStateChanged.invoke(d.f3920a);
                Sa.f fVarE = io.mimi.sdk.core.d.f31337b.e();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_startTestFlow, this.$onHearingTestResultsAvailable, this.$onLoadingStateChanged, null);
                this.label = 1;
                if (o.f(fVarE, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
        } catch (Exception e10) {
            this.$onLoadingStateChanged.invoke(new Oa.c(e10));
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TestFlowLauncherKt$startTestFlow$3) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
