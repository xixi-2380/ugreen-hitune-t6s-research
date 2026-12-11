package W4;

import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f5568i;

    public i(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f5566g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f5567h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f5568i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void a(float f10, int i3, boolean z10) {
        float interpolation = this.f5552a.getInterpolation(f10);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        View view = this.f5553b;
        boolean z11 = (Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 3) == 3;
        boolean z12 = z10 == z11;
        int width = view.getWidth();
        int height = view.getHeight();
        float f11 = width;
        if (f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
            float f12 = height;
            if (f12 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                return;
            }
            float f13 = this.f5566g / f11;
            float f14 = this.f5567h / f11;
            float f15 = this.f5568i / f12;
            if (z11) {
                f11 = 0.0f;
            }
            view.setPivotX(f11);
            if (!z12) {
                f14 = -f13;
            }
            float fA = G4.a.a(CropImageView.DEFAULT_ASPECT_RATIO, f14, interpolation);
            float f16 = fA + 1.0f;
            view.setScaleX(f16);
            float fA2 = 1.0f - G4.a.a(CropImageView.DEFAULT_ASPECT_RATIO, f15, interpolation);
            view.setScaleY(fA2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    childAt.setPivotX(z11 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f17 = z12 ? 1.0f - fA : 1.0f;
                    float f18 = fA2 != CropImageView.DEFAULT_ASPECT_RATIO ? (f16 / fA2) * f17 : 1.0f;
                    childAt.setScaleX(f17);
                    childAt.setScaleY(f18);
                }
            }
        }
    }
}
