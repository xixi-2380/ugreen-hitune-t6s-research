package com.ugreen.iot.ui.dev;

import F9.C0220x;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/C0;", "state", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/C0;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dev.ScanDeviceOldActivity$initObserver$8", f = "ScanDeviceOldActivity.kt", l = {}, m = "invokeSuspend")
final class ScanDeviceOldActivity$initObserver$8 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScanDeviceOldActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceOldActivity$initObserver$8(ScanDeviceOldActivity scanDeviceOldActivity, Continuation<? super ScanDeviceOldActivity$initObserver$8> continuation) {
        super(2, continuation);
        this.this$0 = scanDeviceOldActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScanDeviceOldActivity$initObserver$8 scanDeviceOldActivity$initObserver$8 = new ScanDeviceOldActivity$initObserver$8(this.this$0, continuation);
        scanDeviceOldActivity$initObserver$8.L$0 = obj;
        return scanDeviceOldActivity$initObserver$8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0 c10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceOldActivity$initObserver$8) create(c10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        C0 c10 = (C0) this.L$0;
        p022b9.f fVar = c10.j;
        if (fVar != null) {
            ScanDeviceOldActivity scanDeviceOldActivity = this.this$0;
            ArrayList arrayList = new ArrayList();
            for (p022b9.h hVar : fVar.getSubGroups()) {
                if (hVar.getId() != null) {
                    arrayList.add(hVar);
                }
                arrayList.addAll(hVar.getItems());
            }
            String string = scanDeviceOldActivity.getString(R.string.app_not_support_tip);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            arrayList.add(string);
            list = arrayList;
        } else {
            list = EmptyList.INSTANCE;
        }
        com.ugreen.iot.adapter.J j = this.this$0.f28523u;
        j.f28253e = c10.j;
        j.notifyDataSetChanged();
        this.this$0.f28524v.a(list, null);
        ((C0220x) this.this$0.B()).f2055i.scrollToPosition(0);
        return kotlin.m.f33901a;
    }
}
