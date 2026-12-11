package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class M extends L implements androidx.compose.ui.layout.G {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Y f11645i;
    public LinkedHashMap k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.compose.ui.layout.I f11647m;
    public long j = T.i.f4791b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.ui.layout.E f11646l = new androidx.compose.ui.layout.E(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashMap f11648n = new LinkedHashMap();

    public M(Y y6) {
        this.f11645i = y6;
    }

    public static final void C0(M m2, androidx.compose.ui.layout.I i3) {
        kotlin.m mVar;
        LinkedHashMap linkedHashMap;
        if (i3 != null) {
            m2.e0(F0.a.a(i3.e(), i3.getHeight()));
            mVar = kotlin.m.f33901a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            m2.e0(0L);
        }
        if (!kotlin.jvm.internal.h.b(m2.f11647m, i3) && i3 != null && ((((linkedHashMap = m2.k) != null && !linkedHashMap.isEmpty()) || !i3.a().isEmpty()) && !kotlin.jvm.internal.h.b(i3.a(), m2.k))) {
            G g3 = m2.f11645i.f11682i.f11548A.f11635p;
            kotlin.jvm.internal.h.d(g3);
            g3.f11593q.g();
            LinkedHashMap linkedHashMap2 = m2.k;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                m2.k = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i3.a());
        }
        m2.f11647m = i3;
    }

    @Override // androidx.compose.ui.node.L
    public final void B0() {
        a0(this.j, CropImageView.DEFAULT_ASPECT_RATIO, null);
    }

    public void D0() {
        x0().b();
    }

    public final long E0(M m2) {
        long jK = T.i.f4791b;
        M mM0 = this;
        while (!mM0.equals(m2)) {
            long j = mM0.j;
            jK = ve.a.k(((int) (jK >> 32)) + ((int) (j >> 32)), ((int) (jK & 4294967295L)) + ((int) (j & 4294967295L)));
            Y y6 = mM0.f11645i.k;
            kotlin.jvm.internal.h.d(y6);
            mM0 = y6.M0();
            kotlin.jvm.internal.h.d(mM0);
        }
        return jK;
    }

    @Override // androidx.compose.ui.node.L, androidx.compose.ui.layout.InterfaceC0756m
    public final boolean F() {
        return true;
    }

    @Override // androidx.compose.ui.layout.V
    public final void a0(long j, float f10, Function1 function1) {
        if (!T.i.b(this.j, j)) {
            this.j = j;
            Y y6 = this.f11645i;
            G g3 = y6.f11682i.f11548A.f11635p;
            if (g3 != null) {
                g3.u0();
            }
            L.A0(y6);
        }
        if (this.f11642f) {
            return;
        }
        D0();
    }

    @Override // T.b
    public final float b() {
        return this.f11645i.b();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final LayoutDirection getLayoutDirection() {
        return this.f11645i.f11682i.f11573t;
    }

    @Override // T.b
    public final float i0() {
        return this.f11645i.i0();
    }

    @Override // androidx.compose.ui.node.L
    public final L p0() {
        Y y6 = this.f11645i.j;
        if (y6 != null) {
            return y6.M0();
        }
        return null;
    }

    @Override // androidx.compose.ui.layout.V, androidx.compose.ui.layout.InterfaceC0755l
    public final Object q() {
        return this.f11645i.q();
    }

    @Override // androidx.compose.ui.node.L
    public final boolean u0() {
        return this.f11647m != null;
    }

    @Override // androidx.compose.ui.node.L
    public final B w0() {
        return this.f11645i.f11682i;
    }

    @Override // androidx.compose.ui.node.L
    public final androidx.compose.ui.layout.I x0() {
        androidx.compose.ui.layout.I i3 = this.f11647m;
        if (i3 != null) {
            return i3;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // androidx.compose.ui.node.L
    public final long y0() {
        return this.j;
    }
}
