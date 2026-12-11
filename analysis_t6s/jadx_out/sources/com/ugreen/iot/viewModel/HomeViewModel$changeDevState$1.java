package com.ugreen.iot.viewModel;

import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.DeviceBean;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$changeDevState$1", f = "HomeViewModel.kt", l = {644}, m = "invokeSuspend")
final class HomeViewModel$changeDevState$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $mac;
    final /* synthetic */ int $state;
    int label;
    final /* synthetic */ T this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.viewModel.HomeViewModel$changeDevState$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$changeDevState$1$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $mac;
        final /* synthetic */ int $state;
        int label;
        final /* synthetic */ T this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(T t3, int i3, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = t3;
            this.$state = i3;
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$state, this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            CopyOnWriteArrayList copyOnWriteArrayList = this.this$0.k;
            String str = this.$mac;
            Iterator it = copyOnWriteArrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.h.b(((DeviceBean) next).getMac(), str));
            DeviceBean deviceBean = (DeviceBean) next;
            if (deviceBean != null) {
                deviceBean.setState(new Integer(this.$state));
                if (this.$state == 0) {
                    deviceBean.setConnectState(Boolean.FALSE);
                } else {
                    T t3 = this.this$0;
                    String mac = deviceBean.getMac();
                    if (mac == null) {
                        mac = "";
                    }
                    String typeName = deviceBean.getTypeName();
                    String str2 = typeName != null ? typeName : "";
                    t3.getClass();
                    deviceBean.setConnectState(Boolean.valueOf(T.A(mac, str2)));
                }
                MMKV mmkvI = AbstractC1141j.i(this.this$0.f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
                CopyOnWriteArrayList copyOnWriteArrayList2 = this.this$0.k;
                if (copyOnWriteArrayList2.size() > 1) {
                    kotlin.collections.x.k0(copyOnWriteArrayList2, new N(0));
                }
                mmkvI.m(com.ugreen.common.g.f27661z, new Gson().toJson(this.this$0.k));
                T t8 = this.this$0;
                t8.f29167i.h(t8.k);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$changeDevState$1(T t3, int i3, String str, Continuation<? super HomeViewModel$changeDevState$1> continuation) {
        super(2, continuation);
        this.this$0 = t3;
        this.$state = i3;
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$changeDevState$1(this.this$0, this.$state, this.$mac, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Zc.e eVar = kotlinx.coroutines.L.f35054a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$state, this.$mac, null);
            this.label = 1;
            if (kotlinx.coroutines.D.N(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeViewModel$changeDevState$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
