package Y;

import androidx.constraintlayout.core.SolverVariable$Type;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.analyzer.p;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5794b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f5795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConstraintAnchor$Type f5796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f5797f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public W.e f5800i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f5793a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5798g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5799h = Integer.MIN_VALUE;

    public c(e eVar, ConstraintAnchor$Type constraintAnchor$Type) {
        this.f5795d = eVar;
        this.f5796e = constraintAnchor$Type;
    }

    public final void a(c cVar, int i3) {
        b(cVar, i3, Integer.MIN_VALUE, false);
    }

    public final boolean b(c cVar, int i3, int i10, boolean z10) {
        if (cVar == null) {
            j();
            return true;
        }
        if (!z10 && !i(cVar)) {
            return false;
        }
        this.f5797f = cVar;
        if (cVar.f5793a == null) {
            cVar.f5793a = new HashSet();
        }
        HashSet hashSet = this.f5797f.f5793a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f5798g = i3;
        this.f5799h = i10;
        return true;
    }

    public final void c(int i3, p pVar, ArrayList arrayList) {
        HashSet hashSet = this.f5793a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.analyzer.h.b(((c) it.next()).f5795d, i3, arrayList, pVar);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.f5794b;
        }
        return 0;
    }

    public final int e() {
        c cVar;
        if (this.f5795d.f5841h0 == 8) {
            return 0;
        }
        int i3 = this.f5799h;
        return (i3 == Integer.MIN_VALUE || (cVar = this.f5797f) == null || cVar.f5795d.f5841h0 != 8) ? this.f5798g : i3;
    }

    public final c f() {
        ConstraintAnchor$Type constraintAnchor$Type = this.f5796e;
        int iOrdinal = constraintAnchor$Type.ordinal();
        e eVar = this.f5795d;
        switch (iOrdinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return eVar.f5812K;
            case 2:
                return eVar.f5813L;
            case 3:
                return eVar.f5810I;
            case 4:
                return eVar.f5811J;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f5793a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f5797f != null;
    }

    public final boolean i(c cVar) {
        if (cVar == null) {
            return false;
        }
        e eVar = cVar.f5795d;
        ConstraintAnchor$Type constraintAnchor$Type = cVar.f5796e;
        ConstraintAnchor$Type constraintAnchor$Type2 = this.f5796e;
        if (constraintAnchor$Type == constraintAnchor$Type2) {
            return constraintAnchor$Type2 != ConstraintAnchor$Type.BASELINE || (eVar.f5806E && this.f5795d.f5806E);
        }
        switch (constraintAnchor$Type2) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z10 = constraintAnchor$Type == ConstraintAnchor$Type.LEFT || constraintAnchor$Type == ConstraintAnchor$Type.RIGHT;
                if (eVar instanceof j) {
                    return z10 || constraintAnchor$Type == ConstraintAnchor$Type.CENTER_X;
                }
                return z10;
            case TOP:
            case BOTTOM:
                boolean z11 = constraintAnchor$Type == ConstraintAnchor$Type.TOP || constraintAnchor$Type == ConstraintAnchor$Type.BOTTOM;
                if (eVar instanceof j) {
                    return z11 || constraintAnchor$Type == ConstraintAnchor$Type.CENTER_Y;
                }
                return z11;
            case BASELINE:
                return (constraintAnchor$Type == ConstraintAnchor$Type.LEFT || constraintAnchor$Type == ConstraintAnchor$Type.RIGHT) ? false : true;
            case CENTER:
                return (constraintAnchor$Type == ConstraintAnchor$Type.BASELINE || constraintAnchor$Type == ConstraintAnchor$Type.CENTER_X || constraintAnchor$Type == ConstraintAnchor$Type.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(constraintAnchor$Type2.name());
        }
    }

    public final void j() {
        HashSet hashSet;
        c cVar = this.f5797f;
        if (cVar != null && (hashSet = cVar.f5793a) != null) {
            hashSet.remove(this);
            if (this.f5797f.f5793a.size() == 0) {
                this.f5797f.f5793a = null;
            }
        }
        this.f5793a = null;
        this.f5797f = null;
        this.f5798g = 0;
        this.f5799h = Integer.MIN_VALUE;
        this.c = false;
        this.f5794b = 0;
    }

    public final void k() {
        W.e eVar = this.f5800i;
        if (eVar == null) {
            this.f5800i = new W.e(SolverVariable$Type.UNRESTRICTED);
        } else {
            eVar.c();
        }
    }

    public final void l(int i3) {
        this.f5794b = i3;
        this.c = true;
    }

    public final String toString() {
        return this.f5795d.f5843i0 + ":" + this.f5796e.toString();
    }
}
