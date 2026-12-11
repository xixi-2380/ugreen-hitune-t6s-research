package p031c5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import com.yalantis.ucrop.view.CropImageView;
import p018b5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends t {
    public final q c;

    public o(q qVar) {
        this.c = qVar;
    }

    @Override // p031c5.t
    public final void a(Matrix matrix, a aVar, int i3, Canvas canvas) {
        q qVar = this.c;
        float f10 = qVar.f14134f;
        float f11 = qVar.f14135g;
        RectF rectF = new RectF(qVar.f14131b, qVar.c, qVar.f14132d, qVar.f14133e);
        Paint paint = aVar.f13876b;
        boolean z10 = f11 < CropImageView.DEFAULT_ASPECT_RATIO;
        Path path = aVar.f13880g;
        int[] iArr = a.k;
        if (z10) {
            iArr[0] = 0;
            iArr[1] = aVar.f13879f;
            iArr[2] = aVar.f13878e;
            iArr[3] = aVar.f13877d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f10, f11);
            path.close();
            float f12 = -i3;
            rectF.inset(f12, f12);
            iArr[0] = 0;
            iArr[1] = aVar.f13877d;
            iArr[2] = aVar.f13878e;
            iArr[3] = aVar.f13879f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0) {
            return;
        }
        float f13 = 1.0f - (i3 / fWidth);
        float[] fArr = a.f13874l;
        fArr[1] = f13;
        fArr[2] = ((1.0f - f13) / 2.0f) + f13;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f13881h);
        }
        canvas.drawArc(rectF, f10, f11, true, paint);
        canvas.restore();
    }
}
