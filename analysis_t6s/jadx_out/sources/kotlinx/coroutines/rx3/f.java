package kotlinx.coroutines.rx3;

import Nb.AbstractC0241a;
import Nb.o;
import Nb.y;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C2068b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(io.reactivex.rxjava3.disposables.b bVar, kotlin.coroutines.h hVar, final Runnable runnable, Continuation continuation) {
        RxSchedulerKt$scheduleTask$task$1 rxSchedulerKt$scheduleTask$task$1;
        if (continuation instanceof RxSchedulerKt$scheduleTask$task$1) {
            rxSchedulerKt$scheduleTask$task$1 = (RxSchedulerKt$scheduleTask$task$1) continuation;
            int i3 = rxSchedulerKt$scheduleTask$task$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rxSchedulerKt$scheduleTask$task$1.label = i3 - Integer.MIN_VALUE;
            } else {
                rxSchedulerKt$scheduleTask$task$1 = new RxSchedulerKt$scheduleTask$task$1(continuation);
            }
        } else {
            rxSchedulerKt$scheduleTask$task$1 = new RxSchedulerKt$scheduleTask$task$1(continuation);
        }
        Object obj = rxSchedulerKt$scheduleTask$task$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = rxSchedulerKt$scheduleTask$task$1.label;
        m mVar = m.f33901a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            kotlin.f.b(obj);
            if (!bVar.isDisposed()) {
                p051dc.a aVar = new p051dc.a() { // from class: kotlinx.coroutines.rx3.RxSchedulerKt$scheduleTask$task$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m736invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m736invoke() {
                        runnable.run();
                    }
                };
                rxSchedulerKt$scheduleTask$task$1.L$0 = hVar;
                rxSchedulerKt$scheduleTask$task$1.label = 1;
                if (D.H(aVar, rxSchedulerKt$scheduleTask$task$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return mVar;
        } catch (Throwable th) {
            e(th, hVar);
            return mVar;
        }
    }

    public static final C2068b b(o oVar) {
        return new C2068b(new RxConvertKt$asFlow$1(oVar, null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final Object c(AbstractC0241a abstractC0241a, SuspendLambda suspendLambda) {
        C2122k c2122k = new C2122k(1, J.c.J(suspendLambda));
        c2122k.r();
        abstractC0241a.g(new e(c2122k, 0));
        Object objQ = c2122k.q();
        return objQ == CoroutineSingletons.COROUTINE_SUSPENDED ? objQ : m.f33901a;
    }

    public static final Object d(y yVar, SuspendLambda suspendLambda) {
        C2122k c2122k = new C2122k(1, J.c.J(suspendLambda));
        c2122k.r();
        yVar.e(new e(c2122k, 1));
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }

    public static final void e(Throwable th, kotlin.coroutines.h hVar) {
        if (th instanceof CancellationException) {
            return;
        }
        try {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } catch (Throwable th2) {
            kotlin.d.a(th, th2);
            D.u(th, hVar);
        }
    }
}
