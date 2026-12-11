package p208q5;

import androidx.compose.foundation.text.o;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f37416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f37417b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f37418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f37419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f37420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f37421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f37422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f37423i;

    public e(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f37416a = f10;
        this.f37417b = f13;
        this.c = f16;
        this.f37418d = f11;
        this.f37419e = f14;
        this.f37420f = f17;
        this.f37421g = f12;
        this.f37422h = f15;
        this.f37423i = f18;
    }

    public static e a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) {
        e eVarB = b(f10, f11, f12, f13, f14, f15, f16, f17);
        float f26 = eVarB.f37419e;
        float f27 = eVarB.f37423i;
        float f28 = eVarB.f37420f;
        float f29 = eVarB.f37422h;
        float f30 = (f26 * f27) - (f28 * f29);
        float f31 = eVarB.f37421g;
        float f32 = eVarB.f37418d;
        float f33 = (f28 * f31) - (f32 * f27);
        float f34 = (f32 * f29) - (f26 * f31);
        float f35 = eVarB.c;
        float f36 = eVarB.f37417b;
        float f37 = (f35 * f29) - (f36 * f27);
        float f38 = eVarB.f37416a;
        float f39 = (f27 * f38) - (f35 * f31);
        float f40 = (f31 * f36) - (f29 * f38);
        float f41 = (f36 * f28) - (f35 * f26);
        float f42 = (f35 * f32) - (f28 * f38);
        float f43 = (f38 * f26) - (f36 * f32);
        e eVarB2 = b(f18, f19, f20, f21, f22, f23, f24, f25);
        float f44 = eVarB2.f37416a;
        float f45 = eVarB2.f37418d;
        float f46 = eVarB2.f37421g;
        float f47 = (f46 * f41) + (f45 * f37) + (f44 * f30);
        float f48 = (f46 * f42) + (f45 * f39) + (f44 * f33);
        float f49 = f46 * f43;
        float f50 = f49 + (f45 * f40) + (f44 * f34);
        float f51 = eVarB2.f37417b;
        float f52 = eVarB2.f37419e;
        float f53 = eVarB2.f37422h;
        float f54 = (f53 * f41) + (f52 * f37) + (f51 * f30);
        float f55 = (f53 * f42) + (f52 * f39) + (f51 * f33);
        float f56 = f53 * f43;
        float f57 = f56 + (f52 * f40) + (f51 * f34);
        float f58 = eVarB2.c;
        float f59 = eVarB2.f37420f;
        float f60 = f37 * f59;
        float f61 = eVarB2.f37423i;
        return new e(f47, f48, f50, f54, f55, f57, (f41 * f61) + f60 + (f30 * f58), (f42 * f61) + (f39 * f59) + (f33 * f58), (f61 * f43) + (f59 * f40) + (f58 * f34));
    }

    public static e b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = ((f10 - f12) + f14) - f16;
        float f19 = ((f11 - f13) + f15) - f17;
        if (f18 == CropImageView.DEFAULT_ASPECT_RATIO && f19 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return new e(f12 - f10, f14 - f12, f10, f13 - f11, f15 - f13, f11, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        }
        float f20 = f12 - f14;
        float f21 = f16 - f14;
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = (f20 * f23) - (f21 * f22);
        float fA = o.a(f21, f19, f23 * f18, f24);
        float fA2 = o.a(f18, f22, f20 * f19, f24);
        return new e((fA * f12) + (f12 - f10), (fA2 * f16) + (f16 - f10), f10, (fA * f13) + (f13 - f11), (fA2 * f17) + (f17 - f11), f11, fA, fA2, 1.0f);
    }
}
