package com.ugreen.rnmodule.ear.ai.isolate;

import android.content.Context;
import com.ugreen.iot.viewModel.w0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.InterfaceC2127p;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.p0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.UnifiedAiAssistantController$startRecording$2", f = "UnifiedAiAssistantController.kt", l = {172}, m = "invokeSuspend")
final class UnifiedAiAssistantController$startRecording$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $from;
    final /* synthetic */ d $p;
    final /* synthetic */ int $recordingType;
    final /* synthetic */ InterfaceC2127p $startSignal;
    final /* synthetic */ String $to;
    final /* synthetic */ int $type;
    Object L$0;
    int label;
    final /* synthetic */ n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifiedAiAssistantController$startRecording$2(n nVar, String str, String str2, int i3, int i10, d dVar, Context context, InterfaceC2127p interfaceC2127p, Continuation<? super UnifiedAiAssistantController$startRecording$2> continuation) {
        super(2, continuation);
        this.this$0 = nVar;
        this.$from = str;
        this.$to = str2;
        this.$recordingType = i3;
        this.$type = i10;
        this.$p = dVar;
        this.$context = context;
        this.$startSignal = interfaceC2127p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UnifiedAiAssistantController$startRecording$2(this.this$0, this.$from, this.$to, this.$recordingType, this.$type, this.$p, this.$context, this.$startSignal, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Ref$ObjectRef ref$ObjectRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            n nVar = this.this$0;
            String str2 = this.$from;
            String str3 = this.$to;
            int i10 = this.$recordingType;
            int i11 = this.$type;
            StringBuilder sbO = androidx.media3.common.d.o("startRecording from=", str2, ", to=", str3, ", recordingType=");
            sbO.append(i10);
            sbO.append(", type=");
            sbO.append(i11);
            String string = sbO.toString();
            nVar.getClass();
            n.m(string);
            d dVar = this.$p;
            Context context = this.$context;
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar == null || (str = aVar.f4692a) == null) {
                str = "";
            }
            InterfaceC2082i interfaceC2082iC = dVar.c(context, str, this.$recordingType, this.$type, this.$from, this.$to);
            w0 w0Var = new w0(this.$startSignal, ref$BooleanRef, ref$ObjectRef2, this.this$0, 1);
            this.L$0 = ref$ObjectRef2;
            this.label = 1;
            if (interfaceC2082iC.c(w0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            kotlin.f.b(obj);
        }
        if (!((p0) this.$startSignal).W()) {
            ((C2128q) this.$startSignal).Y(new Integer(ve.a.Q((Integer) ref$ObjectRef.element)));
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((UnifiedAiAssistantController$startRecording$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
