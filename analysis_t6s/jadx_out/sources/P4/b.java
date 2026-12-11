package P4;

import Y4.c;
import Z0.d;
import Z0.e;
import Z0.f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.exoplayer2.AbstractC1141j;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p081g0.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends AppCompatCheckBox {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f4014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f4015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f4016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4018i;
    public boolean j;
    public CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f4019l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f4020m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4021n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f4022o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f4023p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f4024q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4025r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f4026s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4027t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f4028u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f4029v;
    public final f w;
    public final c x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f4012y = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4013z = {R.attr.state_error};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[][] f4010A = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f4011B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    public b(Context context, AttributeSet attributeSet) {
        super(p112i5.a.a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.f4014e = new LinkedHashSet();
        this.f4015f = new LinkedHashSet();
        Context context2 = getContext();
        f fVar = new f(context2, 0);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = k.f30444a;
        Drawable drawable = resources.getDrawable(R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        drawable.setCallback(fVar.f6397g);
        new X1.c(drawable.getConstantState(), 1);
        fVar.f6399b = drawable;
        this.w = fVar;
        this.x = new c(2, this);
        Context context3 = getContext();
        this.f4019l = getButtonDrawable();
        this.f4022o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        com.ugreen.unisdk.h6magic.jl.operate.c cVarI = com.google.android.material.internal.k.i(context3, attributeSet, F4.a.f1713v, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArray = (TypedArray) cVarI.c;
        this.f4020m = cVarI.p(2);
        if (this.f4019l != null && g.R(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f4011B && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f4019l = kotlin.reflect.full.a.v(R.drawable.mtrl_checkbox_button, context3);
                this.f4021n = true;
                if (this.f4020m == null) {
                    this.f4020m = kotlin.reflect.full.a.v(R.drawable.mtrl_checkbox_button_icon, context3);
                }
            }
        }
        this.f4023p = com.ugreen.unisdk.h6magic.custom.ota.a.v(context3, cVarI, 3);
        this.f4024q = com.google.android.material.internal.k.j(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f4017h = typedArray.getBoolean(10, false);
        this.f4018i = typedArray.getBoolean(6, true);
        this.j = typedArray.getBoolean(9, false);
        this.k = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        cVarI.v();
        a();
    }

    private String getButtonStateDescription() {
        int i3 = this.f4025r;
        if (i3 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i3 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f4016g == null) {
            int iX = J.c.x(R.attr.colorControlActivated, this);
            int iX2 = J.c.x(R.attr.colorError, this);
            int iX3 = J.c.x(R.attr.colorSurface, this);
            int iX4 = J.c.x(R.attr.colorOnSurface, this);
            this.f4016g = new ColorStateList(f4010A, new int[]{J.c.N(iX3, 1.0f, iX2), J.c.N(iX3, 1.0f, iX), J.c.N(iX3, 0.54f, iX4), J.c.N(iX3, 0.38f, iX4), J.c.N(iX3, 0.38f, iX4)});
        }
        return this.f4016g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f4022o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        J4.a aVar;
        Drawable drawableMutate = this.f4019l;
        ColorStateList colorStateList3 = this.f4022o;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (buttonTintMode != null) {
                drawableMutate.setTintMode(buttonTintMode);
            }
        }
        this.f4019l = drawableMutate;
        Drawable drawableMutate2 = this.f4020m;
        ColorStateList colorStateList4 = this.f4023p;
        PorterDuff.Mode mode = this.f4024q;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
        }
        this.f4020m = drawableMutate2;
        if (this.f4021n) {
            f fVar = this.w;
            if (fVar != null) {
                d dVar = fVar.c;
                c cVar = this.x;
                if (cVar != null) {
                    Drawable drawable = (Drawable) fVar.f6399b;
                    if (drawable != null) {
                        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                        if (cVar.f6182a == null) {
                            cVar.f6182a = new Z0.b(cVar);
                        }
                        e.c(animatedVectorDrawable, cVar.f6182a);
                    }
                    ArrayList arrayList = fVar.f6396f;
                    if (arrayList != null) {
                        arrayList.remove(cVar);
                        if (fVar.f6396f.size() == 0 && (aVar = fVar.f6395e) != null) {
                            dVar.f6392b.removeListener(aVar);
                            fVar.f6395e = null;
                        }
                    }
                }
                if (cVar != null) {
                    Drawable drawable2 = (Drawable) fVar.f6399b;
                    if (drawable2 != null) {
                        AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                        if (cVar.f6182a == null) {
                            cVar.f6182a = new Z0.b(cVar);
                        }
                        e.b(animatedVectorDrawable2, cVar.f6182a);
                    } else {
                        if (fVar.f6396f == null) {
                            fVar.f6396f = new ArrayList();
                        }
                        if (!fVar.f6396f.contains(cVar)) {
                            fVar.f6396f.add(cVar);
                            if (fVar.f6395e == null) {
                                fVar.f6395e = new J4.a(fVar, 5);
                            }
                            dVar.f6392b.addListener(fVar.f6395e);
                        }
                    }
                }
            }
            Drawable drawable3 = this.f4019l;
            if ((drawable3 instanceof AnimatedStateListDrawable) && fVar != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, fVar, false);
                ((AnimatedStateListDrawable) this.f4019l).addTransition(R.id.indeterminate, R.id.unchecked, fVar, false);
            }
        }
        Drawable drawable4 = this.f4019l;
        if (drawable4 != null && (colorStateList2 = this.f4022o) != null) {
            drawable4.setTintList(colorStateList2);
        }
        Drawable drawable5 = this.f4020m;
        if (drawable5 != null && (colorStateList = this.f4023p) != null) {
            drawable5.setTintList(colorStateList);
        }
        Drawable drawable6 = this.f4019l;
        Drawable drawable7 = this.f4020m;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f10 = intrinsicWidth / intrinsicHeight;
                if (f10 >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f10);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f10 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f4019l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f4020m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f4023p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f4024q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f4022o;
    }

    public int getCheckedState() {
        return this.f4025r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f4025r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4017h && this.f4022o == null && this.f4023p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4012y);
        }
        if (this.j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4013z);
        }
        for (int i10 = 0; i10 < iArrOnCreateDrawableState.length; i10++) {
            int i11 = iArrOnCreateDrawableState[i10];
            if (i11 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i11 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i10] = 16842912;
            }
            this.f4026s = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.f4026s = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f4018i || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (com.google.android.material.internal.k.g(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, CropImageView.DEFAULT_ASPECT_RATIO);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.j) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setCheckedState(aVar.f4009a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f4009a = getCheckedState();
        return aVar;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i3) {
        setButtonDrawable(kotlin.reflect.full.a.v(i3, getContext()));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f4020m = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i3) {
        setButtonIconDrawable(kotlin.reflect.full.a.v(i3, getContext()));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f4023p == colorStateList) {
            return;
        }
        this.f4023p = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f4024q == mode) {
            return;
        }
        this.f4024q = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f4022o == colorStateList) {
            return;
        }
        this.f4022o = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f4018i = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i3) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f4025r != i3) {
            this.f4025r = i3;
            super.setChecked(i3 == 1);
            refreshDrawableState();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && this.f4028u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f4027t) {
                return;
            }
            this.f4027t = true;
            LinkedHashSet linkedHashSet = this.f4015f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw AbstractC1141j.j(it);
                }
            }
            if (this.f4025r != 2 && (onCheckedChangeListener = this.f4029v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i10 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f4027t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i3) {
        setErrorAccessibilityLabel(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.j == z10) {
            return;
        }
        this.j = z10;
        refreshDrawableState();
        Iterator it = this.f4014e.iterator();
        if (it.hasNext()) {
            throw AbstractC1141j.j(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f4029v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f4028u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f4017h = z10;
        if (z10) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f4019l = drawable;
        this.f4021n = false;
        a();
    }
}
