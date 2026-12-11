package io.mimi.sdk.profile;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f31767b;

    public h(InterfaceC2084j interfaceC2084j, j jVar) {
        this.f31766a = interfaceC2084j;
        this.f31767b = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1 mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1;
        Object fVar;
        if (continuation instanceof MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1) {
            mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1 = (MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1) continuation;
            int i3 = mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1 = new MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1(this, continuation);
            }
        } else {
            mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1 = new MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1(this, continuation);
        }
        Object obj2 = mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean z10 = this.f31767b.c;
            if (zBooleanValue) {
                fVar = new f(z10);
            } else {
                fVar = z10 ? d.f31763a : e.f31764a;
            }
            mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1.label = 1;
            if (this.f31766a.emit(fVar, mimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$invokeSuspend$$inlined$mapNotNull$1$2$1) == coroutineSingletons) {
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
