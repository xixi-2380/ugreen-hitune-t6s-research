package Y4;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f6184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6185b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f6187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f6190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f6191i;
    public final c j;
    public final c k;

    public d(Context context, AttributeSet attributeSet) {
        super(p112i5.a.a(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, R.attr.linearProgressIndicatorStyle);
        this.f6188f = false;
        this.f6189g = 4;
        this.f6190h = new b(this, 0);
        this.f6191i = new b(this, 1);
        this.j = new c(0, this);
        this.k = new c(1, this);
        Context context2 = getContext();
        p pVar = new p();
        pVar.c = new int[0];
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        com.google.android.material.internal.k.a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        int[] iArr = F4.a.f1697d;
        com.google.android.material.internal.k.b(context2, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        pVar.f6234a = com.ugreen.unisdk.h6magic.custom.ota.a.x(context2, typedArrayObtainStyledAttributes, 9, dimensionPixelSize);
        pVar.f6235b = Math.min(com.ugreen.unisdk.h6magic.custom.ota.a.x(context2, typedArrayObtainStyledAttributes, 8, 0), pVar.f6234a / 2);
        pVar.f6237e = typedArrayObtainStyledAttributes.getInt(5, 0);
        pVar.f6238f = typedArrayObtainStyledAttributes.getInt(1, 0);
        pVar.f6239g = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            pVar.c = new int[]{J.c.y(context2, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            pVar.c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context2.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            pVar.c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            pVar.f6236d = typedArrayObtainStyledAttributes.getColor(7, -1);
        } else {
            pVar.f6236d = pVar.c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f10 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            pVar.f6236d = J.c.o(pVar.f6236d, (int) (f10 * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        com.google.android.material.internal.k.a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        int[] iArr2 = F4.a.f1707p;
        com.google.android.material.internal.k.b(context2, attributeSet, iArr2, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr2, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        pVar.f6240h = typedArrayObtainStyledAttributes3.getInt(0, 1);
        pVar.f6241i = typedArrayObtainStyledAttributes3.getInt(1, 0);
        pVar.k = Math.min(typedArrayObtainStyledAttributes3.getDimensionPixelSize(2, 0), pVar.f6234a);
        typedArrayObtainStyledAttributes3.recycle();
        pVar.a();
        pVar.j = pVar.f6241i == 1;
        this.f6184a = pVar;
        com.google.android.material.internal.k.a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        com.google.android.material.internal.k.b(context2, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        typedArrayObtainStyledAttributes4.getInt(6, -1);
        this.f6186d = Math.min(typedArrayObtainStyledAttributes4.getInt(4, -1), 1000);
        typedArrayObtainStyledAttributes4.recycle();
        this.f6187e = new a();
        this.c = true;
    }

    private j getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f6212l;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f6193l;
    }

    public void a(int i3) {
        if (!isIndeterminate()) {
            super.setProgress(i3);
            if (getProgressDrawable() != null) {
                getProgressDrawable().jumpToCurrentState();
                return;
            }
            return;
        }
        if (getProgressDrawable() != null) {
            this.f6185b = i3;
            this.f6188f = true;
            if (getIndeterminateDrawable().isVisible()) {
                a aVar = this.f6187e;
                ContentResolver contentResolver = getContext().getContentResolver();
                aVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != CropImageView.DEFAULT_ASPECT_RATIO) {
                    getIndeterminateDrawable().f6213m.t();
                    return;
                }
            }
            this.j.a(getIndeterminateDrawable());
        }
    }

    public final boolean b() {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (!isAttachedToWindow() || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f6184a.f6238f;
    }

    public int[] getIndicatorColor() {
        return this.f6184a.c;
    }

    public int getIndicatorTrackGapSize() {
        return this.f6184a.f6239g;
    }

    public int getShowAnimationBehavior() {
        return this.f6184a.f6237e;
    }

    public int getTrackColor() {
        return this.f6184a.f6236d;
    }

    public int getTrackCornerRadius() {
        return this.f6184a.f6235b;
    }

    public int getTrackThickness() {
        return this.f6184a.f6234a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f6213m.s(this.j);
        }
        f progressDrawable = getProgressDrawable();
        c cVar = this.k;
        if (progressDrawable != null) {
            f progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f6204f == null) {
                progressDrawable2.f6204f = new ArrayList();
            }
            if (!progressDrawable2.f6204f.contains(cVar)) {
                progressDrawable2.f6204f.add(cVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            k indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f6204f == null) {
                indeterminateDrawable.f6204f = new ArrayList();
            }
            if (!indeterminateDrawable.f6204f.contains(cVar)) {
                indeterminateDrawable.f6204f.add(cVar);
            }
        }
        if (b()) {
            if (this.f6186d > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f6191i);
        removeCallbacks(this.f6190h);
        ((h) getCurrentDrawable()).c(false, false, false);
        k indeterminateDrawable = getIndeterminateDrawable();
        c cVar = this.k;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().e(cVar);
            getIndeterminateDrawable().f6213m.w();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().e(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i3, int i10) {
        try {
            j currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i3), ((l) currentDrawingDelegate).f6211a.f6234a < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i10) : ((l) currentDrawingDelegate).f6211a.f6234a + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        boolean z10 = i3 == 0;
        if (this.c) {
            ((h) getCurrentDrawable()).c(b(), false, z10);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        if (this.c) {
            ((h) getCurrentDrawable()).c(b(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(a aVar) {
        this.f6187e = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i3) {
        this.f6184a.f6238f = i3;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        try {
            if (z10 == isIndeterminate()) {
                return;
            }
            h hVar = (h) getCurrentDrawable();
            if (hVar != null) {
                hVar.c(false, false, false);
            }
            super.setIndeterminate(z10);
            h hVar2 = (h) getCurrentDrawable();
            if (hVar2 != null) {
                hVar2.c(b(), false, false);
            }
            if ((hVar2 instanceof k) && b()) {
                ((k) hVar2).f6213m.v();
            }
            this.f6188f = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof k)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((h) drawable).c(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{J.c.y(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f6184a.c = iArr;
        getIndeterminateDrawable().f6213m.o();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i3) {
        p pVar = this.f6184a;
        if (pVar.f6239g != i3) {
            pVar.f6239g = i3;
            pVar.a();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i3) {
        if (isIndeterminate()) {
            return;
        }
        a(i3);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof f)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            f fVar = (f) drawable;
            fVar.c(false, false, false);
            super.setProgressDrawable(fVar);
            fVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i3) {
        this.f6184a.f6237e = i3;
        invalidate();
    }

    public void setTrackColor(int i3) {
        p pVar = this.f6184a;
        if (pVar.f6236d != i3) {
            pVar.f6236d = i3;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i3) {
        p pVar = this.f6184a;
        if (pVar.f6235b != i3) {
            pVar.f6235b = Math.min(i3, pVar.f6234a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i3) {
        p pVar = this.f6184a;
        if (pVar.f6234a != i3) {
            pVar.f6234a = i3;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i3) {
        if (i3 != 0 && i3 != 4 && i3 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f6189g = i3;
    }

    @Override // android.widget.ProgressBar
    public k getIndeterminateDrawable() {
        return (k) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public f getProgressDrawable() {
        return (f) super.getProgressDrawable();
    }
}
