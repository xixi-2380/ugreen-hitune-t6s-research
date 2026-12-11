package com.ugreen.iot.ui.dev;

import androidx.p011lifecycle.Lifecycle$State;
import com.ugreen.iot.viewModel.C0;
import com.ugreen.iot.viewModel.E0;
import com.ugreen.iot.viewModel.InterfaceC1618g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dev.ScanDeviceActivity$requestBluetoothPermission$1", f = "ScanDeviceActivity.kt", l = {574}, m = "invokeSuspend")
final class ScanDeviceActivity$requestBluetoothPermission$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ScanDeviceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceActivity$requestBluetoothPermission$1(ScanDeviceActivity scanDeviceActivity, Continuation<? super ScanDeviceActivity$requestBluetoothPermission$1> continuation) {
        super(2, continuation);
        this.this$0 = scanDeviceActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ScanDeviceActivity$requestBluetoothPermission$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object value;
        C0 setState;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            ScanDeviceActivity scanDeviceActivity = this.this$0;
            com.ugreen.commonui.utils.g[] gVarArr = {com.ugreen.commonui.utils.a.f27743f, com.ugreen.commonui.utils.c.f27745f};
            this.label = 1;
            objC = com.ugreen.commonui.utils.k.c(scanDeviceActivity, gVarArr, false, this, 12);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objC = obj;
        }
        com.ugreen.commonui.utils.j jVar = (com.ugreen.commonui.utils.j) objC;
        jVar.getClass();
        if (jVar instanceof com.ugreen.commonui.utils.i) {
            ScanDeviceActivity scanDeviceActivity2 = this.this$0;
            int i10 = ScanDeviceActivity.w;
            E0 e0H = scanDeviceActivity2.H();
            boolean zA = com.ugreen.common.utils.n.a(scanDeviceActivity2);
            Lifecycle$State lifecycleState = scanDeviceActivity2.getLifecycle().b();
            kotlin.jvm.internal.h.g(lifecycleState, "lifecycleState");
            if (zA != ((C0) e0H.l()).f29103a) {
                if (!e0H.f29205i) {
                    U0 u3 = e0H.f29201e;
                    do {
                        value = u3.getValue();
                        setState = (C0) ((InterfaceC1618g) value);
                        kotlin.jvm.internal.h.g(setState, "$this$setState");
                    } while (!u3.j(value, C0.a(setState, zA, false, false, false, false, false, false, null, null, null, 1022)));
                }
                e0H.u(lifecycleState);
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceActivity$requestBluetoothPermission$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
