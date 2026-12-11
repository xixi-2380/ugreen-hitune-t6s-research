package com.ugreen.care.repo.device.setup;

import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.lib.gif.GifError;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.device.device.ipc.f;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.repo.device.setup.ID500DeviceSetup$BindableStepImpl", f = "ID500DeviceSetup.kt", l = {95, 101, GifError.ERR_D_NO_COLOR_MAP, 117, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, 128, 129, 130, OptionNumberRegistry.RESERVED_2, 138}, m = "bind-IoAF18A")
final class ID500DeviceSetup$BindableStepImpl$bind$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500DeviceSetup$BindableStepImpl$bind$1(c cVar, Continuation<? super ID500DeviceSetup$BindableStepImpl$bind$1> continuation) {
        super(continuation);
        this.this$0 = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f8 A[PHI: r2
  0x00f8: PHI (r2v14 com.ugreen.device.device.ipc.f) = (r2v11 com.ugreen.device.device.ipc.f), (r2v16 com.ugreen.device.device.ipc.f) binds: [B:32:0x00f5, B:23:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0104  */
    /* JADX WARN: Code duplicated, block: B:63:0x0203 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0204  */
    /* JADX WARN: Code duplicated, block: B:75:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ID500DeviceSetup$BindableStepImpl$bind$1 iD500DeviceSetup$BindableStepImpl$bind$1;
        Object objM708constructorimpl;
        f fVar;
        String strA;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        c cVar = this.this$0;
        cVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            iD500DeviceSetup$BindableStepImpl$bind$1 = this;
        } else {
            iD500DeviceSetup$BindableStepImpl$bind$1 = new ID500DeviceSetup$BindableStepImpl$bind$1(cVar, this);
        }
        Object obj2 = iD500DeviceSetup$BindableStepImpl$bind$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (iD500DeviceSetup$BindableStepImpl$bind$1.label) {
            case 0:
                kotlin.f.b(obj2);
                throw null;
            case 1:
                kotlin.f.b(obj2);
                Object value = ((Result) obj2).getValue();
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
                if (thM711exceptionOrNullimpl == null) {
                    if (Result.m714isFailureimpl(value)) {
                        value = null;
                    }
                    if (h.b(value, Boolean.TRUE)) {
                        throw null;
                    }
                    throw null;
                }
                boolean z10 = l.f27667a;
                Log.e("ID500DeviceInstaller", "getLicenseState failed: " + thM711exceptionOrNullimpl);
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl));
                if (objM708constructorimpl == coroutineSingletons) {
                    return objM708constructorimpl;
                }
                return Result.m707boximpl(objM708constructorimpl);
            case 2:
                kotlin.f.b(obj2);
                Object value2 = ((Result) obj2).getValue();
                Throwable thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(value2);
                if (thM711exceptionOrNullimpl2 == null) {
                    kotlin.f.b(value2);
                    value2.getClass();
                    throw new ClassCastException();
                }
                boolean z11 = l.f27667a;
                Log.e("ID500DeviceInstaller", "getLicense failed: " + thM711exceptionOrNullimpl2);
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl2));
                if (objM708constructorimpl == coroutineSingletons) {
                    return objM708constructorimpl;
                }
                return Result.m707boximpl(objM708constructorimpl);
            case 3:
                kotlin.f.b(obj2);
                Throwable thM711exceptionOrNullimpl3 = Result.m711exceptionOrNullimpl(((Result) obj2).getValue());
                if (thM711exceptionOrNullimpl3 == null) {
                    throw null;
                }
                boolean z12 = l.f27667a;
                Log.e("ID500DeviceInstaller", "sendLicense failed: " + thM711exceptionOrNullimpl3);
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl3));
                if (objM708constructorimpl == coroutineSingletons) {
                    return objM708constructorimpl;
                }
                return Result.m707boximpl(objM708constructorimpl);
            case 4:
                kotlin.f.b(obj2);
                Object value3 = ((Result) obj2).getValue();
                Throwable thM711exceptionOrNullimpl4 = Result.m711exceptionOrNullimpl(value3);
                if (thM711exceptionOrNullimpl4 != null) {
                    boolean z13 = l.f27667a;
                    Log.e("ID500DeviceInstaller", "startBind failed: " + thM711exceptionOrNullimpl4);
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl4));
                } else {
                    if ((Result.m714isFailureimpl(value3) ? null : value3) != null) {
                        throw new ClassCastException();
                    }
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new Exception("获取 bindToken 失败")));
                }
                if (objM708constructorimpl == coroutineSingletons) {
                    return objM708constructorimpl;
                }
                return Result.m707boximpl(objM708constructorimpl);
            case 5:
                fVar = (f) iD500DeviceSetup$BindableStepImpl$bind$1.L$0;
                kotlin.f.b(obj2);
                Throwable thM711exceptionOrNullimpl5 = Result.m711exceptionOrNullimpl(((Result) obj2).getValue());
                if (thM711exceptionOrNullimpl5 != null) {
                    boolean z14 = l.f27667a;
                    Log.e("ID500DeviceInstaller", "iD500ProBleServer.bind failed: " + thM711exceptionOrNullimpl5);
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl5));
                } else {
                    iD500DeviceSetup$BindableStepImpl$bind$1.L$0 = fVar;
                    iD500DeviceSetup$BindableStepImpl$bind$1.label = 6;
                    if (fVar.c(iD500DeviceSetup$BindableStepImpl$bind$1) != coroutineSingletons) {
                        iD500DeviceSetup$BindableStepImpl$bind$1.L$0 = fVar;
                        iD500DeviceSetup$BindableStepImpl$bind$1.label = 7;
                        if (fVar.a(iD500DeviceSetup$BindableStepImpl$bind$1) != coroutineSingletons) {
                            Lazy lazy = com.ugreen.common.session.c.f27675e;
                            strA = p000a.a.M().a();
                            if (strA == null) {
                                throw null;
                            }
                            iD500DeviceSetup$BindableStepImpl$bind$1.L$0 = strA;
                            iD500DeviceSetup$BindableStepImpl$bind$1.label = 8;
                            if (fVar.b(strA, iD500DeviceSetup$BindableStepImpl$bind$1) != coroutineSingletons) {
                                throw null;
                            }
                        }
                    }
                    objM708constructorimpl = coroutineSingletons;
                }
                if (objM708constructorimpl == coroutineSingletons) {
                    return objM708constructorimpl;
                }
                return Result.m707boximpl(objM708constructorimpl);
            case 6:
                fVar = (f) iD500DeviceSetup$BindableStepImpl$bind$1.L$0;
                kotlin.f.b(obj2);
                ((Result) obj2).getValue();
                iD500DeviceSetup$BindableStepImpl$bind$1.L$0 = fVar;
                iD500DeviceSetup$BindableStepImpl$bind$1.label = 7;
                if (fVar.a(iD500DeviceSetup$BindableStepImpl$bind$1) != coroutineSingletons) {
                    Lazy lazy2 = com.ugreen.common.session.c.f27675e;
                    strA = p000a.a.M().a();
                    if (strA == null) {
                        throw null;
                    }
                    iD500DeviceSetup$BindableStepImpl$bind$1.L$0 = strA;
                    iD500DeviceSetup$BindableStepImpl$bind$1.label = 8;
                    if (fVar.b(strA, iD500DeviceSetup$BindableStepImpl$bind$1) != coroutineSingletons) {
                        throw null;
                    }
                }
                objM708constructorimpl = coroutineSingletons;
                if (objM708constructorimpl == coroutineSingletons) {
                    return objM708constructorimpl;
                }
                return Result.m707boximpl(objM708constructorimpl);
            case 7:
                fVar = (f) iD500DeviceSetup$BindableStepImpl$bind$1.L$0;
                kotlin.f.b(obj2);
                ((Result) obj2).getValue();
                Lazy lazy3 = com.ugreen.common.session.c.f27675e;
                strA = p000a.a.M().a();
                if (strA == null) {
                    throw null;
                }
                iD500DeviceSetup$BindableStepImpl$bind$1.L$0 = strA;
                iD500DeviceSetup$BindableStepImpl$bind$1.label = 8;
                if (fVar.b(strA, iD500DeviceSetup$BindableStepImpl$bind$1) != coroutineSingletons) {
                    throw null;
                }
                objM708constructorimpl = coroutineSingletons;
                if (objM708constructorimpl == coroutineSingletons) {
                    return objM708constructorimpl;
                }
                return Result.m707boximpl(objM708constructorimpl);
            case 8:
                kotlin.f.b(obj2);
                ((Result) obj2).getValue();
                throw null;
            case 9:
                kotlin.f.b(obj2);
                Object value4 = ((Result) obj2).getValue();
                Throwable thM711exceptionOrNullimpl6 = Result.m711exceptionOrNullimpl(value4);
                if (thM711exceptionOrNullimpl6 != null) {
                    boolean z15 = l.f27667a;
                    Log.e("ID500DeviceInstaller", "rtcxRepository.waitForBind failed: " + thM711exceptionOrNullimpl6);
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl6));
                } else {
                    if (Result.m714isFailureimpl(value4)) {
                        value4 = null;
                    }
                    if (((p022b9.a) value4) != null) {
                        throw null;
                    }
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new Exception("绑定结果为空")));
                }
                if (objM708constructorimpl == coroutineSingletons) {
                    return objM708constructorimpl;
                }
                return Result.m707boximpl(objM708constructorimpl);
            case 10:
                kotlin.f.b(obj2);
                ((Result) obj2).getValue();
                throw null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
