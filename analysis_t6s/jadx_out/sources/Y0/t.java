package Y0;

import android.view.animation.AnimationUtils;
import androidx.compose.foundation.layout.C0455f;
import androidx.fragment.app.RunnableC0927m;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6014a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6015b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p259v0.d f6016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B5.b f6017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RunnableC0927m f6018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D f6019g;

    public t(D d10) {
        this.f6019g = d10;
        B5.b bVar = new B5.b();
        long[] jArr = new long[20];
        bVar.f320b = jArr;
        bVar.c = new float[20];
        bVar.f319a = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.f6017e = bVar;
    }

    @Override // Y0.y, Y0.u
    public final void e(x xVar) {
        this.c = true;
    }

    public final void g() {
        if (this.f6016d != null) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f10 = this.f6014a;
        B5.b bVar = this.f6017e;
        int i3 = bVar.f319a;
        float[] fArr = (float[]) bVar.c;
        long[] jArr = (long[]) bVar.f320b;
        char c = 20;
        int i10 = (i3 + 1) % 20;
        bVar.f319a = i10;
        jArr[i10] = jCurrentAnimationTimeMillis;
        fArr[i10] = f10;
        C0455f c0455f = new C0455f(5, false);
        float fSqrt = CropImageView.DEFAULT_ASPECT_RATIO;
        c0455f.f8706b = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6016d = new p259v0.d(c0455f);
        p259v0.e eVar = new p259v0.e();
        eVar.f37923b = 1.0f;
        int i11 = 0;
        eVar.c = false;
        eVar.a(200.0f);
        p259v0.d dVar = this.f6016d;
        dVar.f37919m = eVar;
        dVar.f37911b = this.f6014a;
        dVar.c = true;
        ArrayList arrayList = dVar.f37918l;
        if (dVar.f37914f) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        p259v0.d dVar2 = this.f6016d;
        int i12 = bVar.f319a;
        long j = Long.MIN_VALUE;
        if (i12 != 0 || jArr[i12] != Long.MIN_VALUE) {
            long j2 = jArr[i12];
            long j3 = j2;
            while (true) {
                long j9 = jArr[i12];
                if (j9 == j) {
                    break;
                }
                float f11 = j2 - j9;
                float fAbs = Math.abs(j9 - j3);
                if (f11 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                if (i12 == 0) {
                    i12 = 20;
                }
                i12--;
                i11++;
                if (i11 >= 20) {
                    break;
                }
                j3 = j9;
                j = Long.MIN_VALUE;
            }
            if (i11 >= 2) {
                float f12 = 1000.0f;
                if (i11 == 2) {
                    int i13 = bVar.f319a;
                    int i14 = i13 == 0 ? 19 : i13 - 1;
                    float f13 = jArr[i13] - jArr[i14];
                    if (f13 != CropImageView.DEFAULT_ASPECT_RATIO) {
                        fSqrt = ((fArr[i13] - fArr[i14]) / f13) * 1000.0f;
                    }
                } else {
                    int i15 = bVar.f319a;
                    int i16 = ((i15 - i11) + 21) % 20;
                    int i17 = (i15 + 21) % 20;
                    long j10 = jArr[i16];
                    float f14 = fArr[i16];
                    int i18 = i16 + 1;
                    int i19 = i18 % 20;
                    float f15 = 0.0f;
                    while (i19 != i17) {
                        long j11 = jArr[i19];
                        float f16 = fSqrt;
                        int i20 = i17;
                        float f17 = j11 - j10;
                        if (f17 != f16) {
                            float f18 = fArr[i19];
                            float f19 = (f18 - f14) / f17;
                            float fAbs2 = (Math.abs(f19) * (f19 - ((float) (Math.sqrt(2.0f * Math.abs(f15)) * ((double) Math.signum(f15)))))) + f15;
                            if (i19 == i18) {
                                fAbs2 *= 0.5f;
                            }
                            f15 = fAbs2;
                            f14 = f18;
                            j10 = j11;
                        }
                        i19 = (i19 + 1) % 20;
                        fSqrt = f16;
                        i17 = i20;
                        c = c;
                        f12 = f12;
                    }
                    fSqrt = ((float) (Math.sqrt(Math.abs(f15) * 2.0f) * ((double) Math.signum(f15)))) * f12;
                }
            }
        }
        dVar2.f37910a = fSqrt;
        p259v0.d dVar3 = this.f6016d;
        dVar3.f37915g = this.f6019g.x + 1;
        dVar3.f37916h = -1.0f;
        dVar3.j = 4.0f;
        C0292s c0292s = new C0292s(this);
        ArrayList arrayList2 = dVar3.k;
        if (arrayList2.contains(c0292s)) {
            return;
        }
        arrayList2.add(c0292s);
    }
}
