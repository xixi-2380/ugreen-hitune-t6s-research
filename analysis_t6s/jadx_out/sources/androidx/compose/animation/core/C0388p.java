package androidx.compose.animation.core;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.animation.core.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0388p implements InterfaceC0391t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8263b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8264d;

    public C0388p(float f10, float f11, float f12, float f13) {
        this.f8262a = f10;
        this.f8263b = f11;
        this.c = f12;
        this.f8264d = f13;
        if (Float.isNaN(f10) || Float.isNaN(f11) || Float.isNaN(f12) || Float.isNaN(f13)) {
            throw new IllegalArgumentException(("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f10 + ", " + f11 + ", " + f12 + ", " + f13 + '.').toString());
        }
    }

    public static float b(float f10, float f11, float f12) {
        float f13 = 3;
        float f14 = 1 - f12;
        return (f12 * f12 * f12) + (f13 * f11 * f14 * f12 * f12) + (f10 * f13 * f14 * f14 * f12);
    }

    @Override // androidx.compose.animation.core.InterfaceC0391t
    public final float a(float f10) {
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
            float f12 = 1.0f;
            if (f10 < 1.0f) {
                while (true) {
                    float f13 = (f11 + f12) / 2;
                    float fB = b(this.f8262a, this.c, f13);
                    if (Math.abs(f10 - fB) < 0.001f) {
                        return b(this.f8263b, this.f8264d, f13);
                    }
                    if (fB < f10) {
                        f11 = f13;
                    } else {
                        f12 = f13;
                    }
                }
            }
        }
        return f10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0388p)) {
            return false;
        }
        C0388p c0388p = (C0388p) obj;
        return this.f8262a == c0388p.f8262a && this.f8263b == c0388p.f8263b && this.c == c0388p.c && this.f8264d == c0388p.f8264d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8264d) + d1.b(d1.b(Float.hashCode(this.f8262a) * 31, this.f8263b, 31), this.c, 31);
    }
}
