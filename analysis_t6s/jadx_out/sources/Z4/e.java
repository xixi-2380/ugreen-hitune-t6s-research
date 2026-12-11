package Z4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import com.yalantis.ucrop.view.CropImageView;
import p081g0.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f6551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6552b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f6555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f6556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f6558i;
    public final ColorStateList j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6560m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f6561n;

    public e(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, F4.a.f1691J);
        this.k = typedArrayObtainStyledAttributes.getDimension(0, CropImageView.DEFAULT_ASPECT_RATIO);
        this.j = com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 3);
        com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 4);
        com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 5);
        this.c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f6553d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i10 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f6559l = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
        this.f6552b = typedArrayObtainStyledAttributes.getString(i10);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f6551a = com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 6);
        this.f6554e = typedArrayObtainStyledAttributes.getFloat(7, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f6555f = typedArrayObtainStyledAttributes.getFloat(8, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f6556g = typedArrayObtainStyledAttributes.getFloat(9, CropImageView.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i3, F4.a.f1714y);
        this.f6557h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f6558i = typedArrayObtainStyledAttributes2.getFloat(0, CropImageView.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f6561n;
        int i3 = this.c;
        if (typeface == null && (str = this.f6552b) != null) {
            this.f6561n = Typeface.create(str, i3);
        }
        if (this.f6561n == null) {
            int i10 = this.f6553d;
            if (i10 == 1) {
                this.f6561n = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f6561n = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f6561n = Typeface.DEFAULT;
            } else {
                this.f6561n = Typeface.MONOSPACE;
            }
            this.f6561n = Typeface.create(this.f6561n, i3);
        }
    }

    public final Typeface b(Context context) {
        if (this.f6560m) {
            return this.f6561n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = k.a(this.f6559l, context);
                this.f6561n = typefaceA;
                if (typefaceA != null) {
                    this.f6561n = Typeface.create(typefaceA, this.c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f6552b, e10);
            }
        }
        a();
        this.f6560m = true;
        return this.f6561n;
    }

    public final void c(Context context, p058e3.a aVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i3 = this.f6559l;
        if (i3 == 0) {
            this.f6560m = true;
        }
        if (this.f6560m) {
            aVar.v(this.f6561n, true);
            return;
        }
        try {
            c cVar = new c(this, aVar);
            ThreadLocal threadLocal = k.f30444a;
            if (context.isRestricted()) {
                cVar.a(-4);
            } else {
                k.b(context, i3, new TypedValue(), 0, cVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f6560m = true;
            aVar.u(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f6552b, e10);
            this.f6560m = true;
            aVar.u(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceB = null;
        int i3 = this.f6559l;
        if (i3 != 0) {
            ThreadLocal threadLocal = k.f30444a;
            if (!context.isRestricted()) {
                typefaceB = k.b(context, i3, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, p058e3.a aVar) {
        f(context, textPaint, aVar);
        ColorStateList colorStateList = this.j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f6551a;
        textPaint.setShadowLayer(this.f6556g, this.f6554e, this.f6555f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, p058e3.a aVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f6561n);
        c(context, new d(this, context, textPaint, aVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceB = f.b(context.getResources().getConfiguration(), typeface);
        if (typefaceB != null) {
            typeface = typefaceB;
        }
        textPaint.setTypeface(typeface);
        int i3 = (~typeface.getStyle()) & this.c;
        textPaint.setFakeBoldText((i3 & 1) != 0);
        textPaint.setTextSkewX((i3 & 2) != 0 ? -0.25f : CropImageView.DEFAULT_ASPECT_RATIO);
        textPaint.setTextSize(this.k);
        if (this.f6557h) {
            textPaint.setLetterSpacing(this.f6558i);
        }
    }
}
