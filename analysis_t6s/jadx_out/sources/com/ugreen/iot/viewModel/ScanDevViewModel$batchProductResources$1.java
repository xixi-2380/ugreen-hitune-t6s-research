package com.ugreen.iot.viewModel;

import com.ugreen.data.BaseResponse;
import com.ugreen.data.BatchResInfo;
import com.ugreen.data.BatchResources;
import com.ugreen.data.HttpResult;
import com.ugreen.data.ResourceContentType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.ScanDevViewModel$batchProductResources$1", f = "ScanDevViewModel.kt", l = {278}, m = "invokeSuspend")
final class ScanDevViewModel$batchProductResources$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $function;
    final /* synthetic */ boolean $isPairingMode;
    final /* synthetic */ p022b9.g $product;
    int label;
    final /* synthetic */ x0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDevViewModel$batchProductResources$1(boolean z10, p022b9.g gVar, x0 x0Var, Function2 function2, Continuation<? super ScanDevViewModel$batchProductResources$1> continuation) {
        super(2, continuation);
        this.$isPairingMode = z10;
        this.$product = gVar;
        this.this$0 = x0Var;
        this.$function = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ScanDevViewModel$batchProductResources$1(this.$isPairingMode, this.$product, this.this$0, this.$function, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object next2;
        Map mapO;
        ArrayList<BatchResInfo> resources;
        BatchResInfo batchResInfo;
        ArrayList<BatchResInfo> resources2;
        BatchResInfo batchResInfo2;
        Object next3;
        Object next4;
        Object next5;
        ArrayList<BatchResInfo> resources3;
        BatchResInfo batchResInfo3;
        ArrayList<BatchResInfo> resources4;
        BatchResInfo batchResInfo4;
        ArrayList<BatchResInfo> resources5;
        BatchResInfo batchResInfo5;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 == 0) {
            kotlin.f.b(obj);
            ArrayList arrayListT0 = this.$isPairingMode ? kotlin.collections.p.t0(new String[]{this.$product.getPairingModeImageSid(), this.$product.getPairingModeContentSid(), this.$product.getPairingModeTitleSid()}) : kotlin.collections.p.t0(new String[]{this.$product.getBtNotFindDeviceImageSid(), this.$product.getBtNotFindDeviceContentSid()});
            if (!arrayListT0.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                Iterator it = arrayListT0.iterator();
                while (it.hasNext()) {
                    sb2.append((String) it.next());
                    sb2.append(",");
                }
                String string = sb2.toString();
                kotlin.jvm.internal.h.f(string, "toString(...)");
                if (kotlin.text.x.m0(string, ",", false)) {
                    string = string.substring(0, string.length() - 1);
                    kotlin.jvm.internal.h.f(string, "substring(...)");
                }
                com.ugreen.iot.repository.q qVar = this.this$0.f29279b;
                this.label = 1;
                obj = qVar.a(string, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return mVar;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        HttpResult httpResult = (HttpResult) obj;
        if (!(httpResult instanceof HttpResult.Success)) {
            if (!(httpResult instanceof HttpResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            this.$function.invoke(Boolean.FALSE, kotlin.collections.E.J());
            return mVar;
        }
        List list = (List) ((BaseResponse) ((HttpResult.Success) httpResult).getData()).getData();
        if (list != null) {
            boolean z10 = this.$isPairingMode;
            Function2 function2 = this.$function;
            p022b9.g gVar = this.$product;
            String imageUrl = null;
            if (z10) {
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                } while (!kotlin.jvm.internal.h.b(((BatchResources) next3).getSerialNo(), gVar.getPairingModeTitleSid()));
                BatchResources batchResources = (BatchResources) next3;
                Iterator it3 = list.iterator();
                do {
                    if (!it3.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it3.next();
                } while (!kotlin.jvm.internal.h.b(((BatchResources) next4).getSerialNo(), gVar.getPairingModeImageSid()));
                BatchResources batchResources2 = (BatchResources) next4;
                Iterator it4 = list.iterator();
                do {
                    if (!it4.hasNext()) {
                        next5 = null;
                        break;
                    }
                    next5 = it4.next();
                } while (!kotlin.jvm.internal.h.b(((BatchResources) next5).getSerialNo(), gVar.getPairingModeContentSid()));
                BatchResources batchResources3 = (BatchResources) next5;
                String content = (batchResources == null || (resources5 = batchResources.getResources()) == null || (batchResInfo5 = (BatchResInfo) kotlin.collections.s.E0(resources5)) == null) ? null : batchResInfo5.getContent(ResourceContentType.TEXT);
                String imageUrl2 = (batchResources2 == null || (resources4 = batchResources2.getResources()) == null || (batchResInfo4 = (BatchResInfo) kotlin.collections.s.E0(resources4)) == null) ? null : batchResInfo4.getImageUrl(ResourceContentType.URL);
                if (batchResources3 != null && (resources3 = batchResources3.getResources()) != null && (batchResInfo3 = (BatchResInfo) kotlin.collections.s.E0(resources3)) != null) {
                    imageUrl = batchResInfo3.getContent(ResourceContentType.TEXT);
                }
                mapO = kotlin.collections.E.O(new Pair("PairingModeTitle", content), new Pair("PairingModeContent", imageUrl), new Pair("PairingModeImage", imageUrl2));
            } else {
                Iterator it5 = list.iterator();
                do {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                } while (!kotlin.jvm.internal.h.b(((BatchResources) next).getSerialNo(), gVar.getBtNotFindDeviceContentSid()));
                BatchResources batchResources4 = (BatchResources) next;
                Iterator it6 = list.iterator();
                do {
                    if (!it6.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it6.next();
                } while (!kotlin.jvm.internal.h.b(((BatchResources) next2).getSerialNo(), gVar.getBtNotFindDeviceImageSid()));
                BatchResources batchResources5 = (BatchResources) next2;
                String content2 = (batchResources4 == null || (resources2 = batchResources4.getResources()) == null || (batchResInfo2 = (BatchResInfo) kotlin.collections.s.E0(resources2)) == null) ? null : batchResInfo2.getContent(ResourceContentType.TEXT);
                if (batchResources5 != null && (resources = batchResources5.getResources()) != null && (batchResInfo = (BatchResInfo) kotlin.collections.s.E0(resources)) != null) {
                    imageUrl = batchResInfo.getImageUrl(ResourceContentType.URL);
                }
                mapO = kotlin.collections.E.O(new Pair("BluetoothNotFindDeviceImage", imageUrl), new Pair("BluetoothNotFindDeviceContent", content2));
            }
            function2.invoke(Boolean.TRUE, mapO);
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDevViewModel$batchProductResources$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
