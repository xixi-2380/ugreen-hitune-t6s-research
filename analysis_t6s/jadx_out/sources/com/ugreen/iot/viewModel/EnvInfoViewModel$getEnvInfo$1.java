package com.ugreen.iot.viewModel;

import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.EnvInfo;
import com.ugreen.data.HttpResult;
import com.ugreen.data.productModelConfigBean;
import com.ugreen.data.productModelResourceBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.EnvInfoViewModel$getEnvInfo$1", f = "EnvInfoViewModel.kt", l = {39}, m = "invokeSuspend")
final class EnvInfoViewModel$getEnvInfo$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ C1635t this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvInfoViewModel$getEnvInfo$1(C1635t c1635t, Continuation<? super EnvInfoViewModel$getEnvInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = c1635t;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new EnvInfoViewModel$getEnvInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objN;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            EnvInfoViewModel$getEnvInfo$1$result$1 envInfoViewModel$getEnvInfo$1$result$1 = new EnvInfoViewModel$getEnvInfo$1$result$1(this.this$0, null);
            this.label = 1;
            objN = kotlinx.coroutines.D.N(dVar, envInfoViewModel$getEnvInfo$1$result$1, this);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objN = obj;
        }
        HttpResult httpResult = (HttpResult) objN;
        if (httpResult instanceof HttpResult.Success) {
            String strI = this.this$0.f29237d.i(ak.f23976a);
            w2.c cVar = com.ugreen.common.h.f27662b;
            MMKV mmkvI = AbstractC1141j.i(strI, "-info", cVar.q());
            HttpResult.Success success = (HttpResult.Success) httpResult;
            EnvInfo envInfo = (EnvInfo) ((BaseResponse) success.getData()).getData();
            ArrayList<productModelConfigBean> productModelConfigDtoList = envInfo != null ? envInfo.getProductModelConfigDtoList() : null;
            if (productModelConfigDtoList != null && !productModelConfigDtoList.isEmpty()) {
                Iterator<productModelConfigBean> it = productModelConfigDtoList.iterator();
                kotlin.jvm.internal.h.f(it, "iterator(...)");
                while (it.hasNext()) {
                    productModelConfigBean next = it.next();
                    kotlin.jvm.internal.h.f(next, "next(...)");
                    productModelConfigBean productmodelconfigbean = next;
                    mmkvI.m(productmodelconfigbean.getConfKey(), productmodelconfigbean.getConfValue());
                }
                ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(productModelConfigDtoList));
                Iterator<T> it2 = productModelConfigDtoList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((productModelConfigBean) it2.next()).getConfKey());
                }
                Set setJ1 = kotlin.collections.s.j1(arrayList);
                for (String str : com.ugreen.common.g.f27641a) {
                    if (!setJ1.contains(str)) {
                        mmkvI.q(str);
                    }
                }
            }
            EnvInfo envInfo2 = (EnvInfo) ((BaseResponse) success.getData()).getData();
            ArrayList<productModelResourceBean> productModelResourceDtoList = envInfo2 != null ? envInfo2.getProductModelResourceDtoList() : null;
            if (productModelResourceDtoList != null && !productModelResourceDtoList.isEmpty()) {
                Iterator<productModelResourceBean> it3 = productModelResourceDtoList.iterator();
                kotlin.jvm.internal.h.f(it3, "iterator(...)");
                while (it3.hasNext()) {
                    productModelResourceBean next2 = it3.next();
                    kotlin.jvm.internal.h.f(next2, "next(...)");
                    productModelResourceBean productmodelresourcebean = next2;
                    mmkvI.m(productmodelresourcebean.getResourceKey(), productmodelresourcebean.getResourceId());
                    mmkvI.o(productmodelresourcebean.getResourceVersion(), androidx.compose.foundation.text.o.m(productmodelresourcebean.getResourceKey(), "_version"));
                }
            }
            C1635t c1635t = this.this$0;
            MMKV mmkv = c1635t.f29237d;
            MMKV mmkvI2 = AbstractC1141j.i(mmkv.i(ak.f23976a), "-info", cVar.q());
            MMKV mmkv2 = p174n9.a.f36122a;
            boolean zE = mmkv2.e("isForceUpdateAllAgreements", false);
            int iG = mmkvI2.g(com.ugreen.common.g.f27643d);
            int iG2 = mmkvI2.g(com.ugreen.common.g.f27648i);
            int iG3 = mmkvI2.g(com.ugreen.common.g.f27651n);
            int iG4 = mmkvI2.g(com.ugreen.common.g.f27656s);
            int iG5 = mmkvI2.g(com.ugreen.common.g.f27644e);
            int iG6 = mmkvI2.g(com.ugreen.common.g.j);
            int iG7 = mmkvI2.g(com.ugreen.common.g.f27652o);
            int iG8 = mmkvI2.g(com.ugreen.common.g.f27657t);
            if (zE || iG != iG5) {
                kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(c1635t), null, null, new EnvInfoViewModel$updatePrivacyPolicy$1(AbstractC1141j.i(mmkv.i(ak.f23976a), "-info", cVar.q()), c1635t, null), 3);
            }
            if (zE != 0 || iG2 != iG6) {
                kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(c1635t), null, null, new EnvInfoViewModel$updateUserAgreement$1(AbstractC1141j.i(mmkv.i(ak.f23976a), "-info", cVar.q()), c1635t, null), 3);
            }
            if (zE != 0 || iG3 != iG7) {
                kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(c1635t), null, null, new EnvInfoViewModel$updatePersonalInformationCollectionList$1(AbstractC1141j.i(mmkv.i(ak.f23976a), "-info", cVar.q()), c1635t, null), 3);
            }
            if (zE != 0 || iG4 != iG8) {
                kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(c1635t), null, null, new EnvInfoViewModel$updatePersonalInformationSharingList$1(AbstractC1141j.i(mmkv.i(ak.f23976a), "-info", cVar.q()), c1635t, null), 3);
            }
            if (zE) {
                mmkv2.n("isForceUpdateAllAgreements", false);
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((EnvInfoViewModel$getEnvInfo$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
