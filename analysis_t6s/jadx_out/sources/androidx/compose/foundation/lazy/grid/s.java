package androidx.compose.foundation.lazy.grid;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r[] f8875b;
    public final u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f8876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8880h;

    public s(int i3, r[] rVarArr, u uVar, List list, boolean z10, int i10) {
        this.f8874a = i3;
        this.f8875b = rVarArr;
        this.c = uVar;
        this.f8876d = list;
        this.f8877e = z10;
        this.f8878f = i10;
        int iMax = 0;
        for (r rVar : rVarArr) {
            iMax = Math.max(iMax, rVar.k);
        }
        this.f8879g = iMax;
        int i11 = iMax + this.f8878f;
        this.f8880h = i11 >= 0 ? i11 : 0;
    }

    public final r[] a(int i3, int i10, int i11) {
        r[] rVarArr = this.f8875b;
        int length = rVarArr.length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < length) {
            r rVar = rVarArr[i12];
            int i15 = i13 + 1;
            int i16 = (int) ((C0477c) this.f8876d.get(i13)).f8824a;
            int i17 = this.c.f8882b[i14];
            int i18 = this.f8874a;
            boolean z10 = this.f8877e;
            rVar.a(i3, i17, i10, i11, z10 ? i18 : i14, z10 ? i14 : i18);
            i14 += i16;
            i12++;
            i13 = i15;
        }
        return rVarArr;
    }
}
