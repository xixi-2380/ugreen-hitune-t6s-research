package coil.p039size;

import J.c;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.C2122k;
import p000a.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface i extends g {
    static a c(int i3, int i10, int i11) {
        if (i3 == -2) {
            return b.f14445e;
        }
        int i12 = i3 - i11;
        if (i12 > 0) {
            return new a(i12);
        }
        int i13 = i10 - i11;
        if (i13 > 0) {
            return new a(i13);
        }
        return null;
    }

    default f a() {
        View view = ((e) this).f14448a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        a aVarC = c(layoutParams != null ? layoutParams.width : -1, view.getWidth(), view.getPaddingRight() + view.getPaddingLeft());
        if (aVarC == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        a aVarC2 = c(layoutParams2 != null ? layoutParams2.height : -1, view.getHeight(), view.getPaddingBottom() + view.getPaddingTop());
        if (aVarC2 == null) {
            return null;
        }
        return new f(aVarC, aVarC2);
    }

    @Override // coil.p039size.g
    default Object b(Continuation continuation) {
        f fVarA = a();
        if (fVarA != null) {
            return fVarA;
        }
        C2122k c2122k = new C2122k(1, c.J(continuation));
        c2122k.r();
        final ViewTreeObserver viewTreeObserver = ((e) this).f14448a.getViewTreeObserver();
        final h hVar = new h(this, viewTreeObserver, c2122k);
        viewTreeObserver.addOnPreDrawListener(hVar);
        c2122k.t(new Function1() { // from class: coil.size.ViewSizeResolver$size$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return m.f33901a;
            }

            public final void invoke(Throwable th) {
                i iVar = this.this$0;
                ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                h hVar2 = hVar;
                iVar.getClass();
                if (viewTreeObserver2.isAlive()) {
                    viewTreeObserver2.removeOnPreDrawListener(hVar2);
                } else {
                    ((e) iVar).f14448a.getViewTreeObserver().removeOnPreDrawListener(hVar2);
                }
            }
        });
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }
}
