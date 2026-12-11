package p085g5;

import J7.b;
import J7.c;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.textfield.TextInputLayout;
import com.swmansion.rnscreens.W;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import o0.e;
import p000a.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f30509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f30510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f30511i;
    public final W j;
    public final j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f30513m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f30514n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f30515o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f30516p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f30517q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f30518r;

    public k(n nVar) {
        super(nVar);
        this.f30511i = new b(this, 17);
        this.j = new W(this, 2);
        this.k = new j(this, 0);
        this.f30515o = Long.MAX_VALUE;
        this.f30508f = a.o0(nVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f30507e = a.o0(nVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f30509g = a.p0(nVar.getContext(), R.attr.motionEasingLinearInterpolator, G4.a.f2123a);
    }

    @Override // p085g5.o
    public final void a() {
        if (this.f30516p.isTouchExplorationEnabled() && this.f30510h.getInputType() != 0 && !this.f30542d.hasFocus()) {
            this.f30510h.dismissDropDown();
        }
        this.f30510h.post(new com.facebook.react.packagerconnection.a(this, 27));
    }

    @Override // p085g5.o
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // p085g5.o
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // p085g5.o
    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    @Override // p085g5.o
    public final View.OnClickListener f() {
        return this.f30511i;
    }

    @Override // p085g5.o
    public final j h() {
        return this.k;
    }

    @Override // p085g5.o
    public final boolean i(int i3) {
        return i3 != 0;
    }

    @Override // p085g5.o
    public final boolean k() {
        return this.f30514n;
    }

    @Override // p085g5.o
    public final void l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f30510h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new h(this, 0));
        this.f30510h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: g5.i
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                k kVar = this.f30504a;
                kVar.f30513m = true;
                kVar.f30515o = System.currentTimeMillis();
                kVar.s(false);
            }
        });
        this.f30510h.setThreshold(0);
        TextInputLayout textInputLayout = this.f30540a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.f30516p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            this.f30542d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // p085g5.o
    public final void m(e eVar) {
        if (this.f30510h.getInputType() == 0) {
            eVar.p(Spinner.class.getName());
        }
        if (eVar.k()) {
            eVar.v(null);
        }
    }

    @Override // p085g5.o
    public final void n(AccessibilityEvent accessibilityEvent) {
        if (this.f30516p.isEnabled() && this.f30510h.getInputType() == 0) {
            boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f30514n && !this.f30510h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z10) {
                t();
                this.f30513m = true;
                this.f30515o = System.currentTimeMillis();
            }
        }
    }

    @Override // p085g5.o
    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        TimeInterpolator timeInterpolator = this.f30509g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f30508f);
        int i3 = 3;
        valueAnimatorOfFloat.addUpdateListener(new c(this, i3));
        this.f30518r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, CropImageView.DEFAULT_ASPECT_RATIO);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f30507e);
        valueAnimatorOfFloat2.addUpdateListener(new c(this, i3));
        this.f30517q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new J4.a(this, 8));
        this.f30516p = (AccessibilityManager) this.c.getSystemService("accessibility");
    }

    @Override // p085g5.o
    public final void r() {
        AutoCompleteTextView autoCompleteTextView = this.f30510h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f30510h.setOnDismissListener(null);
        }
    }

    public final void s(boolean z10) {
        if (this.f30514n != z10) {
            this.f30514n = z10;
            this.f30518r.cancel();
            this.f30517q.start();
        }
    }

    public final void t() {
        if (this.f30510h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f30515o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f30513m = false;
        }
        if (this.f30513m) {
            this.f30513m = false;
            return;
        }
        s(!this.f30514n);
        if (!this.f30514n) {
            this.f30510h.dismissDropDown();
        } else {
            this.f30510h.requestFocus();
            this.f30510h.showDropDown();
        }
    }
}
