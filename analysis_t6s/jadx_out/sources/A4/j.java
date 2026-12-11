package A4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f78A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f79B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f80C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f81D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public StaticLayout f82E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public StaticLayout f83F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f84G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f85H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f86I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Rect f87J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f88a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f89b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f90d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f91e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextPaint f92f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f93g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f94h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f95i;
    public Layout.Alignment j;
    public Bitmap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f96l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f97m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f98n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f99o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f100p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f101q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f102r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f103s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f104t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f105u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f106v;
    public int w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f107y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f108z;

    public j(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f91e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f90d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f88a = fRound;
        this.f89b = fRound;
        this.c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f92f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f93g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f94h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    public final void a(Canvas canvas, boolean z10) {
        Canvas canvas2;
        if (!z10) {
            this.f87J.getClass();
            this.k.getClass();
            canvas.drawBitmap(this.k, (Rect) null, this.f87J, this.f94h);
            return;
        }
        StaticLayout staticLayout = this.f82E;
        StaticLayout staticLayout2 = this.f83F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f84G, this.f85H);
        if (Color.alpha(this.f105u) > 0) {
            int i3 = this.f105u;
            Paint paint = this.f93g;
            paint.setColor(i3);
            canvas2 = canvas;
            canvas2.drawRect(-this.f86I, CropImageView.DEFAULT_ASPECT_RATIO, staticLayout.getWidth() + this.f86I, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        int i10 = this.w;
        TextPaint textPaint = this.f92f;
        if (i10 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f88a);
            textPaint.setColor(this.f106v);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else {
            float f10 = this.f89b;
            if (i10 == 2) {
                float f11 = this.c;
                textPaint.setShadowLayer(f10, f11, f11, this.f106v);
            } else if (i10 == 3 || i10 == 4) {
                boolean z11 = i10 == 3;
                int i11 = z11 ? -1 : this.f106v;
                int i12 = z11 ? this.f106v : -1;
                float f12 = f10 / 2.0f;
                textPaint.setColor(this.f103s);
                textPaint.setStyle(Paint.Style.FILL);
                float f13 = -f12;
                textPaint.setShadowLayer(f10, f13, f13, i11);
                staticLayout2.draw(canvas2);
                textPaint.setShadowLayer(f10, f12, f12, i12);
            }
        }
        textPaint.setColor(this.f103s);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
        canvas2.restoreToCount(iSave);
    }
}
