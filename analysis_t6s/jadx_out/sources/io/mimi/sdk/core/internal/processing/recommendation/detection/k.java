package io.mimi.sdk.core.internal.processing.recommendation.detection;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31486a;

    public k(InterfaceC2084j interfaceC2084j) {
        this.f31486a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        UserElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1 userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1;
        if (continuation instanceof UserElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1) {
            userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1 = (UserElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1) continuation;
            int i3 = userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1 = new UserElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1 = new UserElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1.label = 1;
            if (this.f31486a.emit(io.mimi.sdk.core.internal.processing.recommendation.n.f31520a, userElevatedFromAnonymousByLoginDetector$detect$$inlined$map$1$2$1) == coroutineSingletons) {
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
