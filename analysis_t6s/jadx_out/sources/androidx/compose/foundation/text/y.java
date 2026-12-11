package androidx.compose.foundation.text;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f9524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.text.B f9525b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T.b f9529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.text.font.j f9530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f9531i;
    public androidx.compose.ui.text.j j;
    public LayoutDirection k;

    public y(androidx.compose.ui.text.f fVar, androidx.compose.ui.text.B b10, boolean z10, T.b bVar, androidx.compose.ui.text.font.j jVar, EmptyList emptyList, int i3) {
        this(fVar, b10, z10, bVar, jVar, (i3 & 256) != 0 ? EmptyList.INSTANCE : emptyList);
    }

    public final androidx.compose.ui.text.z a(long j, LayoutDirection layoutDirection, androidx.compose.ui.text.z zVar) {
        int i3 = this.f9528f;
        boolean z10 = this.f9527e;
        int i10 = this.c;
        if (zVar != null) {
            androidx.compose.ui.text.i iVar = zVar.f12469b;
            androidx.compose.ui.text.y yVar = zVar.f12468a;
            if (!iVar.f12271a.a()) {
                androidx.compose.ui.text.f fVar = yVar.f12460a;
                long j2 = yVar.j;
                if (kotlin.jvm.internal.h.b(fVar, this.f9524a) && yVar.f12461b.c(this.f9525b) && kotlin.jvm.internal.h.b(yVar.c, this.f9531i) && yVar.f12462d == i10 && yVar.f12463e == z10 && yVar.f12464f == i3 && kotlin.jvm.internal.h.b(yVar.f12465g, this.f9529g) && yVar.f12466h == layoutDirection && kotlin.jvm.internal.h.b(yVar.f12467i, this.f9530h) && T.a.k(j) == T.a.k(j2) && ((!z10 && i3 != 2) || (T.a.i(j) == T.a.i(j2) && T.a.h(j) == T.a.h(j2)))) {
                    return new androidx.compose.ui.text.z(new androidx.compose.ui.text.y(yVar.f12460a, this.f9525b, yVar.c, yVar.f12462d, yVar.f12463e, yVar.f12464f, yVar.f12465g, yVar.f12466h, yVar.f12467i, j), iVar, kotlin.reflect.full.a.k(j, F0.a.a(AbstractC0498e.m(iVar.f12273d), AbstractC0498e.m(iVar.f12274e))));
                }
            }
        }
        b(layoutDirection);
        int iK = T.a.k(j);
        int i11 = ((z10 || i3 == 2) && T.a.e(j)) ? T.a.i(j) : Integer.MAX_VALUE;
        int i12 = (z10 || i3 != 2) ? i10 : 1;
        if (iK != i11) {
            androidx.compose.ui.text.j jVar = this.j;
            if (jVar == null) {
                throw new IllegalStateException("layoutIntrinsics must be called first");
            }
            i11 = p000a.a.p(AbstractC0498e.m(jVar.b()), iK, i11);
        }
        androidx.compose.ui.text.j jVar2 = this.j;
        if (jVar2 == null) {
            throw new IllegalStateException("layoutIntrinsics must be called first");
        }
        androidx.compose.ui.text.i iVar2 = new androidx.compose.ui.text.i(jVar2, kotlin.reflect.full.a.b(i11, T.a.h(j), 5), i12, i3 == 2);
        return new androidx.compose.ui.text.z(new androidx.compose.ui.text.y(this.f9524a, this.f9525b, this.f9531i, this.c, this.f9527e, this.f9528f, this.f9529g, layoutDirection, this.f9530h, j), iVar2, kotlin.reflect.full.a.k(j, F0.a.a(AbstractC0498e.m(iVar2.f12273d), AbstractC0498e.m(iVar2.f12274e))));
    }

    public final void b(LayoutDirection layoutDirection) {
        androidx.compose.ui.text.j jVar = this.j;
        if (jVar == null || layoutDirection != this.k || jVar.a()) {
            this.k = layoutDirection;
            jVar = new androidx.compose.ui.text.j(this.f9524a, androidx.compose.ui.text.x.k(this.f9525b, layoutDirection), this.f9531i, this.f9529g, this.f9530h);
        }
        this.j = jVar;
    }

    public y(androidx.compose.ui.text.f fVar, androidx.compose.ui.text.B b10, boolean z10, T.b bVar, androidx.compose.ui.text.font.j jVar, List list) {
        this.f9524a = fVar;
        this.f9525b = b10;
        this.c = Integer.MAX_VALUE;
        this.f9526d = 1;
        this.f9527e = z10;
        this.f9528f = 1;
        this.f9529g = bVar;
        this.f9530h = jVar;
        this.f9531i = list;
    }
}
