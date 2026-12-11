package com.ugreen.device.device.ipc;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lcom/ugreen/device/device/ipc/b;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2$1$responseJob$1", f = "ID500ProBleServer.kt", l = {113}, m = "invokeSuspend")
public final class ID500ProBleServerImpl$request$2$1$responseJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ a $cmd;
    final /* synthetic */ Function1 $filter;
    final /* synthetic */ long $timeout;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$request$2$1$responseJob$1(f fVar, long j, a aVar, Function1 function1, Continuation<? super ID500ProBleServerImpl$request$2$1$responseJob$1> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$timeout = j;
        this.$cmd = aVar;
        this.$filter = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1(a aVar, Function1 function1, byte[] bytes) {
        IPCCmd checkCmd = aVar.f28164a;
        byte b10 = aVar.f28165b;
        h.g(bytes, "bytes");
        h.g(checkCmd, "checkCmd");
        if (bytes.length < 7 || bytes[0] != -67 || bytes[1] != checkCmd.getCmd() || bytes[2] != b10) {
            return false;
        }
        Object objE = p000a.b.E(bytes);
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objE);
        if (thM711exceptionOrNullimpl != null) {
            boolean z10 = l.f27667a;
            AtomicInteger atomicInteger = f.f28171a;
            Log.e("ID500ProBleServer", "parse DevRespPacket failed: " + kotlin.text.g.d(bytes) + ", error: " + thM711exceptionOrNullimpl);
        }
        kotlin.f.b(objE);
        b bVar = (b) objE;
        if (bVar.c != 0 || function1 == null) {
            return true;
        }
        return ((Boolean) function1.invoke(bVar)).booleanValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new ID500ProBleServerImpl$request$2$1$responseJob$1(this.this$0, this.$timeout, this.$cmd, this.$filter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            this.this$0.getClass();
            new e(this.$cmd, this.$filter);
            this.label = 1;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Object value = ((Result) obj).getValue();
        a aVar = this.$cmd;
        if (Result.m715isSuccessimpl(value)) {
            byte[] bArr = (byte[]) value;
            boolean z10 = l.f27667a;
            AtomicInteger atomicInteger = f.f28171a;
            Log.d("ID500ProBleServer", "request cmd: " + aVar + " result data: " + bArr);
            Object objE = p000a.b.E(bArr);
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objE);
            if (thM711exceptionOrNullimpl != null) {
                Log.e("ID500ProBleServer", "parse DevRespPacket failed: " + kotlin.text.g.d(bArr) + ", error: " + thM711exceptionOrNullimpl);
            }
            kotlin.f.b(objE);
            objM708constructorimpl = Result.m708constructorimpl((b) objE);
        } else {
            objM708constructorimpl = Result.m708constructorimpl(value);
        }
        return Result.m707boximpl(objM708constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<b>> continuation) {
        return ((ID500ProBleServerImpl$request$2$1$responseJob$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
