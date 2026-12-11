package com.ugreen.iot.viewModel;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.BleDeviceSetupViewModel$1", f = "BleDeviceSetupViewModel.kt", l = {86}, m = "invokeSuspend")
final class BleDeviceSetupViewModel$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AbstractC1622i this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.viewModel.BleDeviceSetupViewModel$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00000\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lb9/e;", "rememberWifiList", "Lb9/j;", "wifiList", "Lkotlin/Pair;", "<anonymous>", "(Ljava/util/List;Ljava/util/List;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.viewModel.BleDeviceSetupViewModel$1$2", f = "BleDeviceSetupViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p051dc.o {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            List list = (List) this.L$0;
            List<p022b9.j> list2 = (List) this.L$1;
            if (list.isEmpty()) {
                return new Pair(EmptyList.INSTANCE, list2);
            }
            int iM = kotlin.collections.E.M(kotlin.collections.u.h0(list));
            if (iM < 16) {
                iM = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
            for (Object obj2 : list) {
                linkedHashMap.put(((p022b9.e) obj2).getSsid(), obj2);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(list2));
            for (p022b9.j jVar : list2) {
                p022b9.e eVar = (p022b9.e) linkedHashMap.get(jVar.f13916a);
                if (eVar != null) {
                    String password = eVar.getPassword();
                    String str = jVar.f13916a;
                    int i3 = jVar.c;
                    boolean z10 = jVar.f13918d;
                    kotlin.jvm.internal.h.g(password, "password");
                    p022b9.j jVar2 = new p022b9.j(i3, str, password, z10);
                    arrayList.add(jVar2);
                    jVar = jVar2;
                }
                arrayList2.add(jVar);
            }
            return new Pair(arrayList, arrayList2);
        }

        @Override // p051dc.o
        public final Object invoke(List<p022b9.e> list, List<p022b9.j> list2, Continuation<? super Pair<? extends List<p022b9.j>, ? extends List<p022b9.j>>> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = list;
            anonymousClass2.L$1 = list2;
            return anonymousClass2.invokeSuspend(kotlin.m.f33901a);
        }
    }

    public BleDeviceSetupViewModel$1(AbstractC1622i abstractC1622i, Continuation<? super BleDeviceSetupViewModel$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BleDeviceSetupViewModel$1(null, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            int i10 = AbstractC1622i.j;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((BleDeviceSetupViewModel$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
