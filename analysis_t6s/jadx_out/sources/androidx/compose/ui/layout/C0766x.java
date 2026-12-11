package androidx.compose.ui.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.layout.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0766x implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutDirection f11524a = LayoutDirection.Rtl;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11525b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f11526d;

    public C0766x(C c) {
        this.f11526d = c;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final boolean F() {
        LayoutNode$LayoutState layoutNode$LayoutState = this.f11526d.f11455a.f11548A.c;
        return layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadLayingOut || layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadMeasuring;
    }

    @Override // androidx.compose.ui.layout.J
    public final I S(int i3, int i10, Map map, Function1 function1) {
        if ((i3 & (-16777216)) == 0 && ((-16777216) & i10) == 0) {
            return new C0765w(i3, i10, map, this, this.f11526d, function1);
        }
        throw new IllegalStateException(d1.l(i3, i10, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215.").toString());
    }

    @Override // T.b
    public final float b() {
        return this.f11525b;
    }

    @Override // androidx.compose.ui.layout.c0
    public final List f(Object obj, Function2 function2) {
        C c = this.f11526d;
        c.d();
        androidx.compose.ui.node.B b10 = c.f11455a;
        LayoutNode$LayoutState layoutNode$LayoutState = b10.f11548A.c;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.Measuring;
        if (layoutNode$LayoutState != layoutNode$LayoutState2 && layoutNode$LayoutState != LayoutNode$LayoutState.LayingOut && layoutNode$LayoutState != LayoutNode$LayoutState.LookaheadMeasuring && layoutNode$LayoutState != LayoutNode$LayoutState.LookaheadLayingOut) {
            throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks");
        }
        HashMap map = c.f11460g;
        Object objI = map.get(obj);
        if (objI == null) {
            objI = (androidx.compose.ui.node.B) c.j.remove(obj);
            if (objI != null) {
                int i3 = c.f11466o;
                if (i3 <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                c.f11466o = i3 - 1;
            } else {
                objI = c.i(obj);
                if (objI == null) {
                    int i10 = c.f11457d;
                    androidx.compose.ui.node.B b11 = new androidx.compose.ui.node.B(2);
                    b10.f11566m = true;
                    b10.u(i10, b11);
                    b10.f11566m = false;
                    objI = b11;
                }
            }
            map.put(obj, objI);
        }
        androidx.compose.ui.node.B b12 = (androidx.compose.ui.node.B) objI;
        if (kotlin.collections.s.F0(c.f11457d, b10.n()) != b12) {
            int i11 = ((androidx.compose.runtime.collection.a) b10.n()).f10714a.i(b12);
            int i12 = c.f11457d;
            if (i11 < i12) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i12 != i11) {
                b10.f11566m = true;
                b10.E(i11, i12, 1);
                b10.f11566m = false;
            }
        }
        c.f11457d++;
        c.g(b12, obj, function2);
        return (layoutNode$LayoutState == layoutNode$LayoutState2 || layoutNode$LayoutState == LayoutNode$LayoutState.LayingOut) ? b12.k() : b12.j();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final LayoutDirection getLayoutDirection() {
        return this.f11524a;
    }

    @Override // T.b
    public final float i0() {
        return this.c;
    }
}
