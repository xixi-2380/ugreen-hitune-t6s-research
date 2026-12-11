package com.google.android.material.textfield;

import C4.C0171f;
import H4.f;
import Q3.l;
import Y0.B;
import Y0.C0282h;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AbstractC0343o0;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0353u;
import androidx.compose.foundation.text.o;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.Z;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.b;
import com.reactnativecommunity.webview.i;
import com.ugreen.unisdk.h6magic.jl.operate.c;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import p031c5.e;
import p031c5.g;
import p031c5.j;
import p031c5.k;
import p085g5.m;
import p085g5.n;
import p085g5.q;
import p085g5.r;
import p085g5.t;
import p085g5.v;
import p085g5.w;
import p085g5.x;
import p085g5.y;
import p085g5.z;
import p112i5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final int[][] f21397y1 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f21398A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ColorStateList f21399B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f21400C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public CharSequence f21401D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f21402E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public g f21403F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public g f21404G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public StateListDrawable f21405H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f21406I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public g f21407J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public g f21408K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public k f21409L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f21410M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final int f21411N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f21412O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f21413P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f21414Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f21415R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f21416S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f21417T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f21418U;
    public final Rect V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Rect f21419W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f21420a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RectF f21421a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f21422b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Typeface f21423b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f21424b1;
    public final n c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorDrawable f21425c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EditText f21426d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f21427d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f21428e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final LinkedHashSet f21429e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21430f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorDrawable f21431f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21432g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f21433g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21434h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f21435h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21436i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ColorStateList f21437i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f21438i1;
    public final r j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ColorStateList f21439j0;
    public boolean k;
    public int k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public ValueAnimator f21440k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21441l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f21442l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21443m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f21444m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y f21445n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ColorStateList f21446n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatTextView f21447o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f21448o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f21449p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f21450p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public boolean f21451p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21452q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f21453q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f21454r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f21455r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f21456s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f21457s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AppCompatTextView f21458t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f21459t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f21460u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f21461u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f21462v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final b f21463v0;
    public boolean v1;
    public C0282h w;
    public C0282h x;
    public boolean x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f21464y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f21465z;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, com.ugreen.iot.R.attr.textInputStyle, com.ugreen.iot.R.style.Widget_Design_TextInputLayout), attributeSet, com.ugreen.iot.R.attr.textInputStyle);
        this.f21430f = -1;
        this.f21432g = -1;
        this.f21434h = -1;
        this.f21436i = -1;
        this.j = new r(this);
        this.f21445n = new i(8);
        this.V = new Rect();
        this.f21419W = new Rect();
        this.f21421a0 = new RectF();
        this.f21429e0 = new LinkedHashSet();
        b bVar = new b(this);
        this.f21463v0 = bVar;
        this.x1 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f21420a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = G4.a.f2123a;
        bVar.f21266W = linearInterpolator;
        bVar.i(false);
        bVar.V = linearInterpolator;
        bVar.i(false);
        bVar.l(8388659);
        c cVarI = com.google.android.material.internal.k.i(context2, attributeSet, F4.a.f1693L, com.ugreen.iot.R.attr.textInputStyle, com.ugreen.iot.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        v vVar = new v(this, cVarI);
        this.f21422b = vVar;
        TypedArray typedArray = (TypedArray) cVarI.c;
        this.f21400C = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.f21438i1 = typedArray.getBoolean(47, true);
        this.f21424b1 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.f21409L = k.b(context2, attributeSet, com.ugreen.iot.R.attr.textInputStyle, com.ugreen.iot.R.style.Widget_Design_TextInputLayout).a();
        this.f21411N = context2.getResources().getDimensionPixelOffset(com.ugreen.iot.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f21413P = typedArray.getDimensionPixelOffset(9, 0);
        this.f21415R = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f21416S = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f21414Q = this.f21415R;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        j jVarE = this.f21409L.e();
        if (dimension >= CropImageView.DEFAULT_ASPECT_RATIO) {
            jVarE.f14102e = new p031c5.a(dimension);
        }
        if (dimension2 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            jVarE.f14103f = new p031c5.a(dimension2);
        }
        if (dimension3 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            jVarE.f14104g = new p031c5.a(dimension3);
        }
        if (dimension4 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            jVarE.f14105h = new p031c5.a(dimension4);
        }
        this.f21409L = jVarE.a();
        ColorStateList colorStateListV = com.ugreen.unisdk.h6magic.custom.ota.a.v(context2, cVarI, 7);
        if (colorStateListV != null) {
            int defaultColor = colorStateListV.getDefaultColor();
            this.f21448o0 = defaultColor;
            this.f21418U = defaultColor;
            if (colorStateListV.isStateful()) {
                this.f21450p0 = colorStateListV.getColorForState(new int[]{-16842910}, -1);
                this.f21453q0 = colorStateListV.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f21455r0 = colorStateListV.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f21453q0 = this.f21448o0;
                ColorStateList colorStateListD = T4.c.d(com.ugreen.iot.R.color.mtrl_filled_background_color, context2);
                this.f21450p0 = colorStateListD.getColorForState(new int[]{-16842910}, -1);
                this.f21455r0 = colorStateListD.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f21418U = 0;
            this.f21448o0 = 0;
            this.f21450p0 = 0;
            this.f21453q0 = 0;
            this.f21455r0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListO = cVarI.o(1);
            this.f21439j0 = colorStateListO;
            this.f21437i0 = colorStateListO;
        }
        ColorStateList colorStateListV2 = com.ugreen.unisdk.h6magic.custom.ota.a.v(context2, cVarI, 14);
        this.f21444m0 = typedArray.getColor(14, 0);
        this.k0 = context2.getColor(com.ugreen.iot.R.color.mtrl_textinput_default_box_stroke_color);
        this.f21457s0 = context2.getColor(com.ugreen.iot.R.color.mtrl_textinput_disabled_color);
        this.f21442l0 = context2.getColor(com.ugreen.iot.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListV2 != null) {
            setBoxStrokeColorStateList(colorStateListV2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(com.ugreen.unisdk.h6magic.custom.ota.a.v(context2, cVarI, 15));
        }
        if (typedArray.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(49, 0));
        }
        this.f21398A = cVarI.o(24);
        this.f21399B = cVarI.o(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i3 = typedArray.getInt(34, 1);
        boolean z10 = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z11 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(57, 0);
        CharSequence text3 = typedArray.getText(56);
        boolean z12 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.f21452q = typedArray.getResourceId(22, 0);
        this.f21449p = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i3);
        setCounterOverflowTextAppearance(this.f21449p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f21452q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(cVarI.o(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(cVarI.o(46));
        }
        if (typedArray.hasValue(50)) {
            setHintTextColor(cVarI.o(50));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(cVarI.o(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(cVarI.o(21));
        }
        if (typedArray.hasValue(58)) {
            setPlaceholderTextColor(cVarI.o(58));
        }
        n nVar = new n(this, cVarI);
        this.c = nVar;
        boolean z13 = typedArray.getBoolean(0, true);
        cVarI.v();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setImportantForAccessibility(2);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26 && i10 >= 26) {
            Z.b(this, 1);
        }
        frameLayout.addView(vVar);
        frameLayout.addView(nVar);
        addView(frameLayout);
        setEnabled(z13);
        setHelperTextEnabled(z11);
        setErrorEnabled(z10);
        setCounterEnabled(z12);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f21426d;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.f21403F;
        }
        int iX = J.c.x(com.ugreen.iot.R.attr.colorControlHighlight, this.f21426d);
        int i3 = this.f21412O;
        int[][] iArr = f21397y1;
        if (i3 != 2) {
            if (i3 != 1) {
                return null;
            }
            g gVar = this.f21403F;
            int i10 = this.f21418U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{J.c.N(iX, 0.1f, i10), i10}), gVar, gVar);
        }
        Context context = getContext();
        g gVar2 = this.f21403F;
        TypedValue typedValueS = com.th3rdwave.safeareacontext.g.S(context, com.ugreen.iot.R.attr.colorSurface, "TextInputLayout");
        int i11 = typedValueS.resourceId;
        int color = i11 != 0 ? context.getColor(i11) : typedValueS.data;
        g gVar3 = new g(gVar2.f14079a.f14066a);
        int iN = J.c.N(iX, 0.1f, color);
        gVar3.k(new ColorStateList(iArr, new int[]{iN, 0}));
        gVar3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iN, color});
        g gVar4 = new g(gVar2.f14079a.f14066a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f21405H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f21405H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f21405H.addState(new int[0], f(false));
        }
        return this.f21405H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f21404G == null) {
            this.f21404G = f(true);
        }
        return this.f21404G;
    }

    public static void k(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z10);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f21426d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f21426d = editText;
        int i3 = this.f21430f;
        if (i3 != -1) {
            setMinEms(i3);
        } else {
            setMinWidth(this.f21434h);
        }
        int i10 = this.f21432g;
        if (i10 != -1) {
            setMaxEms(i10);
        } else {
            setMaxWidth(this.f21436i);
        }
        this.f21406I = false;
        i();
        setTextInputAccessibilityDelegate(new x(this));
        Typeface typeface = this.f21426d.getTypeface();
        b bVar = this.f21463v0;
        boolean zM = bVar.m(typeface);
        boolean zO = bVar.o(typeface);
        if (zM || zO) {
            bVar.i(false);
        }
        float textSize = this.f21426d.getTextSize();
        if (bVar.f21288l != textSize) {
            bVar.f21288l = textSize;
            bVar.i(false);
        }
        int i11 = Build.VERSION.SDK_INT;
        float letterSpacing = this.f21426d.getLetterSpacing();
        if (bVar.f21282g0 != letterSpacing) {
            bVar.f21282g0 = letterSpacing;
            bVar.i(false);
        }
        int gravity = this.f21426d.getGravity();
        bVar.l((gravity & (-113)) | 48);
        if (bVar.j != gravity) {
            bVar.j = gravity;
            bVar.i(false);
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        this.f21459t0 = editText.getMinimumHeight();
        this.f21426d.addTextChangedListener(new w(editText, this));
        if (this.f21437i0 == null) {
            this.f21437i0 = this.f21426d.getHintTextColors();
        }
        if (this.f21400C) {
            if (TextUtils.isEmpty(this.f21401D)) {
                CharSequence hint = this.f21426d.getHint();
                this.f21428e = hint;
                setHint(hint);
                this.f21426d.setHint((CharSequence) null);
            }
            this.f21402E = true;
        }
        if (i11 >= 29) {
            p();
        }
        if (this.f21447o != null) {
            n(this.f21426d.getText());
        }
        r();
        this.j.b();
        this.f21422b.bringToFront();
        n nVar = this.c;
        nVar.bringToFront();
        Iterator it = this.f21429e0.iterator();
        while (it.hasNext()) {
            ((m) it.next()).a(this);
        }
        nVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f21401D)) {
            return;
        }
        this.f21401D = charSequence;
        b bVar = this.f21463v0;
        if (charSequence == null || !TextUtils.equals(bVar.f21251G, charSequence)) {
            bVar.f21251G = charSequence;
            bVar.f21252H = null;
            Bitmap bitmap = bVar.f21255K;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.f21255K = null;
            }
            bVar.i(false);
        }
        if (this.f21461u0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f21456s == z10) {
            return;
        }
        if (z10) {
            AppCompatTextView appCompatTextView = this.f21458t;
            if (appCompatTextView != null) {
                this.f21420a.addView(appCompatTextView);
                this.f21458t.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f21458t;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.f21458t = null;
        }
        this.f21456s = z10;
    }

    public final void a(float f10) {
        b bVar = this.f21463v0;
        if (bVar.f21272b == f10) {
            return;
        }
        if (this.f21440k1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f21440k1 = valueAnimator;
            valueAnimator.setInterpolator(p000a.a.p0(getContext(), com.ugreen.iot.R.attr.motionEasingEmphasizedInterpolator, G4.a.f2124b));
            this.f21440k1.setDuration(p000a.a.o0(getContext(), com.ugreen.iot.R.attr.motionDurationMedium4, 167));
            this.f21440k1.addUpdateListener(new f(this, 4));
        }
        this.f21440k1.setFloatValues(bVar.f21272b, f10);
        this.f21440k1.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i3, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f21420a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i3;
        int i10;
        g gVar = this.f21403F;
        if (gVar == null) {
            return;
        }
        k kVar = gVar.f14079a.f14066a;
        k kVar2 = this.f21409L;
        if (kVar != kVar2) {
            gVar.setShapeAppearanceModel(kVar2);
        }
        if (this.f21412O == 2 && (i3 = this.f21414Q) > -1 && (i10 = this.f21417T) != 0) {
            g gVar2 = this.f21403F;
            gVar2.f14079a.j = i3;
            gVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i10);
            p031c5.f fVar = gVar2.f14079a;
            if (fVar.f14068d != colorStateListValueOf) {
                fVar.f14068d = colorStateListValueOf;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int iG = this.f21418U;
        if (this.f21412O == 1) {
            iG = p093h0.b.g(this.f21418U, J.c.y(getContext(), com.ugreen.iot.R.attr.colorSurface, 0));
        }
        this.f21418U = iG;
        this.f21403F.k(ColorStateList.valueOf(iG));
        g gVar3 = this.f21407J;
        if (gVar3 != null && this.f21408K != null) {
            if (this.f21414Q > -1 && this.f21417T != 0) {
                gVar3.k(this.f21426d.isFocused() ? ColorStateList.valueOf(this.k0) : ColorStateList.valueOf(this.f21417T));
                this.f21408K.k(ColorStateList.valueOf(this.f21417T));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fE;
        if (!this.f21400C) {
            return 0;
        }
        int i3 = this.f21412O;
        b bVar = this.f21463v0;
        if (i3 == 0) {
            fE = bVar.e();
        } else {
            if (i3 != 2) {
                return 0;
            }
            fE = bVar.e() / 2.0f;
        }
        return (int) fE;
    }

    public final C0282h d() {
        C0282h c0282h = new C0282h();
        c0282h.c = p000a.a.o0(getContext(), com.ugreen.iot.R.attr.motionDurationShort2, 87);
        c0282h.f6032d = p000a.a.p0(getContext(), com.ugreen.iot.R.attr.motionEasingLinearInterpolator, G4.a.f2123a);
        return c0282h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i3) {
        EditText editText = this.f21426d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i3);
            return;
        }
        if (this.f21428e != null) {
            boolean z10 = this.f21402E;
            this.f21402E = false;
            CharSequence hint = editText.getHint();
            this.f21426d.setHint(this.f21428e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i3);
                return;
            } finally {
                this.f21426d.setHint(hint);
                this.f21402E = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i3);
        onProvideAutofillVirtualStructure(viewStructure, i3);
        FrameLayout frameLayout = this.f21420a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i10 = 0; i10 < frameLayout.getChildCount(); i10++) {
            View childAt = frameLayout.getChildAt(i10);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i10);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i3);
            if (childAt == this.f21426d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.v1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.v1 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        super.draw(canvas);
        boolean z10 = this.f21400C;
        b bVar = this.f21463v0;
        if (z10) {
            bVar.d(canvas);
        }
        if (this.f21408K == null || (gVar = this.f21407J) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f21426d.isFocused()) {
            Rect bounds = this.f21408K.getBounds();
            Rect bounds2 = this.f21407J.getBounds();
            float f10 = bVar.f21272b;
            int iCenterX = bounds2.centerX();
            bounds.left = G4.a.c(iCenterX, f10, bounds2.left);
            bounds.right = G4.a.c(iCenterX, f10, bounds2.right);
            this.f21408K.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z10;
        ColorStateList colorStateList;
        if (this.f21451p1) {
            return;
        }
        this.f21451p1 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        b bVar = this.f21463v0;
        if (bVar != null) {
            bVar.f21262R = drawableState;
            ColorStateList colorStateList2 = bVar.f21294o;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = bVar.f21292n) == null || !colorStateList.isStateful())) {
                z10 = false;
            } else {
                bVar.i(false);
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if (this.f21426d != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            u(isLaidOut() && isEnabled(), false);
        }
        r();
        x();
        if (z10) {
            invalidate();
        }
        this.f21451p1 = false;
    }

    public final boolean e() {
        return this.f21400C && !TextUtils.isEmpty(this.f21401D) && (this.f21403F instanceof p085g5.g);
    }

    public final g f(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.ugreen.iot.R.dimen.mtrl_shape_corner_size_small_component);
        float f10 = z10 ? dimensionPixelOffset : CropImageView.DEFAULT_ASPECT_RATIO;
        EditText editText = this.f21426d;
        float popupElevation = editText instanceof t ? ((t) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.ugreen.iot.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.ugreen.iot.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        p031c5.i iVar = new p031c5.i();
        p031c5.i iVar2 = new p031c5.i();
        p031c5.i iVar3 = new p031c5.i();
        p031c5.i iVar4 = new p031c5.i();
        e eVar = new e();
        e eVar2 = new e();
        e eVar3 = new e();
        e eVar4 = new e();
        p031c5.a aVar = new p031c5.a(f10);
        p031c5.a aVar2 = new p031c5.a(f10);
        p031c5.a aVar3 = new p031c5.a(dimensionPixelOffset);
        p031c5.a aVar4 = new p031c5.a(dimensionPixelOffset);
        k kVar = new k();
        kVar.f14108a = iVar;
        kVar.f14109b = iVar2;
        kVar.c = iVar3;
        kVar.f14110d = iVar4;
        kVar.f14111e = aVar;
        kVar.f14112f = aVar2;
        kVar.f14113g = aVar4;
        kVar.f14114h = aVar3;
        kVar.f14115i = eVar;
        kVar.j = eVar2;
        kVar.k = eVar3;
        kVar.f14116l = eVar4;
        EditText editText2 = this.f21426d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof t ? ((t) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = g.x;
            TypedValue typedValueS = com.th3rdwave.safeareacontext.g.S(context, com.ugreen.iot.R.attr.colorSurface, g.class.getSimpleName());
            int i3 = typedValueS.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i3 != 0 ? context.getColor(i3) : typedValueS.data);
        }
        g gVar = new g();
        gVar.i(context);
        gVar.k(dropDownBackgroundTintList);
        gVar.j(popupElevation);
        gVar.setShapeAppearanceModel(kVar);
        p031c5.f fVar = gVar.f14079a;
        if (fVar.f14071g == null) {
            fVar.f14071g = new Rect();
        }
        gVar.f14079a.f14071g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i3, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f21426d.getCompoundPaddingLeft() : this.c.c();
        } else {
            compoundPaddingLeft = this.f21422b.a();
        }
        return compoundPaddingLeft + i3;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f21426d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public g getBoxBackground() {
        int i3 = this.f21412O;
        if (i3 == 1 || i3 == 2) {
            return this.f21403F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f21418U;
    }

    public int getBoxBackgroundMode() {
        return this.f21412O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f21413P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zG = com.google.android.material.internal.k.g(this);
        RectF rectF = this.f21421a0;
        return zG ? this.f21409L.f14114h.a(rectF) : this.f21409L.f14113g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zG = com.google.android.material.internal.k.g(this);
        RectF rectF = this.f21421a0;
        return zG ? this.f21409L.f14113g.a(rectF) : this.f21409L.f14114h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zG = com.google.android.material.internal.k.g(this);
        RectF rectF = this.f21421a0;
        return zG ? this.f21409L.f14111e.a(rectF) : this.f21409L.f14112f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zG = com.google.android.material.internal.k.g(this);
        RectF rectF = this.f21421a0;
        return zG ? this.f21409L.f14112f.a(rectF) : this.f21409L.f14111e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f21444m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f21446n0;
    }

    public int getBoxStrokeWidth() {
        return this.f21415R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f21416S;
    }

    public int getCounterMaxLength() {
        return this.f21441l;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.k && this.f21443m && (appCompatTextView = this.f21447o) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f21465z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f21464y;
    }

    public ColorStateList getCursorColor() {
        return this.f21398A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f21399B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f21437i0;
    }

    public EditText getEditText() {
        return this.f21426d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.c.f30526g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.c.f30526g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.c.f30530m;
    }

    public int getEndIconMode() {
        return this.c.f30528i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.c.f30531n;
    }

    public CheckableImageButton getEndIconView() {
        return this.c.f30526g;
    }

    public CharSequence getError() {
        r rVar = this.j;
        if (rVar.f30563q) {
            return rVar.f30562p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.j.f30566t;
    }

    public CharSequence getErrorContentDescription() {
        return this.j.f30565s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.j.f30564r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.c.c.getDrawable();
    }

    public CharSequence getHelperText() {
        r rVar = this.j;
        if (rVar.x) {
            return rVar.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.j.f30569y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f21400C) {
            return this.f21401D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f21463v0.e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        b bVar = this.f21463v0;
        return bVar.f(bVar.f21294o);
    }

    public ColorStateList getHintTextColor() {
        return this.f21439j0;
    }

    public y getLengthCounter() {
        return this.f21445n;
    }

    public int getMaxEms() {
        return this.f21432g;
    }

    public int getMaxWidth() {
        return this.f21436i;
    }

    public int getMinEms() {
        return this.f21430f;
    }

    public int getMinWidth() {
        return this.f21434h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.c.f30526g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.c.f30526g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f21456s) {
            return this.f21454r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f21462v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f21460u;
    }

    public CharSequence getPrefixText() {
        return this.f21422b.c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f21422b.f30583b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f21422b.f30583b;
    }

    public k getShapeAppearanceModel() {
        return this.f21409L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f21422b.f30584d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f21422b.f30584d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f21422b.f30587g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f21422b.f30588h;
    }

    public CharSequence getSuffixText() {
        return this.c.f30533p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.c.f30534q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.c.f30534q;
    }

    public Typeface getTypeface() {
        return this.f21423b0;
    }

    public final int h(int i3, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f21426d.getCompoundPaddingRight() : this.f21422b.a();
        } else {
            compoundPaddingRight = this.c.c();
        }
        return i3 - compoundPaddingRight;
    }

    public final void i() {
        int i3 = this.f21412O;
        if (i3 == 0) {
            this.f21403F = null;
            this.f21407J = null;
            this.f21408K = null;
        } else if (i3 == 1) {
            this.f21403F = new g(this.f21409L);
            this.f21407J = new g();
            this.f21408K = new g();
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException(o.p(new StringBuilder(), this.f21412O, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.f21400C || (this.f21403F instanceof p085g5.g)) {
                this.f21403F = new g(this.f21409L);
            } else {
                k kVar = this.f21409L;
                int i10 = p085g5.g.f30500z;
                if (kVar == null) {
                    kVar = new k();
                }
                p085g5.e eVar = new p085g5.e(kVar, new RectF());
                p085g5.f fVar = new p085g5.f(eVar);
                fVar.f30501y = eVar;
                this.f21403F = fVar;
            }
            this.f21407J = null;
            this.f21408K = null;
        }
        s();
        x();
        if (this.f21412O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f21413P = getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (com.ugreen.unisdk.h6magic.custom.ota.a.N(getContext())) {
                this.f21413P = getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f21426d != null && this.f21412O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f21426d;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f21426d.getPaddingEnd(), getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (com.ugreen.unisdk.h6magic.custom.ota.a.N(getContext())) {
                EditText editText2 = this.f21426d;
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f21426d.getPaddingEnd(), getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f21412O != 0) {
            t();
        }
        EditText editText3 = this.f21426d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i11 = this.f21412O;
                if (i11 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i11 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    public final void j() {
        float f10;
        float f11;
        float f12;
        RectF rectF;
        float f13;
        int i3;
        float f14;
        int i10;
        if (e()) {
            int width = this.f21426d.getWidth();
            int gravity = this.f21426d.getGravity();
            b bVar = this.f21463v0;
            boolean zB = bVar.b(bVar.f21251G);
            bVar.f21253I = zB;
            Rect rect = bVar.f21283h;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i10 = rect.left;
                        f12 = i10;
                    } else {
                        f10 = rect.right;
                        f11 = bVar.f21287j0;
                    }
                } else if (zB) {
                    f10 = rect.right;
                    f11 = bVar.f21287j0;
                } else {
                    i10 = rect.left;
                    f12 = i10;
                }
                float fMax = Math.max(f12, rect.left);
                rectF = this.f21421a0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f13 = (width / 2.0f) + (bVar.f21287j0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (bVar.f21253I) {
                        f14 = bVar.f21287j0;
                        f13 = f14 + fMax;
                    } else {
                        i3 = rect.right;
                        f13 = i3;
                    }
                } else if (bVar.f21253I) {
                    i3 = rect.right;
                    f13 = i3;
                } else {
                    f14 = bVar.f21287j0;
                    f13 = f14 + fMax;
                }
                rectF.right = Math.min(f13, rect.right);
                rectF.bottom = bVar.e() + rect.top;
                if (rectF.width() > CropImageView.DEFAULT_ASPECT_RATIO || rectF.height() <= CropImageView.DEFAULT_ASPECT_RATIO) {
                }
                float f15 = rectF.left;
                float f16 = this.f21411N;
                rectF.left = f15 - f16;
                rectF.right += f16;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f21414Q);
                p085g5.g gVar = (p085g5.g) this.f21403F;
                gVar.getClass();
                gVar.o(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f10 = width / 2.0f;
            f11 = bVar.f21287j0 / 2.0f;
            f12 = f10 - f11;
            float fMax2 = Math.max(f12, rect.left);
            rectF = this.f21421a0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f13 = (width / 2.0f) + (bVar.f21287j0 / 2.0f);
            } else {
                f13 = (width / 2.0f) + (bVar.f21287j0 / 2.0f);
            }
            rectF.right = Math.min(f13, rect.right);
            rectF.bottom = bVar.e() + rect.top;
            if (rectF.width() > CropImageView.DEFAULT_ASPECT_RATIO) {
            }
        }
    }

    public final void l(AppCompatTextView appCompatTextView, int i3) {
        try {
            appCompatTextView.setTextAppearance(i3);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(com.ugreen.iot.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(getContext().getColor(com.ugreen.iot.R.color.design_error));
    }

    public final boolean m() {
        r rVar = this.j;
        return (rVar.f30561o != 1 || rVar.f30564r == null || TextUtils.isEmpty(rVar.f30562p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((i) this.f21445n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z10 = this.f21443m;
        int i3 = this.f21441l;
        if (i3 == -1) {
            this.f21447o.setText(String.valueOf(length));
            this.f21447o.setContentDescription(null);
            this.f21443m = false;
        } else {
            this.f21443m = length > i3;
            Context context = getContext();
            this.f21447o.setContentDescription(context.getString(this.f21443m ? com.ugreen.iot.R.string.character_counter_overflowed_content_description : com.ugreen.iot.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f21441l)));
            if (z10 != this.f21443m) {
                o();
            }
            String str = n0.b.f36095b;
            n0.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? n0.b.f36097e : n0.b.f36096d;
            AppCompatTextView appCompatTextView = this.f21447o;
            String string = getContext().getString(com.ugreen.iot.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f21441l));
            bVar.getClass();
            C0171f c0171f = n0.f.f36103a;
            appCompatTextView.setText(string != null ? bVar.c(string).toString() : null);
        }
        if (this.f21426d == null || z10 == this.f21443m) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f21447o;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.f21443m ? this.f21449p : this.f21452q);
            if (!this.f21443m && (colorStateList2 = this.f21464y) != null) {
                this.f21447o.setTextColor(colorStateList2);
            }
            if (!this.f21443m || (colorStateList = this.f21465z) == null) {
                return;
            }
            this.f21447o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f21463v0.h(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        n nVar = this.c;
        nVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z10 = false;
        this.x1 = false;
        if (this.f21426d != null && this.f21426d.getMeasuredHeight() < (iMax = Math.max(nVar.getMeasuredHeight(), this.f21422b.getMeasuredHeight()))) {
            this.f21426d.setMinimumHeight(iMax);
            z10 = true;
        }
        boolean zQ = q();
        if (z10 || zQ) {
            this.f21426d.post(new com.facebook.react.packagerconnection.a(this, 28));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        EditText editText = this.f21426d;
        if (editText != null) {
            Rect rect = this.V;
            com.google.android.material.internal.c.a(this, editText, rect);
            g gVar = this.f21407J;
            if (gVar != null) {
                int i13 = rect.bottom;
                gVar.setBounds(rect.left, i13 - this.f21415R, rect.right, i13);
            }
            g gVar2 = this.f21408K;
            if (gVar2 != null) {
                int i14 = rect.bottom;
                gVar2.setBounds(rect.left, i14 - this.f21416S, rect.right, i14);
            }
            if (this.f21400C) {
                float textSize = this.f21426d.getTextSize();
                b bVar = this.f21463v0;
                if (bVar.f21288l != textSize) {
                    bVar.f21288l = textSize;
                    bVar.i(false);
                }
                int gravity = this.f21426d.getGravity();
                bVar.l((gravity & (-113)) | 48);
                if (bVar.j != gravity) {
                    bVar.j = gravity;
                    bVar.i(false);
                }
                if (this.f21426d == null) {
                    throw new IllegalStateException();
                }
                boolean zG = com.google.android.material.internal.k.g(this);
                int i15 = rect.bottom;
                Rect rect2 = this.f21419W;
                rect2.bottom = i15;
                int i16 = this.f21412O;
                if (i16 == 1) {
                    rect2.left = g(rect.left, zG);
                    rect2.top = rect.top + this.f21413P;
                    rect2.right = h(rect.right, zG);
                } else if (i16 != 2) {
                    rect2.left = g(rect.left, zG);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zG);
                } else {
                    rect2.left = this.f21426d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f21426d.getPaddingRight();
                }
                int i17 = rect2.left;
                int i18 = rect2.top;
                int i19 = rect2.right;
                int i20 = rect2.bottom;
                Rect rect3 = bVar.f21283h;
                if (rect3.left != i17 || rect3.top != i18 || rect3.right != i19 || rect3.bottom != i20) {
                    rect3.set(i17, i18, i19, i20);
                    bVar.f21263S = true;
                }
                if (this.f21426d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = bVar.f21265U;
                textPaint.setTextSize(bVar.f21288l);
                textPaint.setTypeface(bVar.f21306z);
                textPaint.setLetterSpacing(bVar.f21282g0);
                float f10 = -textPaint.ascent();
                rect2.left = this.f21426d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f21412O != 1 || this.f21426d.getMinLines() > 1) ? rect.top + this.f21426d.getCompoundPaddingTop() : (int) (rect.centerY() - (f10 / 2.0f));
                rect2.right = rect.right - this.f21426d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f21412O != 1 || this.f21426d.getMinLines() > 1) ? rect.bottom - this.f21426d.getCompoundPaddingBottom() : (int) (rect2.top + f10);
                rect2.bottom = compoundPaddingBottom;
                int i21 = rect2.left;
                int i22 = rect2.top;
                int i23 = rect2.right;
                Rect rect4 = bVar.f21281g;
                if (rect4.left != i21 || rect4.top != i22 || rect4.right != i23 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i21, i22, i23, compoundPaddingBottom);
                    bVar.f21263S = true;
                }
                bVar.i(false);
                if (!e() || this.f21461u0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        EditText editText;
        super.onMeasure(i3, i10);
        boolean z10 = this.x1;
        n nVar = this.c;
        if (!z10) {
            nVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.x1 = true;
        }
        if (this.f21458t != null && (editText = this.f21426d) != null) {
            this.f21458t.setGravity(editText.getGravity());
            this.f21458t.setPadding(this.f21426d.getCompoundPaddingLeft(), this.f21426d.getCompoundPaddingTop(), this.f21426d.getCompoundPaddingRight(), this.f21426d.getCompoundPaddingBottom());
        }
        nVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        super.onRestoreInstanceState(zVar.f37714a);
        setError(zVar.c);
        if (zVar.f30593d) {
            post(new B4.z(this, 29));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        boolean z10 = i3 == 1;
        if (z10 != this.f21410M) {
            p031c5.c cVar = this.f21409L.f14111e;
            RectF rectF = this.f21421a0;
            float fA = cVar.a(rectF);
            float fA2 = this.f21409L.f14112f.a(rectF);
            float fA3 = this.f21409L.f14114h.a(rectF);
            float fA4 = this.f21409L.f14113g.a(rectF);
            k kVar = this.f21409L;
            J.c cVar2 = kVar.f14108a;
            J.c cVar3 = kVar.f14109b;
            J.c cVar4 = kVar.f14110d;
            J.c cVar5 = kVar.c;
            e eVar = new e();
            e eVar2 = new e();
            e eVar3 = new e();
            e eVar4 = new e();
            p031c5.a aVar = new p031c5.a(fA2);
            p031c5.a aVar2 = new p031c5.a(fA);
            p031c5.a aVar3 = new p031c5.a(fA4);
            p031c5.a aVar4 = new p031c5.a(fA3);
            k kVar2 = new k();
            kVar2.f14108a = cVar3;
            kVar2.f14109b = cVar2;
            kVar2.c = cVar4;
            kVar2.f14110d = cVar5;
            kVar2.f14111e = aVar;
            kVar2.f14112f = aVar2;
            kVar2.f14113g = aVar4;
            kVar2.f14114h = aVar3;
            kVar2.f14115i = eVar;
            kVar2.j = eVar2;
            kVar2.k = eVar3;
            kVar2.f14116l = eVar4;
            this.f21410M = z10;
            setShapeAppearanceModel(kVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        z zVar = new z(super.onSaveInstanceState());
        if (m()) {
            zVar.c = getError();
        }
        n nVar = this.c;
        zVar.f30593d = nVar.f30528i != 0 && nVar.f30526g.f21231d;
        return zVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.f21398A;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueQ = com.th3rdwave.safeareacontext.g.Q(com.ugreen.iot.R.attr.colorControlActivated, context);
            if (typedValueQ != null) {
                int i3 = typedValueQ.resourceId;
                if (i3 != 0) {
                    colorStateListValueOf = T4.c.d(i3, context);
                } else {
                    int i10 = typedValueQ.data;
                    if (i10 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i10);
                    } else {
                        colorStateListValueOf = null;
                    }
                }
            } else {
                colorStateListValueOf = null;
            }
        }
        EditText editText = this.f21426d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.f21426d.getTextCursorDrawable().mutate();
        if ((m() || (this.f21447o != null && this.f21443m)) && (colorStateList = this.f21399B) != null) {
            colorStateListValueOf = colorStateList;
        }
        drawableMutate.setTintList(colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean q() {
        boolean z10;
        if (this.f21426d == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z11 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            v vVar = this.f21422b;
            if (vVar.getMeasuredWidth() > 0) {
                int measuredWidth = vVar.getMeasuredWidth() - this.f21426d.getPaddingLeft();
                if (this.f21425c0 == null || this.f21427d0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.f21425c0 = colorDrawable;
                    this.f21427d0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.f21426d.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.f21425c0;
                if (drawable != colorDrawable2) {
                    this.f21426d.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (this.f21425c0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f21426d.getCompoundDrawablesRelative();
                this.f21426d.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f21425c0 = null;
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f21425c0 != null) {
            Drawable[] compoundDrawablesRelative3 = this.f21426d.getCompoundDrawablesRelative();
            this.f21426d.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.f21425c0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        n nVar = this.c;
        if ((nVar.e() || ((nVar.f30528i != 0 && nVar.d()) || nVar.f30533p != null)) && nVar.getMeasuredWidth() > 0) {
            int measuredWidth2 = nVar.f30534q.getMeasuredWidth() - this.f21426d.getPaddingRight();
            if (nVar.e()) {
                checkableImageButton = nVar.c;
            } else if (nVar.f30528i != 0 && nVar.d()) {
                checkableImageButton = nVar.f30526g;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.f21426d.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.f21431f0;
            if (colorDrawable3 != null && this.f21433g0 != measuredWidth2) {
                this.f21433g0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f21426d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f21431f0, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.f21431f0 = colorDrawable4;
                this.f21433g0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.f21431f0;
            if (drawable2 != colorDrawable5) {
                this.f21435h0 = drawable2;
                this.f21426d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.f21431f0 != null) {
            Drawable[] compoundDrawablesRelative5 = this.f21426d.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.f21431f0) {
                this.f21426d.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.f21435h0, compoundDrawablesRelative5[3]);
            } else {
                z11 = z10;
            }
            this.f21431f0 = null;
            return z11;
        }
        return z10;
    }

    public final void r() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f21426d;
        if (editText == null || this.f21412O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC0343o0.f7921a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(C0353u.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f21443m && (appCompatTextView = this.f21447o) != null) {
            drawableMutate.setColorFilter(C0353u.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f21426d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.f21426d;
        if (editText == null || this.f21403F == null) {
            return;
        }
        if ((this.f21406I || editText.getBackground() == null) && this.f21412O != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f21426d;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            editText2.setBackground(editTextBoxBackground);
            this.f21406I = true;
        }
    }

    public void setBoxBackgroundColor(int i3) {
        if (this.f21418U != i3) {
            this.f21418U = i3;
            this.f21448o0 = i3;
            this.f21453q0 = i3;
            this.f21455r0 = i3;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i3) {
        setBoxBackgroundColor(getContext().getColor(i3));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f21448o0 = defaultColor;
        this.f21418U = defaultColor;
        this.f21450p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f21453q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f21455r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i3) {
        if (i3 == this.f21412O) {
            return;
        }
        this.f21412O = i3;
        if (this.f21426d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i3) {
        this.f21413P = i3;
    }

    public void setBoxCornerFamily(int i3) {
        j jVarE = this.f21409L.e();
        p031c5.c cVar = this.f21409L.f14111e;
        jVarE.f14099a = l.q(i3);
        jVarE.f14102e = cVar;
        p031c5.c cVar2 = this.f21409L.f14112f;
        jVarE.f14100b = l.q(i3);
        jVarE.f14103f = cVar2;
        p031c5.c cVar3 = this.f21409L.f14114h;
        jVarE.f14101d = l.q(i3);
        jVarE.f14105h = cVar3;
        p031c5.c cVar4 = this.f21409L.f14113g;
        jVarE.c = l.q(i3);
        jVarE.f14104g = cVar4;
        this.f21409L = jVarE.a();
        b();
    }

    public void setBoxStrokeColor(int i3) {
        if (this.f21444m0 != i3) {
            this.f21444m0 = i3;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.k0 = colorStateList.getDefaultColor();
            this.f21457s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f21442l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f21444m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f21444m0 != colorStateList.getDefaultColor()) {
            this.f21444m0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f21446n0 != colorStateList) {
            this.f21446n0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i3) {
        this.f21415R = i3;
        x();
    }

    public void setBoxStrokeWidthFocused(int i3) {
        this.f21416S = i3;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i3) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i3));
    }

    public void setBoxStrokeWidthResource(int i3) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i3));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.k != z10) {
            r rVar = this.j;
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
                this.f21447o = appCompatTextView;
                appCompatTextView.setId(com.ugreen.iot.R.id.textinput_counter);
                Typeface typeface = this.f21423b0;
                if (typeface != null) {
                    this.f21447o.setTypeface(typeface);
                }
                this.f21447o.setMaxLines(1);
                rVar.a(this.f21447o, 2);
                ((ViewGroup.MarginLayoutParams) this.f21447o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.ugreen.iot.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f21447o != null) {
                    EditText editText = this.f21426d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                rVar.g(this.f21447o, 2);
                this.f21447o = null;
            }
            this.k = z10;
        }
    }

    public void setCounterMaxLength(int i3) {
        if (this.f21441l != i3) {
            if (i3 > 0) {
                this.f21441l = i3;
            } else {
                this.f21441l = -1;
            }
            if (!this.k || this.f21447o == null) {
                return;
            }
            EditText editText = this.f21426d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i3) {
        if (this.f21449p != i3) {
            this.f21449p = i3;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f21465z != colorStateList) {
            this.f21465z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i3) {
        if (this.f21452q != i3) {
            this.f21452q = i3;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f21464y != colorStateList) {
            this.f21464y = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f21398A != colorStateList) {
            this.f21398A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f21399B != colorStateList) {
            this.f21399B = colorStateList;
            if (m() || (this.f21447o != null && this.f21443m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f21437i0 = colorStateList;
        this.f21439j0 = colorStateList;
        if (this.f21426d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        k(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.c.f30526g.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.c.f30526g.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i3) {
        n nVar = this.c;
        CharSequence text = i3 != 0 ? nVar.getResources().getText(i3) : null;
        CheckableImageButton checkableImageButton = nVar.f30526g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i3) {
        n nVar = this.c;
        Drawable drawableV = i3 != 0 ? kotlin.reflect.full.a.v(i3, nVar.getContext()) : null;
        TextInputLayout textInputLayout = nVar.f30521a;
        CheckableImageButton checkableImageButton = nVar.f30526g;
        checkableImageButton.setImageDrawable(drawableV);
        if (drawableV != null) {
            com.bumptech.glide.c.b(textInputLayout, checkableImageButton, nVar.k, nVar.f30529l);
            com.bumptech.glide.c.N(textInputLayout, checkableImageButton, nVar.k);
        }
    }

    public void setEndIconMinSize(int i3) {
        n nVar = this.c;
        if (i3 < 0) {
            nVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i3 != nVar.f30530m) {
            nVar.f30530m = i3;
            CheckableImageButton checkableImageButton = nVar.f30526g;
            checkableImageButton.setMinimumWidth(i3);
            checkableImageButton.setMinimumHeight(i3);
            CheckableImageButton checkableImageButton2 = nVar.c;
            checkableImageButton2.setMinimumWidth(i3);
            checkableImageButton2.setMinimumHeight(i3);
        }
    }

    public void setEndIconMode(int i3) {
        this.c.g(i3);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        n nVar = this.c;
        CheckableImageButton checkableImageButton = nVar.f30526g;
        View.OnLongClickListener onLongClickListener = nVar.f30532o;
        checkableImageButton.setOnClickListener(onClickListener);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        n nVar = this.c;
        nVar.f30532o = onLongClickListener;
        CheckableImageButton checkableImageButton = nVar.f30526g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        n nVar = this.c;
        nVar.f30531n = scaleType;
        nVar.f30526g.setScaleType(scaleType);
        nVar.c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        n nVar = this.c;
        if (nVar.k != colorStateList) {
            nVar.k = colorStateList;
            com.bumptech.glide.c.b(nVar.f30521a, nVar.f30526g, colorStateList, nVar.f30529l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        n nVar = this.c;
        if (nVar.f30529l != mode) {
            nVar.f30529l = mode;
            com.bumptech.glide.c.b(nVar.f30521a, nVar.f30526g, nVar.k, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        this.c.h(z10);
    }

    public void setError(CharSequence charSequence) {
        r rVar = this.j;
        if (!rVar.f30563q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            rVar.f();
            return;
        }
        rVar.c();
        rVar.f30562p = charSequence;
        rVar.f30564r.setText(charSequence);
        int i3 = rVar.f30560n;
        if (i3 != 1) {
            rVar.f30561o = 1;
        }
        rVar.i(i3, rVar.f30561o, rVar.h(rVar.f30564r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i3) {
        r rVar = this.j;
        rVar.f30566t = i3;
        AppCompatTextView appCompatTextView = rVar.f30564r;
        if (appCompatTextView != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            appCompatTextView.setAccessibilityLiveRegion(i3);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        r rVar = this.j;
        rVar.f30565s = charSequence;
        AppCompatTextView appCompatTextView = rVar.f30564r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        r rVar = this.j;
        TextInputLayout textInputLayout = rVar.f30556h;
        if (rVar.f30563q == z10) {
            return;
        }
        rVar.c();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(rVar.f30555g, null);
            rVar.f30564r = appCompatTextView;
            appCompatTextView.setId(com.ugreen.iot.R.id.textinput_error);
            rVar.f30564r.setTextAlignment(5);
            Typeface typeface = rVar.f30549B;
            if (typeface != null) {
                rVar.f30564r.setTypeface(typeface);
            }
            int i3 = rVar.f30567u;
            rVar.f30567u = i3;
            AppCompatTextView appCompatTextView2 = rVar.f30564r;
            if (appCompatTextView2 != null) {
                rVar.f30556h.l(appCompatTextView2, i3);
            }
            ColorStateList colorStateList = rVar.f30568v;
            rVar.f30568v = colorStateList;
            AppCompatTextView appCompatTextView3 = rVar.f30564r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = rVar.f30565s;
            rVar.f30565s = charSequence;
            AppCompatTextView appCompatTextView4 = rVar.f30564r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i10 = rVar.f30566t;
            rVar.f30566t = i10;
            AppCompatTextView appCompatTextView5 = rVar.f30564r;
            if (appCompatTextView5 != null) {
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                appCompatTextView5.setAccessibilityLiveRegion(i10);
            }
            rVar.f30564r.setVisibility(4);
            rVar.a(rVar.f30564r, 0);
        } else {
            rVar.f();
            rVar.g(rVar.f30564r, 0);
            rVar.f30564r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        rVar.f30563q = z10;
    }

    public void setErrorIconDrawable(int i3) {
        n nVar = this.c;
        nVar.i(i3 != 0 ? kotlin.reflect.full.a.v(i3, nVar.getContext()) : null);
        com.bumptech.glide.c.N(nVar.f30521a, nVar.c, nVar.f30523d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        n nVar = this.c;
        CheckableImageButton checkableImageButton = nVar.c;
        View.OnLongClickListener onLongClickListener = nVar.f30525f;
        checkableImageButton.setOnClickListener(onClickListener);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        n nVar = this.c;
        nVar.f30525f = onLongClickListener;
        CheckableImageButton checkableImageButton = nVar.c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        n nVar = this.c;
        if (nVar.f30523d != colorStateList) {
            nVar.f30523d = colorStateList;
            com.bumptech.glide.c.b(nVar.f30521a, nVar.c, colorStateList, nVar.f30524e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        n nVar = this.c;
        if (nVar.f30524e != mode) {
            nVar.f30524e = mode;
            com.bumptech.glide.c.b(nVar.f30521a, nVar.c, nVar.f30523d, mode);
        }
    }

    public void setErrorTextAppearance(int i3) {
        r rVar = this.j;
        rVar.f30567u = i3;
        AppCompatTextView appCompatTextView = rVar.f30564r;
        if (appCompatTextView != null) {
            rVar.f30556h.l(appCompatTextView, i3);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        r rVar = this.j;
        rVar.f30568v = colorStateList;
        AppCompatTextView appCompatTextView = rVar.f30564r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f21424b1 != z10) {
            this.f21424b1 = z10;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        r rVar = this.j;
        if (zIsEmpty) {
            if (rVar.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!rVar.x) {
            setHelperTextEnabled(true);
        }
        rVar.c();
        rVar.w = charSequence;
        rVar.f30569y.setText(charSequence);
        int i3 = rVar.f30560n;
        if (i3 != 2) {
            rVar.f30561o = 2;
        }
        rVar.i(i3, rVar.f30561o, rVar.h(rVar.f30569y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        r rVar = this.j;
        rVar.f30548A = colorStateList;
        AppCompatTextView appCompatTextView = rVar.f30569y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        r rVar = this.j;
        TextInputLayout textInputLayout = rVar.f30556h;
        if (rVar.x == z10) {
            return;
        }
        rVar.c();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(rVar.f30555g, null);
            rVar.f30569y = appCompatTextView;
            appCompatTextView.setId(com.ugreen.iot.R.id.textinput_helper_text);
            rVar.f30569y.setTextAlignment(5);
            Typeface typeface = rVar.f30549B;
            if (typeface != null) {
                rVar.f30569y.setTypeface(typeface);
            }
            rVar.f30569y.setVisibility(4);
            AppCompatTextView appCompatTextView2 = rVar.f30569y;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            appCompatTextView2.setAccessibilityLiveRegion(1);
            int i3 = rVar.f30570z;
            rVar.f30570z = i3;
            AppCompatTextView appCompatTextView3 = rVar.f30569y;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i3);
            }
            ColorStateList colorStateList = rVar.f30548A;
            rVar.f30548A = colorStateList;
            AppCompatTextView appCompatTextView4 = rVar.f30569y;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            rVar.a(rVar.f30569y, 1);
            rVar.f30569y.setAccessibilityDelegate(new q(rVar));
        } else {
            rVar.c();
            int i10 = rVar.f30560n;
            if (i10 == 2) {
                rVar.f30561o = 0;
            }
            rVar.i(i10, rVar.f30561o, rVar.h(rVar.f30569y, ""));
            rVar.g(rVar.f30569y, 1);
            rVar.f30569y = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        rVar.x = z10;
    }

    public void setHelperTextTextAppearance(int i3) {
        r rVar = this.j;
        rVar.f30570z = i3;
        AppCompatTextView appCompatTextView = rVar.f30569y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i3);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f21400C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f21438i1 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f21400C) {
            this.f21400C = z10;
            if (z10) {
                CharSequence hint = this.f21426d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f21401D)) {
                        setHint(hint);
                    }
                    this.f21426d.setHint((CharSequence) null);
                }
                this.f21402E = true;
            } else {
                this.f21402E = false;
                if (!TextUtils.isEmpty(this.f21401D) && TextUtils.isEmpty(this.f21426d.getHint())) {
                    this.f21426d.setHint(this.f21401D);
                }
                setHintInternal(null);
            }
            if (this.f21426d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i3) {
        b bVar = this.f21463v0;
        bVar.k(i3);
        this.f21439j0 = bVar.f21294o;
        if (this.f21426d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f21439j0 != colorStateList) {
            if (this.f21437i0 == null) {
                b bVar = this.f21463v0;
                if (bVar.f21294o != colorStateList) {
                    bVar.f21294o = colorStateList;
                    bVar.i(false);
                }
            }
            this.f21439j0 = colorStateList;
            if (this.f21426d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(y yVar) {
        this.f21445n = yVar;
    }

    public void setMaxEms(int i3) {
        this.f21432g = i3;
        EditText editText = this.f21426d;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMaxEms(i3);
    }

    public void setMaxWidth(int i3) {
        this.f21436i = i3;
        EditText editText = this.f21426d;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMaxWidth(i3);
    }

    public void setMaxWidthResource(int i3) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i3));
    }

    public void setMinEms(int i3) {
        this.f21430f = i3;
        EditText editText = this.f21426d;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMinEms(i3);
    }

    public void setMinWidth(int i3) {
        this.f21434h = i3;
        EditText editText = this.f21426d;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMinWidth(i3);
    }

    public void setMinWidthResource(int i3) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i3));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i3) {
        n nVar = this.c;
        nVar.f30526g.setContentDescription(i3 != 0 ? nVar.getResources().getText(i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i3) {
        n nVar = this.c;
        nVar.f30526g.setImageDrawable(i3 != 0 ? kotlin.reflect.full.a.v(i3, nVar.getContext()) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        n nVar = this.c;
        if (z10 && nVar.f30528i != 1) {
            nVar.g(1);
        } else if (z10) {
            nVar.getClass();
        } else {
            nVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        n nVar = this.c;
        nVar.k = colorStateList;
        com.bumptech.glide.c.b(nVar.f30521a, nVar.f30526g, colorStateList, nVar.f30529l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        n nVar = this.c;
        nVar.f30529l = mode;
        com.bumptech.glide.c.b(nVar.f30521a, nVar.f30526g, nVar.k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f21458t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
            this.f21458t = appCompatTextView;
            appCompatTextView.setId(com.ugreen.iot.R.id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.f21458t;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            appCompatTextView2.setImportantForAccessibility(2);
            C0282h c0282hD = d();
            this.w = c0282hD;
            c0282hD.f6031b = 67L;
            this.x = d();
            setPlaceholderTextAppearance(this.f21462v);
            setPlaceholderTextColor(this.f21460u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f21456s) {
                setPlaceholderTextEnabled(true);
            }
            this.f21454r = charSequence;
        }
        EditText editText = this.f21426d;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i3) {
        this.f21462v = i3;
        AppCompatTextView appCompatTextView = this.f21458t;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i3);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f21460u != colorStateList) {
            this.f21460u = colorStateList;
            AppCompatTextView appCompatTextView = this.f21458t;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        v vVar = this.f21422b;
        vVar.getClass();
        vVar.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        vVar.f30583b.setText(charSequence);
        vVar.e();
    }

    public void setPrefixTextAppearance(int i3) {
        this.f21422b.f30583b.setTextAppearance(i3);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f21422b.f30583b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(k kVar) {
        g gVar = this.f21403F;
        if (gVar == null || gVar.f14079a.f14066a == kVar) {
            return;
        }
        this.f21409L = kVar;
        b();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f21422b.f30584d.setCheckable(z10);
    }

    public void setStartIconContentDescription(int i3) {
        setStartIconContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setStartIconDrawable(int i3) {
        setStartIconDrawable(i3 != 0 ? kotlin.reflect.full.a.v(i3, getContext()) : null);
    }

    public void setStartIconMinSize(int i3) {
        v vVar = this.f21422b;
        if (i3 < 0) {
            vVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i3 != vVar.f30587g) {
            vVar.f30587g = i3;
            CheckableImageButton checkableImageButton = vVar.f30584d;
            checkableImageButton.setMinimumWidth(i3);
            checkableImageButton.setMinimumHeight(i3);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        v vVar = this.f21422b;
        CheckableImageButton checkableImageButton = vVar.f30584d;
        View.OnLongClickListener onLongClickListener = vVar.f30589i;
        checkableImageButton.setOnClickListener(onClickListener);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        v vVar = this.f21422b;
        vVar.f30589i = onLongClickListener;
        CheckableImageButton checkableImageButton = vVar.f30584d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        v vVar = this.f21422b;
        vVar.f30588h = scaleType;
        vVar.f30584d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        v vVar = this.f21422b;
        if (vVar.f30585e != colorStateList) {
            vVar.f30585e = colorStateList;
            com.bumptech.glide.c.b(vVar.f30582a, vVar.f30584d, colorStateList, vVar.f30586f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        v vVar = this.f21422b;
        if (vVar.f30586f != mode) {
            vVar.f30586f = mode;
            com.bumptech.glide.c.b(vVar.f30582a, vVar.f30584d, vVar.f30585e, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        this.f21422b.c(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        n nVar = this.c;
        nVar.getClass();
        nVar.f30533p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        nVar.f30534q.setText(charSequence);
        nVar.n();
    }

    public void setSuffixTextAppearance(int i3) {
        this.c.f30534q.setTextAppearance(i3);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.c.f30534q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(x xVar) {
        EditText editText = this.f21426d;
        if (editText != null) {
            AbstractC0872f0.o(editText, xVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f21423b0) {
            this.f21423b0 = typeface;
            b bVar = this.f21463v0;
            boolean zM = bVar.m(typeface);
            boolean zO = bVar.o(typeface);
            if (zM || zO) {
                bVar.i(false);
            }
            r rVar = this.j;
            if (typeface != rVar.f30549B) {
                rVar.f30549B = typeface;
                AppCompatTextView appCompatTextView = rVar.f30564r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = rVar.f30569y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f21447o;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f21412O != 1) {
            FrameLayout frameLayout = this.f21420a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f21426d;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f21426d;
        boolean z13 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f21437i0;
        b bVar = this.f21463v0;
        if (colorStateList2 != null) {
            bVar.j(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f21437i0;
            bVar.j(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f21457s0) : this.f21457s0));
        } else if (m()) {
            AppCompatTextView appCompatTextView2 = this.j.f30564r;
            bVar.j(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.f21443m && (appCompatTextView = this.f21447o) != null) {
            bVar.j(appCompatTextView.getTextColors());
        } else if (z13 && (colorStateList = this.f21439j0) != null && bVar.f21294o != colorStateList) {
            bVar.f21294o = colorStateList;
            bVar.i(false);
        }
        n nVar = this.c;
        v vVar = this.f21422b;
        if (z12 || !this.f21424b1 || (isEnabled() && z13)) {
            if (z11 || this.f21461u0) {
                ValueAnimator valueAnimator = this.f21440k1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f21440k1.cancel();
                }
                if (z10 && this.f21438i1) {
                    a(1.0f);
                } else {
                    bVar.p(1.0f);
                }
                this.f21461u0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f21426d;
                v(editText3 != null ? editText3.getText() : null);
                vVar.j = false;
                vVar.e();
                nVar.f30535r = false;
                nVar.n();
                return;
            }
            return;
        }
        if (z11 || !this.f21461u0) {
            ValueAnimator valueAnimator2 = this.f21440k1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f21440k1.cancel();
            }
            if (z10 && this.f21438i1) {
                a(CropImageView.DEFAULT_ASPECT_RATIO);
            } else {
                bVar.p(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            if (e() && !((p085g5.g) this.f21403F).f30501y.f30499q.isEmpty() && e()) {
                ((p085g5.g) this.f21403F).o(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            }
            this.f21461u0 = true;
            AppCompatTextView appCompatTextView3 = this.f21458t;
            if (appCompatTextView3 != null && this.f21456s) {
                appCompatTextView3.setText((CharSequence) null);
                B.a(this.f21420a, this.x);
                this.f21458t.setVisibility(4);
            }
            vVar.j = true;
            vVar.e();
            nVar.f30535r = true;
            nVar.n();
        }
    }

    public final void v(Editable editable) {
        ((i) this.f21445n).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f21420a;
        if (length != 0 || this.f21461u0) {
            AppCompatTextView appCompatTextView = this.f21458t;
            if (appCompatTextView == null || !this.f21456s) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            B.a(frameLayout, this.x);
            this.f21458t.setVisibility(4);
            return;
        }
        if (this.f21458t == null || !this.f21456s || TextUtils.isEmpty(this.f21454r)) {
            return;
        }
        this.f21458t.setText(this.f21454r);
        B.a(frameLayout, this.w);
        this.f21458t.setVisibility(0);
        this.f21458t.bringToFront();
        announceForAccessibility(this.f21454r);
    }

    public final void w(boolean z10, boolean z11) {
        int defaultColor = this.f21446n0.getDefaultColor();
        int colorForState = this.f21446n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f21446n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f21417T = colorForState2;
        } else if (z11) {
            this.f21417T = colorForState;
        } else {
            this.f21417T = defaultColor;
        }
    }

    public final void x() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.f21403F == null || this.f21412O == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f21426d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f21426d) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f21417T = this.f21457s0;
        } else if (m()) {
            if (this.f21446n0 != null) {
                w(z11, z10);
            } else {
                this.f21417T = getErrorCurrentTextColors();
            }
        } else if (!this.f21443m || (appCompatTextView = this.f21447o) == null) {
            if (z11) {
                this.f21417T = this.f21444m0;
            } else if (z10) {
                this.f21417T = this.f21442l0;
            } else {
                this.f21417T = this.k0;
            }
        } else if (this.f21446n0 != null) {
            w(z11, z10);
        } else {
            this.f21417T = appCompatTextView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        n nVar = this.c;
        TextInputLayout textInputLayout = nVar.f30521a;
        CheckableImageButton checkableImageButton = nVar.f30526g;
        TextInputLayout textInputLayout2 = nVar.f30521a;
        nVar.l();
        com.bumptech.glide.c.N(textInputLayout2, nVar.c, nVar.f30523d);
        com.bumptech.glide.c.N(textInputLayout2, checkableImageButton, nVar.k);
        if (nVar.b() instanceof p085g5.k) {
            if (!textInputLayout.m() || checkableImageButton.getDrawable() == null) {
                com.bumptech.glide.c.b(textInputLayout, checkableImageButton, nVar.k, nVar.f30529l);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                drawableMutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        v vVar = this.f21422b;
        com.bumptech.glide.c.N(vVar.f30582a, vVar.f30584d, vVar.f30585e);
        if (this.f21412O == 2) {
            int i3 = this.f21414Q;
            if (z11 && isEnabled()) {
                this.f21414Q = this.f21416S;
            } else {
                this.f21414Q = this.f21415R;
            }
            if (this.f21414Q != i3 && e() && !this.f21461u0) {
                if (e()) {
                    ((p085g5.g) this.f21403F).o(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                }
                j();
            }
        }
        if (this.f21412O == 1) {
            if (!isEnabled()) {
                this.f21418U = this.f21450p0;
            } else if (z10 && !z11) {
                this.f21418U = this.f21455r0;
            } else if (z11) {
                this.f21418U = this.f21453q0;
            } else {
                this.f21418U = this.f21448o0;
            }
        }
        b();
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f21422b.f30584d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f21422b.b(drawable);
    }

    public void setHint(int i3) {
        setHint(i3 != 0 ? getResources().getText(i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.c.f30526g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.c.f30526g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.c.f30526g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        n nVar = this.c;
        TextInputLayout textInputLayout = nVar.f30521a;
        CheckableImageButton checkableImageButton = nVar.f30526g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            com.bumptech.glide.c.b(textInputLayout, checkableImageButton, nVar.k, nVar.f30529l);
            com.bumptech.glide.c.N(textInputLayout, checkableImageButton, nVar.k);
        }
    }
}
