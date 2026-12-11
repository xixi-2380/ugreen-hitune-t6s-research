package androidx.compose.foundation.text2.input.internal.selection;

import android.os.Build;
import androidx.compose.animation.core.C0373a;
import androidx.compose.foundation.T;
import androidx.compose.foundation.U;
import androidx.compose.foundation.h0;
import androidx.compose.foundation.j0;
import androidx.compose.foundation.text.selection.z;
import androidx.compose.foundation.text2.input.internal.A;
import androidx.compose.foundation.text2.input.internal.C;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.semantics.v;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends f implements InterfaceC0777i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C f9650p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public l f9651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public A f9652r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9653s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0682i0 f9654t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0373a f9655u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final T f9656v;
    public x0 w;

    public h(C c, l lVar, A a2, boolean z10) {
        this.f9650p = c;
        this.f9651q = lVar;
        this.f9652r = a2;
        this.f9653s = z10;
        C0682i0 c0682i0J = C0663c.J(new T.k(0L), androidx.compose.runtime.T.f10671f);
        this.f9654t = c0682i0J;
        this.f9655u = new C0373a(new F.c(b.b(this.f9650p, this.f9651q, this.f9652r, ((T.k) c0682i0J.getValue()).f4796a)), z.f9490b, new F.c(z.c), 8);
        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new F.c(m171invoketuRUvjQ((T.b) obj));
            }

            /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
            public final long m171invoketuRUvjQ(T.b bVar) {
                return ((F.c) this.this$0.f9655u.d()).f1553a;
            }
        };
        Function1 function2 = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m172invokeEaSLcWc(((T.g) obj).f4789a);
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-EaSLcWc, reason: not valid java name */
            public final void m172invokeEaSLcWc(long j) {
                h hVar = this.this$0;
                T.b bVar = (T.b) E.o(hVar, AbstractC0801d0.f11932e);
                hVar.f9654t.setValue(new T.k(F0.a.a(bVar.L(T.g.b(j)), bVar.L(T.g.a(j)))));
            }
        };
        long j = T.g.c;
        if (!U.a()) {
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
        T t3 = new T(function1, function2, j, Build.VERSION.SDK_INT == 28 ? h0.f8566a : j0.f8583a);
        M0(t3);
        this.f9656v = t3;
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        P0();
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.f
    public final void O0(C c, l lVar, A a2, boolean z10) {
        C c10 = this.f9650p;
        l lVar2 = this.f9651q;
        A a10 = this.f9652r;
        boolean z11 = this.f9653s;
        this.f9650p = c;
        this.f9651q = lVar;
        this.f9652r = a2;
        this.f9653s = z10;
        if (kotlin.jvm.internal.h.b(c, c10) && kotlin.jvm.internal.h.b(lVar, lVar2) && kotlin.jvm.internal.h.b(a2, a10) && z10 == z11) {
            return;
        }
        P0();
    }

    public final void P0() {
        x0 x0Var = this.w;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.w = null;
        if (this.f9653s && U.a()) {
            this.w = D.A(B0(), null, null, new TextFieldMagnifierNodeImpl28$restartAnimationJob$1(this, null), 3);
        }
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.f, androidx.compose.ui.node.InterfaceC0781m
    public final void k(androidx.compose.ui.node.D d10) {
        d10.a();
        this.f9656v.k(d10);
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.f, androidx.compose.ui.layout.O
    public final void u(Y y6) {
        this.f9656v.u(y6);
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.f, androidx.compose.ui.node.l0
    public final void w0(v vVar) {
        this.f9656v.w0(vVar);
    }
}
