package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.I;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f8970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8971b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f8975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8977i;
    public final int j;
    public final Orientation k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8978l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f8979m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ I f8980n;

    public m(n nVar, int i3, boolean z10, float f10, I i10, float f11, boolean z11, List list, int i11, int i12, int i13, Orientation orientation, int i14, int i15) {
        this.f8970a = nVar;
        this.f8971b = i3;
        this.c = z10;
        this.f8972d = f10;
        this.f8973e = f11;
        this.f8974f = z11;
        this.f8975g = list;
        this.f8976h = i11;
        this.f8977i = i12;
        this.j = i13;
        this.k = orientation;
        this.f8978l = i14;
        this.f8979m = i15;
        this.f8980n = i10;
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        return this.f8980n.a();
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
        this.f8980n.b();
    }

    public final boolean c(int i3, boolean z10) {
        n nVar;
        if (!this.f8974f) {
            List list = this.f8975g;
            if (!list.isEmpty() && (nVar = this.f8970a) != null) {
                int i10 = nVar.f8992o;
                int i11 = this.f8971b - i3;
                if (i11 >= 0 && i11 < i10) {
                    n nVar2 = (n) kotlin.collections.s.C0(list);
                    n nVar3 = (n) kotlin.collections.s.K0(list);
                    if (!nVar2.f8994q && !nVar3.f8994q) {
                        int i12 = this.f8977i;
                        int i13 = this.f8976h;
                        if (i3 >= 0 ? Math.min(i13 - nVar2.f8990m, i12 - nVar3.f8990m) > i3 : Math.min((nVar2.f8990m + nVar2.f8992o) - i13, (nVar3.f8990m + nVar3.f8992o) - i12) > (-i3)) {
                            this.f8971b -= i3;
                            int size = list.size();
                            for (int i14 = 0; i14 < size; i14++) {
                                n nVar4 = (n) list.get(i14);
                                int[] iArr = nVar4.f8996s;
                                boolean z11 = nVar4.c;
                                if (!nVar4.f8994q) {
                                    nVar4.f8990m += i3;
                                    int length = iArr.length;
                                    for (int i15 = 0; i15 < length; i15++) {
                                        if ((z11 && i15 % 2 == 1) || (!z11 && i15 % 2 == 0)) {
                                            iArr[i15] = iArr[i15] + i3;
                                        }
                                    }
                                    if (z10) {
                                        int size2 = nVar4.f8982b.size();
                                        for (int i16 = 0; i16 < size2; i16++) {
                                        }
                                    }
                                }
                            }
                            this.f8972d = i3;
                            if (!this.c && i3 > 0) {
                                this.c = true;
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        return this.f8980n.e();
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        return this.f8980n.getHeight();
    }
}
