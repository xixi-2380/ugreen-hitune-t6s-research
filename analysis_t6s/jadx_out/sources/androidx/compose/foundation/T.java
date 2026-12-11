package androidx.compose.foundation;

import android.view.View;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.InterfaceC0781m;
import androidx.compose.ui.node.InterfaceC0782n;
import androidx.compose.ui.platform.AbstractC0801d0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T extends androidx.compose.ui.o implements InterfaceC0777i, InterfaceC0782n, InterfaceC0781m, androidx.compose.ui.node.l0, androidx.compose.ui.node.a0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f8371A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public T.k f8372B;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Lambda f8373n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Lambda f8374o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f8377r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f0 f8381v;
    public View w;
    public T.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public e0 f8382y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0682i0 f8383z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8375p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8376q = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f8378s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f8379t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8380u = true;

    /* JADX WARN: Multi-variable type inference failed */
    public T(Function1 function1, Function1 function2, long j, f0 f0Var) {
        this.f8373n = (Lambda) function1;
        this.f8374o = (Lambda) function2;
        this.f8377r = j;
        this.f8381v = f0Var;
        long j2 = F.c.f1551d;
        this.f8383z = C0663c.J(new F.c(j2), androidx.compose.runtime.T.f10671f);
        this.f8371A = j2;
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        J();
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        e0 e0Var = this.f8382y;
        if (e0Var != null) {
            ((g0) e0Var).b();
        }
        this.f8382y = null;
    }

    @Override // androidx.compose.ui.node.a0
    public final void J() {
        androidx.compose.ui.node.E.x(this, new p051dc.a() { // from class: androidx.compose.foundation.MagnifierNode$onObservedReadsChanged$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m64invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m64invoke() {
                T t3 = this.this$0;
                View view = t3.w;
                Object objO = androidx.compose.ui.node.E.o(t3, androidx.compose.ui.platform.N.f11855f);
                T t8 = this.this$0;
                View view2 = (View) objO;
                t8.w = view2;
                T.b bVar = t8.x;
                Object objO2 = androidx.compose.ui.node.E.o(t8, AbstractC0801d0.f11932e);
                T t10 = this.this$0;
                T.b bVar2 = (T.b) objO2;
                t10.x = bVar2;
                if (t10.f8382y == null || !kotlin.jvm.internal.h.b(view2, view) || !kotlin.jvm.internal.h.b(bVar2, bVar)) {
                    this.this$0.M0();
                }
                this.this$0.O0();
            }
        });
    }

    public final void M0() {
        T.b bVar;
        e0 e0Var = this.f8382y;
        if (e0Var != null) {
            ((g0) e0Var).b();
        }
        View view = this.w;
        if (view == null || (bVar = this.x) == null) {
            return;
        }
        this.f8382y = this.f8381v.a(view, this.f8376q, this.f8377r, this.f8378s, this.f8379t, this.f8380u, bVar, this.f8375p);
        P0();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void O0() {
        T.b bVar;
        e0 e0Var = this.f8382y;
        if (e0Var == null || (bVar = this.x) == null) {
            return;
        }
        long j = ((F.c) this.f8373n.invoke(bVar)).f1553a;
        C0682i0 c0682i0 = this.f8383z;
        long jG = (p000a.a.Y(((F.c) c0682i0.getValue()).f1553a) && p000a.a.Y(j)) ? F.c.g(((F.c) c0682i0.getValue()).f1553a, j) : F.c.f1551d;
        this.f8371A = jG;
        if (!p000a.a.Y(jG)) {
            ((g0) e0Var).b();
        } else {
            e0Var.a(this.f8371A, F.c.f1551d, this.f8375p);
            P0();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void P0() {
        T.b bVar;
        e0 e0Var = this.f8382y;
        if (e0Var == null || (bVar = this.x) == null) {
            return;
        }
        g0 g0Var = (g0) e0Var;
        long jC = g0Var.c();
        T.k kVar = this.f8372B;
        if (kVar != null && jC == kVar.f4796a) {
            return;
        }
        ?? r3 = this.f8374o;
        if (r3 != 0) {
            r3.invoke(new T.g(bVar.n(F0.a.g0(g0Var.c()))));
        }
        this.f8372B = new T.k(g0Var.c());
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(androidx.compose.ui.node.D d10) {
        d10.a();
        kotlinx.coroutines.D.A(B0(), null, null, new MagnifierNode$draw$1(this, null), 3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0782n
    public final void u(androidx.compose.ui.node.Y y6) {
        this.f8383z.setValue(new F.c(AbstractC0760q.o(y6)));
    }

    @Override // androidx.compose.ui.node.l0
    public final void w0(androidx.compose.ui.semantics.v vVar) {
        ((androidx.compose.ui.semantics.k) vVar).d(U.f8384a, new p051dc.a() { // from class: androidx.compose.foundation.MagnifierNode$applySemantics$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* synthetic */ Object invoke() {
                return new F.c(m63invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m63invokeF1C5BW0() {
                return this.this$0.f8371A;
            }
        });
    }
}
