package androidx.compose.animation.core;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.animation.core.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0382j extends AbstractC0385m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8254b;

    public C0382j(float f10, float f11) {
        this.f8253a = f10;
        this.f8254b = f11;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final float a(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? CropImageView.DEFAULT_ASPECT_RATIO : this.f8254b;
        }
        return this.f8253a;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final int b() {
        return 2;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final AbstractC0385m c() {
        return new C0382j(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final void d() {
        this.f8253a = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f8254b = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final void e(float f10, int i3) {
        if (i3 == 0) {
            this.f8253a = f10;
        } else {
            if (i3 != 1) {
                return;
            }
            this.f8254b = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0382j)) {
            return false;
        }
        C0382j c0382j = (C0382j) obj;
        return c0382j.f8253a == this.f8253a && c0382j.f8254b == this.f8254b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8254b) + (Float.hashCode(this.f8253a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f8253a + ", v2 = " + this.f8254b;
    }
}
