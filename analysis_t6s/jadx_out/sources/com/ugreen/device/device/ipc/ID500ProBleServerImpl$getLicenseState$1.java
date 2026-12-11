package com.ugreen.device.device.ipc;

import b3.s;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl", f = "ID500ProBleServer.kt", l = {235}, m = "getLicenseState-IoAF18A")
final class ID500ProBleServerImpl$getLicenseState$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$getLicenseState$1(f fVar, Continuation<? super ID500ProBleServerImpl$getLicenseState$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ID500ProBleServerImpl$getLicenseState$1 iD500ProBleServerImpl$getLicenseState$1;
        Object objE;
        Object objM708constructorimpl;
        boolean z10;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        f fVar = this.this$0;
        fVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            iD500ProBleServerImpl$getLicenseState$1 = this;
        } else {
            iD500ProBleServerImpl$getLicenseState$1 = new ID500ProBleServerImpl$getLicenseState$1(fVar, this);
        }
        Object obj2 = iD500ProBleServerImpl$getLicenseState$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = iD500ProBleServerImpl$getLicenseState$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            int i11 = kotlin.time.a.c;
            long jD = kotlin.time.e.d(20, DurationUnit.SECONDS);
            a aVarK = s.k(IPCCmd.GetLicenseState, null);
            iD500ProBleServerImpl$getLicenseState$1.label = 1;
            objE = fVar.e(aVarK, jD, null, iD500ProBleServerImpl$getLicenseState$1);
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
            b bVar = (b) objE;
            boolean z11 = l.f27667a;
            Log.i("ID500ProBleServer", "getLicenseState 结果: " + bVar);
            byte[] bArr = bVar.f28168d;
            if ((bArr != null ? bArr.length : 0) == 1) {
                z10 = bArr != null && bArr[0] == 1;
            }
            objE = Boolean.valueOf(z10);
        }
        objM708constructorimpl = Result.m708constructorimpl(objE);
        if (objM708constructorimpl == coroutineSingletons) {
            return objM708constructorimpl;
        }
        return Result.m707boximpl(objM708constructorimpl);
    }
}
