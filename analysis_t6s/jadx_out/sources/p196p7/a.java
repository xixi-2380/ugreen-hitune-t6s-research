package p196p7;

import Z0.g;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends g {
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f37127e;

    public a() {
        super(1);
        this.c = 0;
        this.f37126d = 0;
        this.f37127e = new Path();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int i3 = this.c;
        Path path = this.f37127e;
        if (i3 != iWidth || this.f37126d != iHeight) {
            path.reset();
            float f10 = (iWidth * 30) / 225;
            float f11 = f10 * 0.70710677f;
            float f12 = f10 / 0.70710677f;
            float f13 = iWidth;
            float f14 = f13 / 2.0f;
            float f15 = iHeight;
            path.moveTo(f14, f15);
            float f16 = f15 / 2.0f;
            path.lineTo(CropImageView.DEFAULT_ASPECT_RATIO, f16);
            float f17 = f16 - f11;
            path.lineTo(f11, f17);
            float f18 = f10 / 2.0f;
            float f19 = f14 - f18;
            float f20 = (f15 - f12) - f18;
            path.lineTo(f19, f20);
            path.lineTo(f19, CropImageView.DEFAULT_ASPECT_RATIO);
            float f21 = f14 + f18;
            path.lineTo(f21, CropImageView.DEFAULT_ASPECT_RATIO);
            path.lineTo(f21, f20);
            path.lineTo(f13 - f11, f17);
            path.lineTo(f13, f16);
            path.close();
            this.c = iWidth;
            this.f37126d = iHeight;
        }
        canvas.drawPath(path, (Paint) this.f6399b);
    }
}
