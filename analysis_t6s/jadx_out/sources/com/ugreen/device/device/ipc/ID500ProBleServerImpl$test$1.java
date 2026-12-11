package com.ugreen.device.device.ipc;

import b3.s;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl", f = "ID500ProBleServer.kt", l = {186}, m = "test-XOUi-xU")
final class ID500ProBleServerImpl$test$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$test$1(f fVar, Continuation<? super ID500ProBleServerImpl$test$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ID500ProBleServerImpl$test$1 iD500ProBleServerImpl$test$1;
        Object objE;
        Object objM708constructorimpl;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        f fVar = this.this$0;
        fVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            iD500ProBleServerImpl$test$1 = this;
        } else {
            iD500ProBleServerImpl$test$1 = new ID500ProBleServerImpl$test$1(fVar, this);
        }
        Object obj2 = iD500ProBleServerImpl$test$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = iD500ProBleServerImpl$test$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            AtomicInteger atomicInteger = f.f28171a;
            a aVarK = s.k(IPCCmd.Test, null);
            iD500ProBleServerImpl$test$1.label = 1;
            objE = fVar.e(aVarK, 0L, null, iD500ProBleServerImpl$test$1);
            if (objE == coroutineSingletons) {
                objM708constructorimpl = coroutineSingletons;
            }
            if (objM708constructorimpl == coroutineSingletons) {
                return objM708constructorimpl;
            }
            return Result.m707boximpl(objM708constructorimpl);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj2);
        objE = ((Result) obj2).getValue();
        if (Result.m715isSuccessimpl(objE)) {
            byte[] bArr = ((b) objE).f28168d;
            objM708constructorimpl = Result.m708constructorimpl(bArr != null ? new String(bArr, kotlin.text.c.f35000a) : "");
        } else {
            objM708constructorimpl = Result.m708constructorimpl(objE);
        }
        if (objM708constructorimpl == coroutineSingletons) {
            return objM708constructorimpl;
        }
        return Result.m707boximpl(objM708constructorimpl);
    }
}
