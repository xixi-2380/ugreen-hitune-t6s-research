package W;

import androidx.constraintlayout.core.SolverVariable$Type;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5428a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5431e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SolverVariable$Type f5435i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5429b = -1;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5430d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5432f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f5433g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f5434h = new float[9];
    public b[] j = new b[16];
    public int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5436l = 0;

    public e(SolverVariable$Type solverVariable$Type) {
        this.f5435i = solverVariable$Type;
    }

    public final void a(b bVar) {
        int i3 = 0;
        while (true) {
            int i10 = this.k;
            if (i3 >= i10) {
                b[] bVarArr = this.j;
                if (i10 >= bVarArr.length) {
                    this.j = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.j;
                int i11 = this.k;
                bVarArr2[i11] = bVar;
                this.k = i11 + 1;
                return;
            }
            if (this.j[i3] == bVar) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void b(b bVar) {
        int i3 = this.k;
        int i10 = 0;
        while (i10 < i3) {
            if (this.j[i10] == bVar) {
                while (i10 < i3 - 1) {
                    b[] bVarArr = this.j;
                    int i11 = i10 + 1;
                    bVarArr[i10] = bVarArr[i11];
                    i10 = i11;
                }
                this.k--;
                return;
            }
            i10++;
        }
    }

    public final void c() {
        this.f5435i = SolverVariable$Type.UNKNOWN;
        this.f5430d = 0;
        this.f5429b = -1;
        this.c = -1;
        this.f5431e = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f5432f = false;
        int i3 = this.k;
        for (int i10 = 0; i10 < i3; i10++) {
            this.j[i10] = null;
        }
        this.k = 0;
        this.f5436l = 0;
        this.f5428a = false;
        Arrays.fill(this.f5434h, CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f5429b - ((e) obj).f5429b;
    }

    public final void d(c cVar, float f10) {
        this.f5431e = f10;
        this.f5432f = true;
        int i3 = this.k;
        this.c = -1;
        for (int i10 = 0; i10 < i3; i10++) {
            this.j[i10].h(cVar, this, false);
        }
        this.k = 0;
    }

    public final void e(c cVar, b bVar) {
        int i3 = this.k;
        for (int i10 = 0; i10 < i3; i10++) {
            this.j[i10].i(cVar, bVar, false);
        }
        this.k = 0;
    }

    public final String toString() {
        return "" + this.f5429b;
    }
}
