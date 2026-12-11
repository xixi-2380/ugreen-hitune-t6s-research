package io.mimi.sdk.core.internal.processing.recommendation.detection;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31472a;

    public C(InterfaceC2084j interfaceC2084j, com.ugreen.unisdk.h6magic.utlis.f fVar) {
        this.f31472a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        UserYearOfBirthChangedDetector$detect$$inlined$map$2$2$1 userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1;
        p078fc.b bVar;
        if (continuation instanceof UserYearOfBirthChangedDetector$detect$$inlined$map$2$2$1) {
            userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1 = (UserYearOfBirthChangedDetector$detect$$inlined$map$2$2$1) continuation;
            int i3 = userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1 = new UserYearOfBirthChangedDetector$detect$$inlined$map$2$2$1(this, continuation);
            }
        } else {
            userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1 = new UserYearOfBirthChangedDetector$detect$$inlined$map$2$2$1(this, continuation);
        }
        Object obj2 = userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            z zVar = (z) obj;
            if (kotlin.jvm.internal.h.b(zVar, w.f31498a)) {
                bVar = D.f31473d;
            } else if (kotlin.jvm.internal.h.b(zVar, y.f31500a)) {
                bVar = F.f31475d;
            } else {
                if (!(zVar instanceof x)) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar = E.f31474d;
            }
            io.mimi.sdk.core.internal.processing.recommendation.p pVar = new io.mimi.sdk.core.internal.processing.recommendation.p(bVar);
            userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1.label = 1;
            if (this.f31472a.emit(pVar, userYearOfBirthChangedDetector$detect$$inlined$map$2$2$1) == coroutineSingletons) {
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
