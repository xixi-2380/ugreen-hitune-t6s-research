package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.InterfaceC2127p;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29274b;
    public final /* synthetic */ Serializable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f29275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f29276e;

    public /* synthetic */ w0(Object obj, Serializable serializable, Serializable serializable2, Object obj2, int i3) {
        this.f29273a = i3;
        this.f29274b = obj;
        this.c = serializable;
        this.f29275d = serializable2;
        this.f29276e = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.Integer] */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        Object objEmit;
        switch (this.f29273a) {
            case 0:
                Iterable iterable = (List) obj;
                x0 x0Var = (x0) this.f29274b;
                if (iterable == null) {
                    iterable = EmptyList.INSTANCE;
                }
                List listD0 = kotlin.sequences.m.d0(new kotlin.sequences.c(kotlin.sequences.m.a0(kotlin.sequences.m.T(kotlin.sequences.m.T(kotlin.collections.s.u0(iterable), v0.f29270a), new C1607a0(x0Var, (String) this.c, (String) this.f29275d, 1)), new com.facebook.react.runtime.o(9, x0Var, (String) this.f29276e)), new B(5), 0));
                ArrayList arrayList = x0Var.j;
                ArrayList arrayList2 = x0Var.k;
                arrayList2.clear();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(listD0));
                Iterator it = listD0.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((DeviceBean) it.next()).getMac());
                }
                arrayList2.addAll(arrayList3);
                arrayList.clear();
                arrayList.addAll(listD0);
                x0Var.f29284h.h(new ArrayList(arrayList));
                return kotlin.m.f33901a;
            default:
                com.ugreen.rnmodule.ear.ai.r rVar = (com.ugreen.rnmodule.ear.ai.r) obj;
                com.ugreen.rnmodule.ear.ai.isolate.n nVar = (com.ugreen.rnmodule.ear.ai.isolate.n) this.f29276e;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f29275d;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.c;
                kotlin.coroutines.f fVar = (InterfaceC2127p) this.f29274b;
                boolean z10 = rVar instanceof com.ugreen.rnmodule.ear.ai.l;
                kotlin.m mVar = kotlin.m.f33901a;
                if (z10) {
                    if (((com.ugreen.rnmodule.ear.ai.l) rVar).f29500a) {
                        ((C2128q) fVar).Y(new Integer(0));
                        return mVar;
                    }
                    ref$BooleanRef.element = true;
                    Integer num = (Integer) ref$ObjectRef.element;
                    if (num == null) {
                        return mVar;
                    }
                    ((C2128q) fVar).Y(new Integer(ve.a.Q(new Integer(num.intValue()))));
                    return mVar;
                }
                if (rVar instanceof com.ugreen.rnmodule.ear.ai.h) {
                    int i3 = ((com.ugreen.rnmodule.ear.ai.h) rVar).f29450a;
                    ref$ObjectRef.element = new Integer(i3);
                    if (ref$BooleanRef.element && !((kotlinx.coroutines.p0) fVar).W()) {
                        ((C2128q) fVar).Y(new Integer(ve.a.Q(new Integer(i3))));
                    }
                    objEmit = nVar.f29489a.emit(rVar, continuation);
                    if (objEmit != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return mVar;
                    }
                } else {
                    if ((rVar instanceof com.ugreen.rnmodule.ear.ai.g) && ref$BooleanRef.element && !((kotlinx.coroutines.p0) fVar).W()) {
                        ((C2128q) fVar).Y(new Integer(ve.a.Q((Integer) ref$ObjectRef.element)));
                    }
                    objEmit = nVar.f29489a.emit(rVar, continuation);
                    if (objEmit != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return mVar;
                    }
                }
                return objEmit;
        }
    }
}
