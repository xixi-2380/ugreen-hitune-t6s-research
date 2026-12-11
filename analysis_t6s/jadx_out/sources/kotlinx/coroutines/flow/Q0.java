package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Q0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f35189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f35190b;

    public Q0(Ref$BooleanRef ref$BooleanRef, InterfaceC2084j interfaceC2084j) {
        this.f35189a = ref$BooleanRef;
        this.f35190b = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i3, Continuation continuation) {
        StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
        if (continuation instanceof StartedLazily$command$1$1$emit$1) {
            startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) continuation;
            int i10 = startedLazily$command$1$1$emit$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                startedLazily$command$1$1$emit$1.label = i10 - Integer.MIN_VALUE;
            } else {
                startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, continuation);
            }
        } else {
            startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, continuation);
        }
        Object obj = startedLazily$command$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = startedLazily$command$1$1$emit$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i11 == 0) {
            kotlin.f.b(obj);
            if (i3 > 0) {
                Ref$BooleanRef ref$BooleanRef = this.f35189a;
                if (!ref$BooleanRef.element) {
                    ref$BooleanRef.element = true;
                    SharingCommand sharingCommand = SharingCommand.START;
                    startedLazily$command$1$1$emit$1.label = 1;
                    if (this.f35190b.emit(sharingCommand, startedLazily$command$1$1$emit$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return mVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return b(((Number) obj).intValue(), continuation);
    }
}
