package com.ugreen.device.device.ipc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2$1$sendJob$1", f = "ID500ProBleServer.kt", l = {111}, m = "invokeSuspend")
public final class ID500ProBleServerImpl$request$2$1$sendJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ a $cmd;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$request$2$1$sendJob$1(f fVar, a aVar, Continuation<? super ID500ProBleServerImpl$request$2$1$sendJob$1> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$cmd = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new ID500ProBleServerImpl$request$2$1$sendJob$1(this.this$0, this.$cmd, continuation);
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
            return Result.m707boximpl(((Result) obj).getValue());
        }
        kotlin.f.b(obj);
        this.this$0.getClass();
        a aVar = this.$cmd;
        byte[] bArr = aVar.c;
        int length = bArr != null ? bArr.length : 0;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 5);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put((byte) -67);
        byteBufferAllocate.put(aVar.f28164a.getCmd());
        byteBufferAllocate.put(aVar.f28165b);
        byteBufferAllocate.putShort((short) length);
        if (bArr != null) {
            byteBufferAllocate.put(bArr);
        }
        h.f(byteBufferAllocate.array(), "array(...)");
        this.label = 1;
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<m>> continuation) {
        return ((ID500ProBleServerImpl$request$2$1$sendJob$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
