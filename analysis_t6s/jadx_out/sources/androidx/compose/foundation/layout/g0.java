package androidx.compose.foundation.layout;

import android.graphics.Insets;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8709b;

    public /* synthetic */ g0(int i3) {
        this.f8709b = i3;
    }

    @Override // androidx.compose.foundation.layout.i0
    public final float a(float f10, float f11) {
        switch (this.f8709b) {
            case 0:
                return -f11;
            case 1:
                return f10;
            case 2:
                return -f10;
            default:
                return f11;
        }
    }

    @Override // androidx.compose.foundation.layout.i0
    public final Insets b(Insets insets, int i3) {
        switch (this.f8709b) {
            case 0:
                return Insets.of(insets.left, insets.top, insets.right, i3);
            case 1:
                return Insets.of(i3, insets.top, insets.right, insets.bottom);
            case 2:
                return Insets.of(insets.left, insets.top, i3, insets.bottom);
            default:
                return Insets.of(insets.left, i3, insets.right, insets.bottom);
        }
    }

    @Override // androidx.compose.foundation.layout.i0
    public final int c(Insets insets) {
        switch (this.f8709b) {
            case 0:
                return insets.bottom;
            case 1:
                return insets.left;
            case 2:
                return insets.right;
            default:
                return insets.top;
        }
    }

    @Override // androidx.compose.foundation.layout.i0
    public final long d(float f10, long j) {
        switch (this.f8709b) {
            case 0:
                return J.c.a(CropImageView.DEFAULT_ASPECT_RATIO, T.o.c(j) + f10);
            case 1:
                return J.c.a(T.o.b(j) - f10, CropImageView.DEFAULT_ASPECT_RATIO);
            case 2:
                return J.c.a(T.o.b(j) + f10, CropImageView.DEFAULT_ASPECT_RATIO);
            default:
                return J.c.a(CropImageView.DEFAULT_ASPECT_RATIO, T.o.c(j) - f10);
        }
    }

    @Override // androidx.compose.foundation.layout.i0
    public final long e(long j) {
        switch (this.f8709b) {
            case 0:
                return p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, F.c.e(j));
            case 1:
                return p000a.a.b(F.c.d(j), CropImageView.DEFAULT_ASPECT_RATIO);
            case 2:
                return p000a.a.b(F.c.d(j), CropImageView.DEFAULT_ASPECT_RATIO);
            default:
                return p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, F.c.e(j));
        }
    }
}
