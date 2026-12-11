package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O extends G0 implements Q {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public CharSequence f7697C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public L f7698D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Rect f7699E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f7700F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final /* synthetic */ S f7701G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(S s10, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.f7701G = s10;
        this.f7699E = new Rect();
        this.f7651o = s10;
        this.f7659y = true;
        this.f7660z.setFocusable(true);
        this.f7652p = new M(this, 0);
    }

    @Override // androidx.appcompat.widget.Q
    public final CharSequence c() {
        return this.f7697C;
    }

    @Override // androidx.appcompat.widget.Q
    public final void e(CharSequence charSequence) {
        this.f7697C = charSequence;
    }

    @Override // androidx.appcompat.widget.Q
    public final void g(int i3) {
        this.f7700F = i3;
    }

    @Override // androidx.appcompat.widget.Q
    public final void h(int i3, int i10) {
        ViewTreeObserver viewTreeObserver;
        B b10 = this.f7660z;
        boolean zIsShowing = b10.isShowing();
        q();
        b10.setInputMethodMode(2);
        show();
        C0354u0 c0354u0 = this.c;
        c0354u0.setChoiceMode(1);
        c0354u0.setTextDirection(i3);
        c0354u0.setTextAlignment(i10);
        S s10 = this.f7701G;
        int selectedItemPosition = s10.getSelectedItemPosition();
        C0354u0 c0354u1 = this.c;
        if (b10.isShowing() && c0354u1 != null) {
            c0354u1.setListSelectionHidden(false);
            c0354u1.setSelection(selectedItemPosition);
            if (c0354u1.getChoiceMode() != 0) {
                c0354u1.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = s10.getViewTreeObserver()) == null) {
            return;
        }
        I i11 = new I(this, 1);
        viewTreeObserver.addOnGlobalLayoutListener(i11);
        b10.setOnDismissListener(new N(this, i11));
    }

    @Override // androidx.appcompat.widget.G0, androidx.appcompat.widget.Q
    public final void j(ListAdapter listAdapter) {
        super.j(listAdapter);
        this.f7698D = (L) listAdapter;
    }

    public final void q() {
        int i3;
        S s10 = this.f7701G;
        Rect rect = s10.f7719h;
        B b10 = this.f7660z;
        Drawable background = b10.getBackground();
        if (background != null) {
            background.getPadding(rect);
            boolean z10 = C1.f7615a;
            i3 = s10.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i3 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = s10.getPaddingLeft();
        int paddingRight = s10.getPaddingRight();
        int width = s10.getWidth();
        int i10 = s10.f7718g;
        if (i10 == -2) {
            int iA = s10.a(this.f7698D, b10.getBackground());
            int i11 = (s10.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i11) {
                iA = i11;
            }
            p(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i10 == -1) {
            p((width - paddingLeft) - paddingRight);
        } else {
            p(i10);
        }
        boolean z11 = C1.f7615a;
        this.f7644f = s10.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f7643e) - this.f7700F) + i3 : paddingLeft + this.f7700F + i3;
    }
}
