package W;

import androidx.compose.foundation.text.o;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f5399b;
    public final com.ugreen.unisdk.h6magic.jl.operate.c c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5398a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5400d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f5401e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f5402f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f5403g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5404h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5405i = -1;
    public boolean j = false;

    public a(b bVar, com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        this.f5399b = bVar;
        this.c = cVar;
    }

    public final void a(e eVar, float f10, boolean z10) {
        if (f10 <= -0.001f || f10 >= 0.001f) {
            int i3 = this.f5404h;
            b bVar = this.f5399b;
            if (i3 == -1) {
                this.f5404h = 0;
                this.f5403g[0] = f10;
                this.f5401e[0] = eVar.f5429b;
                this.f5402f[0] = -1;
                eVar.f5436l++;
                eVar.a(bVar);
                this.f5398a++;
                if (this.j) {
                    return;
                }
                int i10 = this.f5405i + 1;
                this.f5405i = i10;
                int[] iArr = this.f5401e;
                if (i10 >= iArr.length) {
                    this.j = true;
                    this.f5405i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i11 = -1;
            for (int i12 = 0; i3 != -1 && i12 < this.f5398a; i12++) {
                int i13 = this.f5401e[i3];
                int i14 = eVar.f5429b;
                if (i13 == i14) {
                    float[] fArr = this.f5403g;
                    float f11 = fArr[i3] + f10;
                    if (f11 > -0.001f && f11 < 0.001f) {
                        f11 = 0.0f;
                    }
                    fArr[i3] = f11;
                    if (f11 == CropImageView.DEFAULT_ASPECT_RATIO) {
                        if (i3 == this.f5404h) {
                            this.f5404h = this.f5402f[i3];
                        } else {
                            int[] iArr2 = this.f5402f;
                            iArr2[i11] = iArr2[i3];
                        }
                        if (z10) {
                            eVar.b(bVar);
                        }
                        if (this.j) {
                            this.f5405i = i3;
                        }
                        eVar.f5436l--;
                        this.f5398a--;
                        return;
                    }
                    return;
                }
                if (i13 < i14) {
                    i11 = i3;
                }
                i3 = this.f5402f[i3];
            }
            int length = this.f5405i;
            int i15 = length + 1;
            if (this.j) {
                int[] iArr3 = this.f5401e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i15;
            }
            int[] iArr4 = this.f5401e;
            if (length >= iArr4.length && this.f5398a < iArr4.length) {
                int i16 = 0;
                while (true) {
                    int[] iArr5 = this.f5401e;
                    if (i16 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i16] == -1) {
                        length = i16;
                        break;
                    }
                    i16++;
                }
            }
            int[] iArr6 = this.f5401e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i17 = this.f5400d * 2;
                this.f5400d = i17;
                this.j = false;
                this.f5405i = length - 1;
                this.f5403g = Arrays.copyOf(this.f5403g, i17);
                this.f5401e = Arrays.copyOf(this.f5401e, this.f5400d);
                this.f5402f = Arrays.copyOf(this.f5402f, this.f5400d);
            }
            this.f5401e[length] = eVar.f5429b;
            this.f5403g[length] = f10;
            if (i11 != -1) {
                int[] iArr7 = this.f5402f;
                iArr7[length] = iArr7[i11];
                iArr7[i11] = length;
            } else {
                this.f5402f[length] = this.f5404h;
                this.f5404h = length;
            }
            eVar.f5436l++;
            eVar.a(bVar);
            this.f5398a++;
            if (!this.j) {
                this.f5405i++;
            }
            int i18 = this.f5405i;
            int[] iArr8 = this.f5401e;
            if (i18 >= iArr8.length) {
                this.j = true;
                this.f5405i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i3 = this.f5404h;
        for (int i10 = 0; i3 != -1 && i10 < this.f5398a; i10++) {
            e eVar = ((e[]) this.c.f29911d)[this.f5401e[i3]];
            if (eVar != null) {
                eVar.b(this.f5399b);
            }
            i3 = this.f5402f[i3];
        }
        this.f5404h = -1;
        this.f5405i = -1;
        this.j = false;
        this.f5398a = 0;
    }

    public final float c(e eVar) {
        int i3 = this.f5404h;
        for (int i10 = 0; i3 != -1 && i10 < this.f5398a; i10++) {
            if (this.f5401e[i3] == eVar.f5429b) {
                return this.f5403g[i3];
            }
            i3 = this.f5402f[i3];
        }
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final int d() {
        return this.f5398a;
    }

    public final e e(int i3) {
        int i10 = this.f5404h;
        for (int i11 = 0; i10 != -1 && i11 < this.f5398a; i11++) {
            if (i11 == i3) {
                return ((e[]) this.c.f29911d)[this.f5401e[i10]];
            }
            i10 = this.f5402f[i10];
        }
        return null;
    }

    public final float f(int i3) {
        int i10 = this.f5404h;
        for (int i11 = 0; i10 != -1 && i11 < this.f5398a; i11++) {
            if (i11 == i3) {
                return this.f5403g[i10];
            }
            i10 = this.f5402f[i10];
        }
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final void g(e eVar, float f10) {
        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
            h(eVar, true);
            return;
        }
        int i3 = this.f5404h;
        b bVar = this.f5399b;
        if (i3 == -1) {
            this.f5404h = 0;
            this.f5403g[0] = f10;
            this.f5401e[0] = eVar.f5429b;
            this.f5402f[0] = -1;
            eVar.f5436l++;
            eVar.a(bVar);
            this.f5398a++;
            if (this.j) {
                return;
            }
            int i10 = this.f5405i + 1;
            this.f5405i = i10;
            int[] iArr = this.f5401e;
            if (i10 >= iArr.length) {
                this.j = true;
                this.f5405i = iArr.length - 1;
                return;
            }
            return;
        }
        int i11 = -1;
        for (int i12 = 0; i3 != -1 && i12 < this.f5398a; i12++) {
            int i13 = this.f5401e[i3];
            int i14 = eVar.f5429b;
            if (i13 == i14) {
                this.f5403g[i3] = f10;
                return;
            }
            if (i13 < i14) {
                i11 = i3;
            }
            i3 = this.f5402f[i3];
        }
        int length = this.f5405i;
        int i15 = length + 1;
        if (this.j) {
            int[] iArr2 = this.f5401e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i15;
        }
        int[] iArr3 = this.f5401e;
        if (length >= iArr3.length && this.f5398a < iArr3.length) {
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f5401e;
                if (i16 >= iArr4.length) {
                    break;
                }
                if (iArr4[i16] == -1) {
                    length = i16;
                    break;
                }
                i16++;
            }
        }
        int[] iArr5 = this.f5401e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i17 = this.f5400d * 2;
            this.f5400d = i17;
            this.j = false;
            this.f5405i = length - 1;
            this.f5403g = Arrays.copyOf(this.f5403g, i17);
            this.f5401e = Arrays.copyOf(this.f5401e, this.f5400d);
            this.f5402f = Arrays.copyOf(this.f5402f, this.f5400d);
        }
        this.f5401e[length] = eVar.f5429b;
        this.f5403g[length] = f10;
        if (i11 != -1) {
            int[] iArr6 = this.f5402f;
            iArr6[length] = iArr6[i11];
            iArr6[i11] = length;
        } else {
            this.f5402f[length] = this.f5404h;
            this.f5404h = length;
        }
        eVar.f5436l++;
        eVar.a(bVar);
        int i18 = this.f5398a + 1;
        this.f5398a = i18;
        if (!this.j) {
            this.f5405i++;
        }
        int[] iArr7 = this.f5401e;
        if (i18 >= iArr7.length) {
            this.j = true;
        }
        if (this.f5405i >= iArr7.length) {
            this.j = true;
            this.f5405i = iArr7.length - 1;
        }
    }

    public final float h(e eVar, boolean z10) {
        int i3 = this.f5404h;
        if (i3 == -1) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        int i10 = 0;
        int i11 = -1;
        while (i3 != -1 && i10 < this.f5398a) {
            if (this.f5401e[i3] == eVar.f5429b) {
                if (i3 == this.f5404h) {
                    this.f5404h = this.f5402f[i3];
                } else {
                    int[] iArr = this.f5402f;
                    iArr[i11] = iArr[i3];
                }
                if (z10) {
                    eVar.b(this.f5399b);
                }
                eVar.f5436l--;
                this.f5398a--;
                this.f5401e[i3] = -1;
                if (this.j) {
                    this.f5405i = i3;
                }
                return this.f5403g[i3];
            }
            i10++;
            i11 = i3;
            i3 = this.f5402f[i3];
        }
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final String toString() {
        int i3 = this.f5404h;
        String string = "";
        for (int i10 = 0; i3 != -1 && i10 < this.f5398a; i10++) {
            StringBuilder sbW = o.w(o.m(string, " -> "));
            sbW.append(this.f5403g[i3]);
            sbW.append(" : ");
            StringBuilder sbW2 = o.w(sbW.toString());
            sbW2.append(((e[]) this.c.f29911d)[this.f5401e[i3]]);
            string = sbW2.toString();
            i3 = this.f5402f[i3];
        }
        return string;
    }
}
