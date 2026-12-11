package androidx.compose.ui.node;

/* JADX INFO: renamed from: androidx.compose.ui.node.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0779k extends androidx.compose.ui.o {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f11732n = E.l(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.ui.o f11733o;

    @Override // androidx.compose.ui.o
    public final void D0() {
        super.D0();
        for (androidx.compose.ui.o oVar = this.f11733o; oVar != null; oVar = oVar.f11761f) {
            oVar.L0(this.f11763h);
            if (!oVar.f11766m) {
                oVar.D0();
            }
        }
    }

    @Override // androidx.compose.ui.o
    public final void E0() {
        for (androidx.compose.ui.o oVar = this.f11733o; oVar != null; oVar = oVar.f11761f) {
            oVar.E0();
        }
        super.E0();
    }

    @Override // androidx.compose.ui.o
    public final void I0() {
        super.I0();
        for (androidx.compose.ui.o oVar = this.f11733o; oVar != null; oVar = oVar.f11761f) {
            oVar.I0();
        }
    }

    @Override // androidx.compose.ui.o
    public final void J0() {
        for (androidx.compose.ui.o oVar = this.f11733o; oVar != null; oVar = oVar.f11761f) {
            oVar.J0();
        }
        super.J0();
    }

    @Override // androidx.compose.ui.o
    public final void K0() {
        super.K0();
        for (androidx.compose.ui.o oVar = this.f11733o; oVar != null; oVar = oVar.f11761f) {
            oVar.K0();
        }
    }

    @Override // androidx.compose.ui.o
    public final void L0(Y y6) {
        this.f11763h = y6;
        for (androidx.compose.ui.o oVar = this.f11733o; oVar != null; oVar = oVar.f11761f) {
            oVar.L0(y6);
        }
    }

    public final void M0(androidx.compose.ui.o oVar) {
        androidx.compose.ui.o oVar2;
        androidx.compose.ui.o oVar3 = oVar.f11757a;
        if (oVar3 != oVar) {
            androidx.compose.ui.o oVar4 = oVar.f11760e;
            if (oVar3 != this.f11757a || !kotlin.jvm.internal.h.b(oVar4, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (oVar3.f11766m) {
            throw new IllegalStateException("Cannot delegate to an already attached node");
        }
        oVar3.f11757a = this.f11757a;
        int i3 = this.c;
        int iM = E.m(oVar3);
        oVar3.c = iM;
        int i10 = this.c;
        int i11 = iM & 2;
        if (i11 != 0 && (i10 & 2) != 0 && !(this instanceof InterfaceC0788u)) {
            throw new IllegalStateException(("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + oVar3).toString());
        }
        oVar3.f11761f = this.f11733o;
        this.f11733o = oVar3;
        oVar3.f11760e = this;
        int i12 = iM | i10;
        this.c = i12;
        if (i10 != i12) {
            androidx.compose.ui.o oVar5 = this.f11757a;
            if (oVar5 == this) {
                this.f11759d = i12;
            }
            if (this.f11766m) {
                androidx.compose.ui.o oVar6 = this;
                while (oVar6 != null) {
                    i12 |= oVar6.c;
                    oVar6.c = i12;
                    if (oVar6 == oVar5) {
                        break;
                    } else {
                        oVar6 = oVar6.f11760e;
                    }
                }
                int i13 = i12 | ((oVar6 == null || (oVar2 = oVar6.f11761f) == null) ? 0 : oVar2.f11759d);
                while (oVar6 != null) {
                    i13 |= oVar6.c;
                    oVar6.f11759d = i13;
                    oVar6 = oVar6.f11760e;
                }
            }
        }
        if (this.f11766m) {
            if (i11 == 0 || (i3 & 2) != 0) {
                L0(this.f11763h);
            } else {
                U u3 = E.z(this).f11577z;
                this.f11757a.L0(null);
                u3.k();
            }
            oVar3.D0();
            oVar3.J0();
            E.g(oVar3);
        }
    }
}
