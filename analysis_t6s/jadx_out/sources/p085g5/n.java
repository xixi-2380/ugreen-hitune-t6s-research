package p085g5;

import C4.D;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.platform.ViewOnAttachStateChangeListenerC0835v;
import androidx.core.view.AbstractC0872f0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.k;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;
import com.ugreen.unisdk.h6magic.custom.ota.a;
import com.ugreen.unisdk.h6magic.jl.operate.c;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import o0.b;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f30521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f30522b;
    public final CheckableImageButton c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f30523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f30524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f30525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckableImageButton f30526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f30527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f30528i;
    public final LinkedHashSet j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f30529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f30530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView.ScaleType f30531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View.OnLongClickListener f30532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f30533p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AppCompatTextView f30534q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f30535r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public EditText f30536s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f30537t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j f30538u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l f30539v;

    public n(TextInputLayout textInputLayout, c cVar) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f30528i = 0;
        this.j = new LinkedHashSet();
        this.f30539v = new l(this);
        m mVar = new m(this);
        this.f30537t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f30521a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f30522b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f30526g = checkableImageButtonA2;
        this.f30527h = new D(this, cVar);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.f30534q = appCompatTextView;
        TypedArray typedArray = (TypedArray) cVar.c;
        if (typedArray.hasValue(38)) {
            this.f30523d = a.v(getContext(), cVar, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f30524e = k.j(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(cVar.p(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.k = a.v(getContext(), cVar, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f30529l = k.j(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.k = a.v(getContext(), cVar, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f30529l = k.j(typedArray.getInt(55, -1), null);
            }
            g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f30530m) {
            this.f30530m = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeJ = com.bumptech.glide.c.j(typedArray.getInt(31, -1));
            this.f30531n = scaleTypeJ;
            checkableImageButtonA2.setScaleType(scaleTypeJ);
            checkableImageButtonA.setScaleType(scaleTypeJ);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            appCompatTextView.setTextColor(cVar.o(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f30533p = TextUtils.isEmpty(text3) ? null : text3;
        appCompatTextView.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f21429e0.add(mVar);
        if (textInputLayout.f21426d != null) {
            mVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0835v(this, 2));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i3) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i3);
        if (a.N(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final o b() {
        o dVar;
        int i3 = this.f30528i;
        D d10 = this.f30527h;
        SparseArray sparseArray = (SparseArray) d10.f568d;
        o oVar = (o) sparseArray.get(i3);
        if (oVar != null) {
            return oVar;
        }
        n nVar = (n) d10.f569e;
        if (i3 == -1) {
            dVar = new d(nVar, 0);
        } else if (i3 == 0) {
            dVar = new d(nVar, 1);
        } else if (i3 == 1) {
            dVar = new u(nVar, d10.c);
        } else if (i3 == 2) {
            dVar = new c(nVar);
        } else {
            if (i3 != 3) {
                throw new IllegalArgumentException(B.b(i3, "Invalid end icon mode: "));
            }
            dVar = new k(nVar);
        }
        sparseArray.append(i3, dVar);
        return dVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f30526g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return this.f30534q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f30522b.getVisibility() == 0 && this.f30526g.getVisibility() == 0;
    }

    public final boolean e() {
        return this.c.getVisibility() == 0;
    }

    public final void f(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean z12;
        o oVarB = b();
        boolean zJ = oVarB.j();
        CheckableImageButton checkableImageButton = this.f30526g;
        boolean z13 = true;
        if (!zJ || (z12 = checkableImageButton.f21231d) == oVarB.k()) {
            z11 = false;
        } else {
            checkableImageButton.setChecked(!z12);
            z11 = true;
        }
        if (!(oVarB instanceof k) || (zIsActivated = checkableImageButton.isActivated()) == ((k) oVarB).f30512l) {
            z13 = z11;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z10 || z13) {
            com.bumptech.glide.c.N(this.f30521a, checkableImageButton, this.k);
        }
    }

    public final void g(int i3) {
        if (this.f30528i == i3) {
            return;
        }
        o oVarB = b();
        j jVar = this.f30538u;
        AccessibilityManager accessibilityManager = this.f30537t;
        if (jVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new b(jVar));
        }
        this.f30538u = null;
        oVarB.r();
        this.f30528i = i3;
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            throw AbstractC1141j.j(it);
        }
        h(i3 != 0);
        o oVarB2 = b();
        int iD = this.f30527h.f567b;
        if (iD == 0) {
            iD = oVarB2.d();
        }
        Drawable drawableV = iD != 0 ? kotlin.reflect.full.a.v(iD, getContext()) : null;
        CheckableImageButton checkableImageButton = this.f30526g;
        checkableImageButton.setImageDrawable(drawableV);
        TextInputLayout textInputLayout = this.f30521a;
        if (drawableV != null) {
            com.bumptech.glide.c.b(textInputLayout, checkableImageButton, this.k, this.f30529l);
            com.bumptech.glide.c.N(textInputLayout, checkableImageButton, this.k);
        }
        int iC = oVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(oVarB2.j());
        if (!oVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i3);
        }
        oVarB2.q();
        j jVarH = oVarB2.h();
        this.f30538u = jVarH;
        if (jVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new b(this.f30538u));
            }
        }
        View.OnClickListener onClickListenerF = oVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f30532o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
        EditText editText = this.f30536s;
        if (editText != null) {
            oVarB2.l(editText);
            j(oVarB2);
        }
        com.bumptech.glide.c.b(textInputLayout, checkableImageButton, this.k, this.f30529l);
        f(true);
    }

    public final void h(boolean z10) {
        if (d() != z10) {
            this.f30526g.setVisibility(z10 ? 0 : 8);
            k();
            m();
            this.f30521a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        com.bumptech.glide.c.b(this.f30521a, checkableImageButton, this.f30523d, this.f30524e);
    }

    public final void j(o oVar) {
        if (this.f30536s == null) {
            return;
        }
        if (oVar.e() != null) {
            this.f30536s.setOnFocusChangeListener(oVar.e());
        }
        if (oVar.g() != null) {
            this.f30526g.setOnFocusChangeListener(oVar.g());
        }
    }

    public final void k() {
        this.f30522b.setVisibility((this.f30526g.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.f30533p == null || this.f30535r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f30521a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.j.f30563q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.f30528i != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.f30521a;
        if (textInputLayout.f21426d == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.f21426d;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f21426d.getPaddingTop();
        int paddingBottom = textInputLayout.f21426d.getPaddingBottom();
        WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
        this.f30534q.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        AppCompatTextView appCompatTextView = this.f30534q;
        int visibility = appCompatTextView.getVisibility();
        int i3 = (this.f30533p == null || this.f30535r) ? 8 : 0;
        if (visibility != i3) {
            b().o(i3 == 0);
        }
        k();
        appCompatTextView.setVisibility(i3);
        this.f30521a.q();
    }
}
