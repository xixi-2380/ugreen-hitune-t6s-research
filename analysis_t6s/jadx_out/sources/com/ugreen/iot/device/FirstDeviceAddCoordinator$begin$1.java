package com.ugreen.iot.device;

import Wb.c;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@c(c = "com.ugreen.iot.device.FirstDeviceAddCoordinator$begin$1", f = "FirstDeviceAddCoordinator.kt", l = {63}, m = "invokeSuspend")
final class FirstDeviceAddCoordinator$begin$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ a $attempt;
    final /* synthetic */ List<String> $identities;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirstDeviceAddCoordinator$begin$1(a aVar, List<String> list, Continuation<? super FirstDeviceAddCoordinator$begin$1> continuation) {
        super(2, continuation);
        this.$attempt = aVar;
        this.$identities = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FirstDeviceAddCoordinator$begin$1(this.$attempt, this.$identities, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            this.label = 1;
            if (D.m(120000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        a aVar = FirstDeviceAddCoordinator.c;
        if (aVar != null && aVar.f28396a == this.$attempt.f28396a) {
            boolean z10 = l.f27667a;
            Log.i("FirstDeviceAddCoordinator", "first add attempt timeout, mac=" + s.C0(this.$identities));
            FirstDeviceAddCoordinator.c = null;
            x0 x0Var = FirstDeviceAddCoordinator.f28394d;
            if (x0Var != null) {
                x0Var.a(null);
            }
            FirstDeviceAddCoordinator.f28394d = null;
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FirstDeviceAddCoordinator$begin$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
