package p031c5;

import G1.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.yalantis.ucrop.view.CropImageView;
import java.util.BitSet;
import java.util.Objects;
import p018b5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class g extends Drawable implements u {
    public static final Paint x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f14079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t[] f14080b;
    public final t[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f14081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f14083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f14084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f14085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f14086i;
    public final RectF j;
    public final Region k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f14087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f14088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f14089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f14090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a f14091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f14092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m f14093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f14094s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuffColorFilter f14095t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f14096u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f14097v;
    public final boolean w;

    static {
        Paint paint = new Paint(1);
        x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public final void b(Path path, RectF rectF) {
        f fVar = this.f14079a;
        this.f14093r.a(fVar.f14066a, fVar.f14073i, rectF, this.f14092q, path);
        if (this.f14079a.f14072h != 1.0f) {
            Matrix matrix = this.f14083f;
            matrix.reset();
            float f10 = this.f14079a.f14072h;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f14097v, true);
    }

    public final int c(int i3) {
        f fVar = this.f14079a;
        float f10 = fVar.f14075m + CropImageView.DEFAULT_ASPECT_RATIO + fVar.f14074l;
        U4.a aVar = fVar.f14067b;
        return (aVar != null && aVar.f5208a && p093h0.b.i(i3, 255) == aVar.f5210d) ? aVar.a(f10, i3) : i3;
    }

    public final void d(Canvas canvas) {
        if (this.f14081d.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i3 = this.f14079a.f14077o;
        Path path = this.f14084g;
        a aVar = this.f14091p;
        if (i3 != 0) {
            canvas.drawPath(path, aVar.f13875a);
        }
        for (int i10 = 0; i10 < 4; i10++) {
            t tVar = this.f14080b[i10];
            int i11 = this.f14079a.f14076n;
            Matrix matrix = t.f14138b;
            tVar.a(matrix, aVar, i11, canvas);
            this.c[i10].a(matrix, aVar, this.f14079a.f14076n, canvas);
        }
        if (this.w) {
            double d10 = 0;
            int iSin = (int) (Math.sin(Math.toRadians(d10)) * ((double) this.f14079a.f14077o));
            int iCos = (int) (Math.cos(Math.toRadians(d10)) * ((double) this.f14079a.f14077o));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, x);
            canvas.translate(iSin, iCos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        PorterDuffColorFilter porterDuffColorFilter = this.f14094s;
        Paint paint = this.f14089n;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i3 = this.f14079a.k;
        paint.setAlpha(((i3 + (i3 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f14095t;
        Paint paint2 = this.f14090o;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.f14079a.j);
        int alpha2 = paint2.getAlpha();
        int i10 = this.f14079a.k;
        paint2.setAlpha(((i10 + (i10 >>> 7)) * alpha2) >>> 8);
        boolean z10 = this.f14082e;
        Path path = this.f14084g;
        if (z10) {
            boolean zH = h();
            float strokeWidth = CropImageView.DEFAULT_ASPECT_RATIO;
            float f10 = -(zH ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            k kVar = this.f14079a.f14066a;
            j jVarE = kVar.e();
            c bVar = kVar.f14111e;
            if (!(bVar instanceof h)) {
                bVar = new b(f10, bVar);
            }
            jVarE.f14102e = bVar;
            c bVar2 = kVar.f14112f;
            if (!(bVar2 instanceof h)) {
                bVar2 = new b(f10, bVar2);
            }
            jVarE.f14103f = bVar2;
            c bVar3 = kVar.f14114h;
            if (!(bVar3 instanceof h)) {
                bVar3 = new b(f10, bVar3);
            }
            jVarE.f14105h = bVar3;
            c bVar4 = kVar.f14113g;
            if (!(bVar4 instanceof h)) {
                bVar4 = new b(f10, bVar4);
            }
            jVarE.f14104g = bVar4;
            k kVarA = jVarE.a();
            this.f14088m = kVarA;
            float f11 = this.f14079a.f14073i;
            RectF rectFG = g();
            RectF rectF = this.j;
            rectF.set(rectFG);
            if (h()) {
                strokeWidth = paint2.getStrokeWidth() / 2.0f;
            }
            rectF.inset(strokeWidth, strokeWidth);
            this.f14093r.a(kVarA, f11, rectF, null, this.f14085h);
            b(path, g());
            this.f14082e = false;
        }
        f fVar = this.f14079a;
        fVar.getClass();
        if (fVar.f14076n > 0) {
            int i11 = Build.VERSION.SDK_INT;
            if (!this.f14079a.f14066a.d(g()) && !path.isConvex() && i11 < 29) {
                canvas.save();
                double d10 = 0;
                canvas.translate((int) (Math.sin(Math.toRadians(d10)) * ((double) this.f14079a.f14077o)), (int) (Math.cos(Math.toRadians(d10)) * ((double) this.f14079a.f14077o)));
                if (this.w) {
                    RectF rectF2 = this.f14097v;
                    int iWidth = (int) (rectF2.width() - getBounds().width());
                    int iHeight = (int) (rectF2.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f14079a.f14076n * 2) + ((int) rectF2.width()) + iWidth, (this.f14079a.f14076n * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f12 = (getBounds().left - this.f14079a.f14076n) - iWidth;
                    float f13 = (getBounds().top - this.f14079a.f14076n) - iHeight;
                    canvas2.translate(-f12, -f13);
                    d(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f12, f13, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    d(canvas);
                    canvas.restore();
                }
            }
        }
        f fVar2 = this.f14079a;
        Paint.Style style = fVar2.f14078p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, fVar2.f14066a, g());
        }
        if (h()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.f14112f.a(rectF) * this.f14079a.f14073i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(Canvas canvas) {
        k kVar = this.f14088m;
        RectF rectFG = g();
        RectF rectF = this.j;
        rectF.set(rectFG);
        boolean zH = h();
        Paint paint = this.f14090o;
        float strokeWidth = zH ? paint.getStrokeWidth() / 2.0f : CropImageView.DEFAULT_ASPECT_RATIO;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, this.f14085h, kVar, rectF);
    }

    public final RectF g() {
        Rect bounds = getBounds();
        RectF rectF = this.f14086i;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f14079a.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f14079a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f14079a.getClass();
        if (this.f14079a.f14066a.d(g())) {
            outline.setRoundRect(getBounds(), this.f14079a.f14066a.f14111e.a(g()) * this.f14079a.f14073i);
            return;
        }
        RectF rectFG = g();
        Path path = this.f14084g;
        b(path, rectFG);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            T4.b.a(outline, path);
            return;
        }
        if (i3 >= 29) {
            try {
                T4.a.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            T4.a.a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f14079a.f14071g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.k;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.f14084g;
        b(path, rectFG);
        Region region2 = this.f14087l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean h() {
        Paint.Style style = this.f14079a.f14078p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f14090o.getStrokeWidth() > CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final void i(Context context) {
        this.f14079a.f14067b = new U4.a(context);
        n();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f14082e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f14079a.f14069e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f14079a.getClass();
        ColorStateList colorStateList2 = this.f14079a.f14068d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f14079a.c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final void j(float f10) {
        f fVar = this.f14079a;
        if (fVar.f14075m != f10) {
            fVar.f14075m = f10;
            n();
        }
    }

    public final void k(ColorStateList colorStateList) {
        f fVar = this.f14079a;
        if (fVar.c != colorStateList) {
            fVar.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean l(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f14079a.c == null || color2 == (colorForState2 = this.f14079a.c.getColorForState(iArr, (color2 = (paint2 = this.f14089n).getColor())))) {
            z10 = false;
        } else {
            paint2.setColor(colorForState2);
            z10 = true;
        }
        if (this.f14079a.f14068d == null || color == (colorForState = this.f14079a.f14068d.getColorForState(iArr, (color = (paint = this.f14090o).getColor())))) {
            return z10;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean m() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f14094s;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f14095t;
        f fVar = this.f14079a;
        ColorStateList colorStateList = fVar.f14069e;
        PorterDuff.Mode mode = fVar.f14070f;
        if (colorStateList == null || mode == null) {
            int color = this.f14089n.getColor();
            int iC = c(color);
            this.f14096u = iC;
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iC2 = c(colorStateList.getColorForState(getState(), 0));
            this.f14096u = iC2;
            porterDuffColorFilter = new PorterDuffColorFilter(iC2, mode);
        }
        this.f14094s = porterDuffColorFilter;
        this.f14079a.getClass();
        this.f14095t = null;
        this.f14079a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f14094s) && Objects.equals(porterDuffColorFilter3, this.f14095t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f14079a = new f(this.f14079a);
        return this;
    }

    public final void n() {
        f fVar = this.f14079a;
        float f10 = fVar.f14075m + CropImageView.DEFAULT_ASPECT_RATIO;
        fVar.f14076n = (int) Math.ceil(0.75f * f10);
        this.f14079a.f14077o = (int) Math.ceil(f10 * 0.25f);
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f14082e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.h
    public boolean onStateChange(int[] iArr) {
        boolean z10 = l(iArr) || m();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        f fVar = this.f14079a;
        if (fVar.k != i3) {
            fVar.k = i3;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f14079a.getClass();
        super.invalidateSelf();
    }

    @Override // p031c5.u
    public final void setShapeAppearanceModel(k kVar) {
        this.f14079a.f14066a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i3) {
        setTintList(ColorStateList.valueOf(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f14079a.f14069e = colorStateList;
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f14079a;
        if (fVar.f14070f != mode) {
            fVar.f14070f = mode;
            m();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i3, int i10) {
        this(k.b(context, attributeSet, i3, i10).a());
    }

    public g(k kVar) {
        this(new f(kVar));
    }

    public g(f fVar) {
        m mVar;
        this.f14080b = new t[4];
        this.c = new t[4];
        this.f14081d = new BitSet(8);
        this.f14083f = new Matrix();
        this.f14084g = new Path();
        this.f14085h = new Path();
        this.f14086i = new RectF();
        this.j = new RectF();
        this.k = new Region();
        this.f14087l = new Region();
        Paint paint = new Paint(1);
        this.f14089n = paint;
        Paint paint2 = new Paint(1);
        this.f14090o = paint2;
        this.f14091p = new a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mVar = l.f14117a;
        } else {
            mVar = new m();
        }
        this.f14093r = mVar;
        this.f14097v = new RectF();
        this.w = true;
        this.f14079a = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m();
        l(getState());
        this.f14092q = new b(this, 21);
    }
}
