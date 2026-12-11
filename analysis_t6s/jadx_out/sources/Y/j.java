package Y;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends e {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f5935q0 = -1.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f5936r0 = -1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f5937s0 = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public c f5938t0 = this.f5811J;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f5939u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f5940v0;

    public j() {
        this.f5819R.clear();
        this.f5819R.add(this.f5938t0);
        int length = this.f5818Q.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f5818Q[i3] = this.f5938t0;
        }
    }

    @Override // Y.e
    public final boolean A() {
        return this.f5940v0;
    }

    @Override // Y.e
    public final boolean B() {
        return this.f5940v0;
    }

    @Override // Y.e
    public final void Q(W.c cVar, boolean z10) {
        if (this.f5822U == null) {
            return;
        }
        c cVar2 = this.f5938t0;
        cVar.getClass();
        int iN = W.c.n(cVar2);
        if (this.f5939u0 == 1) {
            this.f5826Z = iN;
            this.f5828a0 = 0;
            L(this.f5822U.k());
            O(0);
            return;
        }
        this.f5826Z = 0;
        this.f5828a0 = iN;
        O(this.f5822U.q());
        L(0);
    }

    public final void R(int i3) {
        this.f5938t0.l(i3);
        this.f5940v0 = true;
    }

    public final void S(int i3) {
        if (this.f5939u0 == i3) {
            return;
        }
        this.f5939u0 = i3;
        ArrayList arrayList = this.f5819R;
        arrayList.clear();
        if (this.f5939u0 == 1) {
            this.f5938t0 = this.f5810I;
        } else {
            this.f5938t0 = this.f5811J;
        }
        arrayList.add(this.f5938t0);
        c[] cVarArr = this.f5818Q;
        int length = cVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            cVarArr[i10] = this.f5938t0;
        }
    }

    @Override // Y.e
    public final void b(W.c cVar, boolean z10) {
        f fVar = (f) this.f5822U;
        if (fVar == null) {
            return;
        }
        Object objI = fVar.i(ConstraintAnchor$Type.LEFT);
        Object objI2 = fVar.i(ConstraintAnchor$Type.RIGHT);
        e eVar = this.f5822U;
        boolean z11 = eVar != null && eVar.f5821T[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (this.f5939u0 == 0) {
            objI = fVar.i(ConstraintAnchor$Type.TOP);
            objI2 = fVar.i(ConstraintAnchor$Type.BOTTOM);
            e eVar2 = this.f5822U;
            z11 = eVar2 != null && eVar2.f5821T[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f5940v0) {
            c cVar2 = this.f5938t0;
            if (cVar2.c) {
                W.e eVarK = cVar.k(cVar2);
                cVar.d(eVarK, this.f5938t0.d());
                if (this.f5936r0 != -1) {
                    if (z11) {
                        cVar.f(cVar.k(objI2), eVarK, 0, 5);
                    }
                } else if (this.f5937s0 != -1 && z11) {
                    W.e eVarK2 = cVar.k(objI2);
                    cVar.f(eVarK, cVar.k(objI), 0, 5);
                    cVar.f(eVarK2, eVarK, 0, 5);
                }
                this.f5940v0 = false;
                return;
            }
        }
        if (this.f5936r0 != -1) {
            W.e eVarK3 = cVar.k(this.f5938t0);
            cVar.e(eVarK3, cVar.k(objI), this.f5936r0, 8);
            if (z11) {
                cVar.f(cVar.k(objI2), eVarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.f5937s0 != -1) {
            W.e eVarK4 = cVar.k(this.f5938t0);
            W.e eVarK5 = cVar.k(objI2);
            cVar.e(eVarK4, eVarK5, -this.f5937s0, 8);
            if (z11) {
                cVar.f(eVarK4, cVar.k(objI), 0, 5);
                cVar.f(eVarK5, eVarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.f5935q0 != -1.0f) {
            W.e eVarK6 = cVar.k(this.f5938t0);
            W.e eVarK7 = cVar.k(objI2);
            float f10 = this.f5935q0;
            W.b bVarL = cVar.l();
            bVarL.f5408d.g(eVarK6, -1.0f);
            bVarL.f5408d.g(eVarK7, f10);
            cVar.c(bVarL);
        }
    }

    @Override // Y.e
    public final boolean c() {
        return true;
    }

    @Override // Y.e
    public final c i(ConstraintAnchor$Type constraintAnchor$Type) {
        int i3 = i.f5934a[constraintAnchor$Type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            if (this.f5939u0 == 1) {
                return this.f5938t0;
            }
            return null;
        }
        if ((i3 == 3 || i3 == 4) && this.f5939u0 == 0) {
            return this.f5938t0;
        }
        return null;
    }
}
