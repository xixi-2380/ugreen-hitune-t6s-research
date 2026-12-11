package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox implements p204q0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0351t f7605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f7606b;
    public final Z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0359x f7607d;

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    private C0359x getEmojiTextViewHelper() {
        if (this.f7607d == null) {
            this.f7607d = new C0359x(this);
        }
        return this.f7607d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f7606b;
        if (rVar != null) {
            rVar.a();
        }
        Z z10 = this.c;
        if (z10 != null) {
            z10.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f7606b;
        if (rVar != null) {
            return rVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f7606b;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    @Override // p204q0.j
    public ColorStateList getSupportButtonTintList() {
        C0351t c0351t = this.f7605a;
        if (c0351t != null) {
            return c0351t.f7946a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0351t c0351t = this.f7605a;
        if (c0351t != null) {
            return c0351t.f7947b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f7606b;
        if (rVar != null) {
            rVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        r rVar = this.f7606b;
        if (rVar != null) {
            rVar.f(i3);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0351t c0351t = this.f7605a;
        if (c0351t != null) {
            if (c0351t.f7949e) {
                c0351t.f7949e = false;
            } else {
                c0351t.f7949e = true;
                c0351t.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        Z z10 = this.c;
        if (z10 != null) {
            z10.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        Z z10 = this.c;
        if (z10 != null) {
            z10.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f7606b;
        if (rVar != null) {
            rVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f7606b;
        if (rVar != null) {
            rVar.i(mode);
        }
    }

    @Override // p204q0.j
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0351t c0351t = this.f7605a;
        if (c0351t != null) {
            c0351t.f7946a = colorStateList;
            c0351t.c = true;
            c0351t.a();
        }
    }

    @Override // p204q0.j
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0351t c0351t = this.f7605a;
        if (c0351t != null) {
            c0351t.f7947b = mode;
            c0351t.f7948d = true;
            c0351t.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        Z z10 = this.c;
        z10.k(colorStateList);
        z10.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        Z z10 = this.c;
        z10.l(mode);
        z10.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        j1.a(context);
        i1.a(getContext(), this);
        C0351t c0351t = new C0351t(this);
        this.f7605a = c0351t;
        c0351t.c(attributeSet, i3);
        r rVar = new r(this);
        this.f7606b = rVar;
        rVar.d(attributeSet, i3);
        Z z10 = new Z(this);
        this.c = z10;
        z10.f(attributeSet, i3);
        getEmojiTextViewHelper().b(attributeSet, i3);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i3) {
        setButtonDrawable(kotlin.reflect.full.a.v(i3, getContext()));
    }
}
