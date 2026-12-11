package io.mimi.sdk.core.internal.processing.recommendation.detection;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f31491b;

    public p(InterfaceC2084j interfaceC2084j, s sVar) {
        this.f31490a = interfaceC2084j;
        this.f31491b = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        UserTestResultsChangedDetector$detect$$inlined$filter$1$2$1 userTestResultsChangedDetector$detect$$inlined$filter$1$2$1;
        boolean z10;
        if (continuation instanceof UserTestResultsChangedDetector$detect$$inlined$filter$1$2$1) {
            userTestResultsChangedDetector$detect$$inlined$filter$1$2$1 = (UserTestResultsChangedDetector$detect$$inlined$filter$1$2$1) continuation;
            int i3 = userTestResultsChangedDetector$detect$$inlined$filter$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userTestResultsChangedDetector$detect$$inlined$filter$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userTestResultsChangedDetector$detect$$inlined$filter$1$2$1 = new UserTestResultsChangedDetector$detect$$inlined$filter$1$2$1(this, continuation);
            }
        } else {
            userTestResultsChangedDetector$detect$$inlined$filter$1$2$1 = new UserTestResultsChangedDetector$detect$$inlined$filter$1$2$1(this, continuation);
        }
        Object obj2 = userTestResultsChangedDetector$detect$$inlined$filter$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userTestResultsChangedDetector$detect$$inlined$filter$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            o oVar = (o) obj;
            s sVar = this.f31491b;
            sVar.getClass();
            n nVar = n.f31489a;
            if (!kotlin.jvm.internal.h.b(oVar, nVar)) {
                boolean z11 = oVar instanceof l;
                l lVar = l.f31487a;
                if (z11) {
                    o oVar2 = sVar.f31494a;
                    if (oVar2 != null && !oVar2.equals(nVar)) {
                        if (oVar2.equals(lVar)) {
                            z10 = false;
                        } else if (!(oVar2 instanceof m)) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    z10 = true;
                } else {
                    if (!(oVar instanceof m)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    o oVar3 = sVar.f31494a;
                    m mVar = (m) oVar;
                    if (oVar3 != null && !oVar3.equals(nVar) && !oVar3.equals(lVar)) {
                        if (!(oVar3 instanceof m)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (kotlin.jvm.internal.h.b(((m) oVar3).f31488a, mVar.f31488a)) {
                            z10 = false;
                        }
                    }
                    z10 = true;
                }
            } else if (sVar.f31494a != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            sVar.f31494a = oVar;
            if (z10) {
                userTestResultsChangedDetector$detect$$inlined$filter$1$2$1.label = 1;
                if (this.f31490a.emit(obj, userTestResultsChangedDetector$detect$$inlined$filter$1$2$1) == coroutineSingletons) {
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
