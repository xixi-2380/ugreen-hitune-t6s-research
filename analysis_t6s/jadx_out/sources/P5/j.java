package P5;

import android.graphics.Rect;
import android.util.Log;
import com.journeyapps.barcodescanner.r;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4067a;

    @Override // P5.l
    public final float a(r rVar, r rVar2) {
        switch (this.f4067a) {
            case 0:
                if (rVar.f23670a <= 0 || rVar.f23671b <= 0) {
                    return CropImageView.DEFAULT_ASPECT_RATIO;
                }
                r rVarA = rVar.a(rVar2);
                float f10 = rVarA.f23670a * 1.0f;
                float fPow = f10 / rVar.f23670a;
                if (fPow > 1.0f) {
                    fPow = (float) Math.pow(1.0f / fPow, 1.1d);
                }
                float f11 = ((rVarA.f23671b * 1.0f) / rVar2.f23671b) + (f10 / rVar2.f23670a);
                return ((1.0f / f11) / f11) * fPow;
            case 1:
                if (rVar.f23670a <= 0 || rVar.f23671b <= 0) {
                    return CropImageView.DEFAULT_ASPECT_RATIO;
                }
                r rVarB = rVar.b(rVar2);
                float f12 = rVarB.f23670a;
                float fPow2 = (f12 * 1.0f) / rVar.f23670a;
                if (fPow2 > 1.0f) {
                    fPow2 = (float) Math.pow(1.0f / fPow2, 1.1d);
                }
                float f13 = ((rVar2.f23671b * 1.0f) / rVarB.f23671b) * ((rVar2.f23670a * 1.0f) / f12);
                return (((1.0f / f13) / f13) / f13) * fPow2;
            default:
                int i3 = rVar.f23670a;
                int i10 = rVar.f23671b;
                if (i3 <= 0 || i10 <= 0) {
                    return CropImageView.DEFAULT_ASPECT_RATIO;
                }
                int i11 = rVar2.f23670a;
                int i12 = rVar2.f23671b;
                float f14 = (i3 * 1.0f) / i11;
                if (f14 < 1.0f) {
                    f14 = 1.0f / f14;
                }
                float f15 = i10;
                float f16 = i12;
                float f17 = (f15 * 1.0f) / f16;
                if (f17 < 1.0f) {
                    f17 = 1.0f / f17;
                }
                float f18 = (1.0f / f14) / f17;
                float f19 = ((i3 * 1.0f) / f15) / ((i11 * 1.0f) / f16);
                if (f19 < 1.0f) {
                    f19 = 1.0f / f19;
                }
                return (((1.0f / f19) / f19) / f19) * f18;
        }
    }

    @Override // P5.l
    public final Rect b(r rVar, r rVar2) {
        switch (this.f4067a) {
            case 0:
                r rVarA = rVar.a(rVar2);
                Log.i("j", "Preview: " + rVar + "; Scaled: " + rVarA + "; Want: " + rVar2);
                int i3 = rVarA.f23670a;
                int i10 = (i3 - rVar2.f23670a) / 2;
                int i11 = rVarA.f23671b;
                int i12 = (i11 - rVar2.f23671b) / 2;
                return new Rect(-i10, -i12, i3 - i10, i11 - i12);
            case 1:
                r rVarB = rVar.b(rVar2);
                Log.i("j", "Preview: " + rVar + "; Scaled: " + rVarB + "; Want: " + rVar2);
                int i13 = rVarB.f23670a;
                int i14 = (i13 - rVar2.f23670a) / 2;
                int i15 = rVarB.f23671b;
                int i16 = (i15 - rVar2.f23671b) / 2;
                return new Rect(-i14, -i16, i13 - i14, i15 - i16);
            default:
                return new Rect(0, 0, rVar2.f23670a, rVar2.f23671b);
        }
    }
}
