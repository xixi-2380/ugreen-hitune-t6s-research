package I4;

import Z4.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.internal.h;
import com.google.android.material.internal.k;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import p031c5.g;
import p031c5.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Drawable implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f2619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2620b;
    public final K3.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2626i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference f2627l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference f2628m;

    public a(Context context, b bVar) {
        e eVar;
        WeakReference weakReference = new WeakReference(context);
        this.f2619a = weakReference;
        k.c(context, k.f21325b, "Theme.MaterialComponents");
        this.f2621d = new Rect();
        K3.b bVar2 = new K3.b(this);
        this.c = bVar2;
        TextPaint textPaint = (TextPaint) bVar2.f3056d;
        textPaint.setTextAlign(Paint.Align.CENTER);
        c cVar = new c(context, bVar);
        this.f2622e = cVar;
        boolean zF = f();
        b bVar3 = cVar.f2655b;
        g gVar = new g(p031c5.k.a(context, zF ? bVar3.f2638g.intValue() : bVar3.f2636e.intValue(), f() ? bVar3.f2639h.intValue() : bVar3.f2637f.intValue(), new p031c5.a(0)).a());
        this.f2620b = gVar;
        i();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && ((e) bVar2.f3059g) != (eVar = new e(context2, bVar3.f2635d.intValue()))) {
            bVar2.e(eVar, context2);
            j();
            l();
            invalidateSelf();
        }
        int i3 = bVar3.f2641l;
        if (i3 != -2) {
            this.f2625h = ((int) Math.pow(10.0d, ((double) i3) - 1.0d)) - 1;
        } else {
            this.f2625h = bVar3.f2642m;
        }
        bVar2.c = true;
        l();
        invalidateSelf();
        h();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(bVar3.f2634b.intValue());
        if (gVar.f14079a.c != colorStateListValueOf) {
            gVar.k(colorStateListValueOf);
            invalidateSelf();
        }
        j();
        WeakReference weakReference2 = this.f2627l;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f2627l.get();
            WeakReference weakReference3 = this.f2628m;
            k(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        l();
        setVisible(bVar3.f2649t.booleanValue(), false);
    }

    @Override // com.google.android.material.internal.h
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        c cVar = this.f2622e;
        boolean zA = cVar.a();
        b bVar = cVar.f2655b;
        WeakReference weakReference = this.f2619a;
        if (!zA) {
            if (!g()) {
                return null;
            }
            if (this.f2625h == -2 || e() <= this.f2625h) {
                return NumberFormat.getInstance(bVar.f2643n).format(e());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(bVar.f2643n, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f2625h), MqttTopic.SINGLE_LEVEL_WILDCARD);
        }
        b bVar2 = cVar.f2655b;
        String str = bVar2.j;
        int i3 = bVar2.f2641l;
        if (i3 == -2 || str == null || str.length() <= i3) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i3 - 1), "…");
    }

    public final CharSequence c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        c cVar = this.f2622e;
        boolean zA = cVar.a();
        b bVar = cVar.f2655b;
        if (zA) {
            CharSequence charSequence = bVar.f2644o;
            return charSequence != null ? charSequence : cVar.f2655b.j;
        }
        if (!g()) {
            return bVar.f2645p;
        }
        if (bVar.f2646q == 0 || (context = (Context) this.f2619a.get()) == null) {
            return null;
        }
        if (this.f2625h != -2) {
            int iE = e();
            int i3 = this.f2625h;
            if (iE > i3) {
                return context.getString(bVar.f2647r, Integer.valueOf(i3));
            }
        }
        return context.getResources().getQuantityString(bVar.f2646q, e(), Integer.valueOf(e()));
    }

    public final FrameLayout d() {
        WeakReference weakReference = this.f2628m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f2620b.draw(canvas);
        if (!f() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        K3.b bVar = this.c;
        ((TextPaint) bVar.f3056d).getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.f2624g - rect.exactCenterY();
        canvas.drawText(strB, this.f2623f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), (TextPaint) bVar.f3056d);
    }

    public final int e() {
        int i3 = this.f2622e.f2655b.k;
        if (i3 != -1) {
            return i3;
        }
        return 0;
    }

    public final boolean f() {
        return this.f2622e.a() || g();
    }

    public final boolean g() {
        c cVar = this.f2622e;
        return (cVar.a() || cVar.f2655b.k == -1) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f2622e.f2655b.f2640i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f2621d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f2621d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        this.c.c = true;
        i();
        l();
        invalidateSelf();
    }

    public final void i() {
        Context context = (Context) this.f2619a.get();
        if (context == null) {
            return;
        }
        boolean zF = f();
        c cVar = this.f2622e;
        this.f2620b.setShapeAppearanceModel(p031c5.k.a(context, zF ? cVar.f2655b.f2638g.intValue() : cVar.f2655b.f2636e.intValue(), f() ? cVar.f2655b.f2639h.intValue() : cVar.f2655b.f2637f.intValue(), new p031c5.a(0)).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    public final void j() {
        ((TextPaint) this.c.f3056d).setColor(this.f2622e.f2655b.c.intValue());
        invalidateSelf();
    }

    public final void k(View view, FrameLayout frameLayout) {
        this.f2627l = new WeakReference(view);
        this.f2628m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        l();
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0220  */
    /* JADX WARN: Code duplicated, block: B:101:0x0238  */
    /* JADX WARN: Code duplicated, block: B:104:0x0241  */
    /* JADX WARN: Code duplicated, block: B:105:0x0259  */
    /* JADX WARN: Code duplicated, block: B:108:0x025e  */
    /* JADX WARN: Code duplicated, block: B:111:0x026b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0278  */
    /* JADX WARN: Code duplicated, block: B:117:0x0285  */
    public final void l() {
        float y6;
        float x;
        float y10;
        float x8;
        float height;
        float width;
        float f10;
        float f11;
        WeakReference weakReference = this.f2619a;
        Context context = (Context) weakReference.get();
        WeakReference weakReference2 = this.f2627l;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.f2621d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference3 = this.f2628m;
        ViewGroup viewGroup = weakReference3 != null ? (ViewGroup) weakReference3.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zF = f();
        c cVar = this.f2622e;
        float f12 = zF ? cVar.f2656d : cVar.c;
        this.f2626i = f12;
        if (f12 != -1.0f) {
            this.j = f12;
            this.k = f12;
        } else {
            this.j = Math.round((f() ? cVar.f2659g : cVar.f2657e) / 2.0f);
            this.k = Math.round((f() ? cVar.f2660h : cVar.f2658f) / 2.0f);
        }
        if (f()) {
            String strB = b();
            float f13 = this.j;
            K3.b bVar = this.c;
            if (bVar.c) {
                bVar.d(strB);
                f10 = bVar.f3054a;
            } else {
                f10 = bVar.f3054a;
            }
            this.j = Math.max(f13, (f10 / 2.0f) + cVar.f2655b.f2650u.intValue());
            float f14 = this.k;
            if (bVar.c) {
                bVar.d(strB);
                f11 = bVar.f3055b;
            } else {
                f11 = bVar.f3055b;
            }
            float fMax = Math.max(f14, (f11 / 2.0f) + cVar.f2655b.f2651v.intValue());
            this.k = fMax;
            this.j = Math.max(this.j, fMax);
        }
        b bVar2 = cVar.f2655b;
        b bVar3 = cVar.f2655b;
        int i3 = cVar.k;
        int iIntValue = bVar2.x.intValue();
        if (f()) {
            iIntValue = bVar2.f2653z.intValue();
            Context context2 = (Context) weakReference.get();
            if (context2 != null) {
                iIntValue = G4.a.c(iIntValue, G4.a.b(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue - bVar2.f2631C.intValue());
            }
        }
        if (i3 == 0) {
            iIntValue -= Math.round(this.k);
        }
        int iIntValue2 = bVar2.f2630B.intValue() + iIntValue;
        int iIntValue3 = bVar3.f2648s.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.f2624g = rect3.bottom - iIntValue2;
        } else {
            this.f2624g = rect3.top + iIntValue2;
        }
        int iIntValue4 = f() ? bVar2.f2652y.intValue() : bVar3.w.intValue();
        if (i3 == 1) {
            iIntValue4 += f() ? cVar.j : cVar.f2661i;
        }
        int iIntValue5 = bVar2.f2629A.intValue() + iIntValue4;
        int iIntValue6 = bVar3.f2648s.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            this.f2623f = view.getLayoutDirection() == 0 ? (rect3.left - this.j) + iIntValue5 : (rect3.right + this.j) - iIntValue5;
        } else {
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            this.f2623f = view.getLayoutDirection() == 0 ? (rect3.right + this.j) - iIntValue5 : (rect3.left - this.j) + iIntValue5;
        }
        if (bVar2.f2632D.booleanValue()) {
            View viewD = d();
            if (viewD != null) {
                FrameLayout frameLayoutD = d();
                if (frameLayoutD == null || frameLayoutD.getId() != R.id.mtrl_anchor_parent) {
                    y6 = 0.0f;
                    x = 0.0f;
                } else if (viewD.getParent() instanceof View) {
                    y6 = viewD.getY();
                    x = viewD.getX();
                    viewD = (View) viewD.getParent();
                }
                y10 = viewD.getY() + (this.f2624g - this.k) + y6;
                x8 = viewD.getX() + (this.f2623f - this.j) + x;
                if (viewD.getParent() instanceof View) {
                    height = ((this.f2624g + this.k) - (((View) viewD.getParent()).getHeight() - viewD.getY())) + y6;
                } else {
                    height = 0.0f;
                }
                if (viewD.getParent() instanceof View) {
                    width = ((this.f2623f + this.j) - (((View) viewD.getParent()).getWidth() - viewD.getX())) + x;
                } else {
                    width = 0.0f;
                }
                if (y10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f2624g = Math.abs(y10) + this.f2624g;
                }
                if (x8 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f2623f = Math.abs(x8) + this.f2623f;
                }
                if (height > CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f2624g -= Math.abs(height);
                }
                if (width > CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f2623f -= Math.abs(width);
                }
            } else if (view.getParent() instanceof View) {
                float y11 = view.getY();
                x = view.getX();
                View view2 = (View) view.getParent();
                y6 = y11;
                viewD = view2;
                y10 = viewD.getY() + (this.f2624g - this.k) + y6;
                x8 = viewD.getX() + (this.f2623f - this.j) + x;
                if (viewD.getParent() instanceof View) {
                    height = ((this.f2624g + this.k) - (((View) viewD.getParent()).getHeight() - viewD.getY())) + y6;
                } else {
                    height = 0.0f;
                }
                if (viewD.getParent() instanceof View) {
                    width = ((this.f2623f + this.j) - (((View) viewD.getParent()).getWidth() - viewD.getX())) + x;
                } else {
                    width = 0.0f;
                }
                if (y10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f2624g = Math.abs(y10) + this.f2624g;
                }
                if (x8 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f2623f = Math.abs(x8) + this.f2623f;
                }
                if (height > CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f2624g -= Math.abs(height);
                }
                if (width > CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f2623f -= Math.abs(width);
                }
            }
        }
        float f15 = this.f2623f;
        float f16 = this.f2624g;
        float f17 = this.j;
        float f18 = this.k;
        rect2.set((int) (f15 - f17), (int) (f16 - f18), (int) (f15 + f17), (int) (f16 + f18));
        float f19 = this.f2626i;
        g gVar = this.f2620b;
        if (f19 != -1.0f) {
            j jVarE = gVar.f14079a.f14066a.e();
            jVarE.f14102e = new p031c5.a(f19);
            jVarE.f14103f = new p031c5.a(f19);
            jVarE.f14104g = new p031c5.a(f19);
            jVarE.f14105h = new p031c5.a(f19);
            gVar.setShapeAppearanceModel(jVarE.a());
        }
        if (rect.equals(rect2)) {
            return;
        }
        gVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.h
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        c cVar = this.f2622e;
        cVar.f2654a.f2640i = i3;
        cVar.f2655b.f2640i = i3;
        ((TextPaint) this.c.f3056d).setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
