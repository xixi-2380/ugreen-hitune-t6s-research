package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H extends AbstractC0421b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public I f8441D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Orientation f8442E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public C f8443F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final G f8444G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final A f8445H;

    public H(I i3, Function1 function1, Orientation orientation, boolean z10, androidx.compose.foundation.interaction.m mVar, p051dc.a aVar, p051dc.o oVar, p051dc.o oVar2, boolean z11) {
        super(function1, z10, mVar, aVar, oVar, oVar2, z11);
        this.f8441D = i3;
        this.f8442E = orientation;
        this.f8443F = AbstractC0424e.f8511a;
        this.f8444G = new G(this);
        A a2 = B.f8429a;
        this.f8445H = orientation == Orientation.Vertical ? B.f8430b : B.f8429a;
    }

    public final void S0(I i3, Function1 function1, Orientation orientation, boolean z10, androidx.compose.foundation.interaction.m mVar, p051dc.a aVar, p051dc.o oVar, p051dc.o oVar2, boolean z11) {
        boolean z12;
        boolean z13 = true;
        if (kotlin.jvm.internal.h.b(this.f8441D, i3)) {
            z12 = false;
        } else {
            this.f8441D = i3;
            z12 = true;
        }
        this.f8493p = function1;
        if (this.f8442E != orientation) {
            this.f8442E = orientation;
            z12 = true;
        }
        if (this.f8494q != z10) {
            this.f8494q = z10;
            if (!z10) {
                R0();
            }
            z12 = true;
        }
        if (!kotlin.jvm.internal.h.b(this.f8495r, mVar)) {
            R0();
            this.f8495r = mVar;
        }
        this.f8496s = aVar;
        this.f8497t = oVar;
        this.f8498u = oVar2;
        if (this.f8499v != z11) {
            this.f8499v = z11;
        } else {
            z13 = z12;
        }
        if (z13) {
            this.f8490A.P0();
        }
    }
}
