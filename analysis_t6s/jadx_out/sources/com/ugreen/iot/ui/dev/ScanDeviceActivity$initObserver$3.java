package com.ugreen.iot.ui.dev;

import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C0;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/C0;", "state", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/C0;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dev.ScanDeviceActivity$initObserver$3", f = "ScanDeviceActivity.kt", l = {}, m = "invokeSuspend")
final class ScanDeviceActivity$initObserver$3 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScanDeviceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceActivity$initObserver$3(ScanDeviceActivity scanDeviceActivity, Continuation<? super ScanDeviceActivity$initObserver$3> continuation) {
        super(2, continuation);
        this.this$0 = scanDeviceActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScanDeviceActivity$initObserver$3 scanDeviceActivity$initObserver$3 = new ScanDeviceActivity$initObserver$3(this.this$0, continuation);
        scanDeviceActivity$initObserver$3.L$0 = obj;
        return scanDeviceActivity$initObserver$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0 c10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceActivity$initObserver$3) create(c10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        C0 c10 = (C0) this.L$0;
        this.this$0.f28509p = new ArrayList();
        Collection collection = c10.f29109h;
        if (collection == null) {
            collection = EmptyList.INSTANCE;
        }
        this.this$0.f28509p.addAll(collection);
        if (c10.f29108g) {
            ScanDeviceActivity scanDeviceActivity = this.this$0;
            String string = scanDeviceActivity.getString(R.string.searching_device);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            ScanDeviceActivity.J(scanDeviceActivity, true, string, this.this$0.f28509p.size());
        }
        this.this$0.K();
        return kotlin.m.f33901a;
    }
}
