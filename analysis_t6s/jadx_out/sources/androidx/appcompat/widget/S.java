package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f7712i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f7713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7714b;
    public final H c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f7715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q f7717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f7719h;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    public S(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.ugreen.iot.R.attr.spinnerStyle);
        this.f7719h = new Rect();
        i1.a(getContext(), this);
        int[] iArr = p092h.a.f30709v;
        com.ugreen.unisdk.h6magic.jl.operate.c cVarT = com.ugreen.unisdk.h6magic.jl.operate.c.t(context, attributeSet, iArr, com.ugreen.iot.R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) cVarT.c;
        this.f7713a = new r(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f7714b = new p154m.d(context, resourceId);
        } else {
            this.f7714b = context;
        }
        int i3 = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7712i, com.ugreen.iot.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e10) {
                    e = e10;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i3 != 0) {
                        K k = new K(this);
                        this.f7717f = k;
                        k.c = typedArray.getString(2);
                    } else if (i3 == 1) {
                        O o3 = new O(this, this.f7714b, attributeSet);
                        com.ugreen.unisdk.h6magic.jl.operate.c cVarT2 = com.ugreen.unisdk.h6magic.jl.operate.c.t(this.f7714b, attributeSet, iArr, com.ugreen.iot.R.attr.spinnerStyle);
                        this.f7718g = ((TypedArray) cVarT2.c).getLayoutDimension(3, -2);
                        o3.m(cVarT2.p(1));
                        o3.f7697C = typedArray.getString(2);
                        cVarT2.v();
                        this.f7717f = o3;
                        this.c = new H(this, this, o3);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(com.ugreen.iot.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    cVarT.v();
                    this.f7716e = true;
                    spinnerAdapter = this.f7715d;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f7715d = null;
                    }
                    this.f7713a.d(attributeSet, com.ugreen.iot.R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i3 != 0) {
            K k2 = new K(this);
            this.f7717f = k2;
            k2.c = typedArray.getString(2);
        } else if (i3 == 1) {
            O o5 = new O(this, this.f7714b, attributeSet);
            com.ugreen.unisdk.h6magic.jl.operate.c cVarT3 = com.ugreen.unisdk.h6magic.jl.operate.c.t(this.f7714b, attributeSet, iArr, com.ugreen.iot.R.attr.spinnerStyle);
            this.f7718g = ((TypedArray) cVarT3.c).getLayoutDimension(3, -2);
            o5.m(cVarT3.p(1));
            o5.f7697C = typedArray.getString(2);
            cVarT3.v();
            this.f7717f = o5;
            this.c = new H(this, this, o5);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.ugreen.iot.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        cVarT.v();
        this.f7716e = true;
        spinnerAdapter = this.f7715d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f7715d = null;
        }
        this.f7713a.d(attributeSet, com.ugreen.iot.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i3 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f7719h;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f7713a;
        if (rVar != null) {
            rVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        Q q3 = this.f7717f;
        return q3 != null ? q3.a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        Q q3 = this.f7717f;
        return q3 != null ? q3.i() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f7717f != null ? this.f7718g : super.getDropDownWidth();
    }

    public final Q getInternalPopup() {
        return this.f7717f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        Q q3 = this.f7717f;
        return q3 != null ? q3.d() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f7714b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        Q q3 = this.f7717f;
        return q3 != null ? q3.c() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f7713a;
        if (rVar != null) {
            return rVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f7713a;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q q3 = this.f7717f;
        if (q3 == null || !q3.isShowing()) {
            return;
        }
        q3.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
        if (this.f7717f == null || View.MeasureSpec.getMode(i3) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i3)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        P p3 = (P) parcelable;
        super.onRestoreInstanceState(p3.getSuperState());
        if (!p3.f7702a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new I(this, 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        P p3 = new P(super.onSaveInstanceState());
        Q q3 = this.f7717f;
        p3.f7702a = q3 != null && q3.isShowing();
        return p3;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        H h10 = this.c;
        if (h10 == null || !h10.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        Q q3 = this.f7717f;
        if (q3 == null) {
            return super.performClick();
        }
        if (q3.isShowing()) {
            return true;
        }
        q3.h(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f7713a;
        if (rVar != null) {
            rVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        r rVar = this.f7713a;
        if (rVar != null) {
            rVar.f(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i3) {
        Q q3 = this.f7717f;
        if (q3 == null) {
            super.setDropDownHorizontalOffset(i3);
        } else {
            q3.g(i3);
            q3.b(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i3) {
        Q q3 = this.f7717f;
        if (q3 != null) {
            q3.f(i3);
        } else {
            super.setDropDownVerticalOffset(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i3) {
        if (this.f7717f != null) {
            this.f7718g = i3;
        } else {
            super.setDropDownWidth(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        Q q3 = this.f7717f;
        if (q3 != null) {
            q3.m(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i3) {
        setPopupBackgroundDrawable(kotlin.reflect.full.a.v(i3, getPopupContext()));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        Q q3 = this.f7717f;
        if (q3 != null) {
            q3.e(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f7713a;
        if (rVar != null) {
            rVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f7713a;
        if (rVar != null) {
            rVar.i(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f7716e) {
            this.f7715d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        Q q3 = this.f7717f;
        if (q3 != null) {
            Context context = this.f7714b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            L l3 = new L();
            l3.f7670a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                l3.f7671b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                J.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            q3.j(l3);
        }
    }
}
