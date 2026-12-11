package I1;

import android.graphics.Color;
import android.graphics.Matrix;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2563b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f2565e = null;

    public b(b bVar) {
        this.f2562a = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f2563b = CropImageView.DEFAULT_ASPECT_RATIO;
        this.c = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f2564d = 0;
        this.f2562a = bVar.f2562a;
        this.f2563b = bVar.f2563b;
        this.c = bVar.c;
        this.f2564d = bVar.f2564d;
    }

    public final void a(int i3, F1.j jVar) {
        int iAlpha = Color.alpha(this.f2564d);
        int iC = h.c(i3);
        Matrix matrix = l.f2607a;
        int i10 = (int) ((((iAlpha / 255.0f) * iC) / 255.0f) * 255.0f);
        if (i10 <= 0) {
            jVar.clearShadowLayer();
        } else {
            jVar.setShadowLayer(Math.max(this.f2562a, Float.MIN_VALUE), this.f2563b, this.c, Color.argb(i10, Color.red(this.f2564d), Color.green(this.f2564d), Color.blue(this.f2564d)));
        }
    }

    public final void b(int i3) {
        this.f2564d = Color.argb(Math.round((h.c(i3) * Color.alpha(this.f2564d)) / 255.0f), Color.red(this.f2564d), Color.green(this.f2564d), Color.blue(this.f2564d));
    }

    public final void c(Matrix matrix) {
        if (this.f2565e == null) {
            this.f2565e = new float[2];
        }
        float[] fArr = this.f2565e;
        fArr[0] = this.f2563b;
        fArr[1] = this.c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f2565e;
        this.f2563b = fArr2[0];
        this.c = fArr2[1];
        this.f2562a = matrix.mapRadius(this.f2562a);
    }
}
