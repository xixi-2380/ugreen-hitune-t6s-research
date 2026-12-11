package androidx.appcompat.widget;

import B4.C0165e;
import C4.C0171f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.InterfaceC0889o;
import androidx.core.view.InterfaceC0897u;
import com.ugreen.iot.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0889o {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f7728A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f7729B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f7730C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ArrayList f7731D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ArrayList f7732E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int[] f7733F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final androidx.core.view.r f7734G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ArrayList f7735H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public q1 f7736I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final C0165e f7737J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public u1 f7738K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C0338m f7739L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public o1 f7740M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0171f f7741N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public com.ugreen.unisdk.h6magic.custom.ota.e f7742O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f7743P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public OnBackInvokedCallback f7744Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public OnBackInvokedDispatcher f7745R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f7746S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final B4.z f7747T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f7748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AppCompatTextView f7749b;
    public AppCompatTextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0361y f7750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatImageView f7751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f7752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f7753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0361y f7754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f7755i;
    public Context j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7756l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7757m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f7758n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f7759o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7760p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7761q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7762r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7763s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public P0 f7764t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7765u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7766v;
    public final int w;
    public CharSequence x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f7767y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f7768z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i3 = 0; i3 < menu.size(); i3++) {
            arrayList.add(menu.getItem(i3));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new p154m.i(getContext());
    }

    public static p1 h() {
        return new p1(-2);
    }

    public static p1 i(ViewGroup.LayoutParams layoutParams) {
        boolean z10 = layoutParams instanceof p1;
        if (z10) {
            p1 p1Var = (p1) layoutParams;
            p1 p1Var2 = new p1(p1Var);
            p1Var2.f7926b = 0;
            p1Var2.f7926b = p1Var.f7926b;
            return p1Var2;
        }
        if (z10) {
            p1 p1Var3 = new p1((p1) layoutParams);
            p1Var3.f7926b = 0;
            return p1Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            p1 p1Var4 = new p1(layoutParams);
            p1Var4.f7926b = 0;
            return p1Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        p1 p1Var5 = new p1(marginLayoutParams);
        p1Var5.f7926b = 0;
        ((ViewGroup.MarginLayoutParams) p1Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) p1Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) p1Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) p1Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return p1Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i3, ArrayList arrayList) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection());
        arrayList.clear();
        if (!z10) {
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                p1 p1Var = (p1) childAt.getLayoutParams();
                if (p1Var.f7926b == 0 && u(childAt)) {
                    int i11 = p1Var.f7925a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i11, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            p1 p1Var2 = (p1) childAt2.getLayoutParams();
            if (p1Var2.f7926b == 0 && u(childAt2)) {
                int i13 = p1Var2.f7925a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i13, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    @Override // androidx.core.view.InterfaceC0889o
    public final void addMenuProvider(InterfaceC0897u interfaceC0897u) {
        androidx.core.view.r rVar = this.f7734G;
        rVar.f12784b.add(interfaceC0897u);
        rVar.f12783a.run();
    }

    public final void b(View view, boolean z10) {
        p1 p1VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            p1VarI = h();
        } else {
            p1VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (p1) layoutParams;
        }
        p1VarI.f7926b = 1;
        if (!z10 || this.f7755i == null) {
            addView(view, p1VarI);
        } else {
            view.setLayoutParams(p1VarI);
            this.f7732E.add(view);
        }
    }

    public final void c() {
        if (this.f7754h == null) {
            C0361y c0361y = new C0361y(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f7754h = c0361y;
            c0361y.setImageDrawable(this.f7752f);
            this.f7754h.setContentDescription(this.f7753g);
            p1 p1VarH = h();
            p1VarH.f7925a = (this.f7758n & 112) | 8388611;
            p1VarH.f7926b = 2;
            this.f7754h.setLayoutParams(p1VarH);
            this.f7754h.setOnClickListener(new A4.m(this, 6));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof p1);
    }

    public final void d() {
        if (this.f7764t == null) {
            P0 p3 = new P0();
            p3.f7703a = 0;
            p3.f7704b = 0;
            p3.c = Integer.MIN_VALUE;
            p3.f7705d = Integer.MIN_VALUE;
            p3.f7706e = 0;
            p3.f7707f = 0;
            p3.f7708g = false;
            p3.f7709h = false;
            this.f7764t = p3;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f7748a;
        if (actionMenuView.f7593p == null) {
            p167n.j jVar = (p167n.j) actionMenuView.getMenu();
            if (this.f7740M == null) {
                this.f7740M = new o1(this);
            }
            this.f7748a.setExpandedActionViewsExclusive(true);
            jVar.b(this.f7740M, this.j);
            w();
        }
    }

    public final void f() {
        if (this.f7748a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f7748a = actionMenuView;
            actionMenuView.setPopupTheme(this.k);
            this.f7748a.setOnMenuItemClickListener(this.f7737J);
            ActionMenuView actionMenuView2 = this.f7748a;
            C0171f c0171f = this.f7741N;
            G1.b bVar = new G1.b(this, 16);
            actionMenuView2.f7598u = c0171f;
            actionMenuView2.f7599v = bVar;
            p1 p1VarH = h();
            p1VarH.f7925a = (this.f7758n & 112) | 8388613;
            this.f7748a.setLayoutParams(p1VarH);
            b(this.f7748a, false);
        }
    }

    public final void g() {
        if (this.f7750d == null) {
            this.f7750d = new C0361y(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            p1 p1VarH = h();
            p1VarH.f7925a = (this.f7758n & 112) | 8388611;
            this.f7750d.setLayoutParams(p1VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C0361y c0361y = this.f7754h;
        if (c0361y != null) {
            return c0361y.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C0361y c0361y = this.f7754h;
        if (c0361y != null) {
            return c0361y.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        P0 p3 = this.f7764t;
        if (p3 != null) {
            return p3.f7708g ? p3.f7703a : p3.f7704b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i3 = this.f7766v;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        P0 p3 = this.f7764t;
        if (p3 != null) {
            return p3.f7703a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        P0 p3 = this.f7764t;
        if (p3 != null) {
            return p3.f7704b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        P0 p3 = this.f7764t;
        if (p3 != null) {
            return p3.f7708g ? p3.f7704b : p3.f7703a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i3 = this.f7765u;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        p167n.j jVar;
        ActionMenuView actionMenuView = this.f7748a;
        return (actionMenuView == null || (jVar = actionMenuView.f7593p) == null || !jVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f7766v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f7765u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f7751e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f7751e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f7748a.getMenu();
    }

    public View getNavButtonView() {
        return this.f7750d;
    }

    public CharSequence getNavigationContentDescription() {
        C0361y c0361y = this.f7750d;
        if (c0361y != null) {
            return c0361y.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C0361y c0361y = this.f7750d;
        if (c0361y != null) {
            return c0361y.getDrawable();
        }
        return null;
    }

    public C0338m getOuterActionMenuPresenter() {
        return this.f7739L;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f7748a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.j;
    }

    public int getPopupTheme() {
        return this.k;
    }

    public CharSequence getSubtitle() {
        return this.f7767y;
    }

    public final TextView getSubtitleTextView() {
        return this.c;
    }

    public CharSequence getTitle() {
        return this.x;
    }

    public int getTitleMarginBottom() {
        return this.f7763s;
    }

    public int getTitleMarginEnd() {
        return this.f7761q;
    }

    public int getTitleMarginStart() {
        return this.f7760p;
    }

    public int getTitleMarginTop() {
        return this.f7762r;
    }

    public final TextView getTitleTextView() {
        return this.f7749b;
    }

    public InterfaceC0337l0 getWrapper() {
        if (this.f7738K == null) {
            this.f7738K = new u1(this, true);
        }
        return this.f7738K;
    }

    public final int j(int i3, View view) {
        p1 p1Var = (p1) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = i3 > 0 ? (measuredHeight - i3) / 2 : 0;
        int i11 = p1Var.f7925a & 112;
        if (i11 != 16 && i11 != 48 && i11 != 80) {
            i11 = this.w & 112;
        }
        if (i11 == 48) {
            return getPaddingTop() - i10;
        }
        if (i11 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) p1Var).bottomMargin) - i10;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) p1Var).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) p1Var).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    public void m(int i3) {
        getMenuInflater().inflate(i3, getMenu());
    }

    public final void n() {
        Iterator it = this.f7735H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = this.f7734G.f12784b.iterator();
        while (it2.hasNext()) {
            ((androidx.fragment.app.Z) ((InterfaceC0897u) it2.next())).f12957a.k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f7735H = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.f7732E.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f7747T);
        w();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f7730C = false;
        }
        if (!this.f7730C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f7730C = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f7730C = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027d  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c7 A[LOOP:2: B:108:0x02c5->B:109:0x02c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x030f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x031a A[LOOP:3: B:117:0x0318->B:118:0x031a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0210  */
    /* JADX WARN: Code duplicated, block: B:88:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x027a  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int iQ;
        int iR;
        int iMax;
        int iMin;
        boolean zU;
        boolean zU2;
        int measuredHeight;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        p1 p1Var;
        p1 p1Var2;
        int i13;
        boolean z11;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iMax2;
        int i22;
        int i23;
        int i24;
        int i25;
        ArrayList arrayList;
        int size;
        int iQ2;
        int i26;
        int size2;
        int i27;
        int i28;
        int size3;
        int i29;
        int i30;
        int measuredWidth;
        int i31;
        int i32;
        int i33;
        int size4;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i34 = width - paddingRight;
        int[] iArr = this.f7733F;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i12 - i10) : 0;
        if (u(this.f7750d)) {
            if (z12) {
                iR = r(this.f7750d, i34, iMin2, iArr);
                iQ = paddingLeft;
            } else {
                iQ = q(this.f7750d, paddingLeft, iMin2, iArr);
            }
            if (u(this.f7754h)) {
                if (z12) {
                    iR = r(this.f7754h, iR, iMin2, iArr);
                } else {
                    iQ = q(this.f7754h, iQ, iMin2, iArr);
                }
            }
            if (u(this.f7748a)) {
                if (z12) {
                    iQ = q(this.f7748a, iQ, iMin2, iArr);
                } else {
                    iR = r(this.f7748a, iR, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
            iArr[1] = Math.max(0, currentContentInsetRight - (i34 - iR));
            iMax = Math.max(iQ, currentContentInsetLeft);
            iMin = Math.min(iR, i34 - currentContentInsetRight);
            if (u(this.f7755i)) {
                if (z12) {
                    iMin = r(this.f7755i, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.f7755i, iMax, iMin2, iArr);
                }
            }
            if (u(this.f7751e)) {
                if (z12) {
                    iMin = r(this.f7751e, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.f7751e, iMax, iMin2, iArr);
                }
            }
            zU = u(this.f7749b);
            zU2 = u(this.c);
            if (zU) {
                p1 p1Var3 = (p1) this.f7749b.getLayoutParams();
                measuredHeight = this.f7749b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) p1Var3).topMargin + ((ViewGroup.MarginLayoutParams) p1Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zU2) {
                p1 p1Var4 = (p1) this.c.getLayoutParams();
                measuredHeight = this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) p1Var4).topMargin + ((ViewGroup.MarginLayoutParams) p1Var4).bottomMargin + measuredHeight;
            }
            if (zU || zU2) {
                if (zU) {
                    appCompatTextView = this.f7749b;
                } else {
                    appCompatTextView = this.c;
                }
                if (zU2) {
                    appCompatTextView2 = this.c;
                } else {
                    appCompatTextView2 = this.f7749b;
                }
                p1Var = (p1) appCompatTextView.getLayoutParams();
                p1Var2 = (p1) appCompatTextView2.getLayoutParams();
                i13 = measuredHeight;
                z11 = (!zU && this.f7749b.getMeasuredWidth() > 0) || (zU2 && this.c.getMeasuredWidth() > 0);
                i14 = this.w & 112;
                i15 = iMax;
                if (i14 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) p1Var).topMargin + this.f7762r;
                } else if (i14 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
                    i22 = ((ViewGroup.MarginLayoutParams) p1Var).topMargin + this.f7762r;
                    if (iMax2 < i22) {
                        iMax2 = i22;
                    } else {
                        i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                        i24 = ((ViewGroup.MarginLayoutParams) p1Var).bottomMargin;
                        i25 = this.f7763s;
                        if (i23 < i24 + i25) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) p1Var2).bottomMargin + i25) - i23));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) p1Var2).bottomMargin) - this.f7763s) - i13;
                }
                if (z12) {
                    if (z11) {
                        i19 = this.f7760p;
                    } else {
                        i19 = 0;
                    }
                    int i35 = i19 - iArr[1];
                    iMin -= Math.max(0, i35);
                    iArr[1] = Math.max(0, -i35);
                    if (zU) {
                        p1 p1Var5 = (p1) this.f7749b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f7749b.getMeasuredWidth();
                        int measuredHeight2 = this.f7749b.getMeasuredHeight() + paddingTop;
                        this.f7749b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i20 = measuredWidth2 - this.f7761q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) p1Var5).bottomMargin;
                    } else {
                        i20 = iMin;
                    }
                    if (zU2) {
                        int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((p1) this.c.getLayoutParams())).topMargin;
                        this.c.layout(iMin - this.c.getMeasuredWidth(), i36, iMin, this.c.getMeasuredHeight() + i36);
                        i21 = iMin - this.f7761q;
                    } else {
                        i21 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i20, i21);
                    }
                    iMax = i15;
                } else {
                    if (z11) {
                        i16 = this.f7760p;
                    } else {
                        i16 = 0;
                    }
                    int i37 = i16 - iArr[0];
                    iMax = Math.max(0, i37) + i15;
                    iArr[0] = Math.max(0, -i37);
                    if (zU) {
                        p1 p1Var6 = (p1) this.f7749b.getLayoutParams();
                        int measuredWidth3 = this.f7749b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f7749b.getMeasuredHeight() + paddingTop;
                        this.f7749b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i17 = measuredWidth3 + this.f7761q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) p1Var6).bottomMargin;
                    } else {
                        i17 = iMax;
                    }
                    if (zU2) {
                        int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((p1) this.c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.c.getMeasuredWidth() + iMax;
                        this.c.layout(iMax, i38, measuredWidth4, this.c.getMeasuredHeight() + i38);
                        i18 = measuredWidth4 + this.f7761q;
                    } else {
                        i18 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i17, i18);
                    }
                }
            }
            arrayList = this.f7731D;
            a(3, arrayList);
            size = arrayList.size();
            iQ2 = iMax;
            for (i26 = 0; i26 < size; i26++) {
                iQ2 = q((View) arrayList.get(i26), iQ2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i27 = 0; i27 < size2; i27++) {
                iMin = r((View) arrayList.get(i27), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i39 = iArr[0];
            i28 = iArr[1];
            size3 = arrayList.size();
            i29 = i39;
            i30 = 0;
            measuredWidth = 0;
            while (i30 < size3) {
                View view = (View) arrayList.get(i30);
                p1 p1Var7 = (p1) view.getLayoutParams();
                int i40 = i28;
                int i41 = ((ViewGroup.MarginLayoutParams) p1Var7).leftMargin - i29;
                int i42 = ((ViewGroup.MarginLayoutParams) p1Var7).rightMargin - i40;
                int iMax3 = Math.max(0, i41);
                int iMax4 = Math.max(0, i42);
                int iMax5 = Math.max(0, -i41);
                int iMax6 = Math.max(0, -i42);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i30++;
                i29 = iMax5;
                i28 = iMax6;
            }
            i32 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i33 = measuredWidth + i32;
            if (i32 >= iQ2) {
                if (i33 > iMin) {
                    iQ2 = i32 - (i33 - iMin);
                } else {
                    iQ2 = i32;
                }
            }
            size4 = arrayList.size();
            for (i31 = 0; i31 < size4; i31++) {
                iQ2 = q((View) arrayList.get(i31), iQ2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iQ = paddingLeft;
        iR = i34;
        if (u(this.f7754h)) {
            if (z12) {
                iR = r(this.f7754h, iR, iMin2, iArr);
            } else {
                iQ = q(this.f7754h, iQ, iMin2, iArr);
            }
        }
        if (u(this.f7748a)) {
            if (z12) {
                iQ = q(this.f7748a, iQ, iMin2, iArr);
            } else {
                iR = r(this.f7748a, iR, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i34 - iR));
        iMax = Math.max(iQ, currentContentInsetLeft2);
        iMin = Math.min(iR, i34 - currentContentInsetRight2);
        if (u(this.f7755i)) {
            if (z12) {
                iMin = r(this.f7755i, iMin, iMin2, iArr);
            } else {
                iMax = q(this.f7755i, iMax, iMin2, iArr);
            }
        }
        if (u(this.f7751e)) {
            if (z12) {
                iMin = r(this.f7751e, iMin, iMin2, iArr);
            } else {
                iMax = q(this.f7751e, iMax, iMin2, iArr);
            }
        }
        zU = u(this.f7749b);
        zU2 = u(this.c);
        if (zU) {
            p1 p1Var8 = (p1) this.f7749b.getLayoutParams();
            measuredHeight = this.f7749b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) p1Var8).topMargin + ((ViewGroup.MarginLayoutParams) p1Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zU2) {
            p1 p1Var9 = (p1) this.c.getLayoutParams();
            measuredHeight = this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) p1Var9).topMargin + ((ViewGroup.MarginLayoutParams) p1Var9).bottomMargin + measuredHeight;
        }
        if (zU) {
            if (zU) {
                appCompatTextView = this.f7749b;
            } else {
                appCompatTextView = this.c;
            }
            if (zU2) {
                appCompatTextView2 = this.c;
            } else {
                appCompatTextView2 = this.f7749b;
            }
            p1Var = (p1) appCompatTextView.getLayoutParams();
            p1Var2 = (p1) appCompatTextView2.getLayoutParams();
            i13 = measuredHeight;
            if (zU) {
            }
            i14 = this.w & 112;
            i15 = iMax;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) p1Var).topMargin + this.f7762r;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) p1Var).topMargin + this.f7762r;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) p1Var).bottomMargin;
                    i25 = this.f7763s;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) p1Var2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) p1Var2).bottomMargin) - this.f7763s) - i13;
            }
            if (z12) {
                if (z11) {
                    i19 = this.f7760p;
                } else {
                    i19 = 0;
                }
                int i310 = i19 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zU) {
                    p1 p1Var10 = (p1) this.f7749b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f7749b.getMeasuredWidth();
                    int measuredHeight4 = this.f7749b.getMeasuredHeight() + paddingTop;
                    this.f7749b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i20 = measuredWidth5 - this.f7761q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) p1Var10).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zU2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((p1) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMin - this.c.getMeasuredWidth(), i311, iMin, this.c.getMeasuredHeight() + i311);
                    i21 = iMin - this.f7761q;
                } else {
                    i21 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i20, i21);
                }
                iMax = i15;
            } else {
                if (z11) {
                    i16 = this.f7760p;
                } else {
                    i16 = 0;
                }
                int i312 = i16 - iArr[0];
                iMax = Math.max(0, i312) + i15;
                iArr[0] = Math.max(0, -i312);
                if (zU) {
                    p1 p1Var11 = (p1) this.f7749b.getLayoutParams();
                    int measuredWidth6 = this.f7749b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f7749b.getMeasuredHeight() + paddingTop;
                    this.f7749b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i17 = measuredWidth6 + this.f7761q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) p1Var11).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zU2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((p1) this.c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.c.getMeasuredWidth() + iMax;
                    this.c.layout(iMax, i313, measuredWidth7, this.c.getMeasuredHeight() + i313);
                    i18 = measuredWidth7 + this.f7761q;
                } else {
                    i18 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i17, i18);
                }
            }
        } else {
            if (zU) {
                appCompatTextView = this.f7749b;
            } else {
                appCompatTextView = this.c;
            }
            if (zU2) {
                appCompatTextView2 = this.c;
            } else {
                appCompatTextView2 = this.f7749b;
            }
            p1Var = (p1) appCompatTextView.getLayoutParams();
            p1Var2 = (p1) appCompatTextView2.getLayoutParams();
            i13 = measuredHeight;
            if (zU) {
            }
            i14 = this.w & 112;
            i15 = iMax;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) p1Var).topMargin + this.f7762r;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) p1Var).topMargin + this.f7762r;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) p1Var).bottomMargin;
                    i25 = this.f7763s;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) p1Var2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) p1Var2).bottomMargin) - this.f7763s) - i13;
            }
            if (z12) {
                if (z11) {
                    i19 = this.f7760p;
                } else {
                    i19 = 0;
                }
                int i314 = i19 - iArr[1];
                iMin -= Math.max(0, i314);
                iArr[1] = Math.max(0, -i314);
                if (zU) {
                    p1 p1Var12 = (p1) this.f7749b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f7749b.getMeasuredWidth();
                    int measuredHeight6 = this.f7749b.getMeasuredHeight() + paddingTop;
                    this.f7749b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i20 = measuredWidth8 - this.f7761q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) p1Var12).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zU2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((p1) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMin - this.c.getMeasuredWidth(), i315, iMin, this.c.getMeasuredHeight() + i315);
                    i21 = iMin - this.f7761q;
                } else {
                    i21 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i20, i21);
                }
                iMax = i15;
            } else {
                if (z11) {
                    i16 = this.f7760p;
                } else {
                    i16 = 0;
                }
                int i316 = i16 - iArr[0];
                iMax = Math.max(0, i316) + i15;
                iArr[0] = Math.max(0, -i316);
                if (zU) {
                    p1 p1Var13 = (p1) this.f7749b.getLayoutParams();
                    int measuredWidth9 = this.f7749b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f7749b.getMeasuredHeight() + paddingTop;
                    this.f7749b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i17 = measuredWidth9 + this.f7761q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) p1Var13).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zU2) {
                    int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((p1) this.c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.c.getMeasuredWidth() + iMax;
                    this.c.layout(iMax, i317, measuredWidth10, this.c.getMeasuredHeight() + i317);
                    i18 = measuredWidth10 + this.f7761q;
                } else {
                    i18 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i17, i18);
                }
            }
        }
        arrayList = this.f7731D;
        a(3, arrayList);
        size = arrayList.size();
        iQ2 = iMax;
        while (i26 < size) {
            iQ2 = q((View) arrayList.get(i26), iQ2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i27 < size2) {
            iMin = r((View) arrayList.get(i27), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i318 = iArr[0];
        i28 = iArr[1];
        size3 = arrayList.size();
        i29 = i318;
        i30 = 0;
        measuredWidth = 0;
        while (i30 < size3) {
            View view2 = (View) arrayList.get(i30);
            p1 p1Var14 = (p1) view2.getLayoutParams();
            int i43 = i28;
            int i44 = ((ViewGroup.MarginLayoutParams) p1Var14).leftMargin - i29;
            int i45 = ((ViewGroup.MarginLayoutParams) p1Var14).rightMargin - i43;
            int iMax7 = Math.max(0, i44);
            int iMax8 = Math.max(0, i45);
            int iMax9 = Math.max(0, -i44);
            int iMax10 = Math.max(0, -i45);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i30++;
            i29 = iMax9;
            i28 = iMax10;
        }
        i32 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i33 = measuredWidth + i32;
        if (i32 >= iQ2) {
            if (i33 > iMin) {
                iQ2 = i32 - (i33 - iMin);
            } else {
                iQ2 = i32;
            }
        }
        size4 = arrayList.size();
        while (i31 < size4) {
            iQ2 = q((View) arrayList.get(i31), iQ2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        char c;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z10 = C1.f7615a;
        int i11 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (u(this.f7750d)) {
            t(this.f7750d, i3, 0, i10, this.f7759o);
            iK = k(this.f7750d) + this.f7750d.getMeasuredWidth();
            iMax = Math.max(0, l(this.f7750d) + this.f7750d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f7750d.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.f7754h)) {
            t(this.f7754h, i3, 0, i10, this.f7759o);
            iK = k(this.f7754h) + this.f7754h.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f7754h) + this.f7754h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f7754h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.f7733F;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (u(this.f7748a)) {
            t(this.f7748a, i3, iMax3, i10, this.f7759o);
            iK2 = k(this.f7748a) + this.f7748a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f7748a) + this.f7748a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f7748a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (u(this.f7755i)) {
            iMax5 += s(this.f7755i, i3, iMax5, i10, 0, iArr);
            iMax = Math.max(iMax, l(this.f7755i) + this.f7755i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f7755i.getMeasuredState());
        }
        if (u(this.f7751e)) {
            iMax5 += s(this.f7751e, i3, iMax5, i10, 0, iArr);
            iMax = Math.max(iMax, l(this.f7751e) + this.f7751e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f7751e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((p1) childAt.getLayoutParams()).f7926b == 0 && u(childAt)) {
                iMax5 += s(childAt, i3, iMax5, i10, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i13 = iMax5;
        int i14 = this.f7762r + this.f7763s;
        int i15 = this.f7760p + this.f7761q;
        if (u(this.f7749b)) {
            s(this.f7749b, i3, i13 + i15, i10, i14, iArr);
            int iK3 = k(this.f7749b) + this.f7749b.getMeasuredWidth();
            iL = l(this.f7749b) + this.f7749b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f7749b.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (u(this.c)) {
            iMax2 = Math.max(iMax2, s(this.c, i3, i13 + i15, i10, i14 + iL, iArr));
            iL += l(this.c) + this.c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.c.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i13 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i3, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16);
        if (!this.f7743P) {
            i11 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i11 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof r1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        r1 r1Var = (r1) parcelable;
        super.onRestoreInstanceState(r1Var.f37714a);
        ActionMenuView actionMenuView = this.f7748a;
        p167n.j jVar = actionMenuView != null ? actionMenuView.f7593p : null;
        int i3 = r1Var.c;
        if (i3 != 0 && this.f7740M != null && jVar != null && (menuItemFindItem = jVar.findItem(i3)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (r1Var.f7938d) {
            B4.z zVar = this.f7747T;
            removeCallbacks(zVar);
            post(zVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        d();
        P0 p3 = this.f7764t;
        boolean z10 = i3 == 1;
        if (z10 == p3.f7708g) {
            return;
        }
        p3.f7708g = z10;
        if (!p3.f7709h) {
            p3.f7703a = p3.f7706e;
            p3.f7704b = p3.f7707f;
            return;
        }
        if (z10) {
            int i10 = p3.f7705d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = p3.f7706e;
            }
            p3.f7703a = i10;
            int i11 = p3.c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = p3.f7707f;
            }
            p3.f7704b = i11;
            return;
        }
        int i12 = p3.c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = p3.f7706e;
        }
        p3.f7703a = i12;
        int i13 = p3.f7705d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = p3.f7707f;
        }
        p3.f7704b = i13;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        p167n.l lVar;
        r1 r1Var = new r1(super.onSaveInstanceState());
        o1 o1Var = this.f7740M;
        if (o1Var != null && (lVar = o1Var.f7924b) != null) {
            r1Var.c = lVar.f36052a;
        }
        r1Var.f7938d = p();
        return r1Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7729B = false;
        }
        if (!this.f7729B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f7729B = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f7729B = false;
        return true;
    }

    public final boolean p() {
        C0338m c0338m;
        ActionMenuView actionMenuView = this.f7748a;
        return (actionMenuView == null || (c0338m = actionMenuView.f7597t) == null || !c0338m.m()) ? false : true;
    }

    public final int q(View view, int i3, int i10, int[] iArr) {
        p1 p1Var = (p1) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) p1Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i11) + i3;
        iArr[0] = Math.max(0, -i11);
        int iJ = j(i10, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) p1Var).rightMargin + iMax;
    }

    public final int r(View view, int i3, int i10, int[] iArr) {
        p1 p1Var = (p1) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) p1Var).rightMargin - iArr[1];
        int iMax = i3 - Math.max(0, i11);
        iArr[1] = Math.max(0, -i11);
        int iJ = j(i10, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) p1Var).leftMargin);
    }

    @Override // androidx.core.view.InterfaceC0889o
    public final void removeMenuProvider(InterfaceC0897u interfaceC0897u) {
        this.f7734G.b(interfaceC0897u);
    }

    public final int s(View view, int i3, int i10, int i11, int i12, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = marginLayoutParams.leftMargin - iArr[0];
        int i14 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i13);
        iArr[0] = Math.max(0, -i13);
        iArr[1] = Math.max(0, -i14);
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + iMax + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f7746S != z10) {
            this.f7746S = z10;
            w();
        }
    }

    public void setCollapseContentDescription(int i3) {
        setCollapseContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setCollapseIcon(int i3) {
        setCollapseIcon(kotlin.reflect.full.a.v(i3, getContext()));
    }

    public void setCollapsible(boolean z10) {
        this.f7743P = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f7766v) {
            this.f7766v = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f7765u) {
            this.f7765u = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i3) {
        setLogo(kotlin.reflect.full.a.v(i3, getContext()));
    }

    public void setLogoDescription(int i3) {
        setLogoDescription(getContext().getText(i3));
    }

    public void setNavigationContentDescription(int i3) {
        setNavigationContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setNavigationIcon(int i3) {
        setNavigationIcon(kotlin.reflect.full.a.v(i3, getContext()));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f7750d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(q1 q1Var) {
        this.f7736I = q1Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f7748a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i3) {
        if (this.k != i3) {
            this.k = i3;
            if (i3 == 0) {
                this.j = getContext();
            } else {
                this.j = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setSubtitle(int i3) {
        setSubtitle(getContext().getText(i3));
    }

    public void setSubtitleTextColor(int i3) {
        setSubtitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setTitle(int i3) {
        setTitle(getContext().getText(i3));
    }

    public void setTitleMarginBottom(int i3) {
        this.f7763s = i3;
        requestLayout();
    }

    public void setTitleMarginEnd(int i3) {
        this.f7761q = i3;
        requestLayout();
    }

    public void setTitleMarginStart(int i3) {
        this.f7760p = i3;
        requestLayout();
    }

    public void setTitleMarginTop(int i3) {
        this.f7762r = i3;
        requestLayout();
    }

    public void setTitleTextColor(int i3) {
        setTitleTextColor(ColorStateList.valueOf(i3));
    }

    public final void t(View view, int i3, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i12 >= 0) {
            if (mode != 0) {
                i12 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i12);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, Pow2.MAX_POW2);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean v() {
        C0338m c0338m;
        ActionMenuView actionMenuView = this.f7748a;
        return (actionMenuView == null || (c0338m = actionMenuView.f7597t) == null || !c0338m.n()) ? false : true;
    }

    public final void w() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = n1.a(this);
            o1 o1Var = this.f7740M;
            boolean z10 = (o1Var == null || o1Var.f7924b == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.f7746S) ? false : true;
            if (z10 && this.f7745R == null) {
                if (this.f7744Q == null) {
                    this.f7744Q = n1.b(new m1(this, 0));
                }
                n1.c(onBackInvokedDispatcherA, this.f7744Q);
                this.f7745R = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f7745R) == null) {
                return;
            }
            n1.d(onBackInvokedDispatcher, this.f7744Q);
            this.f7745R = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.w = 8388627;
        this.f7731D = new ArrayList();
        this.f7732E = new ArrayList();
        this.f7733F = new int[2];
        this.f7734G = new androidx.core.view.r(new m1(this, 1));
        this.f7735H = new ArrayList();
        this.f7737J = new C0165e(this, 17);
        this.f7747T = new B4.z(this, 13);
        Context context2 = getContext();
        int[] iArr = p092h.a.f30710y;
        com.ugreen.unisdk.h6magic.jl.operate.c cVarT = com.ugreen.unisdk.h6magic.jl.operate.c.t(context2, attributeSet, iArr, R.attr.toolbarStyle);
        AbstractC0872f0.n(this, context, iArr, attributeSet, (TypedArray) cVarT.c, R.attr.toolbarStyle, 0);
        TypedArray typedArray = (TypedArray) cVarT.c;
        this.f7756l = typedArray.getResourceId(28, 0);
        this.f7757m = typedArray.getResourceId(19, 0);
        this.w = typedArray.getInteger(0, 8388627);
        this.f7758n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f7763s = dimensionPixelOffset;
        this.f7762r = dimensionPixelOffset;
        this.f7761q = dimensionPixelOffset;
        this.f7760p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f7760p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f7761q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f7762r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f7763s = dimensionPixelOffset5;
        }
        this.f7759o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        P0 p3 = this.f7764t;
        p3.f7709h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            p3.f7706e = dimensionPixelSize;
            p3.f7703a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            p3.f7707f = dimensionPixelSize2;
            p3.f7704b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            p3.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f7765u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f7766v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f7752f = cVarT.p(4);
        this.f7753g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableP = cVarT.p(16);
        if (drawableP != null) {
            setNavigationIcon(drawableP);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableP2 = cVarT.p(11);
        if (drawableP2 != null) {
            setLogo(drawableP2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(cVarT.o(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(cVarT.o(20));
        }
        if (typedArray.hasValue(14)) {
            m(typedArray.getResourceId(14, 0));
        }
        cVarT.v();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        p1 p1Var = new p1(context, attributeSet);
        p1Var.f7925a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p092h.a.f30692b);
        p1Var.f7925a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        p1Var.f7926b = 0;
        return p1Var;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C0361y c0361y = this.f7754h;
        if (c0361y != null) {
            c0361y.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f7754h.setImageDrawable(drawable);
        } else {
            C0361y c0361y = this.f7754h;
            if (c0361y != null) {
                c0361y.setImageDrawable(this.f7752f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f7751e == null) {
                this.f7751e = new AppCompatImageView(getContext(), null);
            }
            if (!o(this.f7751e)) {
                b(this.f7751e, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f7751e;
            if (appCompatImageView != null && o(appCompatImageView)) {
                removeView(this.f7751e);
                this.f7732E.remove(this.f7751e);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f7751e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f7751e == null) {
            this.f7751e = new AppCompatImageView(getContext(), null);
        }
        AppCompatImageView appCompatImageView = this.f7751e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        C0361y c0361y = this.f7750d;
        if (c0361y != null) {
            c0361y.setContentDescription(charSequence);
            p000a.a.t0(this.f7750d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.f7750d)) {
                b(this.f7750d, true);
            }
        } else {
            C0361y c0361y = this.f7750d;
            if (c0361y != null && o(c0361y)) {
                removeView(this.f7750d);
                this.f7732E.remove(this.f7750d);
            }
        }
        C0361y c0361y2 = this.f7750d;
        if (c0361y2 != null) {
            c0361y2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.c;
            if (appCompatTextView != null && o(appCompatTextView)) {
                removeView(this.c);
                this.f7732E.remove(this.c);
            }
        } else {
            if (this.c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                this.c = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f7757m;
                if (i3 != 0) {
                    this.c.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f7728A;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!o(this.c)) {
                b(this.c, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.f7767y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f7728A = colorStateList;
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f7749b;
            if (appCompatTextView != null && o(appCompatTextView)) {
                removeView(this.f7749b);
                this.f7732E.remove(this.f7749b);
            }
        } else {
            if (this.f7749b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                this.f7749b = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f7749b.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f7756l;
                if (i3 != 0) {
                    this.f7749b.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f7768z;
                if (colorStateList != null) {
                    this.f7749b.setTextColor(colorStateList);
                }
            }
            if (!o(this.f7749b)) {
                b(this.f7749b, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f7749b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f7768z = colorStateList;
        AppCompatTextView appCompatTextView = this.f7749b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }
}
