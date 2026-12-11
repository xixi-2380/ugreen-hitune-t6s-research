package com.ugreen.device.device.ipc;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl", f = "ID500ProBleServer.kt", l = {84, 87}, m = "initServer-IoAF18A")
final class ID500ProBleServerImpl$initServer$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$initServer$1(f fVar, Continuation<? super ID500ProBleServerImpl$initServer$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ID500ProBleServerImpl$initServer$1 iD500ProBleServerImpl$initServer$1;
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        f fVar = this.this$0;
        fVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            iD500ProBleServerImpl$initServer$1 = this;
        } else {
            iD500ProBleServerImpl$initServer$1 = new ID500ProBleServerImpl$initServer$1(fVar, this);
        }
        Object obj2 = iD500ProBleServerImpl$initServer$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = iD500ProBleServerImpl$initServer$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            boolean z10 = l.f27667a;
            Log.d("ID500ProBleServer", "initServer");
            iD500ProBleServerImpl$initServer$1.label = 1;
            throw null;
        }
        m mVar = m.f33901a;
        if (i10 == 1) {
            kotlin.f.b(obj2);
            Object value = ((Result) obj2).getValue();
            boolean z11 = l.f27667a;
            Log.d("ID500ProBleServer", "receiver.startNotify() 结果: " + Result.m716toStringimpl(value));
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
            if (thM711exceptionOrNullimpl != null) {
                objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl));
            } else {
                iD500ProBleServerImpl$initServer$1.label = 2;
                objM708constructorimpl = Result.m708constructorimpl(mVar);
                if (objM708constructorimpl == coroutineSingletons) {
                    objM708constructorimpl2 = coroutineSingletons;
                }
            }
            if (objM708constructorimpl2 == coroutineSingletons) {
                return objM708constructorimpl2;
            }
            return Result.m707boximpl(objM708constructorimpl2);
        }
        if (i10 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj2);
        objM708constructorimpl = ((Result) obj2).getValue();
        boolean z12 = l.f27667a;
        Log.d("ID500ProBleServer", "authStrategy.authenticate 结果: " + Result.m716toStringimpl(objM708constructorimpl));
        Throwable thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        objM708constructorimpl2 = thM711exceptionOrNullimpl2 != null ? Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl2)) : Result.m708constructorimpl(mVar);
        if (objM708constructorimpl2 == coroutineSingletons) {
            return objM708constructorimpl2;
        }
        return Result.m707boximpl(objM708constructorimpl2);
    }
}
