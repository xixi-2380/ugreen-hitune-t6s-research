package O4;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.U;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3885a = 1;

    public /* synthetic */ b(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.U
    public int calculateDxToMakeVisible(View view, int i3) {
        switch (this.f3885a) {
            case 0:
                return 0;
            default:
                return super.calculateDxToMakeVisible(view, i3);
        }
    }

    @Override // androidx.recyclerview.widget.U
    public int calculateDyToMakeVisible(View view, int i3) {
        switch (this.f3885a) {
            case 0:
                return 0;
            default:
                return super.calculateDyToMakeVisible(view, i3);
        }
    }

    @Override // androidx.recyclerview.widget.U
    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        switch (this.f3885a) {
            case 1:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.calculateSpeedPerPixel(displayMetrics);
        }
    }

    @Override // androidx.recyclerview.widget.H0
    public PointF computeScrollVectorForPosition(int i3) {
        switch (this.f3885a) {
            case 0:
                return null;
            default:
                return super.computeScrollVectorForPosition(i3);
        }
    }

    public b(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
    }
}
