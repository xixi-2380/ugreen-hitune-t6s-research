package com.ugreen.iot.ui.fragment.home;

import com.ugreen.data.DeviceBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$showRequestBluetoothPermission$1", f = "DevicesFragment.kt", l = {621}, m = "invokeSuspend")
final class DevicesFragment$showRequestBluetoothPermission$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DeviceBean $deviceBean;
    final /* synthetic */ int $deviceType;
    int label;
    final /* synthetic */ DevicesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesFragment$showRequestBluetoothPermission$1(DevicesFragment devicesFragment, int i3, DeviceBean deviceBean, Continuation<? super DevicesFragment$showRequestBluetoothPermission$1> continuation) {
        super(2, continuation);
        this.this$0 = devicesFragment;
        this.$deviceType = i3;
        this.$deviceBean = deviceBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DevicesFragment$showRequestBluetoothPermission$1(this.this$0, this.$deviceType, this.$deviceBean, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            DevicesFragment devicesFragment = this.this$0;
            com.ugreen.commonui.utils.g[] gVarArr = {com.ugreen.commonui.utils.a.f27743f, com.ugreen.commonui.utils.c.f27745f};
            this.label = 1;
            obj = com.ugreen.commonui.utils.k.b(devicesFragment, gVarArr, this, 12);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        com.ugreen.commonui.utils.j jVar = (com.ugreen.commonui.utils.j) obj;
        jVar.getClass();
        if ((jVar instanceof com.ugreen.commonui.utils.i) && this.$deviceType == 0) {
            if (kotlin.collections.s.x0(this.$deviceBean.getTypeName(), com.ugreen.common.a.f27547h)) {
                this.this$0.C(this.$deviceBean);
            } else {
                this.this$0.A(this.$deviceBean);
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DevicesFragment$showRequestBluetoothPermission$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
