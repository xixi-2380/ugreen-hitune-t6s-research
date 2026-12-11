package io.mimi.sdk.core.internal.processing.recommendation.detection;

import io.mimi.sdk.core.model.MimiUser;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.unisdk.h6magic.custom.ota.e f31485b;

    public j(InterfaceC2084j interfaceC2084j, com.ugreen.unisdk.h6magic.custom.ota.e eVar) {
        this.f31484a = interfaceC2084j;
        this.f31485b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        UserElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1 userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1;
        boolean z10;
        if (continuation instanceof UserElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1) {
            userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1 = (UserElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1) continuation;
            int i3 = userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1 = new UserElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1(this, continuation);
            }
        } else {
            userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1 = new UserElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1(this, continuation);
        }
        Object obj2 = userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            MimiUser mimiUser = (MimiUser) obj;
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = this.f31485b;
            com.ugreen.unisdk.h6magic.custom.ota.a aVar = (com.ugreen.unisdk.h6magic.custom.ota.a) eVar.f29885b;
            if (aVar.equals(h.f31482d)) {
                z10 = false;
            } else {
                if (!(aVar instanceof i)) {
                    throw new NoWhenBranchMatchedException();
                }
                MimiUser mimiUser2 = (MimiUser) ((i) aVar).f31483d;
                if (mimiUser2 == null || !mimiUser2.getAnonymous() || mimiUser2.getVerified() != null || mimiUser == null || mimiUser.getAnonymous() || !kotlin.jvm.internal.h.b(mimiUser.getVerified(), Boolean.TRUE)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            eVar.f29885b = new i(mimiUser);
            if (z10) {
                userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1.label = 1;
                if (this.f31484a.emit(obj, userElevatedFromAnonymousByLoginDetector$detect$$inlined$filter$1$2$1) == coroutineSingletons) {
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
