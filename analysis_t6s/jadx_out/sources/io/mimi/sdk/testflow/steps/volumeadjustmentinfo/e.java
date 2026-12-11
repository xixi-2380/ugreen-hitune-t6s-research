package io.mimi.sdk.testflow.steps.volumeadjustmentinfo;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f32527a;

    public e(InterfaceC2084j interfaceC2084j, f fVar) {
        this.f32527a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        SetUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1 setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1;
        Object bVar;
        if (continuation instanceof SetUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1) {
            setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1 = (SetUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1) continuation;
            int i3 = setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1 = new SetUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1 = new SetUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            io.mimi.sdk.testflow.shared.interruption.d dVar = (io.mimi.sdk.testflow.shared.interruption.d) obj;
            y[] yVarArr = f.f32528f;
            if (h.b(dVar, io.mimi.sdk.testflow.shared.interruption.c.f32170a)) {
                bVar = c.f32526a;
            } else {
                if (!(dVar instanceof io.mimi.sdk.testflow.shared.interruption.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar = new b(((io.mimi.sdk.testflow.shared.interruption.b) dVar).f32169a);
            }
            setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1.label = 1;
            if (this.f32527a.emit(bVar, setUpVolumeAdjustmentInfoStepViewModel$special$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return m.f33901a;
    }
}
