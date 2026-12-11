package io.mimi.sdk.core.internal.processing.recommendation.detection;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.unisdk.h6magic.utlis.f f31470b;

    public A(InterfaceC2084j interfaceC2084j, com.ugreen.unisdk.h6magic.utlis.f fVar) {
        this.f31469a = interfaceC2084j;
        this.f31470b = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        UserYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1 userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1;
        boolean z10;
        if (continuation instanceof UserYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1) {
            userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1 = (UserYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1) continuation;
            int i3 = userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1 = new UserYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1(this, continuation);
            }
        } else {
            userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1 = new UserYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1(this, continuation);
        }
        Object obj2 = userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            z zVar = (z) obj;
            com.ugreen.unisdk.h6magic.utlis.f fVar = this.f31470b;
            fVar.getClass();
            w wVar = w.f31498a;
            if (!kotlin.jvm.internal.h.b(zVar, wVar)) {
                boolean z11 = zVar instanceof y;
                y yVar = y.f31500a;
                if (z11) {
                    z zVar2 = (z) fVar.f29946b;
                    if (zVar2 != null && !zVar2.equals(wVar)) {
                        if (zVar2.equals(yVar)) {
                            z10 = false;
                        } else if (!(zVar2 instanceof x)) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    z10 = true;
                } else {
                    if (!(zVar instanceof x)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z zVar3 = (z) fVar.f29946b;
                    x xVar = (x) zVar;
                    if (zVar3 != null && !zVar3.equals(wVar) && !zVar3.equals(yVar)) {
                        if (!(zVar3 instanceof x)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (((x) zVar3).f31499a == xVar.f31499a) {
                            z10 = false;
                        }
                    }
                    z10 = true;
                }
            } else if (kotlin.jvm.internal.h.b((z) fVar.f29946b, wVar)) {
                z10 = false;
            } else {
                z10 = true;
            }
            fVar.f29946b = zVar;
            if (z10) {
                userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1.label = 1;
                if (this.f31469a.emit(obj, userYearOfBirthChangedDetector$detect$$inlined$filter$1$2$1) == coroutineSingletons) {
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
