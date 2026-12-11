package Z;

import Q4.d;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import com.google.android.material.chip.Chip;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f6377b;

    public /* synthetic */ a(int i3, View view) {
        this.f6376a = i3;
        this.f6377b = view;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f6376a) {
            case 0:
                ImageFilterView imageFilterView = (ImageFilterView) this.f6377b;
                int width = imageFilterView.getWidth();
                int height = imageFilterView.getHeight();
                outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * imageFilterView.f12618f) / 2.0f);
                break;
            case 1:
                ImageFilterView imageFilterView2 = (ImageFilterView) this.f6377b;
                outline.setRoundRect(0, 0, imageFilterView2.getWidth(), imageFilterView2.getHeight(), imageFilterView2.f12619g);
                break;
            default:
                d dVar = ((Chip) this.f6377b).f21136e;
                if (dVar == null) {
                    outline.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                } else {
                    dVar.getOutline(outline);
                }
                break;
        }
    }
}
