package com.ugreen.iot.viewModel;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.ugreen.data.DeviceBean;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$requestAutoConnectForActiveDevices$1", f = "HomeViewModel.kt", l = {AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND}, m = "invokeSuspend")
final class HomeViewModel$requestAutoConnectForActiveDevices$1 extends SuspendLambda implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$requestAutoConnectForActiveDevices$1(T t3, Continuation<? super HomeViewModel$requestAutoConnectForActiveDevices$1> continuation) {
        super(2, continuation);
        this.this$0 = t3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$requestAutoConnectForActiveDevices$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        T t3;
        Integer state;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            T t8 = this.this$0;
            it = t8.k.iterator();
            t3 = t8;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$1;
            t3 = (T) this.L$0;
            kotlin.f.b(obj);
        }
        while (it.hasNext()) {
            DeviceBean deviceBean = (DeviceBean) it.next();
            String mac = deviceBean.getMac();
            if (mac != null && (state = deviceBean.getState()) != null && state.intValue() == 1) {
                String typeName = deviceBean.getTypeName();
                if (typeName == null) {
                    typeName = "";
                }
                t3.getClass();
                if (T.A(mac, typeName)) {
                    continue;
                } else {
                    L0 l3 = t3.f29179y;
                    this.L$0 = t3;
                    this.L$1 = it;
                    this.label = 1;
                    if (l3.emit(mac, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeViewModel$requestAutoConnectForActiveDevices$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
