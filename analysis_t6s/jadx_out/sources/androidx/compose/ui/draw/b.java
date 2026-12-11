package androidx.compose.ui.draw;

import androidx.compose.ui.node.D;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0781m;
import androidx.compose.ui.node.a0;
import androidx.compose.ui.o;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends o implements a0, a, InterfaceC0781m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f11043n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11044o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Function1 f11045p;

    public b(c cVar, Function1 function1) {
        this.f11043n = cVar;
        this.f11045p = function1;
        cVar.f11046a = this;
    }

    @Override // androidx.compose.ui.node.a0
    public final void J() {
        M0();
    }

    public final void M0() {
        this.f11044o = false;
        this.f11043n.f11047b = null;
        E.s(this);
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void a0() {
        M0();
    }

    @Override // androidx.compose.ui.draw.a
    public final T.b b() {
        return E.z(this).f11572s;
    }

    @Override // androidx.compose.ui.draw.a
    public final long c() {
        return F0.a.g0(E.y(this, 128).c);
    }

    @Override // androidx.compose.ui.draw.a
    public final LayoutDirection getLayoutDirection() {
        return E.z(this).f11573t;
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(D d10) {
        boolean z10 = this.f11044o;
        final c cVar = this.f11043n;
        if (!z10) {
            cVar.f11047b = null;
            E.x(this, new p051dc.a() { // from class: androidx.compose.ui.draw.CacheDrawModifierNodeImpl$getOrBuildCachedDrawBlock$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m291invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m291invoke() {
                    this.this$0.f11045p.invoke(cVar);
                }
            });
            if (cVar.f11047b == null) {
                throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?");
            }
            this.f11044o = true;
        }
        g gVar = cVar.f11047b;
        kotlin.jvm.internal.h.d(gVar);
        gVar.f11049a.invoke(d10);
    }
}
