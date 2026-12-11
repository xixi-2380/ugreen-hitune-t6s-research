package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private final r mBackgroundTintHelper;
    private boolean mHasLevel;
    private final C0363z mImageHelper;

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.mBackgroundTintHelper;
        if (rVar != null) {
            rVar.a();
        }
        C0363z c0363z = this.mImageHelper;
        if (c0363z != null) {
            c0363z.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.mBackgroundTintHelper;
        if (rVar != null) {
            return rVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.mBackgroundTintHelper;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        k1 k1Var;
        C0363z c0363z = this.mImageHelper;
        if (c0363z == null || (k1Var = c0363z.f8014b) == null) {
            return null;
        }
        return (ColorStateList) k1Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        k1 k1Var;
        C0363z c0363z = this.mImageHelper;
        if (c0363z == null || (k1Var = c0363z.f8014b) == null) {
            return null;
        }
        return (PorterDuff.Mode) k1Var.f7887d;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return !(this.mImageHelper.f8013a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.mBackgroundTintHelper;
        if (rVar != null) {
            rVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        r rVar = this.mBackgroundTintHelper;
        if (rVar != null) {
            rVar.f(i3);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0363z c0363z = this.mImageHelper;
        if (c0363z != null) {
            c0363z.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0363z c0363z = this.mImageHelper;
        if (c0363z != null && drawable != null && !this.mHasLevel) {
            c0363z.c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        C0363z c0363z2 = this.mImageHelper;
        if (c0363z2 != null) {
            c0363z2.a();
            if (this.mHasLevel) {
                return;
            }
            C0363z c0363z3 = this.mImageHelper;
            ImageView imageView = c0363z3.f8013a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0363z3.c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i3) {
        super.setImageLevel(i3);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        C0363z c0363z = this.mImageHelper;
        if (c0363z != null) {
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
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0363z c0363z = this.mImageHelper;
        if (c0363z != null) {
            c0363z.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.mBackgroundTintHelper;
        if (rVar != null) {
            rVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.mBackgroundTintHelper;
        if (rVar != null) {
            rVar.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0363z c0363z = this.mImageHelper;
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
        C0363z c0363z = this.mImageHelper;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        j1.a(context);
        this.mHasLevel = false;
        i1.a(getContext(), this);
        r rVar = new r(this);
        this.mBackgroundTintHelper = rVar;
        rVar.d(attributeSet, i3);
        C0363z c0363z = new C0363z(this);
        this.mImageHelper = c0363z;
        c0363z.b(attributeSet, i3);
    }
}
