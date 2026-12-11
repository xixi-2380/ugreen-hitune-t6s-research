package androidx.compose.foundation.lazy.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements x, J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f8964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f8965b;
    public final u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f8966d = new HashMap();

    public y(s sVar, c0 c0Var) {
        this.f8964a = sVar;
        this.f8965b = c0Var;
        this.c = (u) sVar.f8962b.invoke();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final boolean F() {
        return this.f8965b.F();
    }

    @Override // T.b
    public final int L(float f10) {
        return this.f8965b.L(f10);
    }

    @Override // T.b
    public final float O(long j) {
        return this.f8965b.O(j);
    }

    @Override // androidx.compose.ui.layout.J
    public final androidx.compose.ui.layout.I S(int i3, int i10, Map map, Function1 function1) {
        return this.f8965b.S(i3, i10, map, function1);
    }

    public final List a(int i3, long j) {
        Integer numValueOf = Integer.valueOf(i3);
        HashMap map = this.f8966d;
        List list = (List) map.get(numValueOf);
        if (list != null) {
            return list;
        }
        u uVar = this.c;
        Object objD = uVar.d(i3);
        List listF = this.f8965b.f(objD, this.f8964a.a(i3, objD, uVar.c(i3)));
        int size = listF.size();
        ArrayList arrayList = new ArrayList(size);
        int iF = 0;
        while (iF < size) {
            iF = d1.f((androidx.compose.ui.layout.G) listF.get(iF), j, arrayList, iF, 1);
        }
        map.put(Integer.valueOf(i3), arrayList);
        return arrayList;
    }

    @Override // T.b
    public final float b() {
        return this.f8965b.b();
    }

    @Override // T.b
    public final float b0(int i3) {
        return this.f8965b.b0(i3);
    }

    @Override // T.b
    public final float c0(float f10) {
        return this.f8965b.c0(f10);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final LayoutDirection getLayoutDirection() {
        return this.f8965b.getLayoutDirection();
    }

    @Override // T.b
    public final float i0() {
        return this.f8965b.i0();
    }

    @Override // T.b
    public final float k0(float f10) {
        return this.f8965b.k0(f10);
    }

    @Override // T.b
    public final long l(float f10) {
        return this.f8965b.l(f10);
    }

    @Override // T.b
    public final long n(long j) {
        return this.f8965b.n(j);
    }

    @Override // T.b
    public final int q0(long j) {
        return this.f8965b.q0(j);
    }

    @Override // T.b
    public final float v(long j) {
        return this.f8965b.v(j);
    }

    @Override // T.b
    public final long v0(long j) {
        return this.f8965b.v0(j);
    }

    @Override // T.b
    public final long z(float f10) {
        return this.f8965b.z(f10);
    }
}
