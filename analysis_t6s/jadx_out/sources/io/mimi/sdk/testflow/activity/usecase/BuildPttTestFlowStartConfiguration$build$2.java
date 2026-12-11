package io.mimi.sdk.testflow.activity.usecase;

import Db.C0174b;
import Db.i0;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import com.swmansion.rnscreens.Y;
import io.mimi.sdk.core.model.headphones.MimiHeadphoneIdentifier;
import io.mimi.sdk.core.model.host.MimiAbsoluteVolumeSupportStatus;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/mimi/sdk/core/model/headphones/MimiHeadphoneIdentifier;", "headphoneIdentifier", "LWa/a;", "headphoneApplicator", "LWa/b;", "notificationReceiver", "Lkotlin/m;", "<anonymous>", "(Lio/mimi/sdk/core/model/headphones/MimiHeadphoneIdentifier;LWa/a;LWa/b;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.activity.usecase.BuildPttTestFlowStartConfiguration$build$2", f = "BuildPttTestFlowStartConfiguration.kt", l = {78}, m = "invokeSuspend")
final class BuildPttTestFlowStartConfiguration$build$2 extends SuspendLambda implements p {
    final /* synthetic */ Ref$ObjectRef<Cb.h> $startConfiguration;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildPttTestFlowStartConfiguration$build$2(a aVar, Ref$ObjectRef<Cb.h> ref$ObjectRef, Continuation<? super BuildPttTestFlowStartConfiguration$build$2> continuation) {
        super(4, continuation);
        this.this$0 = aVar;
        this.$startConfiguration = ref$ObjectRef;
    }

    @Override // p051dc.p
    public final Object invoke(MimiHeadphoneIdentifier mimiHeadphoneIdentifier, Wa.a aVar, Wa.b bVar, Continuation<? super kotlin.m> continuation) {
        BuildPttTestFlowStartConfiguration$build$2 buildPttTestFlowStartConfiguration$build$2 = new BuildPttTestFlowStartConfiguration$build$2(this.this$0, this.$startConfiguration, continuation);
        buildPttTestFlowStartConfiguration$build$2.L$0 = mimiHeadphoneIdentifier;
        buildPttTestFlowStartConfiguration$build$2.L$1 = aVar;
        buildPttTestFlowStartConfiguration$build$2.L$2 = bVar;
        return buildPttTestFlowStartConfiguration$build$2.invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0185  */
    /* JADX WARN: Type inference failed for: r0v5, types: [Cb.h, T] */
    /* JADX WARN: Type inference failed for: r14v17, types: [Cb.h, T] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Cb.h, T] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MimiHeadphoneIdentifier mimiHeadphoneIdentifier;
        Wa.a aVar;
        Wa.b bVar;
        Object objM708constructorimpl;
        Object obj2;
        a aVar2;
        Ref$ObjectRef<Cb.h> ref$ObjectRef;
        a aVar3;
        Ref$ObjectRef<Cb.h> ref$ObjectRef2;
        Throwable thM711exceptionOrNullimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            mimiHeadphoneIdentifier = (MimiHeadphoneIdentifier) this.L$0;
            aVar = (Wa.a) this.L$1;
            bVar = (Wa.b) this.L$2;
            b bVar2 = this.this$0.c;
            try {
                Object systemService = ((Application) bVar2.f32054a.f30184b).getSystemService("bluetooth");
                kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
                BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
                kotlin.jvm.internal.h.f(adapter, "bluetoothManager.adapter");
                objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(R5.a.C(adapter)));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            obj2 = objM708constructorimpl;
            Throwable thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(obj2);
            if (thM711exceptionOrNullimpl2 != null) {
                p031c5.e eVar = Qa.b.f4319b;
                p031c5.e.y(bVar2, b.f32053b[0]).b("Failed to call BluetoothAdapter.isLEAudioConnected()", thM711exceptionOrNullimpl2);
            }
            p031c5.e.t(a.a(this.this$0).f4320a, 3, "Partner headphone BLE Audio connection: " + ((Object) Result.m716toStringimpl(obj2)), null);
            aVar2 = this.this$0;
            Ref$ObjectRef<Cb.h> ref$ObjectRef3 = this.$startConfiguration;
            if (Result.m715isSuccessimpl(obj2)) {
                if (((Boolean) obj2).booleanValue()) {
                    p031c5.e.t(a.a(aVar2).f4320a, 3, "Partner headphone with LE Audio connection detected.", null);
                    ref$ObjectRef3.element = Cb.h.a(ref$ObjectRef3.element, null, MimiAbsoluteVolumeSupportStatus.SUPPORTED, 3);
                } else {
                    this.L$0 = mimiHeadphoneIdentifier;
                    this.L$1 = aVar;
                    this.L$2 = bVar;
                    this.L$3 = obj2;
                    this.L$4 = aVar2;
                    this.L$5 = ref$ObjectRef3;
                    this.label = 1;
                    Object objB = a.b(aVar2, aVar, this);
                    if (objB == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$ObjectRef = ref$ObjectRef3;
                    obj = objB;
                }
            }
            aVar3 = this.this$0;
            ref$ObjectRef2 = this.$startConfiguration;
            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj2);
            if (thM711exceptionOrNullimpl != null) {
                a.a(aVar3).b("Unable to query partner headphones for LE Audio connection. Does your app have the necessary BLUETOOTH_CONNECT permissions?", thM711exceptionOrNullimpl);
                ref$ObjectRef2.element = Cb.h.a(ref$ObjectRef2.element, io.mimi.sdk.testflow.flowfactory.b.j, null, 5);
            }
            return kotlin.m.f33901a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$ObjectRef = (Ref$ObjectRef) this.L$5;
        aVar2 = (a) this.L$4;
        obj2 = this.L$3;
        bVar = (Wa.b) this.L$2;
        aVar = (Wa.a) this.L$1;
        mimiHeadphoneIdentifier = (MimiHeadphoneIdentifier) this.L$0;
        kotlin.f.b(obj);
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        p031c5.e.t(a.a(aVar2).f4320a, 3, "Headphone Applicator absolute volume support detected: " + zBooleanValue, null);
        ref$ObjectRef.element = Cb.h.a(ref$ObjectRef.element, new io.mimi.sdk.testflow.flowfactory.a(aVar, bVar), zBooleanValue ? MimiAbsoluteVolumeSupportStatus.SUPPORTED : MimiAbsoluteVolumeSupportStatus.NOT_SUPPORTED, 1);
        i0 i0Var = aVar2.f32051e;
        String identifier = mimiHeadphoneIdentifier.getModel();
        int iE = ((Y) aVar2.f32050d.f20693b).e() + 1;
        kotlin.jvm.internal.h.g(identifier, "identifier");
        ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new C0174b(E.Q(E.Q(E.Q(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), E.N(new Pair("identifier", identifier))), E.N(new Pair("is_absolute_volume_supported", bool))), E.N(new Pair("number_of_steps", Integer.valueOf(iE))))), null);
        aVar3 = this.this$0;
        ref$ObjectRef2 = this.$startConfiguration;
        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj2);
        if (thM711exceptionOrNullimpl != null) {
            a.a(aVar3).b("Unable to query partner headphones for LE Audio connection. Does your app have the necessary BLUETOOTH_CONNECT permissions?", thM711exceptionOrNullimpl);
            ref$ObjectRef2.element = Cb.h.a(ref$ObjectRef2.element, io.mimi.sdk.testflow.flowfactory.b.j, null, 5);
        }
        return kotlin.m.f33901a;
    }
}
