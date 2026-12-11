package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "", "Lcom/ugreen/data/DeviceBean;", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$sortDeviceList$2", f = "HomeViewModel.kt", l = {1723}, m = "invokeSuspend")
final class HomeViewModel$sortDeviceList$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<DeviceBean> $deviceList;
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HomeViewModel$sortDeviceList$2(T t3, List<? extends DeviceBean> list, Continuation<? super HomeViewModel$sortDeviceList$2> continuation) {
        super(2, continuation);
        this.this$0 = t3;
        this.$deviceList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$sortDeviceList$2(this.this$0, this.$deviceList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.care.repo.a aVar = this.this$0.f29165g;
            this.label = 1;
            obj = aVar.f27493a.a(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        List<p022b9.c> list = (List) obj;
        if (list.isEmpty()) {
            return kotlin.collections.s.s0(this.$deviceList);
        }
        int iM = kotlin.collections.E.M(kotlin.collections.u.h0(list));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
        for (p022b9.c cVar : list) {
            Pair pair = new Pair(cVar.f13909a, new Integer(cVar.f13910b));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (DeviceBean deviceBean : this.$deviceList) {
            String mac = deviceBean.getMac();
            if (mac == null) {
                mac = "";
            }
            if (linkedHashMap.containsKey(mac)) {
                arrayList.add(deviceBean);
            } else {
                arrayList2.add(deviceBean);
            }
        }
        if (arrayList.size() > 1) {
            kotlin.collections.x.k0(arrayList, new androidx.compose.foundation.text.selection.A(linkedHashMap, 1));
        }
        Collections.shuffle(arrayList2);
        return kotlin.collections.s.s0(kotlin.collections.s.P0(arrayList2, arrayList));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super List<? extends DeviceBean>> continuation) {
        return ((HomeViewModel$sortDeviceList$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
