package d5;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.ugreen.unisdk.h6magic.custom.ota.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SideSheetBehavior f30015e;

    public /* synthetic */ a(SideSheetBehavior sideSheetBehavior, int i3) {
        this.f30014d = i3;
        this.f30015e = sideSheetBehavior;
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int B() {
        switch (this.f30014d) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f30015e;
                return Math.max(0, sideSheetBehavior.f21347n + sideSheetBehavior.f21348o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f30015e;
                return Math.max(0, (sideSheetBehavior2.f21346m - sideSheetBehavior2.f21345l) - sideSheetBehavior2.f21348o);
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int D() {
        switch (this.f30014d) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f30015e;
                return (-sideSheetBehavior.f21345l) - sideSheetBehavior.f21348o;
            default:
                return this.f30015e.f21346m;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int E() {
        switch (this.f30014d) {
            case 0:
                return this.f30015e.f21348o;
            default:
                return this.f30015e.f21346m;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int F() {
        switch (this.f30014d) {
            case 0:
                return -this.f30015e.f21345l;
            default:
                return B();
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int G(View view) {
        switch (this.f30014d) {
            case 0:
                return view.getRight() + this.f30015e.f21348o;
            default:
                return view.getLeft() - this.f30015e.f21348o;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int H(CoordinatorLayout coordinatorLayout) {
        switch (this.f30014d) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int J() {
        switch (this.f30014d) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final boolean M(float f10) {
        switch (this.f30014d) {
            case 0:
                return f10 > CropImageView.DEFAULT_ASPECT_RATIO;
            default:
                return f10 < CropImageView.DEFAULT_ASPECT_RATIO;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final boolean Q(View view) {
        switch (this.f30014d) {
            case 0:
                return view.getRight() < (B() - D()) / 2;
            default:
                return view.getLeft() > (B() + this.f30015e.f21346m) / 2;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final boolean R(float f10, float f11) {
        switch (this.f30014d) {
            case 0:
                return Math.abs(f10) > Math.abs(f11) && Math.abs(f10) > ((float) 500);
            default:
                return Math.abs(f10) > Math.abs(f11) && Math.abs(f10) > ((float) 500);
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final boolean a0(View view, float f10) {
        switch (this.f30014d) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.f30015e;
                float fAbs = Math.abs((f10 * sideSheetBehavior.k) + left);
                sideSheetBehavior.getClass();
                return fAbs > 0.5f;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.f30015e;
                float fAbs2 = Math.abs((f10 * sideSheetBehavior2.k) + right);
                sideSheetBehavior2.getClass();
                return fAbs2 > 0.5f;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final void f0(ViewGroup.MarginLayoutParams marginLayoutParams, int i3) {
        switch (this.f30014d) {
            case 0:
                marginLayoutParams.leftMargin = i3;
                break;
            default:
                marginLayoutParams.rightMargin = i3;
                break;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final void g0(ViewGroup.MarginLayoutParams marginLayoutParams, int i3, int i10) {
        switch (this.f30014d) {
            case 0:
                if (i3 <= this.f30015e.f21346m) {
                    marginLayoutParams.leftMargin = i10;
                }
                break;
            default:
                int i11 = this.f30015e.f21346m;
                if (i3 <= i11) {
                    marginLayoutParams.rightMargin = i11 - i3;
                }
                break;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int h(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f30014d) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final float i(int i3) {
        switch (this.f30014d) {
            case 0:
                float fD = D();
                return (i3 - fD) / (B() - fD);
            default:
                float f10 = this.f30015e.f21346m;
                return (f10 - i3) / (f10 - B());
        }
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final int w(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f30014d) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }
}
