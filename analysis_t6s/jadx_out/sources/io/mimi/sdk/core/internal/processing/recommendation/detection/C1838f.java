package io.mimi.sdk.core.internal.processing.recommendation.detection;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: io.mimi.sdk.core.internal.processing.recommendation.detection.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1838f implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31481a;

    public C1838f(InterfaceC2084j interfaceC2084j) {
        this.f31481a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        DetectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1 detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1;
        if (continuation instanceof DetectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1) {
            detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1 = (DetectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1) continuation;
            int i3 = detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1.label = i3 - Integer.MIN_VALUE;
            } else {
                detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1 = new DetectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1(this, continuation);
            }
        } else {
            detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1 = new DetectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1(this, continuation);
        }
        Object obj2 = detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            Oa.a aVar = (Oa.a) obj;
            kotlin.jvm.internal.h.g(aVar, "<this>");
            Oa.e eVar = aVar.f3917b;
            if ((eVar instanceof Oa.b) || (eVar instanceof Oa.c)) {
                Object obj3 = aVar.f3916a;
                detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1.label = 1;
                if (this.f31481a.emit(obj3, detectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return kotlin.m.f33901a;
    }
}
