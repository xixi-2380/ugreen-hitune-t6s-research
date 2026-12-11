package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.h f35239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35240b;
    public final /* synthetic */ kotlinx.coroutines.channels.r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f35241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p051dc.o f35242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.r f35243f;

    public l(kotlin.coroutines.h hVar, Object obj, kotlinx.coroutines.channels.r rVar, InterfaceC2084j interfaceC2084j, p051dc.o oVar, kotlinx.coroutines.r rVar2) {
        this.f35239a = hVar;
        this.f35240b = obj;
        this.c = rVar;
        this.f35241d = interfaceC2084j;
        this.f35242e = oVar;
        this.f35243f = rVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        CombineKt$zipImpl$1$1$2$1$emit$1 combineKt$zipImpl$1$1$2$1$emit$1;
        if (continuation instanceof CombineKt$zipImpl$1$1$2$1$emit$1) {
            combineKt$zipImpl$1$1$2$1$emit$1 = (CombineKt$zipImpl$1$1$2$1$emit$1) continuation;
            int i3 = combineKt$zipImpl$1$1$2$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                combineKt$zipImpl$1$1$2$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, continuation);
            }
        } else {
            combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, continuation);
        }
        Object obj2 = combineKt$zipImpl$1$1$2$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = combineKt$zipImpl$1$1$2$1$emit$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            CombineKt$zipImpl$1$1$2$1$1 combineKt$zipImpl$1$1$2$1$1 = new CombineKt$zipImpl$1$1$2$1$1(this.c, this.f35241d, this.f35242e, obj, this.f35243f, null);
            combineKt$zipImpl$1$1$2$1$emit$1.label = 1;
            if (b.b(this.f35239a, mVar, this.f35240b, combineKt$zipImpl$1$1$2$1$1, combineKt$zipImpl$1$1$2$1$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return mVar;
    }
}
