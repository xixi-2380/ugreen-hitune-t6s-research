package androidx.compose.animation.core;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.animation.core.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0384l extends AbstractC0385m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8258b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8259d;

    public C0384l(float f10, float f11, float f12, float f13) {
        this.f8257a = f10;
        this.f8258b = f11;
        this.c = f12;
        this.f8259d = f13;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final float a(int i3) {
        if (i3 == 0) {
            return this.f8257a;
        }
        if (i3 == 1) {
            return this.f8258b;
        }
        if (i3 != 2) {
            return i3 != 3 ? CropImageView.DEFAULT_ASPECT_RATIO : this.f8259d;
        }
        return this.c;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final int b() {
        return 4;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final AbstractC0385m c() {
        return new C0384l(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final void d() {
        this.f8257a = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f8258b = CropImageView.DEFAULT_ASPECT_RATIO;
        this.c = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f8259d = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.AbstractC0385m
    public final void e(float f10, int i3) {
        if (i3 == 0) {
            this.f8257a = f10;
            return;
        }
        if (i3 == 1) {
            this.f8258b = f10;
        } else if (i3 == 2) {
            this.c = f10;
        } else {
            if (i3 != 3) {
                return;
            }
            this.f8259d = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0384l)) {
            return false;
        }
        C0384l c0384l = (C0384l) obj;
        return c0384l.f8257a == this.f8257a && c0384l.f8258b == this.f8258b && c0384l.c == this.c && c0384l.f8259d == this.f8259d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8259d) + d1.b(d1.b(Float.hashCode(this.f8257a) * 31, this.f8258b, 31), this.c, 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f8257a + ", v2 = " + this.f8258b + ", v3 = " + this.c + ", v4 = " + this.f8259d;
    }
}
