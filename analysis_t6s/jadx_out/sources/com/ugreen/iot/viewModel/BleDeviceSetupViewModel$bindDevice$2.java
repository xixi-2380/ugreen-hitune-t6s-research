package com.ugreen.iot.viewModel;

import androidx.appcompat.widget.d1;
import com.realsil.sdk.dfu.DfuException;
import com.ugreen.care.domain.exception.SetupException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/care/domain/device/setup/repo/b;", "deviceSetup", "", "<anonymous>", "(Lcom/ugreen/care/domain/device/setup/repo/b;)Z"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.BleDeviceSetupViewModel$bindDevice$2", f = "BleDeviceSetupViewModel.kt", l = {DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR}, m = "invokeSuspend")
final class BleDeviceSetupViewModel$bindDevice$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC1622i this$0;

    public BleDeviceSetupViewModel$bindDevice$2(AbstractC1622i abstractC1622i, Continuation<? super BleDeviceSetupViewModel$bindDevice$2> continuation) {
        super(2, continuation);
    }

    private static final AbstractC1632p invokeSuspend$lambda$0(AbstractC1632p abstractC1632p) {
        SetupStep setupStep = SetupStep.None;
        throw null;
    }

    private static final AbstractC1632p invokeSuspend$lambda$2$lambda$1(int i3, AbstractC1632p abstractC1632p) {
        if ((6 & 1) != 0 || (6 & 2) != 0) {
            throw null;
        }
        int i10 = 6 & 4;
        throw null;
    }

    private static final AbstractC1632p invokeSuspend$lambda$3(AbstractC1632p abstractC1632p) {
        SetupStep setupStep = SetupStep.None;
        if ((2 & 1) != 0 || (2 & 2) != 0) {
            throw null;
        }
        int i3 = 2 & 4;
        throw null;
    }

    private static final AbstractC1631o invokeSuspend$lambda$4(p022b9.b bVar) {
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        BleDeviceSetupViewModel$bindDevice$2 bleDeviceSetupViewModel$bindDevice$2 = new BleDeviceSetupViewModel$bindDevice$2(null, continuation);
        bleDeviceSetupViewModel$bindDevice$2.L$0 = obj;
        return bleDeviceSetupViewModel$bindDevice$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(com.ugreen.care.domain.device.setup.repo.b bVar, Continuation<? super Boolean> continuation) {
        return ((BleDeviceSetupViewModel$bindDevice$2) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            throw d1.h(this.L$0);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Object value = ((Result) obj).getValue();
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
        if (thM711exceptionOrNullimpl != null) {
            if (thM711exceptionOrNullimpl instanceof SetupException.ErrorCode) {
                ((SetupException.ErrorCode) thM711exceptionOrNullimpl).getCode();
            }
            throw null;
        }
        kotlin.f.b(value);
        value.getClass();
        throw new ClassCastException();
    }
}
