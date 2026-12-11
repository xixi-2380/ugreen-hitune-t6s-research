package com.ugreen.iot.device;

import Wb.c;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.repository.o;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.q;
import kotlin.text.x;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.e;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.greenrobot.eventbus.ThreadMode;
import we.d;
import we.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class FirstDeviceAddCoordinator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f28392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f28393b;
    public static a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static x0 f28394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f28395e;

    /* JADX INFO: renamed from: com.ugreen.iot.device.FirstDeviceAddCoordinator$onConnectionState$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @c(c = "com.ugreen.iot.device.FirstDeviceAddCoordinator$onConnectionState$1", f = "FirstDeviceAddCoordinator.kt", l = {82}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ a $attempt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$attempt = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$attempt, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                f.b(obj);
                o oVar = FirstDeviceAddCoordinator.f28392a;
                a aVar = this.$attempt;
                DeviceBean deviceBean = aVar.f28397b;
                boolean z10 = aVar.f28398d;
                this.label = 1;
                if (oVar.a(deviceBean, z10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    static {
        FirstDeviceAddCoordinator firstDeviceAddCoordinator = new FirstDeviceAddCoordinator();
        f28392a = new o();
        y0 y0VarE = D.e();
        Zc.e eVar = L.f35054a;
        f28393b = D.c(G2.a.H(kotlinx.coroutines.internal.m.f35302a.f35075f, y0VarE));
        d.b().i(firstDeviceAddCoordinator);
    }

    public static boolean a(DeviceBean device, boolean z10) {
        h.g(device, "device");
        c = null;
        x0 x0Var = f28394d;
        if (x0Var != null) {
            x0Var.a(null);
        }
        f28394d = null;
        f28392a.getClass();
        String mac = device.getMac();
        if (mac != null) {
            ArrayList arrayListC = o.c(o.b());
            if (!arrayListC.isEmpty()) {
                Iterator it = arrayListC.iterator();
                while (it.hasNext()) {
                    if (h.b(((DeviceBean) it.next()).getMac(), mac)) {
                        return false;
                    }
                }
            }
        }
        String mac2 = device.getMac();
        if (mac2 == null || q.N0(mac2)) {
            mac2 = null;
        }
        String bleMac = device.getBleMac();
        if (bleMac == null || q.N0(bleMac)) {
            bleMac = null;
        }
        String boxmac = device.getBoxmac();
        if (boxmac == null || q.N0(boxmac)) {
            boxmac = null;
        }
        ArrayList arrayListT0 = p.t0(new String[]{mac2, bleMac, boxmac});
        if (arrayListT0.isEmpty()) {
            return false;
        }
        long j = f28395e + 1;
        f28395e = j;
        a aVar = new a(j, device, arrayListT0, z10);
        c = aVar;
        x0 x0Var2 = f28394d;
        if (x0Var2 != null) {
            x0Var2.a(null);
        }
        f28394d = D.A(f28393b, null, null, new FirstDeviceAddCoordinator$begin$1(aVar, arrayListT0, null), 3);
        return true;
    }

    public static boolean b(a aVar, String str) {
        ArrayList arrayList = aVar.c;
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (x.n0((String) it.next(), str, true)) {
                return true;
            }
        }
        return false;
    }

    @j(threadMode = ThreadMode.MAIN)
    public final void onConnectionAttemptEnded(com.ugreen.common.d event) {
        h.g(event, "event");
        a aVar = c;
        if (aVar != null && b(aVar, event.f27561a)) {
            c = null;
            x0 x0Var = f28394d;
            if (x0Var != null) {
                x0Var.a(null);
            }
            f28394d = null;
        }
    }

    @j(threadMode = ThreadMode.MAIN)
    public final void onConnectionState(com.ugreen.common.e event) {
        h.g(event, "event");
        a aVar = c;
        if (aVar != null && b(aVar, event.f27618a) && event.f27619b && event.c) {
            c = null;
            x0 x0Var = f28394d;
            if (x0Var != null) {
                x0Var.a(null);
            }
            f28394d = null;
            D.A(f28393b, L.f35055b, null, new AnonymousClass1(aVar, null), 2);
        }
    }
}
