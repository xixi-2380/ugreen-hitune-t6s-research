package io.mimi.sdk.testflow.activity.usecase;

import Db.C0173a;
import Db.h0;
import Db.i0;
import com.google.android.exoplayer2.P;
import io.mimi.sdk.core.model.tests.MimiTestConfiguration;
import io.mimi.sdk.testflow.activity.TestType;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f32047g = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(a.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.custom.ota.e f32048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.testflow.shared.m f32049b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P f32050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f32051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h0 f32052f;

    public a(com.ugreen.unisdk.h6magic.custom.ota.e eVar, io.mimi.sdk.testflow.shared.m mVar, b bVar, P p3, i0 i0Var, h0 h0Var) {
        this.f32048a = eVar;
        this.f32049b = mVar;
        this.c = bVar;
        this.f32050d = p3;
        this.f32051e = i0Var;
        this.f32052f = h0Var;
        p031c5.e eVar2 = Qa.b.f4319b;
    }

    public static final Qa.b a(a aVar) {
        aVar.getClass();
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(aVar, f32047g[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(a aVar, Wa.a aVar2, ContinuationImpl continuationImpl) {
        BuildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1 buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1;
        Object objA;
        aVar.getClass();
        if (continuationImpl instanceof BuildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1) {
            buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1 = (BuildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1) continuationImpl;
            int i3 = buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1.label = i3 - Integer.MIN_VALUE;
            } else {
                buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1 = new BuildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1(aVar, continuationImpl);
            }
        } else {
            buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1 = new BuildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1(aVar, continuationImpl);
        }
        Object obj = buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1.label;
        boolean z10 = false;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (aVar2 != null) {
                io.mimi.sdk.testflow.shared.m mVar = aVar.f32049b;
                buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1.L$0 = aVar;
                buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1.label = 1;
                objA = mVar.a(aVar2, buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Boolean.valueOf(z10);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        aVar = (a) buildPttTestFlowStartConfiguration$isAbsVolumeSupportDetected$1.L$0;
        kotlin.f.b(obj);
        objA = ((Result) obj).getValue();
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objA);
        if (thM711exceptionOrNullimpl != null) {
            ((io.mimi.sdk.core.internal.analytics.d) aVar.f32052f.f1012a).a(new C0173a(io.mimi.sdk.core.internal.analytics.l.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), new Exception(thM711exceptionOrNullimpl))), null);
            objA = Boolean.TRUE;
        }
        if (((Boolean) objA).booleanValue()) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v0, types: [Cb.h, T] */
    public final Object c(MimiTestConfiguration.Ptt ptt, ContinuationImpl continuationImpl) {
        BuildPttTestFlowStartConfiguration$build$1 buildPttTestFlowStartConfiguration$build$1;
        Ref$ObjectRef ref$ObjectRef;
        Object objInvoke;
        if (continuationImpl instanceof BuildPttTestFlowStartConfiguration$build$1) {
            buildPttTestFlowStartConfiguration$build$1 = (BuildPttTestFlowStartConfiguration$build$1) continuationImpl;
            int i3 = buildPttTestFlowStartConfiguration$build$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                buildPttTestFlowStartConfiguration$build$1.label = i3 - Integer.MIN_VALUE;
            } else {
                buildPttTestFlowStartConfiguration$build$1 = new BuildPttTestFlowStartConfiguration$build$1(this, continuationImpl);
            }
        } else {
            buildPttTestFlowStartConfiguration$build$1 = new BuildPttTestFlowStartConfiguration$build$1(this, continuationImpl);
        }
        Object obj = buildPttTestFlowStartConfiguration$build$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = buildPttTestFlowStartConfiguration$build$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = new Cb.h(TestType.PTT, io.mimi.sdk.testflow.flowfactory.b.j, ptt.getMetadata().getBluetooth().getAbsoluteVolumeSupport());
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = ((fb.b) ((fb.a) ((Sa.e) this.f32048a.f29885b)).f30393d.f26121b).f30397a;
            BuildPttTestFlowStartConfiguration$build$2 buildPttTestFlowStartConfiguration$build$2 = new BuildPttTestFlowStartConfiguration$build$2(this, ref$ObjectRef2, null);
            buildPttTestFlowStartConfiguration$build$1.L$0 = ref$ObjectRef2;
            buildPttTestFlowStartConfiguration$build$1.label = 1;
            Object obj2 = kotlin.m.f33901a;
            if (cVar != null) {
                Wa.a aVar = (Wa.a) cVar.f29911d;
                Wa.b bVar = (Wa.b) cVar.c;
                if (aVar != null && (objInvoke = buildPttTestFlowStartConfiguration$build$2.invoke(cVar.f29910b, (Object) aVar, (Object) bVar, (Object) buildPttTestFlowStartConfiguration$build$1)) == coroutineSingletons) {
                    obj2 = objInvoke;
                }
            }
            if (obj2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) buildPttTestFlowStartConfiguration$build$1.L$0;
            kotlin.f.b(obj);
        }
        return ref$ObjectRef.element;
    }
}
