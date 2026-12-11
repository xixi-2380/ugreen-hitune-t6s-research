package com.ugreen.iot.ui.fragment.home;

import com.ugreen.iot.base.MyApplication;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$gotoConnectSpp$1$1$1$1", f = "DevicesFragment.kt", l = {}, m = "invokeSuspend")
public final class DevicesFragment$gotoConnectSpp$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $mac;
    final /* synthetic */ boolean $result;
    int label;
    final /* synthetic */ DevicesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesFragment$gotoConnectSpp$1$1$1$1(DevicesFragment devicesFragment, boolean z10, String str, Continuation<? super DevicesFragment$gotoConnectSpp$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = devicesFragment;
        this.$result = z10;
        this.$mac = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(DevicesFragment devicesFragment, String str) {
        devicesFragment.J("SppUtil re checkoutSppConnect...");
        devicesFragment.z(str);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DevicesFragment$gotoConnectSpp$1$1$1$1(this.this$0, this.$result, this.$mac, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        boolean zIsAdded = this.this$0.isAdded();
        kotlin.m mVar = kotlin.m.f33901a;
        if (zIsAdded && this.this$0.getView() != null) {
            if (this.$result) {
                this.this$0.f28743u = 0;
                MyApplication myApplication = F0.a.f1568a;
                if (myApplication == null) {
                    kotlin.jvm.internal.h.n("app");
                    throw null;
                }
                com.ugreen.track.d.r(myApplication, this.$mac, true, new com.ugreen.track.b(null, 7));
                DevicesFragment devicesFragment = this.this$0;
                devicesFragment.I(devicesFragment.f28741s, this.$mac, p102ha.a.c, p102ha.a.f30824d);
                return mVar;
            }
            DevicesFragment devicesFragment2 = this.this$0;
            int i3 = devicesFragment2.f28743u + 1;
            devicesFragment2.f28743u = i3;
            if (i3 >= 3) {
                MyApplication myApplication2 = F0.a.f1568a;
                if (myApplication2 == null) {
                    kotlin.jvm.internal.h.n("app");
                    throw null;
                }
                com.ugreen.track.d.r(myApplication2, this.$mac, false, new com.ugreen.track.b(null, 7));
                this.this$0.f28743u = 0;
                return mVar;
            }
            com.ugreen.common.j jVar = devicesFragment2.f28744v;
            if (jVar != null) {
                jVar.postDelayed(new b(devicesFragment2, this.$mac), ((long) i3) * 1000);
            }
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DevicesFragment$gotoConnectSpp$1$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
