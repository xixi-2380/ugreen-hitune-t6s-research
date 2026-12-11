package com.ugreen.iot.ui.fragment.home;

import androidx.fragment.app.AbstractC0924k0;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.R;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$deleteDevice$1", f = "DevicesFragment.kt", l = {}, m = "invokeSuspend")
final class DevicesFragment$deleteDevice$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DeviceBean $device;
    int label;
    final /* synthetic */ DevicesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesFragment$deleteDevice$1(DeviceBean deviceBean, DevicesFragment devicesFragment, Continuation<? super DevicesFragment$deleteDevice$1> continuation) {
        super(2, continuation);
        this.$device = deviceBean;
        this.this$0 = devicesFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1(DevicesFragment devicesFragment, DeviceBean deviceBean, C1713l c1713l) {
        h hVar = new h(devicesFragment, deviceBean, 2);
        c1713l.getClass();
        c1713l.f29763a = hVar;
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1$lambda$0(DevicesFragment devicesFragment, DeviceBean deviceBean) {
        String typeName = deviceBean.getTypeName();
        if (typeName == null) {
            typeName = "";
        }
        String mac = deviceBean.getMac();
        devicesFragment.r(typeName, mac != null ? mac : "");
        devicesFragment.x().p(0, deviceBean.getMac());
        devicesFragment.D();
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DevicesFragment$deleteDevice$1(this.$device, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        if (kotlin.collections.s.x0(this.$device.getTypeName(), com.ugreen.common.a.f27547h)) {
            string = this.this$0.getString(R.string.delete_prompt_tips);
            kotlin.jvm.internal.h.f(string, "getString(...)");
        } else {
            string = "";
        }
        P pA = e0.a(this.this$0.getString(R.string.delete_device), 0, false, 0, 0, this.this$0.getString(R.string.delete_prompt, string), 0, this.this$0.getString(R.string.confirm), 0, this.this$0.getString(R.string.cancel), null, 4191678);
        AbstractC0924k0 supportFragmentManager = this.this$0.requireActivity().getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        P.H(pA, supportFragmentManager, null, null, new j(this.this$0, this.$device, 0), 14);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DevicesFragment$deleteDevice$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
