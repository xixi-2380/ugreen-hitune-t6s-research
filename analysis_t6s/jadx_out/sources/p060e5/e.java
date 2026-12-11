package p060e5;

import J.c;
import M4.f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.U;
import androidx.core.view.W;
import com.ugreen.iot.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.WeakHashMap;
import p031c5.g;
import p031c5.k;
import p112i5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends FrameLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f30209l = new f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f30210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f30211b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f30212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f30213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f30215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f30216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f30217i;
    public Rect j;
    public boolean k;

    public e(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, F4.a.f1689H);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            W.k(this, dimensionPixelSize);
        }
        this.c = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f30211b = k.b(context2, attributeSet, 0, 0).a();
        }
        this.f30212d = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(com.google.android.material.internal.k.j(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f30213e = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f30214f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f30215g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f30209l);
        setFocusable(true);
        if (getBackground() == null) {
            int iN = c.N(c.x(R.attr.colorSurface, this), getBackgroundOverlayColorAlpha(), c.x(R.attr.colorOnSurface, this));
            k kVar = this.f30211b;
            if (kVar != null) {
                B0.a aVar = f.f30218u;
                g gVar = new g(kVar);
                gVar.k(ColorStateList.valueOf(iN));
                drawable = gVar;
            } else {
                Resources resources = getResources();
                B0.a aVar2 = f.f30218u;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iN);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.f30216h;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            setBackground(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseTransientBottomBar(f fVar) {
        this.f30210a = fVar;
    }

    public float getActionTextColorAlpha() {
        return this.f30213e;
    }

    public int getAnimationMode() {
        return this.c;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f30212d;
    }

    public int getMaxInlineActionWidth() {
        return this.f30215g;
    }

    public int getMaxWidth() {
        return this.f30214f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f fVar = this.f30210a;
        if (fVar != null) {
            fVar.b();
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        U.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z10;
        super.onDetachedFromWindow();
        f fVar = this.f30210a;
        if (fVar != null) {
            D1.e eVarD = D1.e.D();
            d dVar = fVar.f30238t;
            synchronized (eVarD.f801b) {
                z10 = true;
                if (!eVarD.E(dVar)) {
                    i iVar = (i) eVarD.f803e;
                    if (!(iVar != null && iVar.f30241a.get() == dVar)) {
                        z10 = false;
                    }
                }
            }
            if (z10) {
                f.x.post(new c(fVar, 1));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        f fVar = this.f30210a;
        if (fVar == null || !fVar.f30236r) {
            return;
        }
        fVar.e();
        fVar.f30236r = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
        int i11 = this.f30214f;
        if (i11 <= 0 || getMeasuredWidth() <= i11) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i11, Pow2.MAX_POW2), i10);
    }

    public void setAnimationMode(int i3) {
        this.c = i3;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f30216h != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f30216h);
            drawable.setTintMode(this.f30217i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f30216h = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintList(colorStateList);
            drawableMutate.setTintMode(this.f30217i);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f30217i = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintMode(mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (this.k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        f fVar = this.f30210a;
        if (fVar != null) {
            B0.a aVar = f.f30218u;
            fVar.f();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f30209l);
        super.setOnClickListener(onClickListener);
    }
}
