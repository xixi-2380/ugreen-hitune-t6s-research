package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/k0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SizeElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8654b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f8657f;

    public SizeElement(float f10, float f11, float f12, float f13, boolean z10, Function1 function1) {
        this.f8653a = f10;
        this.f8654b = f11;
        this.c = f12;
        this.f8655d = f13;
        this.f8656e = z10;
        this.f8657f = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        k0 k0Var = new k0();
        k0Var.f8729n = this.f8653a;
        k0Var.f8730o = this.f8654b;
        k0Var.f8731p = this.c;
        k0Var.f8732q = this.f8655d;
        k0Var.f8733r = this.f8656e;
        return k0Var;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        k0 k0Var = (k0) oVar;
        k0Var.f8729n = this.f8653a;
        k0Var.f8730o = this.f8654b;
        k0Var.f8731p = this.c;
        k0Var.f8732q = this.f8655d;
        k0Var.f8733r = this.f8656e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return T.e.a(this.f8653a, sizeElement.f8653a) && T.e.a(this.f8654b, sizeElement.f8654b) && T.e.a(this.c, sizeElement.c) && T.e.a(this.f8655d, sizeElement.f8655d) && this.f8656e == sizeElement.f8656e;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(this.f8656e) + d1.b(d1.b(d1.b(Float.hashCode(this.f8653a) * 31, this.f8654b, 31), this.c, 31), this.f8655d, 31);
    }

    public /* synthetic */ SizeElement(float f10, float f11, float f12, float f13, boolean z10, Function1 function1, int i3) {
        this((i3 & 1) != 0 ? Float.NaN : f10, (i3 & 2) != 0 ? Float.NaN : f11, (i3 & 4) != 0 ? Float.NaN : f12, (i3 & 8) != 0 ? Float.NaN : f13, z10, function1);
    }
}
