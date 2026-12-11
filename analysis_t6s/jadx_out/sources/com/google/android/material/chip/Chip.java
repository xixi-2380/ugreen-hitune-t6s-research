package com.google.android.material.chip;

import C4.C0171f;
import Q3.l;
import Q4.a;
import Q4.b;
import Q4.c;
import Q4.d;
import Z4.e;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.material.internal.k;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import n0.f;
import p031c5.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Chip extends AppCompatCheckBox implements c, u, Checkable {
    public static final Rect w = new Rect();
    public static final int[] x = {R.attr.state_selected};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f21135y = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f21136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f21137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f21138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f21139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f21140i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f21141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f21143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f21144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f21145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f21146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f21147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f21148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f21149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f21150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f21151v;

    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(p112i5.a.a(context, attributeSet, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.ugreen.iot.R.attr.chipStyle);
        this.f21149t = new Rect();
        this.f21150u = new RectF();
        this.f21151v = new a(this, 0);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", AppStateModule.APP_STATE_BACKGROUND) != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        d dVar = new d(context2, attributeSet);
        Context context3 = dVar.f4244f0;
        int[] iArr = F4.a.f1701h;
        TypedArray typedArrayH = k.h(context3, attributeSet, iArr, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        dVar.f4220H1 = typedArrayH.hasValue(37);
        Context context4 = dVar.f4244f0;
        ColorStateList colorStateListU = com.ugreen.unisdk.h6magic.custom.ota.a.u(context4, typedArrayH, 24);
        if (dVar.f4263y != colorStateListU) {
            dVar.f4263y = colorStateListU;
            dVar.onStateChange(dVar.getState());
        }
        ColorStateList colorStateListU2 = com.ugreen.unisdk.h6magic.custom.ota.a.u(context4, typedArrayH, 11);
        if (dVar.f4265z != colorStateListU2) {
            dVar.f4265z = colorStateListU2;
            dVar.onStateChange(dVar.getState());
        }
        float dimension = typedArrayH.getDimension(19, CropImageView.DEFAULT_ASPECT_RATIO);
        if (dVar.f4210A != dimension) {
            dVar.f4210A = dimension;
            dVar.invalidateSelf();
            dVar.v();
        }
        if (typedArrayH.hasValue(12)) {
            dVar.B(typedArrayH.getDimension(12, CropImageView.DEFAULT_ASPECT_RATIO));
        }
        dVar.G(com.ugreen.unisdk.h6magic.custom.ota.a.u(context4, typedArrayH, 22));
        dVar.H(typedArrayH.getDimension(23, CropImageView.DEFAULT_ASPECT_RATIO));
        dVar.Q(com.ugreen.unisdk.h6magic.custom.ota.a.u(context4, typedArrayH, 36));
        String text = typedArrayH.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(dVar.f4216F, text);
        K3.b bVar = dVar.f4251l0;
        if (!zEquals) {
            dVar.f4216F = text;
            bVar.c = true;
            dVar.invalidateSelf();
            dVar.v();
        }
        e eVar = (!typedArrayH.hasValue(0) || (resourceId3 = typedArrayH.getResourceId(0, 0)) == 0) ? null : new e(context4, resourceId3);
        eVar.k = typedArrayH.getDimension(1, eVar.k);
        bVar.e(eVar, context4);
        int i3 = typedArrayH.getInt(3, 0);
        if (i3 == 1) {
            dVar.f4264y1 = TextUtils.TruncateAt.START;
        } else if (i3 == 2) {
            dVar.f4264y1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i3 == 3) {
            dVar.f4264y1 = TextUtils.TruncateAt.END;
        }
        dVar.F(typedArrayH.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            dVar.F(typedArrayH.getBoolean(15, false));
        }
        dVar.C(com.ugreen.unisdk.h6magic.custom.ota.a.y(context4, typedArrayH, 14));
        if (typedArrayH.hasValue(17)) {
            dVar.E(com.ugreen.unisdk.h6magic.custom.ota.a.u(context4, typedArrayH, 17));
        }
        dVar.D(typedArrayH.getDimension(16, -1.0f));
        dVar.N(typedArrayH.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            dVar.N(typedArrayH.getBoolean(26, false));
        }
        dVar.I(com.ugreen.unisdk.h6magic.custom.ota.a.y(context4, typedArrayH, 25));
        dVar.M(com.ugreen.unisdk.h6magic.custom.ota.a.u(context4, typedArrayH, 30));
        dVar.K(typedArrayH.getDimension(28, CropImageView.DEFAULT_ASPECT_RATIO));
        dVar.x(typedArrayH.getBoolean(6, false));
        dVar.A(typedArrayH.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            dVar.A(typedArrayH.getBoolean(8, false));
        }
        dVar.y(com.ugreen.unisdk.h6magic.custom.ota.a.y(context4, typedArrayH, 7));
        if (typedArrayH.hasValue(9)) {
            dVar.z(com.ugreen.unisdk.h6magic.custom.ota.a.u(context4, typedArrayH, 9));
        }
        dVar.V = (!typedArrayH.hasValue(39) || (resourceId2 = typedArrayH.getResourceId(39, 0)) == 0) ? null : G4.b.a(resourceId2, context4);
        dVar.f4234W = (!typedArrayH.hasValue(33) || (resourceId = typedArrayH.getResourceId(33, 0)) == 0) ? null : G4.b.a(resourceId, context4);
        float dimension2 = typedArrayH.getDimension(21, CropImageView.DEFAULT_ASPECT_RATIO);
        if (dVar.f4235X != dimension2) {
            dVar.f4235X = dimension2;
            dVar.invalidateSelf();
            dVar.v();
        }
        dVar.P(typedArrayH.getDimension(35, CropImageView.DEFAULT_ASPECT_RATIO));
        dVar.O(typedArrayH.getDimension(34, CropImageView.DEFAULT_ASPECT_RATIO));
        float dimension3 = typedArrayH.getDimension(41, CropImageView.DEFAULT_ASPECT_RATIO);
        if (dVar.f4238a0 != dimension3) {
            dVar.f4238a0 = dimension3;
            dVar.invalidateSelf();
            dVar.v();
        }
        float dimension4 = typedArrayH.getDimension(40, CropImageView.DEFAULT_ASPECT_RATIO);
        if (dVar.f4239b0 != dimension4) {
            dVar.f4239b0 = dimension4;
            dVar.invalidateSelf();
            dVar.v();
        }
        dVar.L(typedArrayH.getDimension(29, CropImageView.DEFAULT_ASPECT_RATIO));
        dVar.J(typedArrayH.getDimension(27, CropImageView.DEFAULT_ASPECT_RATIO));
        float dimension5 = typedArrayH.getDimension(13, CropImageView.DEFAULT_ASPECT_RATIO);
        if (dVar.f4243e0 != dimension5) {
            dVar.f4243e0 = dimension5;
            dVar.invalidateSelf();
            dVar.v();
        }
        dVar.f4218G1 = typedArrayH.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayH.recycle();
        k.a(context2, attributeSet, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action);
        k.b(context2, attributeSet, iArr, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action);
        this.f21143n = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f21145p = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(k.e(48, getContext()))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(dVar);
        dVar.j(W.e(this));
        k.a(context2, attributeSet, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action);
        k.b(context2, attributeSet, iArr, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.ugreen.iot.R.attr.chipStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f21147r = new b(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new Z.a(2, this));
        }
        setChecked(this.j);
        setText(dVar.f4216F);
        setEllipsize(dVar.f4264y1);
        h();
        if (!this.f21136e.f4213C1) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.f21143n) {
            setMinHeight(this.f21145p);
        }
        this.f21144o = getLayoutDirection();
        super.setOnCheckedChangeListener(new io.mimi.sdk.authflow.step.signup.terms.a(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f21150u;
        rectF.setEmpty();
        if (d() && this.f21139h != null) {
            d dVar = this.f21136e;
            Rect bounds = dVar.getBounds();
            rectF.setEmpty();
            if (dVar.T()) {
                float f10 = dVar.f4243e0 + dVar.f4242d0 + dVar.f4228P + dVar.f4241c0 + dVar.f4239b0;
                if (dVar.getLayoutDirection() == 0) {
                    float f11 = bounds.right;
                    rectF.right = f11;
                    rectF.left = f11 - f10;
                } else {
                    float f12 = bounds.left;
                    rectF.left = f12;
                    rectF.right = f12 + f10;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i3 = (int) closeIconTouchBounds.left;
        int i10 = (int) closeIconTouchBounds.top;
        int i11 = (int) closeIconTouchBounds.right;
        int i12 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f21149t;
        rect.set(i3, i10, i11, i12);
        return rect;
    }

    private e getTextAppearance() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return (e) dVar.f4251l0.f3059g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f21141l != z10) {
            this.f21141l = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.k != z10) {
            this.k = z10;
            refreshDrawableState();
        }
    }

    public final void c(int i3) {
        this.f21145p = i3;
        if (!this.f21143n) {
            InsetDrawable insetDrawable = this.f21137f;
            if (insetDrawable == null) {
                int[] iArr = p004a5.a.f7348a;
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f21137f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = p004a5.a.f7348a;
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i3 - ((int) this.f21136e.f4210A));
        int iMax2 = Math.max(0, i3 - this.f21136e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f21137f;
            if (insetDrawable2 == null) {
                int[] iArr3 = p004a5.a.f7348a;
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f21137f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = p004a5.a.f7348a;
                    f();
                    return;
                }
                return;
            }
        }
        int i10 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i11 = iMax > 0 ? iMax / 2 : 0;
        if (this.f21137f != null) {
            Rect rect = new Rect();
            this.f21137f.getPadding(rect);
            if (rect.top == i11 && rect.bottom == i11 && rect.left == i10 && rect.right == i10) {
                int[] iArr5 = p004a5.a.f7348a;
                f();
                return;
            }
        }
        if (getMinHeight() != i3) {
            setMinHeight(i3);
        }
        if (getMinWidth() != i3) {
            setMinWidth(i3);
        }
        this.f21137f = new InsetDrawable((Drawable) this.f21136e, i10, i11, i10, i11);
        int[] iArr6 = p004a5.a.f7348a;
        f();
    }

    public final boolean d() {
        d dVar = this.f21136e;
        if (dVar == null) {
            return false;
        }
        Object obj = dVar.f4225M;
        if (obj == null) {
            obj = null;
        } else if (obj instanceof p108i0.a) {
            obj = null;
        }
        return obj != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f21148s) {
            return this.f21147r.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f21148s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.f21147r;
        if (!bVar.dispatchKeyEvent(keyEvent) || bVar.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i3;
        int i10;
        super.drawableStateChanged();
        d dVar = this.f21136e;
        boolean zW = false;
        if (dVar != null && d.u(dVar.f4225M)) {
            d dVar2 = this.f21136e;
            ?? IsEnabled = isEnabled();
            if (this.f21142m) {
                i3 = IsEnabled;
                i3 = IsEnabled + 1;
            }
            i3 = IsEnabled;
            int i11 = i3;
            if (this.f21141l) {
                i11 = i3 + 1;
            }
            int i12 = i11;
            if (this.k) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (isChecked()) {
                i13 = i12 + 1;
            }
            int[] iArr = new int[i13];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (this.f21142m) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f21141l) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.k) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            if (!Arrays.equals(dVar2.f4256p1, iArr)) {
                dVar2.f4256p1 = iArr;
                if (dVar2.T()) {
                    zW = dVar2.w(dVar2.getState(), iArr);
                }
            }
        }
        if (zW) {
            invalidate();
        }
    }

    public final void e() {
        d dVar;
        if (!d() || (dVar = this.f21136e) == null || !dVar.f4224L || this.f21139h == null) {
            AbstractC0872f0.o(this, null);
            this.f21148s = false;
        } else {
            AbstractC0872f0.o(this, this.f21147r);
            this.f21148s = true;
        }
    }

    public final void f() {
        this.f21138g = new RippleDrawable(p004a5.a.c(this.f21136e.f4215E), getBackgroundDrawable(), null);
        this.f21136e.getClass();
        RippleDrawable rippleDrawable = this.f21138g;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        d dVar;
        if (TextUtils.isEmpty(getText()) || (dVar = this.f21136e) == null) {
            return;
        }
        int iR = (int) (dVar.r() + dVar.f4243e0 + dVar.f4239b0);
        d dVar2 = this.f21136e;
        int iQ = (int) (dVar2.q() + dVar2.f4235X + dVar2.f4238a0);
        if (this.f21137f != null) {
            Rect rect = new Rect();
            this.f21137f.getPadding(rect);
            iQ += rect.left;
            iR += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setPaddingRelative(iQ, paddingTop, iR, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f21146q)) {
            return this.f21146q;
        }
        d dVar = this.f21136e;
        if (dVar == null || !dVar.f4230R) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f21137f;
        return insetDrawable == null ? this.f21136e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4232T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4233U;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4265z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        d dVar = this.f21136e;
        return dVar != null ? Math.max(CropImageView.DEFAULT_ASPECT_RATIO, dVar.s()) : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public Drawable getChipDrawable() {
        return this.f21136e;
    }

    public float getChipEndPadding() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4243e0 : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        d dVar = this.f21136e;
        if (dVar == null || (drawable = dVar.f4219H) == 0) {
            return null;
        }
        if (!(drawable instanceof p108i0.a)) {
            return drawable;
        }
        return null;
    }

    public float getChipIconSize() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4222J : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public ColorStateList getChipIconTint() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4221I;
        }
        return null;
    }

    public float getChipMinHeight() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4210A : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public float getChipStartPadding() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4235X : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public ColorStateList getChipStrokeColor() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4212C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4214D : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        d dVar = this.f21136e;
        if (dVar == null || (drawable = dVar.f4225M) == 0) {
            return null;
        }
        if (!(drawable instanceof p108i0.a)) {
            return drawable;
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4229Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4242d0 : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public float getCloseIconSize() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4228P : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public float getCloseIconStartPadding() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4241c0 : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public ColorStateList getCloseIconTint() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4227O;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4264y1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f21148s) {
            b bVar = this.f21147r;
            if (bVar.getKeyboardFocusedVirtualViewId() == 1 || bVar.getAccessibilityFocusedVirtualViewId() == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public G4.b getHideMotionSpec() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4234W;
        }
        return null;
    }

    public float getIconEndPadding() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4237Z : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public float getIconStartPadding() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4236Y : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public ColorStateList getRippleColor() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.f4215E;
        }
        return null;
    }

    public p031c5.k getShapeAppearanceModel() {
        return this.f21136e.f14079a.f14066a;
    }

    public G4.b getShowMotionSpec() {
        d dVar = this.f21136e;
        if (dVar != null) {
            return dVar.V;
        }
        return null;
    }

    public float getTextEndPadding() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4239b0 : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public float getTextStartPadding() {
        d dVar = this.f21136e;
        return dVar != null ? dVar.f4238a0 : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final void h() {
        TextPaint paint = getPaint();
        d dVar = this.f21136e;
        if (dVar != null) {
            paint.drawableState = dVar.getState();
        }
        e textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f21151v);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l.X(this, this.f21136e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, x);
        }
        d dVar = this.f21136e;
        if (dVar != null && dVar.f4230R) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21135y);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i3, Rect rect) {
        super.onFocusChanged(z10, i3, rect);
        if (this.f21148s) {
            this.f21147r.onFocusChanged(z10, i3, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        d dVar = this.f21136e;
        accessibilityNodeInfo.setCheckable(dVar != null && dVar.f4230R);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i3) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i3);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        if (this.f21144o != i3) {
            this.f21144o = i3;
            g();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.k) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.k) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f21139h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f21148s) {
                        this.f21147r.sendEventForVirtualView(1, 1);
                    }
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f21146q = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f21138g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f21138g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i3) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.x(z10);
        }
    }

    public void setCheckableResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.x(dVar.f4244f0.getResources().getBoolean(i3));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        d dVar = this.f21136e;
        if (dVar == null) {
            this.j = z10;
        } else if (dVar.f4230R) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.y(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i3) {
        setCheckedIconVisible(i3);
    }

    public void setCheckedIconResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.y(kotlin.reflect.full.a.v(i3, dVar.f4244f0));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.z(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.z(T4.c.d(i3, dVar.f4244f0));
        }
    }

    public void setCheckedIconVisible(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.A(dVar.f4244f0.getResources().getBoolean(i3));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        d dVar = this.f21136e;
        if (dVar == null || dVar.f4265z == colorStateList) {
            return;
        }
        dVar.f4265z = colorStateList;
        dVar.onStateChange(dVar.getState());
    }

    public void setChipBackgroundColorResource(int i3) {
        ColorStateList colorStateListD;
        d dVar = this.f21136e;
        if (dVar == null || dVar.f4265z == (colorStateListD = T4.c.d(i3, dVar.f4244f0))) {
            return;
        }
        dVar.f4265z = colorStateListD;
        dVar.onStateChange(dVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.B(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.B(dVar.f4244f0.getResources().getDimension(i3));
        }
    }

    public void setChipDrawable(d dVar) {
        d dVar2 = this.f21136e;
        if (dVar2 != dVar) {
            if (dVar2 != null) {
                dVar2.x1 = new WeakReference(null);
            }
            this.f21136e = dVar;
            dVar.f4213C1 = false;
            dVar.x1 = new WeakReference(this);
            c(this.f21145p);
        }
    }

    public void setChipEndPadding(float f10) {
        d dVar = this.f21136e;
        if (dVar == null || dVar.f4243e0 == f10) {
            return;
        }
        dVar.f4243e0 = f10;
        dVar.invalidateSelf();
        dVar.v();
    }

    public void setChipEndPaddingResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            float dimension = dVar.f4244f0.getResources().getDimension(i3);
            if (dVar.f4243e0 != dimension) {
                dVar.f4243e0 = dimension;
                dVar.invalidateSelf();
                dVar.v();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.C(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i3) {
        setChipIconVisible(i3);
    }

    public void setChipIconResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.C(kotlin.reflect.full.a.v(i3, dVar.f4244f0));
        }
    }

    public void setChipIconSize(float f10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.D(f10);
        }
    }

    public void setChipIconSizeResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.D(dVar.f4244f0.getResources().getDimension(i3));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.E(colorStateList);
        }
    }

    public void setChipIconTintResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.E(T4.c.d(i3, dVar.f4244f0));
        }
    }

    public void setChipIconVisible(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.F(dVar.f4244f0.getResources().getBoolean(i3));
        }
    }

    public void setChipMinHeight(float f10) {
        d dVar = this.f21136e;
        if (dVar == null || dVar.f4210A == f10) {
            return;
        }
        dVar.f4210A = f10;
        dVar.invalidateSelf();
        dVar.v();
    }

    public void setChipMinHeightResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            float dimension = dVar.f4244f0.getResources().getDimension(i3);
            if (dVar.f4210A != dimension) {
                dVar.f4210A = dimension;
                dVar.invalidateSelf();
                dVar.v();
            }
        }
    }

    public void setChipStartPadding(float f10) {
        d dVar = this.f21136e;
        if (dVar == null || dVar.f4235X == f10) {
            return;
        }
        dVar.f4235X = f10;
        dVar.invalidateSelf();
        dVar.v();
    }

    public void setChipStartPaddingResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            float dimension = dVar.f4244f0.getResources().getDimension(i3);
            if (dVar.f4235X != dimension) {
                dVar.f4235X = dimension;
                dVar.invalidateSelf();
                dVar.v();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.G(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.G(T4.c.d(i3, dVar.f4244f0));
        }
    }

    public void setChipStrokeWidth(float f10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.H(f10);
        }
    }

    public void setChipStrokeWidthResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.H(dVar.f4244f0.getResources().getDimension(i3));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i3) {
        setText(getResources().getString(i3));
    }

    public void setCloseIcon(Drawable drawable) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.I(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        d dVar = this.f21136e;
        if (dVar == null || dVar.f4229Q == charSequence) {
            return;
        }
        String str = n0.b.f36095b;
        n0.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? n0.b.f36097e : n0.b.f36096d;
        bVar.getClass();
        C0171f c0171f = f.f36103a;
        dVar.f4229Q = bVar.c(charSequence);
        dVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i3) {
        setCloseIconVisible(i3);
    }

    public void setCloseIconEndPadding(float f10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.J(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.J(dVar.f4244f0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.I(kotlin.reflect.full.a.v(i3, dVar.f4244f0));
        }
        e();
    }

    public void setCloseIconSize(float f10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.K(f10);
        }
    }

    public void setCloseIconSizeResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.K(dVar.f4244f0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconStartPadding(float f10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.L(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.L(dVar.f4244f0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.M(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.M(T4.c.d(i3, dVar.f4244f0));
        }
    }

    public void setCloseIconVisible(int i3) {
        setCloseIconVisible(getResources().getBoolean(i3));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i10, int i11, int i12) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i3, i10, i11, i12);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i3, int i10, int i11, int i12) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i3, i10, i11, i12);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.j(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f21136e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.f4264y1 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f21143n = z10;
        c(this.f21145p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i3) {
        if (i3 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i3);
        }
    }

    public void setHideMotionSpec(G4.b bVar) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.f4234W = bVar;
        }
    }

    public void setHideMotionSpecResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.f4234W = G4.b.a(i3, dVar.f4244f0);
        }
    }

    public void setIconEndPadding(float f10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.O(f10);
        }
    }

    public void setIconEndPaddingResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.O(dVar.f4244f0.getResources().getDimension(i3));
        }
    }

    public void setIconStartPadding(float f10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.P(f10);
        }
    }

    public void setIconStartPaddingResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.P(dVar.f4244f0.getResources().getDimension(i3));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
        if (this.f21136e == null) {
            return;
        }
        super.setLayoutDirection(i3);
    }

    @Override // android.widget.TextView
    public void setLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i3) {
        super.setMaxWidth(i3);
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.f4218G1 = i3;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i3);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f21140i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f21139h = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.Q(colorStateList);
        }
        this.f21136e.getClass();
        f();
    }

    public void setRippleColorResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.Q(T4.c.d(i3, dVar.f4244f0));
            this.f21136e.getClass();
            f();
        }
    }

    @Override // p031c5.u
    public void setShapeAppearanceModel(p031c5.k kVar) {
        this.f21136e.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(G4.b bVar) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.V = bVar;
        }
    }

    public void setShowMotionSpecResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.V = G4.b.a(i3, dVar.f4244f0);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        d dVar = this.f21136e;
        if (dVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(dVar.f4213C1 ? null : charSequence, bufferType);
        d dVar2 = this.f21136e;
        if (dVar2 == null || TextUtils.equals(dVar2.f4216F, charSequence)) {
            return;
        }
        dVar2.f4216F = charSequence;
        dVar2.f4251l0.c = true;
        dVar2.invalidateSelf();
        dVar2.v();
    }

    public void setTextAppearance(e eVar) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.f4251l0.e(eVar, dVar.f4244f0);
        }
        h();
    }

    public void setTextAppearanceResource(int i3) {
        setTextAppearance(getContext(), i3);
    }

    public void setTextEndPadding(float f10) {
        d dVar = this.f21136e;
        if (dVar == null || dVar.f4239b0 == f10) {
            return;
        }
        dVar.f4239b0 = f10;
        dVar.invalidateSelf();
        dVar.v();
    }

    public void setTextEndPaddingResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            float dimension = dVar.f4244f0.getResources().getDimension(i3);
            if (dVar.f4239b0 != dimension) {
                dVar.f4239b0 = dimension;
                dVar.invalidateSelf();
                dVar.v();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i3, float f10) {
        super.setTextSize(i3, f10);
        d dVar = this.f21136e;
        if (dVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i3, f10, getResources().getDisplayMetrics());
            K3.b bVar = dVar.f4251l0;
            e eVar = (e) bVar.f3059g;
            if (eVar != null) {
                eVar.k = fApplyDimension;
                ((TextPaint) bVar.f3056d).setTextSize(fApplyDimension);
                dVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f10) {
        d dVar = this.f21136e;
        if (dVar == null || dVar.f4238a0 == f10) {
            return;
        }
        dVar.f4238a0 = f10;
        dVar.invalidateSelf();
        dVar.v();
    }

    public void setTextStartPaddingResource(int i3) {
        d dVar = this.f21136e;
        if (dVar != null) {
            float dimension = dVar.f4244f0.getResources().getDimension(i3);
            if (dVar.f4238a0 != dimension) {
                dVar.f4238a0 = dimension;
                dVar.invalidateSelf();
                dVar.v();
            }
        }
    }

    public void setCloseIconVisible(boolean z10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.N(z10);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.A(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        d dVar = this.f21136e;
        if (dVar != null) {
            dVar.F(z10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        d dVar = this.f21136e;
        if (dVar != null) {
            Context context2 = dVar.f4244f0;
            dVar.f4251l0.e(new e(context2, i3), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i3) {
        super.setTextAppearance(i3);
        d dVar = this.f21136e;
        if (dVar != null) {
            Context context = dVar.f4244f0;
            dVar.f4251l0.e(new e(context, i3), context);
        }
        h();
    }

    public void setInternalOnCheckedChangeListener(com.google.android.material.internal.e eVar) {
    }
}
