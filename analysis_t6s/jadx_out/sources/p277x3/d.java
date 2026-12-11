package p277x3;

import H4.f;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f38387a = new f(this, 5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f38388b;
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f38389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f38390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f38391f;

    public d() {
        Paint paint = new Paint();
        this.f38388b = paint;
        this.c = new Rect();
        this.f38389d = new Matrix();
        paint.setAntiAlias(true);
    }

    public final void a() {
        c cVar;
        ValueAnimator valueAnimator = this.f38390e;
        if (valueAnimator == null || valueAnimator.isStarted() || (cVar = this.f38391f) == null || !cVar.f38381o || getCallback() == null) {
            return;
        }
        this.f38390e.start();
    }

    public final void b() {
        c cVar;
        Shader radialGradient;
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (cVar = this.f38391f) == null) {
            return;
        }
        int iRound = cVar.f38375g;
        if (iRound <= 0) {
            iRound = Math.round(cVar.f38377i * iWidth);
        }
        c cVar2 = this.f38391f;
        int iRound2 = cVar2.f38376h;
        if (iRound2 <= 0) {
            iRound2 = Math.round(cVar2.j * iHeight);
        }
        c cVar3 = this.f38391f;
        boolean z10 = true;
        if (cVar3.f38374f != 1) {
            int i3 = cVar3.c;
            if (i3 != 1 && i3 != 3) {
                z10 = false;
            }
            if (z10) {
                iRound = 0;
            }
            if (!z10) {
                iRound2 = 0;
            }
            c cVar4 = this.f38391f;
            radialGradient = new LinearGradient(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, iRound, iRound2, cVar4.f38371b, cVar4.f38370a, Shader.TileMode.CLAMP);
        } else {
            float fMax = (float) (((double) Math.max(iRound, iRound2)) / Math.sqrt(2.0d));
            c cVar5 = this.f38391f;
            radialGradient = new RadialGradient(iRound / 2.0f, iRound2 / 2.0f, fMax, cVar5.f38371b, cVar5.f38370a, Shader.TileMode.CLAMP);
        }
        this.f38388b.setShader(radialGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float fA;
        float fA2;
        if (this.f38391f != null) {
            Paint paint = this.f38388b;
            if (paint.getShader() == null) {
                return;
            }
            float fTan = (float) Math.tan(Math.toRadians(this.f38391f.f38379m));
            Rect rect = this.c;
            float fWidth = (rect.width() * fTan) + rect.height();
            float fHeight = (fTan * rect.height()) + rect.width();
            ValueAnimator valueAnimator = this.f38390e;
            float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
            int i3 = this.f38391f.c;
            if (i3 != 1) {
                if (i3 == 2) {
                    fA2 = d1.a(-fHeight, fHeight, animatedFraction, fHeight);
                } else if (i3 != 3) {
                    float f11 = -fHeight;
                    fA2 = d1.a(fHeight, f11, animatedFraction, f11);
                } else {
                    fA = d1.a(-fWidth, fWidth, animatedFraction, fWidth);
                }
                f10 = fA2;
                fA = 0.0f;
            } else {
                float f12 = -fWidth;
                fA = d1.a(fWidth, f12, animatedFraction, f12);
            }
            Matrix matrix = this.f38389d;
            matrix.reset();
            matrix.setRotate(this.f38391f.f38379m, rect.width() / 2.0f, rect.height() / 2.0f);
            matrix.postTranslate(f10, fA);
            paint.getShader().setLocalMatrix(matrix);
            canvas.drawRect(rect, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        c cVar = this.f38391f;
        if (cVar != null) {
            return (cVar.f38380n || cVar.f38382p) ? -3 : -1;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.c.set(0, 0, rect.width(), rect.height());
        b();
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
