package Q4;

import Z4.e;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.h;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p031c5.f;
import p031c5.g;
import p031c5.j;
import p031c5.k;
import p031c5.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends g implements Drawable.Callback, h {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final int[] f4208I1 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public static final ShapeDrawable f4209J1 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f4210A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f4211B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f4212C;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public boolean f4213C1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float f4214D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ColorStateList f4215E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public CharSequence f4216F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f4217G;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public int f4218G1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Drawable f4219H;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public boolean f4220H1;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public ColorStateList f4221I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f4222J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f4223K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f4224L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Drawable f4225M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public RippleDrawable f4226N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public ColorStateList f4227O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f4228P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public SpannableStringBuilder f4229Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f4230R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f4231S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Drawable f4232T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ColorStateList f4233U;
    public G4.b V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public G4.b f4234W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f4235X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f4236Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f4237Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f4238a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f4239b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public PorterDuffColorFilter f4240b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f4241c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f4242d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f4243e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Context f4244f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Paint f4245g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Paint.FontMetrics f4246h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final RectF f4247i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ColorStateList f4248i1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final PointF f4249j0;
    public final Path k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public PorterDuff.Mode f4250k1;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final K3.b f4251l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f4252m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f4253n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f4254o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f4255p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public int[] f4256p1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f4257q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f4258r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f4259s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f4260t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4261u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorFilter f4262v0;
    public ColorStateList v1;
    public WeakReference x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f4263y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public TextUtils.TruncateAt f4264y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f4265z;

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action);
        this.f4211B = -1.0f;
        this.f4245g0 = new Paint(1);
        this.f4246h0 = new Paint.FontMetrics();
        this.f4247i0 = new RectF();
        this.f4249j0 = new PointF();
        this.k0 = new Path();
        this.f4261u0 = 255;
        this.f4250k1 = PorterDuff.Mode.SRC_IN;
        this.x1 = new WeakReference(null);
        i(context);
        this.f4244f0 = context;
        K3.b bVar = new K3.b(this);
        this.f4251l0 = bVar;
        this.f4216F = "";
        ((TextPaint) bVar.f3056d).density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f4208I1;
        setState(iArr);
        if (!Arrays.equals(this.f4256p1, iArr)) {
            this.f4256p1 = iArr;
            if (T()) {
                w(getState(), iArr);
            }
        }
        this.f4213C1 = true;
        int[] iArr2 = p004a5.a.f7348a;
        f4209J1.setTint(-1);
    }

    public static void U(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean t(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean u(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(boolean z10) {
        if (this.f4231S != z10) {
            boolean zR = R();
            this.f4231S = z10;
            boolean zR2 = R();
            if (zR != zR2) {
                if (zR2) {
                    o(this.f4232T);
                } else {
                    U(this.f4232T);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void B(float f10) {
        if (this.f4211B != f10) {
            this.f4211B = f10;
            j jVarE = this.f14079a.f14066a.e();
            jVarE.f14102e = new p031c5.a(f10);
            jVarE.f14103f = new p031c5.a(f10);
            jVarE.f14104g = new p031c5.a(f10);
            jVarE.f14105h = new p031c5.a(f10);
            setShapeAppearanceModel(jVarE.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void C(Drawable drawable) {
        ?? r3;
        Object obj = this.f4219H;
        if (obj == null) {
            r3 = 0;
        } else if (obj instanceof p108i0.a) {
            r3 = obj;
            r3 = 0;
        }
        if (r3 != drawable) {
            float fQ = q();
            this.f4219H = drawable != null ? drawable.mutate() : null;
            float fQ2 = q();
            U(r3);
            if (S()) {
                o(this.f4219H);
            }
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void D(float f10) {
        if (this.f4222J != f10) {
            float fQ = q();
            this.f4222J = f10;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void E(ColorStateList colorStateList) {
        this.f4223K = true;
        if (this.f4221I != colorStateList) {
            this.f4221I = colorStateList;
            if (S()) {
                this.f4219H.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void F(boolean z10) {
        if (this.f4217G != z10) {
            boolean zS = S();
            this.f4217G = z10;
            boolean zS2 = S();
            if (zS != zS2) {
                if (zS2) {
                    o(this.f4219H);
                } else {
                    U(this.f4219H);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        if (this.f4212C != colorStateList) {
            this.f4212C = colorStateList;
            if (this.f4220H1) {
                f fVar = this.f14079a;
                if (fVar.f14068d != colorStateList) {
                    fVar.f14068d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void H(float f10) {
        if (this.f4214D != f10) {
            this.f4214D = f10;
            this.f4245g0.setStrokeWidth(f10);
            if (this.f4220H1) {
                this.f14079a.j = f10;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void I(Drawable drawable) {
        ?? r3;
        Object obj = this.f4225M;
        if (obj == null) {
            r3 = 0;
        } else if (obj instanceof p108i0.a) {
            r3 = obj;
            r3 = 0;
        }
        if (r3 != drawable) {
            float fR = r();
            this.f4225M = drawable != null ? drawable.mutate() : null;
            int[] iArr = p004a5.a.f7348a;
            this.f4226N = new RippleDrawable(p004a5.a.c(this.f4215E), this.f4225M, f4209J1);
            float fR2 = r();
            U(r3);
            if (T()) {
                o(this.f4225M);
            }
            invalidateSelf();
            if (fR != fR2) {
                v();
            }
        }
    }

    public final void J(float f10) {
        if (this.f4242d0 != f10) {
            this.f4242d0 = f10;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void K(float f10) {
        if (this.f4228P != f10) {
            this.f4228P = f10;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void L(float f10) {
        if (this.f4241c0 != f10) {
            this.f4241c0 = f10;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.f4227O != colorStateList) {
            this.f4227O = colorStateList;
            if (T()) {
                this.f4225M.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(boolean z10) {
        if (this.f4224L != z10) {
            boolean zT = T();
            this.f4224L = z10;
            boolean zT2 = T();
            if (zT != zT2) {
                if (zT2) {
                    o(this.f4225M);
                } else {
                    U(this.f4225M);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void O(float f10) {
        if (this.f4237Z != f10) {
            float fQ = q();
            this.f4237Z = f10;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void P(float f10) {
        if (this.f4236Y != f10) {
            float fQ = q();
            this.f4236Y = f10;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        if (this.f4215E != colorStateList) {
            this.f4215E = colorStateList;
            this.v1 = null;
            onStateChange(getState());
        }
    }

    public final boolean R() {
        return this.f4231S && this.f4232T != null && this.f4259s0;
    }

    public final boolean S() {
        return this.f4217G && this.f4219H != null;
    }

    public final boolean T() {
        return this.f4224L && this.f4225M != null;
    }

    @Override // com.google.android.material.internal.h
    public final void a() {
        v();
        invalidateSelf();
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i3;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f10;
        int i10;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i3 = this.f4261u0) == 0) {
            return;
        }
        if (i3 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i3);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z10 = this.f4220H1;
        Paint paint = this.f4245g0;
        RectF rectF = this.f4247i0;
        if (!z10) {
            paint.setColor(this.f4252m0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, s(), s(), paint);
        }
        if (!this.f4220H1) {
            paint.setColor(this.f4253n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f4262v0;
            if (colorFilter == null) {
                colorFilter = this.f4240b1;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, s(), s(), paint);
        }
        if (this.f4220H1) {
            super.draw(canvas);
        }
        if (this.f4214D > CropImageView.DEFAULT_ASPECT_RATIO && !this.f4220H1) {
            paint.setColor(this.f4255p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f4220H1) {
                ColorFilter colorFilter2 = this.f4262v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f4240b1;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f11 = bounds.left;
            float f12 = this.f4214D / 2.0f;
            rectF.set(f11 + f12, bounds.top + f12, bounds.right - f12, bounds.bottom - f12);
            float f13 = this.f4211B - (this.f4214D / 2.0f);
            canvas2.drawRoundRect(rectF, f13, f13, paint);
        }
        paint.setColor(this.f4257q0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f4220H1) {
            RectF rectF2 = new RectF(bounds);
            f fVar = this.f14079a;
            k kVar = fVar.f14066a;
            float f14 = fVar.f14073i;
            G1.b bVar = this.f14092q;
            m mVar = this.f14093r;
            Path path = this.k0;
            mVar.a(kVar, f14, rectF2, bVar, path);
            e(canvas2, paint, path, this.f14079a.f14066a, g());
        } else {
            canvas2.drawRoundRect(rectF, s(), s(), paint);
        }
        if (S()) {
            p(bounds, rectF);
            float f15 = rectF.left;
            float f16 = rectF.top;
            canvas2.translate(f15, f16);
            this.f4219H.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f4219H.draw(canvas2);
            canvas2.translate(-f15, -f16);
        }
        if (R()) {
            p(bounds, rectF);
            float f17 = rectF.left;
            float f18 = rectF.top;
            canvas2.translate(f17, f18);
            this.f4232T.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f4232T.draw(canvas2);
            canvas2.translate(-f17, -f18);
        }
        if (this.f4213C1 && this.f4216F != null) {
            PointF pointF = this.f4249j0;
            pointF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f4216F;
            K3.b bVar2 = this.f4251l0;
            if (charSequence != null) {
                float fQ = q() + this.f4235X + this.f4238a0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fQ;
                } else {
                    pointF.x = bounds.right - fQ;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = (TextPaint) bVar2.f3056d;
                Paint.FontMetrics fontMetrics = this.f4246h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f4216F != null) {
                float fQ2 = q() + this.f4235X + this.f4238a0;
                float fR = r() + this.f4243e0 + this.f4239b0;
                if (getLayoutDirection() == 0) {
                    rectF.left = bounds.left + fQ2;
                    rectF.right = bounds.right - fR;
                } else {
                    rectF.left = bounds.left + fR;
                    rectF.right = bounds.right - fQ2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            e eVar = (e) bVar2.f3059g;
            TextPaint textPaint2 = (TextPaint) bVar2.f3056d;
            if (eVar != null) {
                textPaint2.drawableState = getState();
                ((e) bVar2.f3059g).e(this.f4244f0, textPaint2, (a) bVar2.f3057e);
            }
            textPaint2.setTextAlign(align);
            String string = this.f4216F.toString();
            if (bVar2.c) {
                bVar2.d(string);
                f10 = bVar2.f3054a;
            } else {
                f10 = bVar2.f3054a;
            }
            boolean z11 = Math.round(f10) > Math.round(rectF.width());
            if (z11) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i10 = iSave;
            } else {
                i10 = 0;
            }
            CharSequence charSequenceEllipsize = this.f4216F;
            if (z11 && this.f4264y1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.f4264y1);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z11) {
                canvas2.restoreToCount(i10);
            }
        }
        if (T()) {
            rectF.setEmpty();
            if (T()) {
                float f19 = this.f4243e0 + this.f4242d0;
                if (getLayoutDirection() == 0) {
                    float f20 = bounds.right - f19;
                    rectF.right = f20;
                    rectF.left = f20 - this.f4228P;
                } else {
                    float f21 = bounds.left + f19;
                    rectF.left = f21;
                    rectF.right = f21 + this.f4228P;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f22 = this.f4228P;
                float f23 = fExactCenterY - (f22 / 2.0f);
                rectF.top = f23;
                rectF.bottom = f23 + f22;
            }
            float f24 = rectF.left;
            float f25 = rectF.top;
            canvas2.translate(f24, f25);
            this.f4225M.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            int[] iArr = p004a5.a.f7348a;
            this.f4226N.setBounds(this.f4225M.getBounds());
            this.f4226N.jumpToCurrentState();
            this.f4226N.draw(canvas2);
            canvas2.translate(-f24, -f25);
        }
        if (this.f4261u0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f4261u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f4262v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f4210A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f10;
        float fQ = q() + this.f4235X + this.f4238a0;
        String string = this.f4216F.toString();
        K3.b bVar = this.f4251l0;
        if (bVar.c) {
            bVar.d(string);
            f10 = bVar.f3054a;
        } else {
            f10 = bVar.f3054a;
        }
        return Math.min(Math.round(r() + f10 + fQ + this.f4239b0 + this.f4243e0), this.f4218G1);
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f4220H1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f4210A, this.f4211B);
        } else {
            outline.setRoundRect(bounds, this.f4211B);
            outline2 = outline;
        }
        outline2.setAlpha(this.f4261u0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (t(this.f4263y) || t(this.f4265z) || t(this.f4212C)) {
            return true;
        }
        e eVar = (e) this.f4251l0.f3059g;
        if (eVar == null || (colorStateList = eVar.j) == null || !colorStateList.isStateful()) {
            return (this.f4231S && this.f4232T != null && this.f4230R) || u(this.f4219H) || u(this.f4232T) || t(this.f4248i1);
        }
        return true;
    }

    public final void o(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f4225M) {
            if (drawable.isStateful()) {
                drawable.setState(this.f4256p1);
            }
            drawable.setTintList(this.f4227O);
            return;
        }
        Drawable drawable2 = this.f4219H;
        if (drawable == drawable2 && this.f4223K) {
            drawable2.setTintList(this.f4221I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i3) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i3);
        if (S()) {
            zOnLayoutDirectionChanged |= this.f4219H.setLayoutDirection(i3);
        }
        if (R()) {
            zOnLayoutDirectionChanged |= this.f4232T.setLayoutDirection(i3);
        }
        if (T()) {
            zOnLayoutDirectionChanged |= this.f4225M.setLayoutDirection(i3);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i3) {
        boolean zOnLevelChange = super.onLevelChange(i3);
        if (S()) {
            zOnLevelChange |= this.f4219H.setLevel(i3);
        }
        if (R()) {
            zOnLevelChange |= this.f4232T.setLevel(i3);
        }
        if (T()) {
            zOnLevelChange |= this.f4225M.setLevel(i3);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable, com.google.android.material.internal.h
    public final boolean onStateChange(int[] iArr) {
        if (this.f4220H1) {
            super.onStateChange(iArr);
        }
        return w(iArr, this.f4256p1);
    }

    public final void p(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (S() || R()) {
            float f10 = this.f4235X + this.f4236Y;
            Drawable drawable = this.f4259s0 ? this.f4232T : this.f4219H;
            float intrinsicWidth = this.f4222J;
            if (intrinsicWidth <= CropImageView.DEFAULT_ASPECT_RATIO && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + intrinsicWidth;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - intrinsicWidth;
            }
            Drawable drawable2 = this.f4259s0 ? this.f4232T : this.f4219H;
            float fCeil = this.f4222J;
            if (fCeil <= CropImageView.DEFAULT_ASPECT_RATIO && drawable2 != null) {
                fCeil = (float) Math.ceil(com.google.android.material.internal.k.e(24, this.f4244f0));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float q() {
        if (!S() && !R()) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float f10 = this.f4236Y;
        Drawable drawable = this.f4259s0 ? this.f4232T : this.f4219H;
        float intrinsicWidth = this.f4222J;
        if (intrinsicWidth <= CropImageView.DEFAULT_ASPECT_RATIO && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f10 + this.f4237Z;
    }

    public final float r() {
        return T() ? this.f4241c0 + this.f4228P + this.f4242d0 : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final float s() {
        return this.f4220H1 ? this.f14079a.f14066a.f14111e.a(g()) : this.f4211B;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        if (this.f4261u0 != i3) {
            this.f4261u0 = i3;
            invalidateSelf();
        }
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f4262v0 != colorFilter) {
            this.f4262v0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f4248i1 != colorStateList) {
            this.f4248i1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f4250k1 != mode) {
            this.f4250k1 = mode;
            ColorStateList colorStateList = this.f4248i1;
            this.f4240b1 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (S()) {
            visible |= this.f4219H.setVisible(z10, z11);
        }
        if (R()) {
            visible |= this.f4232T.setVisible(z10, z11);
        }
        if (T()) {
            visible |= this.f4225M.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v() {
        c cVar = (c) this.x1.get();
        if (cVar != null) {
            Chip chip = (Chip) cVar;
            chip.c(chip.f21145p);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    public final boolean w(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean z11;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f4263y;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f4252m0) : 0);
        boolean state = true;
        if (this.f4252m0 != iC) {
            this.f4252m0 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f4265z;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f4253n0) : 0);
        if (this.f4253n0 != iC2) {
            this.f4253n0 = iC2;
            zOnStateChange = true;
        }
        int iG = p093h0.b.g(iC2, iC);
        if ((this.f4254o0 != iG) | (this.f14079a.c == null)) {
            this.f4254o0 = iG;
            k(ColorStateList.valueOf(iG));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.f4212C;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f4255p0) : 0;
        if (this.f4255p0 != colorForState) {
            this.f4255p0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.v1 == null || !p004a5.a.d(iArr)) ? 0 : this.v1.getColorForState(iArr, this.f4257q0);
        if (this.f4257q0 != colorForState2) {
            this.f4257q0 = colorForState2;
        }
        e eVar = (e) this.f4251l0.f3059g;
        int colorForState3 = (eVar == null || (colorStateList = eVar.j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f4258r0);
        if (this.f4258r0 != colorForState3) {
            this.f4258r0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    if (state2[i3] != 16842912) {
                        i3++;
                    } else if (this.f4230R) {
                        z10 = true;
                        break;
                    }
                }
                z10 = false;
                break;
            }
        } else {
            z10 = false;
            break;
        }
        if (this.f4259s0 == z10 || this.f4232T == null) {
            z11 = false;
        } else {
            float fQ = q();
            this.f4259s0 = z10;
            if (fQ != q()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                z11 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.f4248i1;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f4260t0) : 0;
        if (this.f4260t0 != colorForState4) {
            this.f4260t0 = colorForState4;
            ColorStateList colorStateList6 = this.f4248i1;
            PorterDuff.Mode mode = this.f4250k1;
            this.f4240b1 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (u(this.f4219H)) {
            state |= this.f4219H.setState(iArr);
        }
        if (u(this.f4232T)) {
            state |= this.f4232T.setState(iArr);
        }
        if (u(this.f4225M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f4225M.setState(iArr3);
        }
        int[] iArr4 = p004a5.a.f7348a;
        if (u(this.f4226N)) {
            state |= this.f4226N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            v();
        }
        return state;
    }

    public final void x(boolean z10) {
        if (this.f4230R != z10) {
            this.f4230R = z10;
            float fQ = q();
            if (!z10 && this.f4259s0) {
                this.f4259s0 = false;
            }
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void y(Drawable drawable) {
        if (this.f4232T != drawable) {
            float fQ = q();
            this.f4232T = drawable;
            float fQ2 = q();
            U(this.f4232T);
            o(this.f4232T);
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void z(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f4233U != colorStateList) {
            this.f4233U = colorStateList;
            if (this.f4231S && (drawable = this.f4232T) != null && this.f4230R) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }
}
