package androidx.compose.ui;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"R", "T", "Lkotlinx/coroutines/B;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", f = "SessionMutex.kt", l = {66, 68}, m = "invokeSuspend")
final class SessionMutex$withSessionCancellingPrevious$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ AtomicReference<r> $arg0;
    final /* synthetic */ Function2 $session;
    final /* synthetic */ Function1 $sessionInitializer;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionMutex$withSessionCancellingPrevious$2(Function1 function1, AtomicReference<r> atomicReference, Function2 function2, Continuation<? super SessionMutex$withSessionCancellingPrevious$2> continuation) {
        super(2, continuation);
        this.$sessionInitializer = function1;
        this.$arg0 = atomicReference;
        this.$session = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SessionMutex$withSessionCancellingPrevious$2 sessionMutex$withSessionCancellingPrevious$2 = new SessionMutex$withSessionCancellingPrevious$2(this.$sessionInitializer, this.$arg0, this.$session, continuation);
        sessionMutex$withSessionCancellingPrevious$2.L$0 = obj;
        return sessionMutex$withSessionCancellingPrevious$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        r rVar;
        r rVar2;
        AtomicReference<r> atomicReference;
        AtomicReference<r> atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                B b10 = (B) this.L$0;
                rVar = new r(D.s(b10.J()), this.$sessionInitializer.invoke(b10));
                r andSet = this.$arg0.getAndSet(rVar);
                if (andSet != null) {
                    InterfaceC2117g0 interfaceC2117g0 = andSet.f12083a;
                    this.L$0 = rVar;
                    this.label = 1;
                    if (D.j(interfaceC2117g0, this) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar2 = (r) this.L$0;
                try {
                    kotlin.f.b(obj);
                    atomicReference2 = this.$arg0;
                    while (!atomicReference2.compareAndSet(rVar2, null) && atomicReference2.get() == rVar2) {
                    }
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    atomicReference = this.$arg0;
                    while (!atomicReference.compareAndSet(rVar2, null) && atomicReference.get() == rVar2) {
                    }
                    throw th;
                }
            }
            rVar = (r) this.L$0;
            kotlin.f.b(obj);
            Function2 function2 = this.$session;
            Object obj2 = rVar.f12084b;
            this.L$0 = rVar;
            this.label = 2;
            obj = function2.invoke(obj2, this);
            if (obj != coroutineSingletons) {
                rVar2 = rVar;
                atomicReference2 = this.$arg0;
                while (!atomicReference2.compareAndSet(rVar2, null)) {
                }
                return obj;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            rVar2 = rVar;
            atomicReference = this.$arg0;
            while (!atomicReference.compareAndSet(rVar2, null)) {
            }
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<Object> continuation) {
        return ((SessionMutex$withSessionCancellingPrevious$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
