package com.ugreen.iot.repository;

import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.ProductsBean;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.repository.AiRepository", f = "AiRepository.kt", l = {124}, m = "getSummaryMinutesRecord")
final class AiRepository$getSummaryMinutesRecord$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiRepository$getSummaryMinutesRecord$1(m mVar, Continuation<? super AiRepository$getSummaryMinutesRecord$1> continuation) {
        super(continuation);
        this.this$0 = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AiRepository$getSummaryMinutesRecord$1 aiRepository$getSummaryMinutesRecord$1;
        Object next;
        String serialNo;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m mVar = this.this$0;
        mVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            aiRepository$getSummaryMinutesRecord$1 = this;
        } else {
            aiRepository$getSummaryMinutesRecord$1 = new AiRepository$getSummaryMinutesRecord$1(mVar, this);
        }
        Object objI = aiRepository$getSummaryMinutesRecord$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = aiRepository$getSummaryMinutesRecord$1.label;
        if (i10 == 0) {
            kotlin.f.b(objI);
            String str = "";
            String strJ = AbstractC1141j.i(mVar.f28441a.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27659v, "");
            Type type = new k().getType();
            kotlin.jvm.internal.h.f(type, "getType(...)");
            ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.h.b(((ProductsBean) next).getProductName(), null));
            ProductsBean productsBean = (ProductsBean) next;
            if (productsBean != null && (serialNo = productsBean.getSerialNo()) != null) {
                str = serialNo;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("recognizedText", null);
            Map mapO = E.O(new Pair("deviceUniqueCode", null), new Pair("productSerialNo", str), new Pair("contentList", kotlin.reflect.full.a.H(linkedHashMap)));
            aiRepository$getSummaryMinutesRecord$1.label = 1;
            objI = com.ugreen.net.b.I(mapO, aiRepository$getSummaryMinutesRecord$1);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objI);
        }
        HttpResult httpResult = (HttpResult) objI;
        if (httpResult instanceof HttpResult.Success) {
            HttpResult.Success success = (HttpResult.Success) httpResult;
            if (((BaseResponse) success.getData()).getSuccess()) {
                return ((BaseResponse) success.getData()).getData();
            }
        }
        return null;
    }
}
