package p031c5;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.yalantis.ucrop.view.CropImageView;
import p018b5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends t {
    public final r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f14128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f14129e;

    public p(r rVar, float f10, float f11) {
        this.c = rVar;
        this.f14128d = f10;
        this.f14129e = f11;
    }

    @Override // p031c5.t
    public final void a(Matrix matrix, a aVar, int i3, Canvas canvas) {
        r rVar = this.c;
        float f10 = rVar.c;
        float f11 = this.f14129e;
        float f12 = rVar.f14136b;
        float f13 = this.f14128d;
        RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (float) Math.hypot(f10 - f11, f12 - f13), CropImageView.DEFAULT_ASPECT_RATIO);
        Matrix matrix2 = this.f14139a;
        matrix2.set(matrix);
        matrix2.preTranslate(f13, f11);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i3;
        rectF.offset(CropImageView.DEFAULT_ASPECT_RATIO, -i3);
        int i10 = aVar.f13879f;
        int[] iArr = a.f13873i;
        iArr[0] = i10;
        iArr[1] = aVar.f13878e;
        iArr[2] = aVar.f13877d;
        Paint paint = aVar.c;
        float f14 = rectF.left;
        paint.setShader(new LinearGradient(f14, rectF.top, f14, rectF.bottom, iArr, a.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        r rVar = this.c;
        return (float) Math.toDegrees(Math.atan((rVar.c - this.f14129e) / (rVar.f14136b - this.f14128d)));
    }
}
