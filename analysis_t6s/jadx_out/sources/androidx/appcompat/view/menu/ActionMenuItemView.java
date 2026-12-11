package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0332j;
import androidx.appcompat.widget.InterfaceC0340n;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import p092h.a;
import p167n.AbstractC2150b;
import p167n.i;
import p167n.j;
import p167n.l;
import p167n.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements w, View.OnClickListener, InterfaceC0340n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f7514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f7515b;
    public Drawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f7516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0332j f7517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC2150b f7518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7521i;
    public int j;
    public final int k;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f7519g = d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.c, 0, 0);
        this.f7521i = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.j = -1;
        setSaveEnabled(false);
    }

    @Override // androidx.appcompat.widget.InterfaceC0340n
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.InterfaceC0340n
    public final boolean b() {
        return !TextUtils.isEmpty(getText()) && this.f7514a.getIcon() == null;
    }

    @Override // p167n.w
    public final void c(l lVar) {
        this.f7514a = lVar;
        setIcon(lVar.getIcon());
        setTitle(lVar.getTitleCondensed());
        setId(lVar.f36052a);
        setVisibility(lVar.isVisible() ? 0 : 8);
        setEnabled(lVar.isEnabled());
        if (lVar.hasSubMenu() && this.f7517e == null) {
            this.f7517e = new C0332j(this);
        }
    }

    public final boolean d() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        if (i3 < 480) {
            return (i3 >= 640 && i10 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void e() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f7515b);
        if (this.c != null && ((this.f7514a.f36071y & 4) != 4 || (!this.f7519g && !this.f7520h))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f7515b : null);
        CharSequence charSequence = this.f7514a.f36065q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z12 ? null : this.f7514a.f36055e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f7514a.f36066r;
        if (TextUtils.isEmpty(charSequence2)) {
            p000a.a.t0(this, z12 ? null : this.f7514a.f36055e);
        } else {
            p000a.a.t0(this, charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p167n.w
    public l getItemData() {
        return this.f7514a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i iVar = this.f7516d;
        if (iVar != null) {
            iVar.b(this.f7514a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f7519g = d();
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i10) {
        int i11;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i11 = this.j) >= 0) {
            super.setPadding(i11, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i3, i10);
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int measuredWidth = getMeasuredWidth();
        int i12 = this.f7521i;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i12) : i12;
        if (mode != 1073741824 && i12 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, Pow2.MAX_POW2), i10);
        }
        if (!zIsEmpty || this.c == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0332j c0332j;
        if (this.f7514a.hasSubMenu() && (c0332j = this.f7517e) != null && c0332j.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f7520h != z10) {
            this.f7520h = z10;
            l lVar = this.f7514a;
            if (lVar != null) {
                j jVar = lVar.f36062n;
                jVar.k = true;
                jVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i3 = this.k;
            if (intrinsicWidth > i3) {
                intrinsicHeight = (int) (intrinsicHeight * (i3 / intrinsicWidth));
                intrinsicWidth = i3;
            }
            if (intrinsicHeight > i3) {
                intrinsicWidth = (int) (intrinsicWidth * (i3 / intrinsicHeight));
            } else {
                i3 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i3);
        }
        setCompoundDrawables(drawable, null, null, null);
        e();
    }

    public void setItemInvoker(i iVar) {
        this.f7516d = iVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i3, int i10, int i11, int i12) {
        this.j = i3;
        super.setPadding(i3, i10, i11, i12);
    }

    public void setPopupCallback(AbstractC2150b abstractC2150b) {
        this.f7518f = abstractC2150b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f7515b = charSequence;
        e();
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }
}
