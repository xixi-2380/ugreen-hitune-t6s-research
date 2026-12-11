package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.C0362y0;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;
import p167n.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NavigationMenuItemView extends d implements w {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int[] f21234G = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public FrameLayout f21235A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p167n.l f21236B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f21237C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f21238D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Drawable f21239E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final M4.e f21240F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f21241v;
    public boolean w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f21242y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CheckedTextView f21243z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21242y = true;
        M4.e eVar = new M4.e(this, 4);
        this.f21240F = eVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.ugreen.iot.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.ugreen.iot.R.id.design_menu_item_text);
        this.f21243z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        AbstractC0872f0.o(checkedTextView, eVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f21235A == null) {
                this.f21235A = (FrameLayout) ((ViewStub) findViewById(com.ugreen.iot.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f21235A.removeAllViews();
            this.f21235A.addView(view);
        }
    }

    @Override // p167n.w
    public final void c(p167n.l lVar) {
        StateListDrawable stateListDrawable;
        this.f21236B = lVar;
        int i3 = lVar.f36052a;
        if (i3 > 0) {
            setId(i3);
        }
        setVisibility(lVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.ugreen.iot.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f21234G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            setBackground(stateListDrawable);
        }
        setCheckable(lVar.isCheckable());
        setChecked(lVar.isChecked());
        setEnabled(lVar.isEnabled());
        setTitle(lVar.f36055e);
        setIcon(lVar.getIcon());
        setActionView(lVar.getActionView());
        setContentDescription(lVar.f36065q);
        p000a.a.t0(this, lVar.f36066r);
        p167n.l lVar2 = this.f21236B;
        CharSequence charSequence = lVar2.f36055e;
        CheckedTextView checkedTextView = this.f21243z;
        if (charSequence == null && lVar2.getIcon() == null && this.f21236B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f21235A;
            if (frameLayout != null) {
                C0362y0 c0362y0 = (C0362y0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c0362y0).width = -1;
                this.f21235A.setLayoutParams(c0362y0);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f21235A;
        if (frameLayout2 != null) {
            C0362y0 c0362y1 = (C0362y0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c0362y1).width = -2;
            this.f21235A.setLayoutParams(c0362y1);
        }
    }

    @Override // p167n.w
    public p167n.l getItemData() {
        return this.f21236B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        p167n.l lVar = this.f21236B;
        if (lVar != null && lVar.isCheckable() && this.f21236B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21234G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.x != z10) {
            this.x = z10;
            this.f21240F.sendAccessibilityEvent(this.f21243z, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f21243z;
        checkedTextView.setChecked(z10);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f21242y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i3) {
        setPadding(i3, getPaddingTop(), i3, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f21238D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.f21237C);
            }
            int i3 = this.f21241v;
            drawable.setBounds(0, 0, i3, i3);
        } else if (this.w) {
            if (this.f21239E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = p081g0.k.f30444a;
                Drawable drawable2 = resources.getDrawable(com.ugreen.iot.R.drawable.navigation_empty_icon, theme);
                this.f21239E = drawable2;
                if (drawable2 != null) {
                    int i10 = this.f21241v;
                    drawable2.setBounds(0, 0, i10, i10);
                }
            }
            drawable = this.f21239E;
        }
        this.f21243z.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i3) {
        this.f21243z.setCompoundDrawablePadding(i3);
    }

    public void setIconSize(int i3) {
        this.f21241v = i3;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f21237C = colorStateList;
        this.f21238D = colorStateList != null;
        p167n.l lVar = this.f21236B;
        if (lVar != null) {
            setIcon(lVar.getIcon());
        }
    }

    public void setMaxLines(int i3) {
        this.f21243z.setMaxLines(i3);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.w = z10;
    }

    public void setTextAppearance(int i3) {
        this.f21243z.setTextAppearance(i3);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f21243z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f21243z.setText(charSequence);
    }
}
