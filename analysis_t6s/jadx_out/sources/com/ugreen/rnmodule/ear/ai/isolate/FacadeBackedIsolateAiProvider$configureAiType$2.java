package com.ugreen.rnmodule.ear.ai.isolate;

import com.realsil.sdk.dfu.DfuException;
import com.ugreen.aiaudio.contract.C1432a;
import com.ugreen.aiaudio.contract.C1460o;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/aiaudio/contract/G;", "Lcom/ugreen/aiaudio/contract/b;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.FacadeBackedIsolateAiProvider$configureAiType$2", f = "FacadeBackedIsolateAiProvider.kt", l = {DfuException.ERROR_DFU_HAND_SHAKE_FAILED}, m = "invokeSuspend")
final class FacadeBackedIsolateAiProvider$configureAiType$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $targetType;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacadeBackedIsolateAiProvider$configureAiType$2(c cVar, String str, Continuation<? super FacadeBackedIsolateAiProvider$configureAiType$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$targetType = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new FacadeBackedIsolateAiProvider$configureAiType$2(this.this$0, this.$targetType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.aiaudio.core.i iVar = this.this$0.f29460a;
            C1432a c1432a = new C1432a(this.$targetType);
            this.label = 1;
            obj = iVar.b(c1432a, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        G g3 = (G) obj;
        if (g3 instanceof F) {
            this.this$0.s(AiBridgeLogLevel.INFO, "setAiType success: target=" + this.$targetType, null);
            return g3;
        }
        if (!(g3 instanceof E)) {
            throw new NoWhenBranchMatchedException();
        }
        String str = this.$targetType;
        InterfaceC1473v interfaceC1473v = ((E) g3).f26980a;
        String strF = p195p6.a.f(interfaceC1473v);
        String message = interfaceC1473v.getMessage();
        StringBuilder sbO = androidx.media3.common.d.o("setAiType failed: target=", str, ", errorType=", strF, ", message=");
        sbO.append(message);
        boolean z10 = interfaceC1473v instanceof C1460o;
        this.this$0.s(z10 ? AiBridgeLogLevel.WARN : AiBridgeLogLevel.ERROR, sbO.toString(), z10 ? "AI_ENGINE_NOT_PACKAGED" : "AI_CONFIG_REJECTED");
        return g3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super G> continuation) {
        return ((FacadeBackedIsolateAiProvider$configureAiType$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
