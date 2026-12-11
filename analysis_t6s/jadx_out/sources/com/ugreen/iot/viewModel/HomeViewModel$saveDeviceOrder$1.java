package com.ugreen.iot.viewModel;

import com.tencent.mars.xlog.Log;
import com.ugreen.data.DeviceBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$saveDeviceOrder$1", f = "HomeViewModel.kt", l = {1773}, m = "invokeSuspend")
final class HomeViewModel$saveDeviceOrder$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<DeviceBean> $devices;
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HomeViewModel$saveDeviceOrder$1(List<? extends DeviceBean> list, T t3, Continuation<? super HomeViewModel$saveDeviceOrder$1> continuation) {
        super(2, continuation);
        this.$devices = list;
        this.this$0 = t3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$saveDeviceOrder$1(this.$devices, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        int i10 = 0;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                List<DeviceBean> list = this.$devices;
                ArrayList arrayList = new ArrayList();
                int i11 = 0;
                for (Object obj2 : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.t.g0();
                        throw null;
                    }
                    String mac = ((DeviceBean) obj2).getMac();
                    p022b9.c cVar = mac == null ? null : new p022b9.c(mac, i11);
                    if (cVar != null) {
                        arrayList.add(cVar);
                    }
                    i11 = i12;
                }
                com.ugreen.care.repo.a aVar = this.this$0.f29165g;
                this.label = 1;
                objA = aVar.a(arrayList, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objA = ((Result) obj).getValue();
            }
            T t3 = this.this$0;
            List<DeviceBean> list2 = this.$devices;
            if (Result.m715isSuccessimpl(objA)) {
                boolean z10 = com.ugreen.common.l.f27667a;
                String str = t3.f29166h;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(list2));
                for (Object obj3 : list2) {
                    int i13 = i10 + 1;
                    if (i10 < 0) {
                        kotlin.collections.t.g0();
                        throw null;
                    }
                    arrayList2.add(i10 + ":" + ((DeviceBean) obj3).getName());
                    i10 = i13;
                }
                Log.d(str, "保存设备顺序成功: " + arrayList2);
            }
            T t8 = this.this$0;
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objA);
            if (thM711exceptionOrNullimpl != null) {
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.e(t8.f29166h, "保存设备顺序失败: " + thM711exceptionOrNullimpl.getMessage());
            }
        } catch (Exception e10) {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.e(this.this$0.f29166h, "保存设备顺序失败: " + e10.getMessage());
            e10.printStackTrace();
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeViewModel$saveDeviceOrder$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
