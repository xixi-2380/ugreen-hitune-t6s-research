package com.ugreen.iot.ui.map;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C0963v;
import com.alibaba.fastjson.asm.Opcodes;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.commonui.utils.g;
import com.ugreen.commonui.utils.i;
import com.ugreen.commonui.utils.j;
import com.ugreen.commonui.utils.k;
import com.ugreen.iot.base.MyApplication;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import l9.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.map.DeviceLocationManager$requestLocationForDevice$1", f = "DeviceLocationManager.kt", l = {Opcodes.INVOKESPECIAL}, m = "invokeSuspend")
final class DeviceLocationManager$requestLocationForDevice$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $deviceName;
    final /* synthetic */ a $existing;
    final /* synthetic */ H $fragment;
    final /* synthetic */ String $key;
    final /* synthetic */ String $mac;
    final /* synthetic */ Function1 $onResult;
    final /* synthetic */ boolean $requestPermissionIfNeeded;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceLocationManager$requestLocationForDevice$1(boolean z10, H h10, String str, Function1 function1, a aVar, String str2, String str3, Continuation<? super DeviceLocationManager$requestLocationForDevice$1> continuation) {
        super(2, continuation);
        this.$requestPermissionIfNeeded = z10;
        this.$fragment = h10;
        this.$key = str;
        this.$onResult = function1;
        this.$existing = aVar;
        this.$deviceName = str2;
        this.$mac = str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m invokeSuspend$lambda$1(String str, Function1 function1, a aVar, String str2, String str3, H h10, e eVar) {
        m mVar = m.f33901a;
        if (eVar != null) {
            a aVarG = d.g(str2, str3, eVar);
            C0963v c0963vH = A.h(h10);
            Zc.e eVar2 = L.f35054a;
            D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new DeviceLocationManager$requestLocationForDevice$1$1$1(function1, aVarG, null), 2);
            return mVar;
        }
        boolean z10 = l.f27667a;
        Log.i("DeviceLocationManager", "requestSingleLocation returned null for key=" + str);
        function1.invoke(aVar);
        return mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        DeviceLocationManager$requestLocationForDevice$1 deviceLocationManager$requestLocationForDevice$1 = new DeviceLocationManager$requestLocationForDevice$1(this.$requestPermissionIfNeeded, this.$fragment, this.$key, this.$onResult, this.$existing, this.$deviceName, this.$mac, continuation);
        deviceLocationManager$requestLocationForDevice$1.L$0 = obj;
        return deviceLocationManager$requestLocationForDevice$1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        A9.b bVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        m mVar = m.f33901a;
        if (i3 == 0) {
            f.b(obj);
            if (this.$requestPermissionIfNeeded) {
                H h10 = this.$fragment;
                g[] gVarArr = {com.ugreen.commonui.utils.d.f27746f};
                this.label = 1;
                obj = k.b(h10, gVarArr, this, 4);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                Context context = this.$fragment.getContext();
                if (context == null) {
                    this.$onResult.invoke(this.$existing);
                    return mVar;
                }
                int iA = T4.c.a(context, "android.permission.ACCESS_FINE_LOCATION");
                int iA2 = T4.c.a(context, "android.permission.ACCESS_COARSE_LOCATION");
                if (iA != 0 && iA2 != 0) {
                    boolean z10 = l.f27667a;
                    Log.i("DeviceLocationManager", "No location permission for key=" + this.$key + ", skip request");
                    this.$onResult.invoke(this.$existing);
                    return mVar;
                }
            }
            Application application = this.$fragment.requireActivity().getApplication();
            h.e(application, "null cannot be cast to non-null type com.ugreen.iot.base.MyApplication");
            bVar = ((MyApplication) application).f28340a;
            if (bVar == null) {
                boolean z11 = l.f27667a;
                D0.c.B("locationService is null, cannot request location for key=", this.$key, "DeviceLocationManager");
                this.$onResult.invoke(this.$existing);
                return mVar;
            }
            final String str = this.$key;
            final Function1 function1 = this.$onResult;
            final a aVar = this.$existing;
            final String str2 = this.$deviceName;
            final String str3 = this.$mac;
            final H h11 = this.$fragment;
            bVar.e(new Function1() { // from class: com.ugreen.iot.ui.map.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DeviceLocationManager$requestLocationForDevice$1.invokeSuspend$lambda$1(str, function1, aVar, str2, str3, h11, (e) obj2);
                }
            });
            return mVar;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        j jVar = (j) obj;
        jVar.getClass();
        if (!(jVar instanceof i)) {
            boolean z12 = l.f27667a;
            D0.c.B("Location permission denied for key=", this.$key, "DeviceLocationManager");
            this.$onResult.invoke(this.$existing);
            return mVar;
        }
        Application application2 = this.$fragment.requireActivity().getApplication();
        h.e(application2, "null cannot be cast to non-null type com.ugreen.iot.base.MyApplication");
        bVar = ((MyApplication) application2).f28340a;
        if (bVar == null) {
            boolean z13 = l.f27667a;
            D0.c.B("locationService is null, cannot request location for key=", this.$key, "DeviceLocationManager");
            this.$onResult.invoke(this.$existing);
            return mVar;
        }
        final String str4 = this.$key;
        final Function1 function2 = this.$onResult;
        final a aVar2 = this.$existing;
        final String str5 = this.$deviceName;
        final String str6 = this.$mac;
        final H h12 = this.$fragment;
        bVar.e(new Function1() { // from class: com.ugreen.iot.ui.map.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DeviceLocationManager$requestLocationForDevice$1.invokeSuspend$lambda$1(str4, function2, aVar2, str5, str6, h12, (e) obj2);
            }
        });
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((DeviceLocationManager$requestLocationForDevice$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
