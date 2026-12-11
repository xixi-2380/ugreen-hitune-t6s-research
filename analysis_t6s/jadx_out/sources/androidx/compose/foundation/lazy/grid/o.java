package androidx.compose.foundation.lazy.grid;

import androidx.appcompat.widget.y1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f8838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.x f8839b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.layout.x f8840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f8841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f8842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f8843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f8845i;
    public final /* synthetic */ long j;

    public o(k kVar, androidx.compose.foundation.lazy.layout.x xVar, int i3, A a2, boolean z10, boolean z11, int i10, int i11, long j) {
        this.f8840d = xVar;
        this.f8841e = a2;
        this.f8842f = z10;
        this.f8843g = z11;
        this.f8844h = i10;
        this.f8845i = i11;
        this.j = j;
        this.f8838a = kVar;
        this.f8839b = xVar;
        this.c = i3;
    }

    public final r a(int i3, int i10, long j) {
        int iJ;
        k kVar = this.f8838a;
        Object objD = kVar.d(i3);
        Object objL = kVar.f8836b.l(i3);
        List listA = ((androidx.compose.foundation.lazy.layout.y) this.f8839b).a(i3, j);
        if (T.a.g(j)) {
            iJ = T.a.k(j);
        } else {
            if (!T.a.f(j)) {
                throw new IllegalArgumentException("does not have fixed height");
            }
            iJ = T.a.j(j);
        }
        int i11 = iJ;
        LayoutDirection layoutDirection = ((androidx.compose.foundation.lazy.layout.y) this.f8840d).f8965b.getLayoutDirection();
        y1 y1Var = this.f8841e.f8815p;
        return new r(i3, objD, this.f8842f, i11, i10, this.f8843g, layoutDirection, this.f8844h, this.f8845i, listA, this.j, objL, y1Var);
    }
}
