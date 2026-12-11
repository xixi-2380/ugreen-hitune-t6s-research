package androidx.compose.foundation;

import android.content.Context;
import android.widget.EdgeEffect;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L extends EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8360b;

    public L(Context context) {
        super(context);
        this.f8359a = p095h3.d.i(context).f4781a * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i3) {
        this.f8360b = CropImageView.DEFAULT_ASPECT_RATIO;
        super.onAbsorb(i3);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f10, float f11) {
        this.f8360b = CropImageView.DEFAULT_ASPECT_RATIO;
        super.onPull(f10, f11);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f8360b = CropImageView.DEFAULT_ASPECT_RATIO;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f10) {
        this.f8360b = CropImageView.DEFAULT_ASPECT_RATIO;
        super.onPull(f10);
    }
}
