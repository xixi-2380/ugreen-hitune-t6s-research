package io.mimi.sdk.testflow.steps.explanation;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f32268a;

    public g(InterfaceC2084j interfaceC2084j, h hVar) {
        this.f32268a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        TestExplanationStepViewModel$special$$inlined$map$1$2$1 testExplanationStepViewModel$special$$inlined$map$1$2$1;
        Object dVar;
        if (continuation instanceof TestExplanationStepViewModel$special$$inlined$map$1$2$1) {
            testExplanationStepViewModel$special$$inlined$map$1$2$1 = (TestExplanationStepViewModel$special$$inlined$map$1$2$1) continuation;
            int i3 = testExplanationStepViewModel$special$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                testExplanationStepViewModel$special$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                testExplanationStepViewModel$special$$inlined$map$1$2$1 = new TestExplanationStepViewModel$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            testExplanationStepViewModel$special$$inlined$map$1$2$1 = new TestExplanationStepViewModel$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = testExplanationStepViewModel$special$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = testExplanationStepViewModel$special$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            io.mimi.sdk.testflow.shared.interruption.d dVar2 = (io.mimi.sdk.testflow.shared.interruption.d) obj;
            y[] yVarArr = h.f32269d;
            if (kotlin.jvm.internal.h.b(dVar2, io.mimi.sdk.testflow.shared.interruption.c.f32170a)) {
                dVar = e.f32267a;
            } else {
                if (!(dVar2 instanceof io.mimi.sdk.testflow.shared.interruption.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar = new d(((io.mimi.sdk.testflow.shared.interruption.b) dVar2).f32169a);
            }
            testExplanationStepViewModel$special$$inlined$map$1$2$1.label = 1;
            if (this.f32268a.emit(dVar, testExplanationStepViewModel$special$$inlined$map$1$2$1) == coroutineSingletons) {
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
