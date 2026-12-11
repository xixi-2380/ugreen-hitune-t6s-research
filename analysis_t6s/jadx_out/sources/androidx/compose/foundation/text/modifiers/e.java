package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.C0846b;
import androidx.compose.ui.text.x;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f9298b;
    public androidx.compose.ui.text.font.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9302g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public T.b f9304i;
    public C0846b j;
    public boolean k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f9306m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.ui.text.m f9307n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LayoutDirection f9308o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9303h = a.f9273a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9305l = F0.a.a(0, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9309p = p192p2.d.c(0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9310q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9311r = -1;

    public e(String str, B b10, androidx.compose.ui.text.font.j jVar, int i3, boolean z10, int i10, int i11) {
        this.f9297a = str;
        this.f9298b = b10;
        this.c = jVar;
        this.f9299d = i3;
        this.f9300e = z10;
        this.f9301f = i10;
        this.f9302g = i11;
    }

    public final int a(int i3, LayoutDirection layoutDirection) {
        int i10 = this.f9310q;
        int i11 = this.f9311r;
        if (i3 == i10 && i10 != -1) {
            return i11;
        }
        int iM = AbstractC0498e.m(b(kotlin.reflect.full.a.a(0, i3, 0, Integer.MAX_VALUE), layoutDirection).b());
        this.f9310q = i3;
        this.f9311r = iM;
        return iM;
    }

    public final C0846b b(long j, LayoutDirection layoutDirection) {
        androidx.compose.ui.text.m mVarD = d(layoutDirection);
        long jZ = com.bumptech.glide.d.z(j, this.f9300e, this.f9299d, mVarD.b());
        boolean z10 = this.f9300e;
        int i3 = this.f9299d;
        int i10 = this.f9301f;
        return new C0846b((androidx.compose.ui.text.platform.c) mVarD, ((z10 || i3 != 2) && i10 >= 1) ? i10 : 1, i3 == 2, jZ);
    }

    public final void c(T.b bVar) {
        long jA;
        T.b bVar2 = this.f9304i;
        if (bVar != null) {
            int i3 = a.f9274b;
            jA = a.a(bVar.b(), bVar.i0());
        } else {
            jA = a.f9273a;
        }
        if (bVar2 == null) {
            this.f9304i = bVar;
            this.f9303h = jA;
            return;
        }
        if (bVar == null || this.f9303h != jA) {
            this.f9304i = bVar;
            this.f9303h = jA;
            this.j = null;
            this.f9307n = null;
            this.f9308o = null;
            this.f9310q = -1;
            this.f9311r = -1;
            this.f9309p = p192p2.d.c(0, 0);
            this.f9305l = F0.a.a(0, 0);
            this.k = false;
        }
    }

    public final androidx.compose.ui.text.m d(LayoutDirection layoutDirection) {
        androidx.compose.ui.text.m cVar = this.f9307n;
        if (cVar == null || layoutDirection != this.f9308o || cVar.a()) {
            this.f9308o = layoutDirection;
            String str = this.f9297a;
            B bK = x.k(this.f9298b, layoutDirection);
            T.b bVar = this.f9304i;
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.ui.text.font.j jVar = this.c;
            EmptyList emptyList = EmptyList.INSTANCE;
            cVar = new androidx.compose.ui.text.platform.c(str, bK, emptyList, emptyList, jVar, bVar);
        }
        this.f9307n = cVar;
        return cVar;
    }
}
