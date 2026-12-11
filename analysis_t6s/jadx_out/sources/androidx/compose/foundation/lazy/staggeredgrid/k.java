package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.I;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f9036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9037b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f9038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f9041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9042h;

    public k(int[] iArr, int[] iArr2, float f10, I i3, boolean z10, boolean z11, int i10, List list, int i11, int i12, int i13) {
        this.f9036a = iArr;
        this.f9037b = iArr2;
        this.c = f10;
        this.f9038d = i3;
        this.f9039e = z10;
        this.f9040f = i10;
        this.f9041g = list;
        this.f9042h = i12;
        Orientation orientation = Orientation.Vertical;
        if (z11) {
        }
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        return this.f9038d.a();
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
        this.f9038d.b();
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        return this.f9038d.e();
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        return this.f9038d.getHeight();
    }
}
