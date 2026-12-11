package f5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.Y;
import com.google.android.material.internal.k;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;
import we.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f30328l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f30329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f30330b;
    public ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f30331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I4.a f30332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f30333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f30334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f30335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f30336i;
    public int j;
    public final /* synthetic */ TabLayout k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TabLayout tabLayout, Context context) {
        super(context);
        this.k = tabLayout;
        this.j = 2;
        e(context);
        int i3 = tabLayout.f21377e;
        int i10 = tabLayout.f21378f;
        int i11 = tabLayout.f21379g;
        int i12 = tabLayout.f21380h;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setPaddingRelative(i3, i10, i11, i12);
        setGravity(17);
        setOrientation(!tabLayout.f21363C ? 1 : 0);
        setClickable(true);
        Y.a(this, PointerIcon.getSystemIcon(getContext(), 1002));
    }

    private I4.a getBadge() {
        return this.f30332e;
    }

    private I4.a getOrCreateBadge() {
        if (this.f30332e == null) {
            this.f30332e = new I4.a(getContext(), null);
        }
        b();
        I4.a aVar = this.f30332e;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    public final void a() {
        if (this.f30332e != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f30331d;
            if (view != null) {
                I4.a aVar = this.f30332e;
                if (aVar != null) {
                    if (aVar.d() != null) {
                        aVar.d().setForeground(null);
                    } else {
                        view.getOverlay().remove(aVar);
                    }
                }
                this.f30331d = null;
            }
        }
    }

    public final void b() {
        if (this.f30332e != null) {
            if (this.f30333f != null) {
                a();
                return;
            }
            TextView textView = this.f30330b;
            if (textView == null || this.f30329a == null) {
                a();
                return;
            }
            if (this.f30331d == textView) {
                c(textView);
                return;
            }
            a();
            TextView textView2 = this.f30330b;
            if (this.f30332e == null || textView2 == null) {
                return;
            }
            setClipChildren(false);
            setClipToPadding(false);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            I4.a aVar = this.f30332e;
            Rect rect = new Rect();
            textView2.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.k(textView2, null);
            if (aVar.d() != null) {
                aVar.d().setForeground(aVar);
            } else {
                textView2.getOverlay().add(aVar);
            }
            this.f30331d = textView2;
        }
    }

    public final void c(View view) {
        I4.a aVar = this.f30332e;
        if (aVar == null || view != this.f30331d) {
            return;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        aVar.setBounds(rect);
        aVar.k(view, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public final void d() {
        boolean z10;
        f();
        f fVar = this.f30329a;
        if (fVar == null) {
            z10 = false;
        } else {
            TabLayout tabLayout = fVar.f30325d;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            if (selectedTabPosition == -1 || selectedTabPosition != fVar.f30324b) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        setSelected(z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f30336i;
        if ((drawable == null || !drawable.isStateful()) ? false : this.f30336i.setState(drawableState)) {
            invalidate();
            this.k.invalidate();
        }
    }

    public final void e(Context context) {
        GradientDrawable gradientDrawable;
        TabLayout tabLayout = this.k;
        int i3 = tabLayout.f21389s;
        if (i3 != 0) {
            Drawable drawableV = kotlin.reflect.full.a.v(i3, context);
            this.f30336i = drawableV;
            if (drawableV != null && drawableV.isStateful()) {
                this.f30336i.setState(getDrawableState());
            }
        } else {
            this.f30336i = null;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        Drawable rippleDrawable = gradientDrawable2;
        if (tabLayout.f21384n != null) {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(1.0E-5f);
            gradientDrawable3.setColor(-1);
            ColorStateList colorStateListA = p004a5.a.a(tabLayout.f21384n);
            boolean z10 = tabLayout.f21367G;
            if (z10) {
                gradientDrawable = gradientDrawable2;
                gradientDrawable = null;
            }
            rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable, z10 ? null : gradientDrawable3);
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setBackground(rippleDrawable);
        tabLayout.invalidate();
    }

    public final void f() {
        int i3;
        ViewParent parent;
        f fVar = this.f30329a;
        View view = fVar != null ? fVar.c : null;
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(view);
                }
                View view2 = this.f30333f;
                if (view2 != null && (parent = view2.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.f30333f);
                }
                addView(view);
            }
            this.f30333f = view;
            TextView textView = this.f30330b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.c.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.f30334g = textView2;
            if (textView2 != null) {
                this.j = textView2.getMaxLines();
            }
            this.f30335h = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view3 = this.f30333f;
            if (view3 != null) {
                removeView(view3);
                this.f30333f = null;
            }
            this.f30334g = null;
            this.f30335h = null;
        }
        if (this.f30333f == null) {
            if (this.c == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.ugreen.iot.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                this.c = imageView2;
                addView(imageView2, 0);
            }
            if (this.f30330b == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.ugreen.iot.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                this.f30330b = textView3;
                addView(textView3);
                this.j = this.f30330b.getMaxLines();
            }
            TextView textView4 = this.f30330b;
            TabLayout tabLayout = this.k;
            textView4.setTextAppearance(tabLayout.f21381i);
            if (!isSelected() || (i3 = tabLayout.k) == -1) {
                this.f30330b.setTextAppearance(tabLayout.j);
            } else {
                this.f30330b.setTextAppearance(i3);
            }
            ColorStateList colorStateList = tabLayout.f21382l;
            if (colorStateList != null) {
                this.f30330b.setTextColor(colorStateList);
            }
            g(this.f30330b, this.c, true);
            b();
            ImageView imageView3 = this.c;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new H9.b(this, imageView3));
            }
            TextView textView5 = this.f30330b;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new H9.b(this, textView5));
            }
        } else {
            TextView textView6 = this.f30334g;
            if (textView6 != null || this.f30335h != null) {
                g(textView6, this.f30335h, false);
            }
        }
        if (fVar == null || TextUtils.isEmpty(null)) {
            return;
        }
        setContentDescription(null);
    }

    public final void g(TextView textView, ImageView imageView, boolean z10) {
        boolean z11;
        f fVar = this.f30329a;
        CharSequence charSequence = fVar != null ? fVar.f30323a : null;
        if (imageView != null) {
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (zIsEmpty) {
                z11 = false;
            } else {
                this.f30329a.getClass();
                z11 = true;
            }
            textView.setText(!zIsEmpty ? charSequence : null);
            textView.setVisibility(z11 ? 0 : 8);
            if (!zIsEmpty) {
                setVisibility(0);
            }
        } else {
            z11 = false;
        }
        if (z10 && imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            int iE = (z11 && imageView.getVisibility() == 0) ? (int) k.e(8, getContext()) : 0;
            if (this.k.f21363C) {
                if (iE != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(iE);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (iE != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iE;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        p000a.a.t0(this, zIsEmpty ? null : charSequence);
    }

    public int getContentHeight() {
        View[] viewArr = {this.f30330b, this.c, this.f30333f};
        int iMax = 0;
        int iMin = 0;
        boolean z10 = false;
        for (int i3 = 0; i3 < 3; i3++) {
            View view = viewArr[i3];
            if (view != null && view.getVisibility() == 0) {
                iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z10 = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.f30330b, this.c, this.f30333f};
        int iMax = 0;
        int iMin = 0;
        boolean z10 = false;
        for (int i3 = 0; i3 < 3; i3++) {
            View view = viewArr[i3];
            if (view != null && view.getVisibility() == 0) {
                iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                z10 = true;
            }
        }
        return iMax - iMin;
    }

    public f getTab() {
        return this.f30329a;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        I4.a aVar = this.f30332e;
        if (aVar != null && aVar.isVisible()) {
            accessibilityNodeInfo.setContentDescription(this.f30332e.c());
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) h.a(0, 1, this.f30329a.f30324b, 1, isSelected()).f38329a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) o0.d.f36211g.f36224a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.ugreen.iot.R.string.item_view_role_description));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        int size = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i3);
        TabLayout tabLayout = this.k;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i3 = View.MeasureSpec.makeMeasureSpec(tabLayout.f21390t, Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i10);
        if (this.f30330b != null) {
            float f10 = tabLayout.f21387q;
            int i11 = this.j;
            ImageView imageView = this.c;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.f30330b;
                if (textView != null && textView.getLineCount() > 1) {
                    f10 = tabLayout.f21388r;
                }
            } else {
                i11 = 1;
            }
            float textSize = this.f30330b.getTextSize();
            int lineCount = this.f30330b.getLineCount();
            int maxLines = this.f30330b.getMaxLines();
            if (f10 != textSize || (maxLines >= 0 && i11 != maxLines)) {
                if (tabLayout.f21362B == 1 && f10 > textSize && lineCount == 1) {
                    Layout layout = this.f30330b.getLayout();
                    if (layout == null) {
                        return;
                    }
                    if ((f10 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                        return;
                    }
                }
                this.f30330b.setTextSize(0, f10);
                this.f30330b.setMaxLines(i11);
                super.onMeasure(i3, i10);
            }
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.f30329a == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        this.f30329a.a();
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        isSelected();
        super.setSelected(z10);
        TextView textView = this.f30330b;
        if (textView != null) {
            textView.setSelected(z10);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setSelected(z10);
        }
        View view = this.f30333f;
        if (view != null) {
            view.setSelected(z10);
        }
    }

    public void setTab(f fVar) {
        if (fVar != this.f30329a) {
            this.f30329a = fVar;
            d();
        }
    }
}
