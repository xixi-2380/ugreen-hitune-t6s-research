package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.activity.AbstractC0298a;
import androidx.core.view.AbstractC0872f0;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f7778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k1 f7779b;
    public k1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k1 f7780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k1 f7781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k1 f7782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k1 f7783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k1 f7784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0329h0 f7785i;
    public int j = 0;
    public int k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f7786l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7787m;

    public Z(TextView textView) {
        this.f7778a = textView;
        this.f7785i = new C0329h0(textView);
    }

    public static k1 c(Context context, C0353u c0353u, int i3) {
        ColorStateList colorStateListF;
        synchronized (c0353u) {
            colorStateListF = c0353u.f7957a.f(i3, context);
        }
        if (colorStateListF == null) {
            return null;
        }
        k1 k1Var = new k1();
        k1Var.f7886b = true;
        k1Var.c = colorStateListF;
        return k1Var;
    }

    public final void a(Drawable drawable, k1 k1Var) {
        if (drawable == null || k1Var == null) {
            return;
        }
        C0353u.e(drawable, k1Var, this.f7778a.getDrawableState());
    }

    public final void b() {
        k1 k1Var = this.f7779b;
        TextView textView = this.f7778a;
        if (k1Var != null || this.c != null || this.f7780d != null || this.f7781e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f7779b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.f7780d);
            a(compoundDrawables[3], this.f7781e);
        }
        if (this.f7782f == null && this.f7783g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f7782f);
        a(compoundDrawablesRelative[2], this.f7783g);
    }

    public final ColorStateList d() {
        k1 k1Var = this.f7784h;
        if (k1Var != null) {
            return (ColorStateList) k1Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        k1 k1Var = this.f7784h;
        if (k1Var != null) {
            return (PorterDuff.Mode) k1Var.f7887d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:228:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:230:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:233:0x03b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:238:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:240:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:243:? A[RETURN, SYNTHETIC] */
    public final void f(AttributeSet attributeSet, int i3) {
        boolean z10;
        boolean z11;
        String string;
        String string2;
        int i10;
        float dimensionPixelSize;
        int i11;
        ColorStateList colorStateList;
        int resourceId;
        int i12;
        int resourceId2;
        TextView textView = this.f7778a;
        Context context = textView.getContext();
        C0353u c0353uA = C0353u.a();
        int[] iArr = p092h.a.f30697h;
        com.ugreen.unisdk.h6magic.jl.operate.c cVarT = com.ugreen.unisdk.h6magic.jl.operate.c.t(context, attributeSet, iArr, i3);
        AbstractC0872f0.n(textView, textView.getContext(), iArr, attributeSet, (TypedArray) cVarT.c, i3, 0);
        TypedArray typedArray = (TypedArray) cVarT.c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f7779b = c(context, c0353uA, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.c = c(context, c0353uA, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f7780d = c(context, c0353uA, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f7781e = c(context, c0353uA, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f7782f = c(context, c0353uA, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f7783g = c(context, c0353uA, typedArray.getResourceId(6, 0));
        }
        cVarT.v();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = p092h.a.x;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(context, typedArrayObtainStyledAttributes);
            if (z12 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z10 = false;
                z11 = false;
            } else {
                z11 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z10 = true;
            }
            m(context, cVar);
            int i13 = Build.VERSION.SDK_INT;
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = (i13 < 26 || !typedArrayObtainStyledAttributes.hasValue(13)) ? null : typedArrayObtainStyledAttributes.getString(13);
            cVar.v();
        } else {
            z10 = false;
            z11 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = new com.ugreen.unisdk.h6magic.jl.operate.c(context, typedArrayObtainStyledAttributes2);
        if (!z12 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z11 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z10 = true;
        }
        boolean z13 = z11;
        int i14 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (i14 >= 26 && typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i14 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, CropImageView.DEFAULT_ASPECT_RATIO);
        }
        m(context, cVar2);
        cVar2.v();
        if (!z12 && z10) {
            textView.setAllCaps(z13);
        }
        Typeface typeface = this.f7786l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            X.d(textView, string);
        }
        if (string2 != null) {
            W.b(textView, W.a(string2));
        }
        C0329h0 c0329h0 = this.f7785i;
        Context context2 = c0329h0.j;
        int[] iArr3 = p092h.a.f30698i;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i3, 0);
        TextView textView2 = c0329h0.f7871i;
        AbstractC0872f0.n(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i3, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c0329h0.f7864a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i15 = 0; i15 < length; i15++) {
                    iArr4[i15] = typedArrayObtainTypedArray.getDimensionPixelSize(i15, -1);
                }
                c0329h0.f7868f = C0329h0.b(iArr4);
                c0329h0.i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c0329h0.j()) {
            c0329h0.f7864a = 0;
        } else if (c0329h0.f7864a == 1) {
            if (!c0329h0.f7869g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i12 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i12 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i12, 112.0f, displayMetrics);
                }
                float f10 = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c0329h0.k(dimension2, f10, dimension);
            }
            c0329h0.h();
        }
        if (C1.c && c0329h0.f7864a != 0) {
            int[] iArr5 = c0329h0.f7868f;
            if (iArr5.length > 0) {
                if (X.a(textView) != -1.0f) {
                    X.b(textView, Math.round(c0329h0.f7866d), Math.round(c0329h0.f7867e), Math.round(c0329h0.c), 0);
                } else {
                    X.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? c0353uA.b(resourceId4, context) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? c0353uA.b(resourceId5, context) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? c0353uA.b(resourceId6, context) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? c0353uA.b(resourceId7, context) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? c0353uA.b(resourceId8, context) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? c0353uA.b(resourceId9, context) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = T4.c.d(resourceId, context)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(AbstractC0343o0.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i10 = -1;
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i16 = typedValuePeekValue.data;
                int i17 = i16 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i16);
                i11 = i17;
                i10 = -1;
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != i10) {
                p095h3.d.Q(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != i10) {
                p095h3.d.R(textView, dimensionPixelSize3);
            }
            if (dimensionPixelSize != -1.0f) {
                if (i11 == i10) {
                    p095h3.d.S(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    AbstractC0298a.f(textView, i11, dimensionPixelSize);
                } else {
                    p095h3.d.S(textView, Math.round(TypedValue.applyDimension(i11, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        i10 = -1;
        dimensionPixelSize = -1.0f;
        i11 = i10;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i10) {
            p095h3.d.Q(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i10) {
            p095h3.d.R(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != -1.0f) {
            if (i11 == i10) {
                p095h3.d.S(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                AbstractC0298a.f(textView, i11, dimensionPixelSize);
            } else {
                p095h3.d.S(textView, Math.round(TypedValue.applyDimension(i11, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(int i3, Context context) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, p092h.a.x);
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f7778a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, CropImageView.DEFAULT_ASPECT_RATIO);
        }
        m(context, cVar);
        if (i10 >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            X.d(textView, string);
        }
        cVar.v();
        Typeface typeface = this.f7786l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void h(int i3, int i10, int i11, int i12) {
        C0329h0 c0329h0 = this.f7785i;
        if (c0329h0.j()) {
            DisplayMetrics displayMetrics = c0329h0.j.getResources().getDisplayMetrics();
            c0329h0.k(TypedValue.applyDimension(i12, i3, displayMetrics), TypedValue.applyDimension(i12, i10, displayMetrics), TypedValue.applyDimension(i12, i11, displayMetrics));
            if (c0329h0.h()) {
                c0329h0.a();
            }
        }
    }

    public final void i(int[] iArr, int i3) {
        C0329h0 c0329h0 = this.f7785i;
        if (c0329h0.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i3 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c0329h0.j.getResources().getDisplayMetrics();
                    for (int i10 = 0; i10 < length; i10++) {
                        iArrCopyOf[i10] = Math.round(TypedValue.applyDimension(i3, iArr[i10], displayMetrics));
                    }
                }
                c0329h0.f7868f = C0329h0.b(iArrCopyOf);
                if (!c0329h0.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c0329h0.f7869g = false;
            }
            if (c0329h0.h()) {
                c0329h0.a();
            }
        }
    }

    public final void j(int i3) {
        C0329h0 c0329h0 = this.f7785i;
        if (c0329h0.j()) {
            if (i3 == 0) {
                c0329h0.f7864a = 0;
                c0329h0.f7866d = -1.0f;
                c0329h0.f7867e = -1.0f;
                c0329h0.c = -1.0f;
                c0329h0.f7868f = new int[0];
                c0329h0.f7865b = false;
                return;
            }
            if (i3 != 1) {
                throw new IllegalArgumentException(p167n.B.b(i3, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c0329h0.j.getResources().getDisplayMetrics();
            c0329h0.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c0329h0.h()) {
                c0329h0.a();
            }
        }
    }

    public final void k(ColorStateList colorStateList) {
        if (this.f7784h == null) {
            this.f7784h = new k1();
        }
        k1 k1Var = this.f7784h;
        k1Var.c = colorStateList;
        k1Var.f7886b = colorStateList != null;
        this.f7779b = k1Var;
        this.c = k1Var;
        this.f7780d = k1Var;
        this.f7781e = k1Var;
        this.f7782f = k1Var;
        this.f7783g = k1Var;
    }

    public final void l(PorterDuff.Mode mode) {
        if (this.f7784h == null) {
            this.f7784h = new k1();
        }
        k1 k1Var = this.f7784h;
        k1Var.f7887d = mode;
        k1Var.f7885a = mode != null;
        this.f7779b = k1Var;
        this.c = k1Var;
        this.f7780d = k1Var;
        this.f7781e = k1Var;
        this.f7782f = k1Var;
        this.f7783g = k1Var;
    }

    public final void m(Context context, com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        String string;
        int i3 = this.j;
        TypedArray typedArray = (TypedArray) cVar.c;
        this.j = typedArray.getInt(2, i3);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int i11 = typedArray.getInt(11, -1);
            this.k = i11;
            if (i11 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f7787m = false;
                int i12 = typedArray.getInt(1, 1);
                if (i12 == 1) {
                    this.f7786l = Typeface.SANS_SERIF;
                    return;
                } else if (i12 == 2) {
                    this.f7786l = Typeface.SERIF;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f7786l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f7786l = null;
        int i13 = typedArray.hasValue(12) ? 12 : 10;
        int i14 = this.k;
        int i15 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceR = cVar.r(i13, this.j, new V(this, i14, i15, new WeakReference(this.f7778a)));
                if (typefaceR != null) {
                    if (i10 < 28 || this.k == -1) {
                        this.f7786l = typefaceR;
                    } else {
                        this.f7786l = Y.a(Typeface.create(typefaceR, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.f7787m = this.f7786l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f7786l != null || (string = typedArray.getString(i13)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.f7786l = Typeface.create(string, this.j);
        } else {
            this.f7786l = Y.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }
}
