package io.mimi.sdk.core.internal.processing.recommendation.detection;

import C4.C0171f;
import io.mimi.sdk.core.model.group.MimiGroup;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: io.mimi.sdk.core.internal.processing.recommendation.detection.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1835c implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31480a;

    public C1835c(InterfaceC2084j interfaceC2084j, C0171f c0171f) {
        this.f31480a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        ActiveGroupChangedDetector$detect$$inlined$map$1$2$1 activeGroupChangedDetector$detect$$inlined$map$1$2$1;
        if (continuation instanceof ActiveGroupChangedDetector$detect$$inlined$map$1$2$1) {
            activeGroupChangedDetector$detect$$inlined$map$1$2$1 = (ActiveGroupChangedDetector$detect$$inlined$map$1$2$1) continuation;
            int i3 = activeGroupChangedDetector$detect$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                activeGroupChangedDetector$detect$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                activeGroupChangedDetector$detect$$inlined$map$1$2$1 = new ActiveGroupChangedDetector$detect$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            activeGroupChangedDetector$detect$$inlined$map$1$2$1 = new ActiveGroupChangedDetector$detect$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = activeGroupChangedDetector$detect$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = activeGroupChangedDetector$detect$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            io.mimi.sdk.core.internal.processing.recommendation.m mVar = new io.mimi.sdk.core.internal.processing.recommendation.m(((MimiGroup) obj) == null ? C1837e.k : C1836d.k);
            activeGroupChangedDetector$detect$$inlined$map$1$2$1.label = 1;
            if (this.f31480a.emit(mVar, activeGroupChangedDetector$detect$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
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
