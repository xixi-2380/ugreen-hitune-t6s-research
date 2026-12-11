package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.I;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f8853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8854b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f8857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8860i;
    public final Orientation j;
    public final /* synthetic */ I k;

    public q(s sVar, int i3, boolean z10, float f10, I i10, boolean z11, List list, int i11, int i12, int i13, Orientation orientation, int i14) {
        this.f8853a = sVar;
        this.f8854b = i3;
        this.c = z10;
        this.f8855d = f10;
        this.f8856e = z11;
        this.f8857f = list;
        this.f8858g = i11;
        this.f8859h = i12;
        this.f8860i = i13;
        this.j = orientation;
        this.k = i10;
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        return this.k.a();
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
        this.k.b();
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        return this.k.e();
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        return this.k.getHeight();
    }
}
