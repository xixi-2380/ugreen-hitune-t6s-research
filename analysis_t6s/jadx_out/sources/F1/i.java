package F1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.yalantis.ucrop.view.CropImageView;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final RectF f1640D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final j f1641E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final float[] f1642F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Path f1643G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final f f1644H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public q f1645I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public q f1646J;

    public i(w wVar, f fVar) {
        super(wVar, fVar);
        this.f1640D = new RectF();
        j jVar = new j();
        this.f1641E = jVar;
        this.f1642F = new float[8];
        this.f1643G = new Path();
        this.f1644H = fVar;
        jVar.setAlpha(0);
        jVar.setStyle(Paint.Style.FILL);
        jVar.setColor(fVar.f1625l);
    }

    @Override // F1.b, C1.f
    public final void d(A3.a aVar, Object obj) {
        super.d(aVar, obj);
        if (obj == z.f14726I) {
            this.f1645I = new q(aVar, null);
        } else if (obj == 1) {
            this.f1646J = new q(aVar, null);
        }
    }

    @Override // F1.b, p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        f fVar = this.f1644H;
        float f10 = fVar.j;
        float f11 = fVar.k;
        RectF rectF2 = this.f1640D;
        rectF2.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f10, f11);
        this.f1585n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // F1.b
    public final void j(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        f fVar = this.f1644H;
        int iAlpha = Color.alpha(fVar.f1625l);
        if (iAlpha == 0) {
            return;
        }
        q qVar = this.f1646J;
        Integer num = qVar == null ? null : (Integer) qVar.f();
        j jVar = this.f1641E;
        if (num != null) {
            jVar.setColor(num.intValue());
        } else {
            jVar.setColor(fVar.f1625l);
        }
        p298z1.d dVar = this.w.f39478p;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (dVar == null ? 100 : ((Integer) dVar.f()).intValue())) / 100.0f) * (i3 / 255.0f) * 255.0f);
        jVar.setAlpha(iIntValue);
        if (bVar == null || Color.alpha(bVar.f2564d) <= 0) {
            jVar.clearShadowLayer();
        } else {
            jVar.setShadowLayer(Math.max(bVar.f2562a, Float.MIN_VALUE), bVar.f2563b, bVar.c, bVar.f2564d);
        }
        q qVar2 = this.f1645I;
        if (qVar2 != null) {
            jVar.setColorFilter((ColorFilter) qVar2.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f1642F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f10 = fVar.j;
            fArr[2] = f10;
            fArr[3] = 0.0f;
            fArr[4] = f10;
            float f11 = fVar.k;
            fArr[5] = f11;
            fArr[6] = 0.0f;
            fArr[7] = f11;
            matrix.mapPoints(fArr);
            Path path = this.f1643G;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, jVar);
        }
    }
}
