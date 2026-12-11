package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.ViewGroup;
import androidx.appcompat.widget.d1;
import androidx.core.view.AbstractC0872f0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Typeface f21245A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Typeface f21246B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Typeface f21247C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Z4.b f21248D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Z4.b f21249E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public CharSequence f21251G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public CharSequence f21252H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f21253I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Bitmap f21255K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f21256L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f21257M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float f21258N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f21259O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f21260P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f21261Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int[] f21262R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f21263S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final TextPaint f21264T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final TextPaint f21265U;
    public TimeInterpolator V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public TimeInterpolator f21266W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f21267X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f21268Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f21269Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f21270a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f21271a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f21272b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f21273b0;
    public boolean c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f21274c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f21275d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f21276d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f21277e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f21278e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21279f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f21280f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f21281g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f21282g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f21283h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f21284h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f21285i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public StaticLayout f21286i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f21287j0;
    public float k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f21289l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public CharSequence f21291m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f21292n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f21294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f21296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f21298q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f21300r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f21301s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f21302t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f21303u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f21304v;
    public Typeface w;
    public Typeface x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Typeface f21305y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Typeface f21306z;
    public int j = 16;
    public int k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f21288l = 15.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f21290m = 15.0f;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public TextUtils.TruncateAt f21250F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f21254J = true;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f21293n0 = 1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f21295o0 = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f21297p0 = 1.0f;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f21299q0 = 1;

    public b(ViewGroup viewGroup) {
        this.f21270a = viewGroup;
        TextPaint textPaint = new TextPaint(129);
        this.f21264T = textPaint;
        this.f21265U = new TextPaint(textPaint);
        this.f21283h = new Rect();
        this.f21281g = new Rect();
        this.f21285i = new RectF();
        float f10 = this.f21275d;
        this.f21277e = d1.a(1.0f, f10, 0.5f, f10);
        h(viewGroup.getContext().getResources().getConfiguration());
    }

    public static int a(int i3, float f10, int i10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f10) + (Color.alpha(i3) * f11)), Math.round((Color.red(i10) * f10) + (Color.red(i3) * f11)), Math.round((Color.green(i10) * f10) + (Color.green(i3) * f11)), Math.round((Color.blue(i10) * f10) + (Color.blue(i3) * f11)));
    }

    public static float g(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return G4.a.a(f10, f11, f12);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean z10 = this.f21270a.getLayoutDirection() == 1;
        if (this.f21254J) {
            return (z10 ? n0.f.f36105d : n0.f.c).h(charSequence, charSequence.length());
        }
        return z10;
    }

    public final void c(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        boolean z11;
        StaticLayout staticLayoutA;
        Layout.Alignment alignment;
        if (this.f21251G == null) {
            return;
        }
        float fWidth = this.f21283h.width();
        float fWidth2 = this.f21281g.width();
        if (Math.abs(f10 - 1.0f) < 1.0E-5f) {
            f11 = this.f21290m;
            f12 = this.f21280f0;
            this.f21256L = 1.0f;
            typeface = this.w;
        } else {
            float f13 = this.f21288l;
            float f14 = this.f21282g0;
            Typeface typeface2 = this.f21306z;
            if (Math.abs(f10 - CropImageView.DEFAULT_ASPECT_RATIO) < 1.0E-5f) {
                this.f21256L = 1.0f;
            } else {
                this.f21256L = g(this.f21288l, this.f21290m, f10, this.f21266W) / this.f21288l;
            }
            float f15 = this.f21290m / this.f21288l;
            fWidth = (z10 || this.c || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f21264T;
        if (fWidth > CropImageView.DEFAULT_ASPECT_RATIO) {
            boolean z12 = this.f21257M != f11;
            boolean z13 = this.f21284h0 != f12;
            boolean z14 = this.f21247C != typeface;
            StaticLayout staticLayout = this.f21286i0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f21263S;
            this.f21257M = f11;
            this.f21284h0 = f12;
            this.f21247C = typeface;
            this.f21263S = false;
            textPaint.setLinearText(this.f21256L != 1.0f);
            z11 = z15;
        } else {
            z11 = false;
        }
        if (this.f21252H == null || z11) {
            textPaint.setTextSize(this.f21257M);
            textPaint.setTypeface(this.f21247C);
            textPaint.setLetterSpacing(this.f21284h0);
            boolean zB = b(this.f21251G);
            this.f21253I = zB;
            int i3 = this.f21293n0;
            if (i3 <= 1 || (zB && !this.c)) {
                i3 = 1;
            }
            try {
                if (i3 == 1) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                } else {
                    int absoluteGravity = Gravity.getAbsoluteGravity(this.j, zB ? 1 : 0) & 7;
                    if (absoluteGravity == 1) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (absoluteGravity != 5) {
                        alignment = this.f21253I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = this.f21253I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                    }
                }
                g gVar = new g(this.f21251G, textPaint, (int) fWidth);
                gVar.f21323l = this.f21250F;
                gVar.k = zB;
                gVar.f21318e = alignment;
                gVar.j = false;
                gVar.f21319f = i3;
                float f16 = this.f21295o0;
                float f17 = this.f21297p0;
                gVar.f21320g = f16;
                gVar.f21321h = f17;
                gVar.f21322i = this.f21299q0;
                staticLayoutA = gVar.a();
            } catch (StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException e10) {
                Log.e("CollapsingTextHelper", e10.getCause().getMessage(), e10);
                staticLayoutA = null;
            }
            staticLayoutA.getClass();
            this.f21286i0 = staticLayoutA;
            this.f21252H = staticLayoutA.getText();
        }
    }

    public final void d(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f21252H != null) {
            RectF rectF = this.f21285i;
            if (rectF.width() <= CropImageView.DEFAULT_ASPECT_RATIO || rectF.height() <= CropImageView.DEFAULT_ASPECT_RATIO) {
                return;
            }
            float f10 = this.f21257M;
            TextPaint textPaint = this.f21264T;
            textPaint.setTextSize(f10);
            float f11 = this.f21303u;
            float f12 = this.f21304v;
            float f13 = this.f21256L;
            if (f13 != 1.0f && !this.c) {
                canvas.scale(f13, f13, f11, f12);
            }
            if (this.f21293n0 <= 1 || ((this.f21253I && !this.c) || (this.c && this.f21272b <= this.f21277e))) {
                canvas.translate(f11, f12);
                this.f21286i0.draw(canvas);
            } else {
                float lineStart = this.f21303u - this.f21286i0.getLineStart(0);
                int alpha = textPaint.getAlpha();
                canvas.translate(lineStart, f12);
                if (!this.c) {
                    textPaint.setAlpha((int) (this.f21289l0 * alpha));
                    if (Build.VERSION.SDK_INT >= 31) {
                        textPaint.setShadowLayer(this.f21258N, this.f21259O, this.f21260P, J.c.o(this.f21261Q, textPaint.getAlpha()));
                    }
                    this.f21286i0.draw(canvas);
                }
                if (!this.c) {
                    textPaint.setAlpha((int) (this.k0 * alpha));
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 31) {
                    textPaint.setShadowLayer(this.f21258N, this.f21259O, this.f21260P, J.c.o(this.f21261Q, textPaint.getAlpha()));
                }
                int lineBaseline = this.f21286i0.getLineBaseline(0);
                CharSequence charSequence = this.f21291m0;
                float f14 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), CropImageView.DEFAULT_ASPECT_RATIO, f14, textPaint);
                if (i3 >= 31) {
                    textPaint.setShadowLayer(this.f21258N, this.f21259O, this.f21260P, this.f21261Q);
                }
                if (!this.c) {
                    String strTrim = this.f21291m0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = AbstractC1141j.l(1, 0, strTrim);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.f21286i0.getLineEnd(0), str.length()), CropImageView.DEFAULT_ASPECT_RATIO, f14, (Paint) textPaint);
                }
                canvas = canvas;
            }
            canvas.restoreToCount(iSave);
        }
    }

    public final float e() {
        float f10 = this.f21290m;
        TextPaint textPaint = this.f21265U;
        textPaint.setTextSize(f10);
        textPaint.setTypeface(this.w);
        textPaint.setLetterSpacing(this.f21280f0);
        return -textPaint.ascent();
    }

    public final int f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f21262R;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void h(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f21305y;
            if (typeface != null) {
                this.x = Z4.f.b(configuration, typeface);
            }
            Typeface typeface2 = this.f21246B;
            if (typeface2 != null) {
                this.f21245A = Z4.f.b(configuration, typeface2);
            }
            Typeface typeface3 = this.x;
            if (typeface3 == null) {
                typeface3 = this.f21305y;
            }
            this.w = typeface3;
            Typeface typeface4 = this.f21245A;
            if (typeface4 == null) {
                typeface4 = this.f21246B;
            }
            this.f21306z = typeface4;
            i(true);
        }
    }

    public final void i(boolean z10) {
        float fMeasureText;
        float f10;
        StaticLayout staticLayout;
        ViewGroup viewGroup = this.f21270a;
        if ((viewGroup.getHeight() <= 0 || viewGroup.getWidth() <= 0) && !z10) {
            return;
        }
        c(1.0f, z10);
        CharSequence charSequence = this.f21252H;
        TextPaint textPaint = this.f21264T;
        if (charSequence != null && (staticLayout = this.f21286i0) != null) {
            this.f21291m0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f21250F);
        }
        CharSequence charSequence2 = this.f21291m0;
        if (charSequence2 != null) {
            this.f21287j0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f21287j0 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.k, this.f21253I ? 1 : 0);
        int i3 = absoluteGravity & 112;
        Rect rect = this.f21283h;
        if (i3 == 48) {
            this.f21300r = rect.top;
        } else if (i3 != 80) {
            this.f21300r = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f21300r = textPaint.ascent() + rect.bottom;
        }
        int i10 = absoluteGravity & 8388615;
        if (i10 == 1) {
            this.f21302t = rect.centerX() - (this.f21287j0 / 2.0f);
        } else if (i10 != 5) {
            this.f21302t = rect.left;
        } else {
            this.f21302t = rect.right - this.f21287j0;
        }
        c(CropImageView.DEFAULT_ASPECT_RATIO, z10);
        StaticLayout staticLayout2 = this.f21286i0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f21286i0;
        if (staticLayout3 == null || this.f21293n0 <= 1) {
            CharSequence charSequence3 = this.f21252H;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f21286i0;
        this.f21296p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.j, this.f21253I ? 1 : 0);
        int i11 = absoluteGravity2 & 112;
        Rect rect2 = this.f21281g;
        if (i11 == 48) {
            this.f21298q = rect2.top;
        } else if (i11 != 80) {
            this.f21298q = rect2.centerY() - (height / 2.0f);
        } else {
            this.f21298q = textPaint.descent() + (rect2.bottom - height);
        }
        int i12 = absoluteGravity2 & 8388615;
        if (i12 == 1) {
            this.f21301s = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i12 != 5) {
            this.f21301s = rect2.left;
        } else {
            this.f21301s = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.f21255K;
        if (bitmap != null) {
            bitmap.recycle();
            this.f21255K = null;
        }
        q(this.f21272b);
        float f11 = this.f21272b;
        boolean z11 = this.c;
        RectF rectF = this.f21285i;
        if (z11) {
            if (f11 < this.f21277e) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = g(rect2.left, rect.left, f11, this.V);
            rectF.top = g(this.f21298q, this.f21300r, f11, this.V);
            rectF.right = g(rect2.right, rect.right, f11, this.V);
            rectF.bottom = g(rect2.bottom, rect.bottom, f11, this.V);
        }
        if (!this.c) {
            this.f21303u = g(this.f21301s, this.f21302t, f11, this.V);
            this.f21304v = g(this.f21298q, this.f21300r, f11, this.V);
            q(f11);
            f10 = f11;
        } else if (f11 < this.f21277e) {
            this.f21303u = this.f21301s;
            this.f21304v = this.f21298q;
            q(CropImageView.DEFAULT_ASPECT_RATIO);
            f10 = 0.0f;
        } else {
            this.f21303u = this.f21302t;
            this.f21304v = this.f21300r - Math.max(0, this.f21279f);
            q(1.0f);
            f10 = 1.0f;
        }
        B0.a aVar = G4.a.f2124b;
        this.k0 = 1.0f - g(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f - f11, aVar);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        viewGroup.postInvalidateOnAnimation();
        this.f21289l0 = g(1.0f, CropImageView.DEFAULT_ASPECT_RATIO, f11, aVar);
        viewGroup.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f21294o;
        ColorStateList colorStateList2 = this.f21292n;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f(colorStateList2), f10, f(this.f21294o)));
        } else {
            textPaint.setColor(f(colorStateList));
        }
        int i13 = Build.VERSION.SDK_INT;
        float f12 = this.f21280f0;
        float f13 = this.f21282g0;
        if (f12 != f13) {
            textPaint.setLetterSpacing(g(f13, f12, f11, aVar));
        } else {
            textPaint.setLetterSpacing(f12);
        }
        this.f21258N = G4.a.a(this.f21273b0, this.f21267X, f11);
        this.f21259O = G4.a.a(this.f21274c0, this.f21268Y, f11);
        this.f21260P = G4.a.a(this.f21276d0, this.f21269Z, f11);
        int iA = a(f(this.f21278e0), f11, f(this.f21271a0));
        this.f21261Q = iA;
        textPaint.setShadowLayer(this.f21258N, this.f21259O, this.f21260P, iA);
        if (this.c) {
            int alpha = textPaint.getAlpha();
            float f14 = this.f21277e;
            textPaint.setAlpha((int) ((f11 <= f14 ? G4.a.b(1.0f, CropImageView.DEFAULT_ASPECT_RATIO, this.f21275d, f14, f11) : G4.a.b(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, f14, 1.0f, f11)) * alpha));
            if (i13 >= 31) {
                textPaint.setShadowLayer(this.f21258N, this.f21259O, this.f21260P, J.c.o(this.f21261Q, textPaint.getAlpha()));
            }
        }
        viewGroup.postInvalidateOnAnimation();
    }

    public final void j(ColorStateList colorStateList) {
        if (this.f21294o == colorStateList && this.f21292n == colorStateList) {
            return;
        }
        this.f21294o = colorStateList;
        this.f21292n = colorStateList;
        i(false);
    }

    public final void k(int i3) {
        ViewGroup viewGroup = this.f21270a;
        Z4.e eVar = new Z4.e(viewGroup.getContext(), i3);
        ColorStateList colorStateList = eVar.j;
        if (colorStateList != null) {
            this.f21294o = colorStateList;
        }
        float f10 = eVar.k;
        if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
            this.f21290m = f10;
        }
        ColorStateList colorStateList2 = eVar.f6551a;
        if (colorStateList2 != null) {
            this.f21271a0 = colorStateList2;
        }
        this.f21268Y = eVar.f6554e;
        this.f21269Z = eVar.f6555f;
        this.f21267X = eVar.f6556g;
        this.f21280f0 = eVar.f6558i;
        Z4.b bVar = this.f21249E;
        if (bVar != null) {
            bVar.f6545d = true;
        }
        p056e1.h hVar = new p056e1.h(this, 20);
        eVar.a();
        this.f21249E = new Z4.b(hVar, eVar.f6561n);
        eVar.c(viewGroup.getContext(), this.f21249E);
        i(false);
    }

    public final void l(int i3) {
        if (this.k != i3) {
            this.k = i3;
            i(false);
        }
    }

    public final boolean m(Typeface typeface) {
        Z4.b bVar = this.f21249E;
        if (bVar != null) {
            bVar.f6545d = true;
        }
        if (this.f21305y == typeface) {
            return false;
        }
        this.f21305y = typeface;
        Typeface typefaceB = Z4.f.b(this.f21270a.getContext().getResources().getConfiguration(), typeface);
        this.x = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f21305y;
        }
        this.w = typefaceB;
        return true;
    }

    public final void n(int i3) {
        ViewGroup viewGroup = this.f21270a;
        Z4.e eVar = new Z4.e(viewGroup.getContext(), i3);
        ColorStateList colorStateList = eVar.j;
        if (colorStateList != null) {
            this.f21292n = colorStateList;
        }
        float f10 = eVar.k;
        if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
            this.f21288l = f10;
        }
        ColorStateList colorStateList2 = eVar.f6551a;
        if (colorStateList2 != null) {
            this.f21278e0 = colorStateList2;
        }
        this.f21274c0 = eVar.f6554e;
        this.f21276d0 = eVar.f6555f;
        this.f21273b0 = eVar.f6556g;
        this.f21282g0 = eVar.f6558i;
        Z4.b bVar = this.f21248D;
        if (bVar != null) {
            bVar.f6545d = true;
        }
        org.bouncycastle.jcajce.util.a aVar = new org.bouncycastle.jcajce.util.a(this, 25);
        eVar.a();
        this.f21248D = new Z4.b(aVar, eVar.f6561n);
        eVar.c(viewGroup.getContext(), this.f21248D);
        i(false);
    }

    public final boolean o(Typeface typeface) {
        Z4.b bVar = this.f21248D;
        if (bVar != null) {
            bVar.f6545d = true;
        }
        if (this.f21246B == typeface) {
            return false;
        }
        this.f21246B = typeface;
        Typeface typefaceB = Z4.f.b(this.f21270a.getContext().getResources().getConfiguration(), typeface);
        this.f21245A = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f21246B;
        }
        this.f21306z = typefaceB;
        return true;
    }

    public final void p(float f10) {
        float f11;
        float fM = com.facebook.imagepipeline.nativecode.b.m(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        if (fM != this.f21272b) {
            this.f21272b = fM;
            boolean z10 = this.c;
            Rect rect = this.f21283h;
            Rect rect2 = this.f21281g;
            RectF rectF = this.f21285i;
            if (z10) {
                if (fM < this.f21277e) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = g(rect2.left, rect.left, fM, this.V);
                rectF.top = g(this.f21298q, this.f21300r, fM, this.V);
                rectF.right = g(rect2.right, rect.right, fM, this.V);
                rectF.bottom = g(rect2.bottom, rect.bottom, fM, this.V);
            }
            if (!this.c) {
                this.f21303u = g(this.f21301s, this.f21302t, fM, this.V);
                this.f21304v = g(this.f21298q, this.f21300r, fM, this.V);
                q(fM);
                f11 = fM;
            } else if (fM < this.f21277e) {
                this.f21303u = this.f21301s;
                this.f21304v = this.f21298q;
                q(CropImageView.DEFAULT_ASPECT_RATIO);
                f11 = 0.0f;
            } else {
                this.f21303u = this.f21302t;
                this.f21304v = this.f21300r - Math.max(0, this.f21279f);
                q(1.0f);
                f11 = 1.0f;
            }
            B0.a aVar = G4.a.f2124b;
            this.k0 = 1.0f - g(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f - fM, aVar);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            ViewGroup viewGroup = this.f21270a;
            viewGroup.postInvalidateOnAnimation();
            this.f21289l0 = g(1.0f, CropImageView.DEFAULT_ASPECT_RATIO, fM, aVar);
            viewGroup.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f21294o;
            ColorStateList colorStateList2 = this.f21292n;
            TextPaint textPaint = this.f21264T;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f(colorStateList2), f11, f(this.f21294o)));
            } else {
                textPaint.setColor(f(colorStateList));
            }
            int i3 = Build.VERSION.SDK_INT;
            float f12 = this.f21280f0;
            float f13 = this.f21282g0;
            if (f12 != f13) {
                textPaint.setLetterSpacing(g(f13, f12, fM, aVar));
            } else {
                textPaint.setLetterSpacing(f12);
            }
            this.f21258N = G4.a.a(this.f21273b0, this.f21267X, fM);
            this.f21259O = G4.a.a(this.f21274c0, this.f21268Y, fM);
            this.f21260P = G4.a.a(this.f21276d0, this.f21269Z, fM);
            int iA = a(f(this.f21278e0), fM, f(this.f21271a0));
            this.f21261Q = iA;
            textPaint.setShadowLayer(this.f21258N, this.f21259O, this.f21260P, iA);
            if (this.c) {
                int alpha = textPaint.getAlpha();
                float f14 = this.f21277e;
                textPaint.setAlpha((int) ((fM <= f14 ? G4.a.b(1.0f, CropImageView.DEFAULT_ASPECT_RATIO, this.f21275d, f14, fM) : G4.a.b(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, f14, 1.0f, fM)) * alpha));
                if (i3 >= 31) {
                    textPaint.setShadowLayer(this.f21258N, this.f21259O, this.f21260P, J.c.o(this.f21261Q, textPaint.getAlpha()));
                }
            }
            viewGroup.postInvalidateOnAnimation();
        }
    }

    public final void q(float f10) {
        c(f10, false);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        this.f21270a.postInvalidateOnAnimation();
    }
}
