package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T implements androidx.compose.runtime.U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Choreographer f11874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f11875b;

    public T(Choreographer choreographer, S s10) {
        this.f11874a = choreographer;
        this.f11875b = s10;
    }

    @Override // androidx.compose.runtime.U
    public final Object B(Function1 function1, Continuation continuation) {
        final S s10 = this.f11875b;
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        final androidx.compose.runtime.A a2 = new androidx.compose.runtime.A(c2122k, this, function1);
        if (kotlin.jvm.internal.h.b(s10.c, this.f11874a)) {
            synchronized (s10.f11868e) {
                s10.f11870g.add(a2);
                if (!s10.j) {
                    s10.j = true;
                    s10.c.postFrameCallback(s10.k);
                }
            }
            c2122k.t(new Function1() { // from class: androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(Throwable th) {
                    S s11 = s10;
                    Choreographer.FrameCallback frameCallback = a2;
                    synchronized (s11.f11868e) {
                        s11.f11870g.remove(frameCallback);
                    }
                }
            });
        } else {
            this.f11874a.postFrameCallback(a2);
            c2122k.t(new Function1() { // from class: androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(Throwable th) {
                    this.this$0.f11874a.removeFrameCallback(a2);
                }
            });
        }
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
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
