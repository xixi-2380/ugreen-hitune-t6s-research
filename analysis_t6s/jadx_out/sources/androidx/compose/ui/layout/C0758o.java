package androidx.compose.ui.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.layout.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0758o implements J, InterfaceC0756m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutDirection f11507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0756m f11508b;

    public C0758o(InterfaceC0756m interfaceC0756m, LayoutDirection layoutDirection) {
        this.f11507a = layoutDirection;
        this.f11508b = interfaceC0756m;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final boolean F() {
        return this.f11508b.F();
    }

    @Override // T.b
    public final int L(float f10) {
        return this.f11508b.L(f10);
    }

    @Override // T.b
    public final float O(long j) {
        return this.f11508b.O(j);
    }

    @Override // androidx.compose.ui.layout.J
    public final I S(int i3, int i10, Map map, Function1 function1) {
        if (i3 < 0) {
            i3 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if ((i3 & (-16777216)) == 0 && ((-16777216) & i10) == 0) {
            return new C0757n(i3, i10, map);
        }
        throw new IllegalStateException(d1.l(i3, i10, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215.").toString());
    }

    @Override // T.b
    public final float b() {
        return this.f11508b.b();
    }

    @Override // T.b
    public final float b0(int i3) {
        return this.f11508b.b0(i3);
    }

    @Override // T.b
    public final float c0(float f10) {
        return this.f11508b.c0(f10);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final LayoutDirection getLayoutDirection() {
        return this.f11507a;
    }

    @Override // T.b
    public final float i0() {
        return this.f11508b.i0();
    }

    @Override // T.b
    public final float k0(float f10) {
        return this.f11508b.k0(f10);
    }

    @Override // T.b
    public final long l(float f10) {
        return this.f11508b.l(f10);
    }

    @Override // T.b
    public final long n(long j) {
        return this.f11508b.n(j);
    }

    @Override // T.b
    public final int q0(long j) {
        return this.f11508b.q0(j);
    }

    @Override // T.b
    public final float v(long j) {
        return this.f11508b.v(j);
    }

    @Override // T.b
    public final long v0(long j) {
        return this.f11508b.v0(j);
    }

    @Override // T.b
    public final long z(float f10) {
        return this.f11508b.z(f10);
    }
}
