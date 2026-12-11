package io.mimi.sdk.testflow.steps.volumeadjustment;

import Db.c0;
import Db.d0;
import Db.l0;
import io.mimi.sdk.core.internal.analytics.d;
import io.mimi.sdk.testflow.hte.c;
import io.mimi.sdk.testflow.shared.e;
import io.mimi.sdk.testflow.shared.p;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SetUpUserVolumeAdjustmentStep$onCreate$1 extends FunctionReferenceImpl implements Function1 {
    public SetUpUserVolumeAdjustmentStep$onCreate$1(Object obj) {
        super(1, obj, b.class, "onTransition", "onTransition(Lio/mimi/sdk/testflow/shared/Transition;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalAccessException {
        invoke((p) obj);
        return m.f33901a;
    }

    public final void invoke(p p3) throws IllegalAccessException {
        h.g(p3, "p0");
        final b bVar = (b) this.receiver;
        c cVar = bVar.f32501m;
        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState = (SetUpUserVolumeAdjustmentStep$VolumeStepState) p3.f32225b;
        bVar.u(setUpUserVolumeAdjustmentStep$VolumeStepState);
        int i3 = a.f32493a[setUpUserVolumeAdjustmentStep$VolumeStepState.ordinal()];
        if (i3 == 1) {
            D.A(bVar, null, null, new SetUpUserVolumeAdjustmentStep$playSound$1(bVar, null), 3);
            bVar.x = D.A(bVar, null, null, new SetUpUserVolumeAdjustmentStep$showHelpButtonAfterDelay$1(bVar, null), 3);
            Ib.a aVar = bVar.f32504p;
            aVar.getClass();
            c0 c0Var = new c0(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar.f2764a));
            d dVar = (d) aVar.f2765b;
            dVar.getClass();
            dVar.a(c0Var, c0Var.a());
            return;
        }
        if (i3 == 2) {
            cVar.reset();
            x0 x0Var = bVar.f32511y;
            if (x0Var != null) {
                x0Var.a(null);
            }
            Gb.a aVar2 = bVar.f32498B;
            if (aVar2 == null) {
                h.n("volumeRampUpTimeMeasurer");
                throw null;
            }
            aVar2.c = null;
            aVar2.f2323b = 0L;
            e eVar = bVar.f32499C;
            if (eVar == null) {
                h.n("bottomDialogManager");
                throw null;
            }
            eVar.k(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.volumeadjustment.SetUpUserVolumeAdjustmentStep$showVolumeTroubleShootDialog$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException {
                    m697invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m697invoke() throws IllegalAccessException {
                    bVar.f32510v.b(SetUpUserVolumeAdjustmentStep$VolumeStepState.INITIAL);
                }
            });
            Ib.a aVar3 = bVar.f32505q;
            aVar3.getClass();
            ((d) aVar3.f2765b).a(new d0(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar3.f2764a)), null);
            return;
        }
        if (i3 == 3) {
            if (p3.f32224a == SetUpUserVolumeAdjustmentStep$VolumeStepState.INTERRUPTION) {
                bVar.f32510v.b(SetUpUserVolumeAdjustmentStep$VolumeStepState.PLAYING_SOUND);
                return;
            }
            return;
        }
        if (i3 != 4) {
            return;
        }
        x0 x0Var2 = bVar.f32511y;
        if (x0Var2 != null) {
            x0Var2.a(null);
        }
        Gb.a aVar4 = bVar.f32498B;
        if (aVar4 == null) {
            h.n("volumeRampUpTimeMeasurer");
            throw null;
        }
        long j = aVar4.f2323b;
        if (j < 3500 && ((Long) aVar4.c) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l3 = (Long) aVar4.c;
            if (l3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            long jLongValue = l3.longValue();
            if (jCurrentTimeMillis < jLongValue) {
                throw new IllegalStateException("Check failed.");
            }
            aVar4.f2323b = (jCurrentTimeMillis - jLongValue) + j;
            aVar4.c = null;
        }
        Object objF = cVar.f();
        if (Result.m714isFailureimpl(objF)) {
            p031c5.e eVar2 = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(bVar, b.f32495E[0]).f4320a, 5, "Failed to stop HTE - e: " + Result.m711exceptionOrNullimpl(objF), null);
        }
    }
}
