package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.x;
import androidx.compose.ui.text.y;
import androidx.compose.ui.text.z;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.text.f f9284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f9285b;
    public androidx.compose.ui.text.font.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f9290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f9291i;
    public T.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.ui.text.j f9292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LayoutDirection f9293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public z f9294n;
    public long j = a.f9273a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9295o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9296p = -1;

    public d(androidx.compose.ui.text.f fVar, B b10, androidx.compose.ui.text.font.j jVar, int i3, boolean z10, int i10, int i11, List list) {
        this.f9284a = fVar;
        this.f9285b = b10;
        this.c = jVar;
        this.f9286d = i3;
        this.f9287e = z10;
        this.f9288f = i10;
        this.f9289g = i11;
        this.f9290h = list;
    }

    public final int a(int i3, LayoutDirection layoutDirection) {
        int i10 = this.f9295o;
        int i11 = this.f9296p;
        if (i3 == i10 && i10 != -1) {
            return i11;
        }
        int iM = AbstractC0498e.m(b(kotlin.reflect.full.a.a(0, i3, 0, Integer.MAX_VALUE), layoutDirection).f12274e);
        this.f9295o = i3;
        this.f9296p = iM;
        return iM;
    }

    public final androidx.compose.ui.text.i b(long j, LayoutDirection layoutDirection) {
        androidx.compose.ui.text.j jVarD = d(layoutDirection);
        long jZ = com.bumptech.glide.d.z(j, this.f9287e, this.f9286d, jVarD.b());
        boolean z10 = this.f9287e;
        int i3 = this.f9286d;
        int i10 = this.f9288f;
        if ((!z10 && i3 == 2) || i10 < 1) {
            i10 = 1;
        }
        return new androidx.compose.ui.text.i(jVarD, jZ, i10, i3 == 2);
    }

    public final void c(T.b bVar) {
        long jA;
        T.b bVar2 = this.k;
        if (bVar != null) {
            int i3 = a.f9274b;
            jA = a.a(bVar.b(), bVar.i0());
        } else {
            jA = a.f9273a;
        }
        if (bVar2 == null) {
            this.k = bVar;
            this.j = jA;
        } else if (bVar == null || this.j != jA) {
            this.k = bVar;
            this.j = jA;
            this.f9292l = null;
            this.f9294n = null;
            this.f9296p = -1;
            this.f9295o = -1;
        }
    }

    public final androidx.compose.ui.text.j d(LayoutDirection layoutDirection) {
        androidx.compose.ui.text.j jVar = this.f9292l;
        if (jVar == null || layoutDirection != this.f9293m || jVar.a()) {
            this.f9293m = layoutDirection;
            androidx.compose.ui.text.f fVar = this.f9284a;
            B bK = x.k(this.f9285b, layoutDirection);
            T.b bVar = this.k;
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.ui.text.font.j jVar2 = this.c;
            List list = this.f9290h;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            jVar = new androidx.compose.ui.text.j(fVar, bK, list, bVar, jVar2);
        }
        this.f9292l = jVar;
        return jVar;
    }

    public final z e(LayoutDirection layoutDirection, long j, androidx.compose.ui.text.i iVar) {
        float fMin = Math.min(iVar.f12271a.b(), iVar.f12273d);
        androidx.compose.ui.text.f fVar = this.f9284a;
        B b10 = this.f9285b;
        List list = this.f9290h;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        int i3 = this.f9288f;
        boolean z10 = this.f9287e;
        int i10 = this.f9286d;
        T.b bVar = this.k;
        kotlin.jvm.internal.h.d(bVar);
        return new z(new y(fVar, b10, list, i3, z10, i10, bVar, layoutDirection, this.c, j), iVar, kotlin.reflect.full.a.k(j, F0.a.a(AbstractC0498e.m(fMin), AbstractC0498e.m(iVar.f12274e))));
    }
}
