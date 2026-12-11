package com.ugreen.iot.viewModel;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LogViewModel$uploadLog$1", f = "LogViewModel.kt", l = {24}, m = "invokeSuspend")
final class LogViewModel$uploadLog$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function1 $onResult;
    int label;
    final /* synthetic */ C1611c0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogViewModel$uploadLog$1(Context context, Function1 function1, C1611c0 c1611c0, Continuation<? super LogViewModel$uploadLog$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$onResult = function1;
        this.this$0 = c1611c0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$0(Function1 function1, C1611c0 c1611c0, List list, File file) {
        kotlin.m mVar = kotlin.m.f33901a;
        if (file == null) {
            function1.invoke(new Y(""));
            return mVar;
        }
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(c1611c0), null, null, new LogViewModel$uploadLog$1$1$1(c1611c0, file, list, function1, null), 3);
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1(Function1 function1, int i3) {
        function1.invoke(new X("Log packaging failed"));
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LogViewModel$uploadLog$1(this.$context, this.$onResult, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            boolean z10 = com.ugreen.common.l.f27667a;
            ArrayList arrayListC = com.ugreen.common.k.c(this.$context, null, null);
            Context context = this.$context;
            final Function1 function1 = this.$onResult;
            C1607a0 c1607a0 = new C1607a0(function1, this.this$0, arrayListC, 0);
            Function1 function2 = new Function1() { // from class: com.ugreen.iot.viewModel.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LogViewModel$uploadLog$1.invokeSuspend$lambda$1(function1, ((Integer) obj2).intValue());
                }
            };
            this.label = 1;
            if (com.ugreen.common.k.e(context, arrayListC, c1607a0, function2, this) == coroutineSingletons) {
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((LogViewModel$uploadLog$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
