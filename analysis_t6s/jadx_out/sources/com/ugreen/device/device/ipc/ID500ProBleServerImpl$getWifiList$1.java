package com.ugreen.device.device.ipc;

import b3.s;
import com.alibaba.fastjson.asm.Opcodes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl", f = "ID500ProBleServer.kt", l = {Opcodes.IFNONNULL}, m = "getWifiList-AlWCoAE")
final class ID500ProBleServerImpl$getWifiList$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$getWifiList$1(f fVar, Continuation<? super ID500ProBleServerImpl$getWifiList$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ID500ProBleServerImpl$getWifiList$1 iD500ProBleServerImpl$getWifiList$1;
        List list;
        Object value;
        Object objM708constructorimpl;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        f fVar = this.this$0;
        fVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            iD500ProBleServerImpl$getWifiList$1 = this;
        } else {
            iD500ProBleServerImpl$getWifiList$1 = new ID500ProBleServerImpl$getWifiList$1(fVar, this);
        }
        Object obj2 = iD500ProBleServerImpl$getWifiList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = iD500ProBleServerImpl$getWifiList$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            ArrayList arrayList = new ArrayList();
            a aVarK = s.k(IPCCmd.GetWifiList, null);
            e eVar = new e(arrayList, (Function1) null);
            iD500ProBleServerImpl$getWifiList$1.L$0 = arrayList;
            iD500ProBleServerImpl$getWifiList$1.label = 1;
            Object objE = fVar.e(aVarK, 0L, eVar, iD500ProBleServerImpl$getWifiList$1);
            if (objE == coroutineSingletons) {
                objM708constructorimpl = coroutineSingletons;
            } else {
                list = arrayList;
                value = objE;
            }
            if (objM708constructorimpl == coroutineSingletons) {
                return objM708constructorimpl;
            }
            return Result.m707boximpl(objM708constructorimpl);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list = (List) iD500ProBleServerImpl$getWifiList$1.L$0;
        kotlin.f.b(obj2);
        value = ((Result) obj2).getValue();
        if (Result.m715isSuccessimpl(value)) {
            objM708constructorimpl = Result.m708constructorimpl(list);
        } else {
            objM708constructorimpl = Result.m708constructorimpl(value);
        }
        if (objM708constructorimpl == coroutineSingletons) {
            return objM708constructorimpl;
        }
        return Result.m707boximpl(objM708constructorimpl);
    }
}
