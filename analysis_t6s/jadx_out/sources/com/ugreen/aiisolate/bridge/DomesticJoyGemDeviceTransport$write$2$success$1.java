package com.ugreen.aiisolate.bridge;

import com.ugreen.aiaudio.contract.C1446h;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiisolate.bridge.DomesticJoyGemDeviceTransport$write$2$success$1", f = "DomesticJoyGemPorts.kt", l = {341}, m = "invokeSuspend")
final class DomesticJoyGemDeviceTransport$write$2$success$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ C1446h $endpoint;
    final /* synthetic */ String $normalizedDeviceId;
    final /* synthetic */ byte[] $payload;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DomesticJoyGemDeviceTransport$write$2$success$1(String str, C1446h c1446h, byte[] bArr, Continuation<? super DomesticJoyGemDeviceTransport$write$2$success$1> continuation) {
        super(2, continuation);
        this.$normalizedDeviceId = str;
        this.$endpoint = c1446h;
        this.$payload = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new DomesticJoyGemDeviceTransport$write$2$success$1(this.$normalizedDeviceId, this.$endpoint, this.$payload, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        String str = this.$normalizedDeviceId;
        C1446h c1446h = this.$endpoint;
        byte[] bArr = this.$payload;
        this.L$0 = str;
        this.L$1 = c1446h;
        this.L$2 = bArr;
        this.label = 1;
        C2122k c2122k = new C2122k(1, J.c.J(this));
        c2122k.r();
        HashMap map = I5.f.f2672a;
        I5.f.i(str, c1446h.f27060a, c1446h.f27061b, bArr, new c(c2122k, 1));
        Object objQ = c2122k.q();
        return objQ == coroutineSingletons ? coroutineSingletons : objQ;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Boolean> continuation) {
        return ((DomesticJoyGemDeviceTransport$write$2$success$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
