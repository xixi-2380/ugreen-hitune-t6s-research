package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.view.AbstractC0872f0;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatSeekBar f7632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f7633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f7634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f7635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7637i;

    public G(AppCompatSeekBar appCompatSeekBar) {
        super(appCompatSeekBar);
        this.f7634f = null;
        this.f7635g = null;
        this.f7636h = false;
        this.f7637i = false;
        this.f7632d = appCompatSeekBar;
    }

    @Override // androidx.appcompat.widget.C
    public final void a(AttributeSet attributeSet, int i3) {
        super.a(attributeSet, i3);
        AppCompatSeekBar appCompatSeekBar = this.f7632d;
        Context context = appCompatSeekBar.getContext();
        int[] iArr = p092h.a.f30696g;
        com.ugreen.unisdk.h6magic.jl.operate.c cVarT = com.ugreen.unisdk.h6magic.jl.operate.c.t(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) cVarT.c;
        AbstractC0872f0.n(appCompatSeekBar, appCompatSeekBar.getContext(), iArr, attributeSet, (TypedArray) cVarT.c, i3, 0);
        Drawable drawableQ = cVarT.q(0);
        if (drawableQ != null) {
            appCompatSeekBar.setThumb(drawableQ);
        }
        Drawable drawableP = cVarT.p(1);
        Drawable drawable = this.f7633e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f7633e = drawableP;
        if (drawableP != null) {
            drawableP.setCallback(appCompatSeekBar);
            drawableP.setLayoutDirection(appCompatSeekBar.getLayoutDirection());
            if (drawableP.isStateful()) {
                drawableP.setState(appCompatSeekBar.getDrawableState());
            }
            c();
        }
        appCompatSeekBar.invalidate();
        if (typedArray.hasValue(3)) {
            this.f7635g = AbstractC0343o0.c(typedArray.getInt(3, -1), this.f7635g);
            this.f7637i = true;
        }
        if (typedArray.hasValue(2)) {
            this.f7634f = cVarT.o(2);
            this.f7636h = true;
        }
        cVarT.v();
        c();
    }

    public final void c() {
        Drawable drawable = this.f7633e;
        if (drawable != null) {
            if (this.f7636h || this.f7637i) {
                Drawable drawableMutate = drawable.mutate();
                this.f7633e = drawableMutate;
                if (this.f7636h) {
                    drawableMutate.setTintList(this.f7634f);
                }
                if (this.f7637i) {
                    this.f7633e.setTintMode(this.f7635g);
                }
                if (this.f7633e.isStateful()) {
                    this.f7633e.setState(this.f7632d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f7633e != null) {
            AppCompatSeekBar appCompatSeekBar = this.f7632d;
            int max = appCompatSeekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f7633e.getIntrinsicWidth();
                int intrinsicHeight = this.f7633e.getIntrinsicHeight();
                int i3 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i10 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f7633e.setBounds(-i3, -i10, i3, i10);
                float width = ((appCompatSeekBar.getWidth() - appCompatSeekBar.getPaddingLeft()) - appCompatSeekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(appCompatSeekBar.getPaddingLeft(), appCompatSeekBar.getHeight() / 2);
                for (int i11 = 0; i11 <= max; i11++) {
                    this.f7633e.draw(canvas);
                    canvas.translate(width, CropImageView.DEFAULT_ASPECT_RATIO);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
