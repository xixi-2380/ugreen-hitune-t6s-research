package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;

/* JADX INFO: renamed from: androidx.appcompat.widget.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C0361y extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f8005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0363z f8006b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0361y(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        j1.a(context);
        this.c = false;
        i1.a(getContext(), this);
        r rVar = new r(this);
        this.f8005a = rVar;
        rVar.d(attributeSet, i3);
        C0363z c0363z = new C0363z(this);
        this.f8006b = c0363z;
        c0363z.b(attributeSet, i3);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f8005a;
        if (rVar != null) {
            rVar.a();
        }
        C0363z c0363z = this.f8006b;
        if (c0363z != null) {
            c0363z.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f8005a;
        if (rVar != null) {
            return rVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f8005a;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        k1 k1Var;
        C0363z c0363z = this.f8006b;
        if (c0363z == null || (k1Var = c0363z.f8014b) == null) {
            return null;
        }
        return (ColorStateList) k1Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        k1 k1Var;
        C0363z c0363z = this.f8006b;
        if (c0363z == null || (k1Var = c0363z.f8014b) == null) {
            return null;
        }
        return (PorterDuff.Mode) k1Var.f7887d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(this.f8006b.f8013a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f8005a;
        if (rVar != null) {
            rVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        r rVar = this.f8005a;
        if (rVar != null) {
            rVar.f(i3);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0363z c0363z = this.f8006b;
        if (c0363z != null) {
            c0363z.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0363z c0363z = this.f8006b;
        if (c0363z != null && drawable != null && !this.c) {
            c0363z.c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0363z != null) {
            c0363z.a();
            if (this.c) {
                return;
            }
            ImageView imageView = c0363z.f8013a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0363z.c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i3) {
        super.setImageLevel(i3);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        C0363z c0363z = this.f8006b;
        ImageView imageView = c0363z.f8013a;
        if (i3 != 0) {
            Drawable drawableV = kotlin.reflect.full.a.v(i3, imageView.getContext());
            if (drawableV != null) {
                AbstractC0343o0.a(drawableV);
            }
            imageView.setImageDrawable(drawableV);
        } else {
            imageView.setImageDrawable(null);
        }
        c0363z.a();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0363z c0363z = this.f8006b;
        if (c0363z != null) {
            c0363z.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f8005a;
        if (rVar != null) {
            rVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f8005a;
        if (rVar != null) {
            rVar.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0363z c0363z = this.f8006b;
        if (c0363z != null) {
            if (c0363z.f8014b == null) {
                c0363z.f8014b = new k1();
            }
            k1 k1Var = c0363z.f8014b;
            k1Var.c = colorStateList;
            k1Var.f7886b = true;
            c0363z.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0363z c0363z = this.f8006b;
        if (c0363z != null) {
            if (c0363z.f8014b == null) {
                c0363z.f8014b = new k1();
            }
            k1 k1Var = c0363z.f8014b;
            k1Var.f7887d = mode;
            k1Var.f7885a = true;
            c0363z.a();
        }
    }
}
