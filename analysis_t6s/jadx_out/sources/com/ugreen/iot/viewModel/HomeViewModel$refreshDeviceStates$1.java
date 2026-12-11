package com.ugreen.iot.viewModel;

import android.content.Context;
import com.tencent.mars.xlog.Log;
import com.ugreen.data.DeviceBean;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$refreshDeviceStates$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend")
final class HomeViewModel$refreshDeviceStates$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$refreshDeviceStates$1(T t3, Context context, Continuation<? super HomeViewModel$refreshDeviceStates$1> continuation) {
        super(2, continuation);
        this.this$0 = t3;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1$lambda$0(T t3, boolean z10, String str, DeviceBean deviceBean, Ref$BooleanRef ref$BooleanRef, String str2, boolean z11) {
        StringBuilder sbQ = androidx.media3.common.d.q("refreshDeviceStates callback connected: ", ", realConnect: ", ", name: ", z11, z10);
        sbQ.append(str);
        String string = sbQ.toString();
        t3.getClass();
        boolean z12 = com.ugreen.common.l.f27667a;
        Log.i(t3.f29166h, string);
        Integer state = deviceBean.getState();
        if (z11 != (state != null && state.intValue() == 1) || !Boolean.valueOf(z10).equals(deviceBean.getConnectState())) {
            deviceBean.setState(z11 ? 1 : 0);
            deviceBean.setConnectState(Boolean.valueOf(z10));
            ref$BooleanRef.element = true;
        }
        if (z11 && !z10) {
            t3.f29179y.a(str2);
        } else if (z11) {
            t3.p(1, str2);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$refreshDeviceStates$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        boolean zIsEmpty = this.this$0.k.isEmpty();
        kotlin.m mVar = kotlin.m.f33901a;
        if (!zIsEmpty) {
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            T t3 = this.this$0;
            CopyOnWriteArrayList<DeviceBean> copyOnWriteArrayList = t3.k;
            Context context = this.$context;
            for (DeviceBean deviceBean : copyOnWriteArrayList) {
                String mac = deviceBean.getMac();
                if (mac != null) {
                    String typeName = deviceBean.getTypeName();
                    if (typeName == null) {
                        typeName = "";
                    }
                    String str = typeName;
                    boolean zA = T.A(mac, str);
                    String str2 = p128ja.k.f33531a;
                    Q q3 = new Q(t3, zA, str, deviceBean, ref$BooleanRef, mac);
                    kotlin.jvm.internal.h.g(context, "context");
                    boolean zL = p128ja.k.l(context, mac, 0, new p128ja.c(q3, 1));
                    StringBuilder sbQ = androidx.media3.common.d.q("refreshDeviceStates sync connected: ", ", realConnect: ", ", name: ", zL, zA);
                    sbQ.append(str);
                    String string = sbQ.toString();
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.i(t3.f29166h, string);
                    Integer state = deviceBean.getState();
                    if (zL != (state != null && state.intValue() == 1) || !Boolean.valueOf(zA).equals(deviceBean.getConnectState())) {
                        deviceBean.setState(zL ? new Integer(1) : new Integer(0));
                        deviceBean.setConnectState(Boolean.valueOf(zA));
                        ref$BooleanRef.element = true;
                    }
                }
            }
            if (ref$BooleanRef.element) {
                this.this$0.f29167i.i(new CopyOnWriteArrayList(this.this$0.k));
            }
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeViewModel$refreshDeviceStates$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
