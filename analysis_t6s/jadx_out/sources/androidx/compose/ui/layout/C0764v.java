package androidx.compose.ui.layout;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.layout.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0764v implements c0, J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0766x f11517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f11518b;

    public C0764v(C c) {
        this.f11518b = c;
        this.f11517a = c.f11461h;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final boolean F() {
        return this.f11517a.F();
    }

    @Override // T.b
    public final int L(float f10) {
        return this.f11517a.L(f10);
    }

    @Override // T.b
    public final float O(long j) {
        return this.f11517a.O(j);
    }

    @Override // androidx.compose.ui.layout.J
    public final I S(int i3, int i10, Map map, Function1 function1) {
        return this.f11517a.S(i3, i10, map, function1);
    }

    @Override // T.b
    public final float b() {
        return this.f11517a.f11525b;
    }

    @Override // T.b
    public final float b0(int i3) {
        return this.f11517a.b0(i3);
    }

    @Override // T.b
    public final float c0(float f10) {
        return f10 / this.f11517a.b();
    }

    @Override // androidx.compose.ui.layout.c0
    public final List f(Object obj, Function2 function2) {
        C c = this.f11518b;
        androidx.compose.ui.node.B b10 = (androidx.compose.ui.node.B) c.f11460g.get(obj);
        List listK = b10 != null ? b10.k() : null;
        if (listK != null) {
            return listK;
        }
        HashMap map = c.j;
        androidx.compose.runtime.collection.d dVar = c.f11464m;
        int i3 = dVar.c;
        int i10 = c.f11458e;
        if (i3 < i10) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        if (i3 == i10) {
            dVar.b(obj);
        } else {
            dVar.o(i10, obj);
        }
        c.f11458e++;
        if (!map.containsKey(obj)) {
            c.f11463l.put(obj, c.f(obj, function2));
            androidx.compose.ui.node.B b11 = c.f11455a;
            if (b11.f11548A.c == LayoutNode$LayoutState.LayingOut) {
                b11.L(true);
            } else {
                androidx.compose.ui.node.B.M(b11, true, 2);
            }
        }
        androidx.compose.ui.node.B b12 = (androidx.compose.ui.node.B) map.get(obj);
        if (b12 == null) {
            return EmptyList.INSTANCE;
        }
        List listO0 = b12.f11548A.f11634o.o0();
        androidx.compose.runtime.collection.a aVar = (androidx.compose.runtime.collection.a) listO0;
        int i11 = aVar.f10714a.c;
        for (int i12 = 0; i12 < i11; i12++) {
            ((androidx.compose.ui.node.I) aVar.get(i12)).f11605E.f11624b = true;
        }
        return listO0;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final LayoutDirection getLayoutDirection() {
        return this.f11517a.f11524a;
    }

    @Override // T.b
    public final float i0() {
        return this.f11517a.c;
    }

    @Override // T.b
    public final float k0(float f10) {
        return this.f11517a.b() * f10;
    }

    @Override // T.b
    public final long l(float f10) {
        return this.f11517a.l(f10);
    }

    @Override // T.b
    public final long n(long j) {
        return this.f11517a.n(j);
    }

    @Override // T.b
    public final int q0(long j) {
        return this.f11517a.q0(j);
    }

    @Override // T.b
    public final float v(long j) {
        return this.f11517a.v(j);
    }

    @Override // T.b
    public final long v0(long j) {
        return this.f11517a.v0(j);
    }

    @Override // T.b
    public final long z(float f10) {
        return this.f11517a.z(f10);
    }
}
