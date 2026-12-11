package androidx.compose.animation.core;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.animation.core.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0383k extends AbstractC0385m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8256b;
    public float c;

    public C0383k(float f10, float f11, float f12) {
        this.f8255a = f10;
        this.f8256b = f11;
        this.c = f12;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final float a(int i3) {
        if (i3 == 0) {
            return this.f8255a;
        }
        if (i3 != 1) {
            return i3 != 2 ? CropImageView.DEFAULT_ASPECT_RATIO : this.c;
        }
        return this.f8256b;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final int b() {
        return 3;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final AbstractC0385m c() {
        return new C0383k(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final void d() {
        this.f8255a = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f8256b = CropImageView.DEFAULT_ASPECT_RATIO;
        this.c = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final void e(float f10, int i3) {
        if (i3 == 0) {
            this.f8255a = f10;
        } else if (i3 == 1) {
            this.f8256b = f10;
        } else {
            if (i3 != 2) {
                return;
            }
            this.c = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0383k)) {
            return false;
        }
        C0383k c0383k = (C0383k) obj;
        return c0383k.f8255a == this.f8255a && c0383k.f8256b == this.f8256b && c0383k.c == this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + d1.b(Float.hashCode(this.f8255a) * 31, this.f8256b, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f8255a + ", v2 = " + this.f8256b + ", v3 = " + this.c;
    }
}
