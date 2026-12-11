package com.ugreen.iot.viewModel;

import com.tencent.mmkv.MMKV;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2072d;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class C1620h extends androidx.p011lifecycle.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f29236b;
    public final C2072d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MMKV f29237d;

    public C1620h() {
        kotlinx.coroutines.channels.c cVarA = kotlinx.coroutines.channels.l.a(0, 7, null);
        this.f29236b = cVarA;
        this.c = AbstractC2086k.q(cVarA);
        this.f29237d = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
    }

    public final void i(List list) {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), kotlinx.coroutines.L.f35055b, null, new BaseViewModel$asyncRunTasks$1(this, list, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Function1 function1, ContinuationImpl continuationImpl) {
        BaseViewModel$runTask$1 baseViewModel$runTask$1;
        if (continuationImpl instanceof BaseViewModel$runTask$1) {
            baseViewModel$runTask$1 = (BaseViewModel$runTask$1) continuationImpl;
            int i3 = baseViewModel$runTask$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                baseViewModel$runTask$1.label = i3 - Integer.MIN_VALUE;
            } else {
                baseViewModel$runTask$1 = new BaseViewModel$runTask$1(this, continuationImpl);
            }
        } else {
            baseViewModel$runTask$1 = new BaseViewModel$runTask$1(this, continuationImpl);
        }
        Object objInvoke = baseViewModel$runTask$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = baseViewModel$runTask$1.label;
        if (i10 == 0) {
            kotlin.f.b(objInvoke);
            baseViewModel$runTask$1.label = 1;
            objInvoke = function1.invoke(baseViewModel$runTask$1);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objInvoke);
        }
        Object value = ((Result) objInvoke).getValue();
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
        if (thM711exceptionOrNullimpl != null) {
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new BaseViewModel$sendMessage$1(this, p058e3.a.F(thM711exceptionOrNullimpl), null), 3);
        }
        return value;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(List list, ContinuationImpl continuationImpl) {
        BaseViewModel$runTasks$1 baseViewModel$runTasks$1;
        Object objM708constructorimpl;
        if (continuationImpl instanceof BaseViewModel$runTasks$1) {
            baseViewModel$runTasks$1 = (BaseViewModel$runTasks$1) continuationImpl;
            int i3 = baseViewModel$runTasks$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                baseViewModel$runTasks$1.label = i3 - Integer.MIN_VALUE;
            } else {
                baseViewModel$runTasks$1 = new BaseViewModel$runTasks$1(this, continuationImpl);
            }
        } else {
            baseViewModel$runTasks$1 = new BaseViewModel$runTasks$1(this, continuationImpl);
        }
        Object objL = baseViewModel$runTasks$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = baseViewModel$runTasks$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objL);
                BaseViewModel$runTasks$2$1 baseViewModel$runTasks$2$1 = new BaseViewModel$runTasks$2$1(list, this, null);
                baseViewModel$runTasks$1.label = 1;
                objL = kotlinx.coroutines.D.l(baseViewModel$runTasks$2$1, baseViewModel$runTasks$1);
                if (objL == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objL);
            }
            objM708constructorimpl = Result.m708constructorimpl((List) objL);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            thM711exceptionOrNullimpl.printStackTrace();
        }
        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
            objM708constructorimpl = kotlin.m.f33901a;
        }
        return Result.m708constructorimpl(objM708constructorimpl);
    }
}
