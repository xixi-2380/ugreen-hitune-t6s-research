package androidx.compose.animation.core;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.animation.core.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0381i extends AbstractC0385m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8252a;

    public C0381i(float f10) {
        this.f8252a = f10;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final float a(int i3) {
        return i3 == 0 ? this.f8252a : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final int b() {
        return 1;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final AbstractC0385m c() {
        return new C0381i(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final void d() {
        this.f8252a = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final void e(float f10, int i3) {
        if (i3 == 0) {
            this.f8252a = f10;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0381i) && ((C0381i) obj).f8252a == this.f8252a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8252a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f8252a;
    }
}
