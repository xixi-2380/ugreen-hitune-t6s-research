package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.E;
import androidx.compose.ui.node.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A extends androidx.compose.ui.o implements s, T.b, j0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function2 f11375n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x0 f11376o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f11380s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h f11377p = x.f11442a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11378q = new androidx.compose.runtime.collection.d(new y[16]);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11379r = new androidx.compose.runtime.collection.d(new y[16]);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11381t = 0;

    public A(Function2 function2) {
        this.f11375n = function2;
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        P0();
    }

    public final Object M0(Function2 function2, Continuation continuation) {
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        final y yVar = new y(this, c2122k);
        synchronized (this.f11378q) {
            this.f11378q.b(yVar);
            new kotlin.coroutines.i(J.c.J(J.c.r(function2, yVar, yVar)), CoroutineSingletons.COROUTINE_SUSPENDED).resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
        }
        c2122k.t(new Function1() { // from class: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$awaitPointerEventScope$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(Throwable th) {
                y yVar2 = yVar;
                C2122k c2122k2 = yVar2.c;
                if (c2122k2 != null) {
                    c2122k2.h(th);
                }
                yVar2.c = null;
            }
        });
        return c2122k.q();
    }

    public final void O0(h hVar, PointerEventPass pointerEventPass) {
        C2122k c2122k;
        androidx.compose.runtime.collection.d dVar;
        int i3;
        C2122k c2122k2;
        synchronized (this.f11378q) {
            androidx.compose.runtime.collection.d dVar2 = this.f11379r;
            dVar2.c(dVar2.c, this.f11378q);
        }
        try {
            int i10 = z.f11448a[pointerEventPass.ordinal()];
            if (i10 == 1 || i10 == 2) {
                androidx.compose.runtime.collection.d dVar3 = this.f11379r;
                int i11 = dVar3.c;
                if (i11 > 0) {
                    Object[] objArr = dVar3.f10719a;
                    int i12 = 0;
                    do {
                        y yVar = (y) objArr[i12];
                        if (pointerEventPass == yVar.f11445d && (c2122k = yVar.c) != null) {
                            yVar.c = null;
                            c2122k.resumeWith(Result.m708constructorimpl(hVar));
                        }
                        i12++;
                    } while (i12 < i11);
                }
            } else if (i10 == 3 && (i3 = (dVar = this.f11379r).c) > 0) {
                int i13 = i3 - 1;
                Object[] objArr2 = dVar.f10719a;
                do {
                    y yVar2 = (y) objArr2[i13];
                    if (pointerEventPass == yVar2.f11445d && (c2122k2 = yVar2.c) != null) {
                        yVar2.c = null;
                        c2122k2.resumeWith(Result.m708constructorimpl(hVar));
                    }
                    i13--;
                } while (i13 >= 0);
            }
        } finally {
            this.f11379r.f();
        }
    }

    public final void P0() {
        x0 x0Var = this.f11376o;
        if (x0Var != null) {
            x0Var.E(new PointerInputResetException());
            this.f11376o = null;
        }
    }

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
        h hVar = this.f11380s;
        if (hVar == null) {
            return;
        }
        List list = hVar.f11403a;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((o) list.get(i3)).f11413d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    o oVar = (o) list.get(i10);
                    long j = oVar.f11411a;
                    long j2 = oVar.c;
                    long j3 = oVar.f11412b;
                    float f10 = oVar.f11414e;
                    boolean z10 = oVar.f11413d;
                    arrayList.add(new o(j, j3, j2, false, f10, j3, j2, z10, z10, 1, F.c.f1550b));
                }
                h hVar2 = new h(arrayList, null);
                this.f11377p = hVar2;
                O0(hVar2, PointerEventPass.Initial);
                O0(hVar2, PointerEventPass.Main);
                O0(hVar2, PointerEventPass.Final);
                this.f11380s = null;
                return;
            }
        }
    }

    @Override // T.b
    public final float b() {
        return E.z(this).f11572s.b();
    }

    @Override // androidx.compose.ui.node.j0
    public final void e0() {
        P0();
    }

    @Override // T.b
    public final float i0() {
        return E.z(this).f11572s.i0();
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(h hVar, PointerEventPass pointerEventPass, long j) {
        this.f11381t = j;
        if (pointerEventPass == PointerEventPass.Initial) {
            this.f11377p = hVar;
        }
        if (this.f11376o == null) {
            this.f11376o = D.A(B0(), null, CoroutineStart.UNDISPATCHED, new SuspendingPointerInputModifierNodeImpl$onPointerEvent$1(this, null), 1);
        }
        O0(hVar, pointerEventPass);
        List list = hVar.f11403a;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!m.c((o) list.get(i3))) {
                this.f11380s = hVar;
            }
        }
        hVar = null;
        this.f11380s = hVar;
    }

    @Override // androidx.compose.ui.node.j0
    public final void x0() {
        P0();
    }
}
