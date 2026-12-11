package kotlinx.coroutines.flow;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class X0 implements I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0 f35201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f35202b;

    public X0(U0 u3, Function2 function2) {
        this.f35201a = u3;
        this.f35202b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        SubscribedSharedFlow$collect$1 subscribedSharedFlow$collect$1;
        if (continuation instanceof SubscribedSharedFlow$collect$1) {
            subscribedSharedFlow$collect$1 = (SubscribedSharedFlow$collect$1) continuation;
            int i3 = subscribedSharedFlow$collect$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                subscribedSharedFlow$collect$1.label = i3 - Integer.MIN_VALUE;
            } else {
                subscribedSharedFlow$collect$1 = new SubscribedSharedFlow$collect$1(this, continuation);
            }
        } else {
            subscribedSharedFlow$collect$1 = new SubscribedSharedFlow$collect$1(this, continuation);
        }
        Object obj = subscribedSharedFlow$collect$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = subscribedSharedFlow$collect$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            W0 w3 = new W0(interfaceC2084j, this.f35202b);
            subscribedSharedFlow$collect$1.label = 1;
            if (this.f35201a.c(w3, subscribedSharedFlow$collect$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
