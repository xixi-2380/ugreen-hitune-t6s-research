package io.mimi.sdk.core.internal.processing.recommendation.detection;

import C4.C0171f;
import io.mimi.sdk.core.model.group.MimiGroup;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: io.mimi.sdk.core.internal.processing.recommendation.detection.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1833a implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0171f f31477b;

    public C1833a(InterfaceC2084j interfaceC2084j, C0171f c0171f) {
        this.f31476a = interfaceC2084j;
        this.f31477b = c0171f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        ActiveGroupChangedDetector$detect$$inlined$filter$1$2$1 activeGroupChangedDetector$detect$$inlined$filter$1$2$1;
        if (continuation instanceof ActiveGroupChangedDetector$detect$$inlined$filter$1$2$1) {
            activeGroupChangedDetector$detect$$inlined$filter$1$2$1 = (ActiveGroupChangedDetector$detect$$inlined$filter$1$2$1) continuation;
            int i3 = activeGroupChangedDetector$detect$$inlined$filter$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                activeGroupChangedDetector$detect$$inlined$filter$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                activeGroupChangedDetector$detect$$inlined$filter$1$2$1 = new ActiveGroupChangedDetector$detect$$inlined$filter$1$2$1(this, continuation);
            }
        } else {
            activeGroupChangedDetector$detect$$inlined$filter$1$2$1 = new ActiveGroupChangedDetector$detect$$inlined$filter$1$2$1(this, continuation);
        }
        Object obj2 = activeGroupChangedDetector$detect$$inlined$filter$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = activeGroupChangedDetector$detect$$inlined$filter$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            MimiGroup mimiGroup = (MimiGroup) obj;
            C0171f c0171f = this.f31477b;
            boolean z10 = c0171f.f600b || !kotlin.jvm.internal.h.b(mimiGroup, (MimiGroup) c0171f.c);
            c0171f.f600b = false;
            c0171f.c = mimiGroup;
            if (z10) {
                activeGroupChangedDetector$detect$$inlined$filter$1$2$1.label = 1;
                if (this.f31476a.emit(obj, activeGroupChangedDetector$detect$$inlined$filter$1$2$1) == coroutineSingletons) {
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
