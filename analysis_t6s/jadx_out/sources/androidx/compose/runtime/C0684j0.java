package androidx.compose.runtime;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.InterfaceC2121j;

/* JADX INFO: renamed from: androidx.compose.runtime.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0684j0 implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f10766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f10767b = new P();

    public C0684j0(U u3) {
        this.f10766a = u3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.runtime.U
    public final Object B(Function1 function1, Continuation continuation) {
        PausableMonotonicFrameClock$withFrameNanos$1 pausableMonotonicFrameClock$withFrameNanos$1;
        boolean z10;
        Object objQ;
        C0684j0 c0684j0;
        if (continuation instanceof PausableMonotonicFrameClock$withFrameNanos$1) {
            pausableMonotonicFrameClock$withFrameNanos$1 = (PausableMonotonicFrameClock$withFrameNanos$1) continuation;
            int i3 = pausableMonotonicFrameClock$withFrameNanos$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pausableMonotonicFrameClock$withFrameNanos$1.label = i3 - Integer.MIN_VALUE;
            } else {
                pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, continuation);
            }
        } else {
            pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, continuation);
        }
        Object obj = pausableMonotonicFrameClock$withFrameNanos$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = pausableMonotonicFrameClock$withFrameNanos$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            final P p3 = this.f10767b;
            pausableMonotonicFrameClock$withFrameNanos$1.L$0 = this;
            pausableMonotonicFrameClock$withFrameNanos$1.L$1 = function1;
            pausableMonotonicFrameClock$withFrameNanos$1.label = 1;
            synchronized (p3.f10659a) {
                z10 = p3.f10661d;
            }
            if (z10) {
                objQ = kotlin.m.f33901a;
            } else {
                final C2122k c2122k = new C2122k(1, J.c.J(pausableMonotonicFrameClock$withFrameNanos$1));
                c2122k.r();
                synchronized (p3.f10659a) {
                    p3.f10660b.add(c2122k);
                }
                c2122k.t(new Function1() { // from class: androidx.compose.runtime.Latch$await$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(Throwable th) {
                        P p10 = p3;
                        Object obj2 = p10.f10659a;
                        InterfaceC2121j interfaceC2121j = c2122k;
                        synchronized (obj2) {
                            p10.f10660b.remove(interfaceC2121j);
                        }
                    }
                });
                objQ = c2122k.q();
                if (objQ != coroutineSingletons) {
                    objQ = kotlin.m.f33901a;
                }
            }
            if (objQ != coroutineSingletons) {
                c0684j0 = this;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        function1 = (Function1) pausableMonotonicFrameClock$withFrameNanos$1.L$1;
        c0684j0 = (C0684j0) pausableMonotonicFrameClock$withFrameNanos$1.L$0;
        kotlin.f.b(obj);
        U u3 = c0684j0.f10766a;
        pausableMonotonicFrameClock$withFrameNanos$1.L$0 = null;
        pausableMonotonicFrameClock$withFrameNanos$1.L$1 = null;
        pausableMonotonicFrameClock$withFrameNanos$1.label = 2;
        Object objB = u3.B(function1, pausableMonotonicFrameClock$withFrameNanos$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    @Override // kotlin.coroutines.h
    public final Object fold(Object obj, Function2 function2) {
        return G2.a.m(this, obj, function2);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.f get(kotlin.coroutines.g gVar) {
        return G2.a.o(this, gVar);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h minusKey(kotlin.coroutines.g gVar) {
        return G2.a.D(this, gVar);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h plus(kotlin.coroutines.h hVar) {
        return G2.a.H(hVar, this);
    }
}
