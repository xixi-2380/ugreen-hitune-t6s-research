package androidx.compose.foundation.lazy.grid;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f8847b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f8849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f8850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f8851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f8852h;

    public p(boolean z10, u uVar, int i3, int i10, o oVar, z zVar) {
        this.f8851g = z10;
        this.f8852h = uVar;
        this.f8846a = z10;
        this.f8847b = uVar;
        this.c = i3;
        this.f8848d = i10;
        this.f8849e = oVar;
        this.f8850f = zVar;
    }

    public final long a(int i3, int i10) {
        int i11;
        u uVar = this.f8847b;
        int[] iArr = uVar.f8881a;
        if (i10 == 1) {
            i11 = iArr[i3];
        } else {
            int i12 = (i10 + i3) - 1;
            int[] iArr2 = uVar.f8882b;
            i11 = (iArr2[i12] + iArr[i12]) - iArr2[i3];
        }
        if (i11 < 0) {
            i11 = 0;
        }
        return this.f8846a ? p192p2.d.f(i11) : p192p2.d.e(i11);
    }

    public final s b(int i3) {
        y yVarB = this.f8850f.b(i3);
        int i10 = yVarB.f8886a;
        List list = yVarB.f8887b;
        int size = list.size();
        int i11 = (size == 0 || i10 + size == this.c) ? 0 : this.f8848d;
        r[] rVarArr = new r[size];
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            int i14 = (int) ((C0477c) list.get(i13)).f8824a;
            long jA = a(i12, i14);
            i12 += i14;
            rVarArr[i13] = this.f8849e.a(i10 + i13, i11, jA);
        }
        return new s(i3, rVarArr, this.f8852h, yVarB.f8887b, this.f8851g, i11);
    }
}
