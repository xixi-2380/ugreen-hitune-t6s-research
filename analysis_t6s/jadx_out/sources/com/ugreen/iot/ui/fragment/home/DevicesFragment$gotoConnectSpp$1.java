package com.ugreen.iot.ui.fragment.home;

import android.content.Context;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C0963v;
import com.google.common.collect.A1;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$gotoConnectSpp$1", f = "DevicesFragment.kt", l = {}, m = "invokeSuspend")
final class DevicesFragment$gotoConnectSpp$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $mac;
    final /* synthetic */ String $uuid;
    int label;
    final /* synthetic */ DevicesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesFragment$gotoConnectSpp$1(String str, DevicesFragment devicesFragment, String str2, Continuation<? super DevicesFragment$gotoConnectSpp$1> continuation) {
        super(2, continuation);
        this.$mac = str;
        this.this$0 = devicesFragment;
        this.$uuid = str2;
    }

    private static final kotlin.m invokeSuspend$lambda$1(DevicesFragment devicesFragment, String str, String str2) {
        Context applicationContext = devicesFragment.requireContext().getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
        J.c.p(applicationContext, str, str2, new l(devicesFragment, str, 0));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1$lambda$0(DevicesFragment devicesFragment, String str, boolean z10) {
        C0963v c0963vH = A.h(devicesFragment);
        Zc.e eVar = L.f35054a;
        D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new DevicesFragment$gotoConnectSpp$1$1$1$1(devicesFragment, z10, str, null), 2);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DevicesFragment$gotoConnectSpp$1(this.$mac, this.this$0, this.$uuid, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        ConcurrentHashMap concurrentHashMap = com.ugreen.common.utils.r.f27703a;
        String key = this.$mac;
        DevicesFragment devicesFragment = this.this$0;
        String str = this.$uuid;
        kotlin.jvm.internal.h.g(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objComputeIfAbsent = com.ugreen.common.utils.r.f27703a.computeIfAbsent(key, new A1(new com.ugreen.common.dbmigr.e(2), 2));
        kotlin.jvm.internal.h.f(objComputeIfAbsent, "computeIfAbsent(...)");
        AtomicLong atomicLong = (AtomicLong) objComputeIfAbsent;
        if (jCurrentTimeMillis - atomicLong.get() >= 1000 && atomicLong.compareAndSet(atomicLong.get(), jCurrentTimeMillis)) {
            invokeSuspend$lambda$1(devicesFragment, key, str);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DevicesFragment$gotoConnectSpp$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
