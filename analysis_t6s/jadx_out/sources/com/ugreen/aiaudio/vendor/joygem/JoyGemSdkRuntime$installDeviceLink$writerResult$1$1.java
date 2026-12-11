package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.C1446h;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.vendor.joygem.JoyGemSdkRuntime$installDeviceLink$writerResult$1$1", f = "JoyGemSdkRuntime.kt", l = {375}, m = "invokeSuspend")
final class JoyGemSdkRuntime$installDeviceLink$writerResult$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $characteristicId;
    final /* synthetic */ String $deviceId;
    final /* synthetic */ byte[] $payload;
    final /* synthetic */ String $serviceId;
    int label;
    final /* synthetic */ w this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoyGemSdkRuntime$installDeviceLink$writerResult$1$1(w wVar, String str, String str2, String str3, byte[] bArr, Continuation<? super JoyGemSdkRuntime$installDeviceLink$writerResult$1$1> continuation) {
        super(2, continuation);
        this.this$0 = wVar;
        this.$deviceId = str;
        this.$serviceId = str2;
        this.$characteristicId = str3;
        this.$payload = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new JoyGemSdkRuntime$installDeviceLink$writerResult$1$1(this.this$0, this.$deviceId, this.$serviceId, this.$characteristicId, this.$payload, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.aiisolate.bridge.e eVar = this.this$0.f27348e;
            String str = this.$deviceId;
            C1446h c1446h = new C1446h(this.$serviceId, this.$characteristicId);
            byte[] bArr = this.$payload;
            this.label = 1;
            obj = eVar.b(str, c1446h, bArr, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        if (((G) obj) instanceof E) {
            w.e(this.this$0, AiDiagnosticLevel.ERROR, "JOYGEM_DEVICE_TRANSPORT", "device_write_failed", null, 24);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((JoyGemSdkRuntime$installDeviceLink$writerResult$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
