package W;

import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e[] f5424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e[] f5425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public A3.a f5427i;

    @Override // W.b
    public final e d(boolean[] zArr) {
        int i3 = -1;
        for (int i10 = 0; i10 < this.f5426h; i10++) {
            e[] eVarArr = this.f5424f;
            e eVar = eVarArr[i10];
            if (!zArr[eVar.f5429b]) {
                A3.a aVar = this.f5427i;
                aVar.f49b = eVar;
                int i11 = 8;
                if (i3 != -1) {
                    e eVar2 = eVarArr[i3];
                    while (i11 >= 0) {
                        float f10 = eVar2.f5434h[i11];
                        float f11 = ((e) aVar.f49b).f5434h[i11];
                        if (f11 != f10) {
                            if (f11 >= f10) {
                                break;
                            }
                            i3 = i10;
                            break;
                            break;
                        }
                        i11--;
                    }
                } else {
                    while (i11 >= 0) {
                        float f12 = ((e) aVar.f49b).f5434h[i11];
                        if (f12 > CropImageView.DEFAULT_ASPECT_RATIO) {
                            break;
                        }
                        if (f12 < CropImageView.DEFAULT_ASPECT_RATIO) {
                            i3 = i10;
                            break;
                        }
                        i11--;
                    }
                }
            }
        }
        if (i3 == -1) {
            return null;
        }
        return this.f5424f[i3];
    }

    @Override // W.b
    public final boolean e() {
        return this.f5426h == 0;
    }

    @Override // W.b
    public final void i(c cVar, b bVar, boolean z10) {
        e eVar = bVar.f5406a;
        if (eVar == null) {
            return;
        }
        float[] fArr = eVar.f5434h;
        a aVar = bVar.f5408d;
        int iD = aVar.d();
        for (int i3 = 0; i3 < iD; i3++) {
            e eVarE = aVar.e(i3);
            float f10 = aVar.f(i3);
            A3.a aVar2 = this.f5427i;
            aVar2.f49b = eVarE;
            if (eVarE.f5428a) {
                boolean z11 = true;
                for (int i10 = 0; i10 < 9; i10++) {
                    float[] fArr2 = ((e) aVar2.f49b).f5434h;
                    float f11 = (fArr[i10] * f10) + fArr2[i10];
                    fArr2[i10] = f11;
                    if (Math.abs(f11) < 1.0E-4f) {
                        ((e) aVar2.f49b).f5434h[i10] = 0.0f;
                    } else {
                        z11 = false;
                    }
                }
                if (z11) {
                    ((d) aVar2.c).k((e) aVar2.f49b);
                }
            } else {
                for (int i11 = 0; i11 < 9; i11++) {
                    float f12 = fArr[i11];
                    if (f12 != CropImageView.DEFAULT_ASPECT_RATIO) {
                        float f13 = f12 * f10;
                        if (Math.abs(f13) < 1.0E-4f) {
                            f13 = 0.0f;
                        }
                        ((e) aVar2.f49b).f5434h[i11] = f13;
                    } else {
                        ((e) aVar2.f49b).f5434h[i11] = 0.0f;
                    }
                }
                j(eVarE);
            }
            this.f5407b = (bVar.f5407b * f10) + this.f5407b;
        }
        k(eVar);
    }

    public final void j(e eVar) {
        int i3;
        int i10 = this.f5426h + 1;
        e[] eVarArr = this.f5424f;
        if (i10 > eVarArr.length) {
            e[] eVarArr2 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
            this.f5424f = eVarArr2;
            this.f5425g = (e[]) Arrays.copyOf(eVarArr2, eVarArr2.length * 2);
        }
        e[] eVarArr3 = this.f5424f;
        int i11 = this.f5426h;
        eVarArr3[i11] = eVar;
        int i12 = i11 + 1;
        this.f5426h = i12;
        if (i12 > 1 && eVarArr3[i11].f5429b > eVar.f5429b) {
            int i13 = 0;
            while (true) {
                i3 = this.f5426h;
                if (i13 >= i3) {
                    break;
                }
                this.f5425g[i13] = this.f5424f[i13];
                i13++;
            }
            Arrays.sort(this.f5425g, 0, i3, new P0.a(2));
            for (int i14 = 0; i14 < this.f5426h; i14++) {
                this.f5424f[i14] = this.f5425g[i14];
            }
        }
        eVar.f5428a = true;
        eVar.a(this);
    }

    public final void k(e eVar) {
        int i3 = 0;
        while (i3 < this.f5426h) {
            if (this.f5424f[i3] == eVar) {
                while (true) {
                    int i10 = this.f5426h;
                    if (i3 >= i10 - 1) {
                        this.f5426h = i10 - 1;
                        eVar.f5428a = false;
                        return;
                    } else {
                        e[] eVarArr = this.f5424f;
                        int i11 = i3 + 1;
                        eVarArr[i3] = eVarArr[i11];
                        i3 = i11;
                    }
                }
            } else {
                i3++;
            }
        }
    }

    @Override // W.b
    public final String toString() {
        A3.a aVar = this.f5427i;
        String str = " goal -> (" + this.f5407b + ") : ";
        for (int i3 = 0; i3 < this.f5426h; i3++) {
            aVar.f49b = this.f5424f[i3];
            str = str + aVar + " ";
        }
        return str;
    }
}
