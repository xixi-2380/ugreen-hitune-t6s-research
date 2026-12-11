package com.ugreen.uikit.dialog;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.D0;
import kotlinx.coroutines.flow.InterfaceC2084j;
import kotlinx.coroutines.x0;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1717p implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1718q f29775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1716o f29776b;

    public C1717p(C1718q c1718q, C1716o c1716o) {
        this.f29775a = c1718q;
        this.f29776b = c1716o;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        DialogPriorityManager$startCollecting$1$1$emit$1 dialogPriorityManager$startCollecting$1$1$emit$1;
        D0 d10;
        if (continuation instanceof DialogPriorityManager$startCollecting$1$1$emit$1) {
            dialogPriorityManager$startCollecting$1$1$emit$1 = (DialogPriorityManager$startCollecting$1$1$emit$1) continuation;
            int i3 = dialogPriorityManager$startCollecting$1$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dialogPriorityManager$startCollecting$1$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dialogPriorityManager$startCollecting$1$1$emit$1 = new DialogPriorityManager$startCollecting$1$1$emit$1(this, continuation);
            }
        } else {
            dialogPriorityManager$startCollecting$1$1$emit$1 = new DialogPriorityManager$startCollecting$1$1$emit$1(this, continuation);
        }
        Object obj2 = dialogPriorityManager$startCollecting$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dialogPriorityManager$startCollecting$1$1$emit$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        C1716o c1716o = this.f29776b;
        C1718q c1718q = this.f29775a;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            if (kotlin.jvm.internal.h.b(c1718q.f29782f, c1716o.f29769a)) {
                c1718q.f29782f = null;
                return mVar;
            }
            if (((Boolean) c1716o.f29772e.invoke(obj)).booleanValue() && (d10 = (D0) c1718q.f29784h.get(c1716o.f29769a)) != null) {
                dialogPriorityManager$startCollecting$1$1$emit$1.L$0 = obj;
                dialogPriorityManager$startCollecting$1$1$emit$1.label = 1;
                if (d10.emit(obj, dialogPriorityManager$startCollecting$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = dialogPriorityManager$startCollecting$1$1$emit$1.L$0;
            kotlin.f.b(obj2);
        }
        C1711j c1711j = c1716o.f29773f;
        String str = c1716o.f29769a;
        if (((Boolean) c1711j.invoke(obj)).booleanValue()) {
            C1716o c1716o2 = c1718q.f29780d;
            if (kotlin.jvm.internal.h.b(c1716o2 != null ? c1716o2.f29769a : null, str)) {
                c1718q.f29780d = null;
                x0 x0Var = c1718q.f29783g;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                c1718q.f29784h.remove(str);
                kotlin.reflect.full.a.U(c1718q.f29779b, new DialogPriorityManager$startCollecting$1$1$1(c1718q, null));
            }
        }
        return mVar;
    }
}
