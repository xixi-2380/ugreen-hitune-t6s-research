package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.InterfaceC0900x;
import androidx.core.view.InterfaceC0901y;
import androidx.core.view.InterfaceC0902z;
import com.ugreen.iot.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0335k0, InterfaceC0902z, InterfaceC0900x, InterfaceC0901y {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f7566C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final androidx.core.view.L0 f7567D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Rect f7568E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final androidx.core.view.A f7569A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0324f f7570B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7572b;
    public ContentFrameLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f7573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0337l0 f7574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f7575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7578i;
    public boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f7580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f7581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f7582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f7583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.core.view.L0 f7584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.core.view.L0 f7585r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.core.view.L0 f7586s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.core.view.L0 f7587t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public InterfaceC0320d f7588u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OverScroller f7589v;
    public ViewPropertyAnimator w;
    public final J4.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RunnableC0317c f7590y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RunnableC0317c f7591z;

    static {
        androidx.core.view.B0 y0Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            y0Var = new androidx.core.view.A0();
        } else if (i3 >= 30) {
            y0Var = new androidx.core.view.z0();
        } else {
            y0Var = i3 >= 29 ? new androidx.core.view.y0() : new androidx.core.view.x0();
        }
        y0Var.g(p093h0.c.b(0, 1, 0, 1));
        f7567D = y0Var.b();
        f7568E = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7572b = 0;
        this.f7580m = new Rect();
        this.f7581n = new Rect();
        this.f7582o = new Rect();
        this.f7583p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        androidx.core.view.L0 l3 = androidx.core.view.L0.f12714b;
        this.f7584q = l3;
        this.f7585r = l3;
        this.f7586s = l3;
        this.f7587t = l3;
        this.x = new J4.a(this, 6);
        this.f7590y = new RunnableC0317c(this, 0);
        this.f7591z = new RunnableC0317c(this, 1);
        c(context);
        this.f7569A = new androidx.core.view.A();
        C0324f c0324f = new C0324f(context);
        c0324f.setWillNotDraw(true);
        this.f7570B = c0324f;
        addView(c0324f);
    }

    public static boolean a(View view, Rect rect, boolean z10) {
        boolean z11;
        C0322e c0322e = (C0322e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0322e).leftMargin;
        int i10 = rect.left;
        if (i3 != i10) {
            ((ViewGroup.MarginLayoutParams) c0322e).leftMargin = i10;
            z11 = true;
        } else {
            z11 = false;
        }
        int i11 = ((ViewGroup.MarginLayoutParams) c0322e).topMargin;
        int i12 = rect.top;
        if (i11 != i12) {
            ((ViewGroup.MarginLayoutParams) c0322e).topMargin = i12;
            z11 = true;
        }
        int i13 = ((ViewGroup.MarginLayoutParams) c0322e).rightMargin;
        int i14 = rect.right;
        if (i13 != i14) {
            ((ViewGroup.MarginLayoutParams) c0322e).rightMargin = i14;
            z11 = true;
        }
        if (z10) {
            int i15 = ((ViewGroup.MarginLayoutParams) c0322e).bottomMargin;
            int i16 = rect.bottom;
            if (i15 != i16) {
                ((ViewGroup.MarginLayoutParams) c0322e).bottomMargin = i16;
                return true;
            }
        }
        return z11;
    }

    public final void b() {
        removeCallbacks(this.f7590y);
        removeCallbacks(this.f7591z);
        ViewPropertyAnimator viewPropertyAnimator = this.w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f7566C);
        this.f7571a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f7575f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f7589v = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0322e;
    }

    public final void d(int i3) {
        e();
        if (i3 == 2) {
            ((u1) this.f7574e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i3 == 5) {
            ((u1) this.f7574e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i3 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f7575f != null) {
            if (this.f7573d.getVisibility() == 0) {
                translationY = (int) (this.f7573d.getTranslationY() + this.f7573d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f7575f.setBounds(0, translationY, getWidth(), this.f7575f.getIntrinsicHeight() + translationY);
            this.f7575f.draw(canvas);
        }
    }

    public final void e() {
        InterfaceC0337l0 wrapper;
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f7573d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC0337l0) {
                wrapper = (InterfaceC0337l0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f7574e = wrapper;
        }
    }

    public final void f(Menu menu, p167n.u uVar) {
        e();
        u1 u1Var = (u1) this.f7574e;
        Toolbar toolbar = u1Var.f7967a;
        if (u1Var.f7976m == null) {
            C0338m c0338m = new C0338m(toolbar.getContext());
            u1Var.f7976m = c0338m;
            c0338m.f7896i = R.id.action_menu_presenter;
        }
        C0338m c0338m2 = u1Var.f7976m;
        c0338m2.f7892e = uVar;
        p167n.j jVar = (p167n.j) menu;
        if (jVar == null && toolbar.f7748a == null) {
            return;
        }
        toolbar.f();
        p167n.j jVar2 = toolbar.f7748a.f7593p;
        if (jVar2 == jVar) {
            return;
        }
        if (jVar2 != null) {
            jVar2.r(toolbar.f7739L);
            jVar2.r(toolbar.f7740M);
        }
        if (toolbar.f7740M == null) {
            toolbar.f7740M = new o1(toolbar);
        }
        c0338m2.f7903r = true;
        if (jVar != null) {
            jVar.b(c0338m2, toolbar.j);
            jVar.b(toolbar.f7740M, toolbar.j);
        } else {
            c0338m2.h(toolbar.j, null);
            toolbar.f7740M.h(toolbar.j, null);
            c0338m2.g(true);
            toolbar.f7740M.g(true);
        }
        toolbar.f7748a.setPopupTheme(toolbar.k);
        toolbar.f7748a.setPresenter(c0338m2);
        toolbar.f7739L = c0338m2;
        toolbar.w();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0322e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0322e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f7573d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f7569A.a();
    }

    public CharSequence getTitle() {
        e();
        return ((u1) this.f7574e).f7967a.getTitle();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        e();
        androidx.core.view.L0 l0G = androidx.core.view.L0.g(this, windowInsets);
        boolean zA = a(this.f7573d, new Rect(l0G.b(), l0G.d(), l0G.c(), l0G.a()), false);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        Rect rect = this.f7580m;
        androidx.core.view.W.b(this, l0G, rect);
        int i3 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        androidx.core.view.I0 i13 = l0G.f12715a;
        androidx.core.view.L0 l0N = i13.n(i3, i10, i11, i12);
        this.f7584q = l0N;
        boolean z10 = true;
        if (!this.f7585r.equals(l0N)) {
            this.f7585r = this.f7584q;
            zA = true;
        }
        Rect rect2 = this.f7581n;
        if (rect2.equals(rect)) {
            z10 = zA;
        } else {
            rect2.set(rect);
        }
        if (z10) {
            requestLayout();
        }
        return i13.a().f12715a.c().f12715a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        androidx.core.view.U.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C0322e c0322e = (C0322e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = ((ViewGroup.MarginLayoutParams) c0322e).leftMargin + paddingLeft;
                int i15 = ((ViewGroup.MarginLayoutParams) c0322e).topMargin + paddingTop;
                childAt.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        int measuredHeight;
        androidx.core.view.L0 l3;
        int i11;
        androidx.core.view.B0 x0Var;
        e();
        measureChildWithMargins(this.f7573d, i3, 0, i10, 0);
        C0322e c0322e = (C0322e) this.f7573d.getLayoutParams();
        int iMax = Math.max(0, this.f7573d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0322e).leftMargin + ((ViewGroup.MarginLayoutParams) c0322e).rightMargin);
        int iMax2 = Math.max(0, this.f7573d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0322e).topMargin + ((ViewGroup.MarginLayoutParams) c0322e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f7573d.getMeasuredState());
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean z10 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z10) {
            measuredHeight = this.f7571a;
            if (this.f7577h && this.f7573d.getTabContainer() != null) {
                measuredHeight += this.f7571a;
            }
        } else {
            measuredHeight = this.f7573d.getVisibility() != 8 ? this.f7573d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f7580m;
        Rect rect2 = this.f7582o;
        rect2.set(rect);
        this.f7586s = this.f7584q;
        if (this.f7576g || z10) {
            p093h0.c cVarB = p093h0.c.b(this.f7586s.b(), this.f7586s.d() + measuredHeight, this.f7586s.c(), this.f7586s.a());
            l3 = this.f7586s;
            i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                x0Var = new androidx.core.view.A0(l3);
            } else if (i11 >= 30) {
                x0Var = new androidx.core.view.z0(l3);
            } else if (i11 >= 29) {
                x0Var = new androidx.core.view.y0(l3);
            } else {
                x0Var = new androidx.core.view.x0(l3);
            }
            x0Var.g(cVarB);
            this.f7586s = x0Var.b();
        } else {
            C0324f c0324f = this.f7570B;
            androidx.core.view.L0 l10 = f7567D;
            Rect rect3 = this.f7583p;
            androidx.core.view.W.b(c0324f, l10, rect3);
            if (rect3.equals(f7568E)) {
                p093h0.c cVarB2 = p093h0.c.b(this.f7586s.b(), this.f7586s.d() + measuredHeight, this.f7586s.c(), this.f7586s.a());
                l3 = this.f7586s;
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 34) {
                    x0Var = new androidx.core.view.A0(l3);
                } else if (i11 >= 30) {
                    x0Var = new androidx.core.view.z0(l3);
                } else if (i11 >= 29) {
                    x0Var = new androidx.core.view.y0(l3);
                } else {
                    x0Var = new androidx.core.view.x0(l3);
                }
                x0Var.g(cVarB2);
                this.f7586s = x0Var.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f7586s = this.f7586s.f12715a.n(0, measuredHeight, 0, 0);
            }
        }
        a(this.c, rect2, true);
        if (!this.f7587t.equals(this.f7586s)) {
            androidx.core.view.L0 l11 = this.f7586s;
            this.f7587t = l11;
            AbstractC0872f0.b(this.c, l11);
        }
        measureChildWithMargins(this.c, i3, 0, i10, 0);
        C0322e c0322e2 = (C0322e) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0322e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0322e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0322e2).topMargin + ((ViewGroup.MarginLayoutParams) c0322e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i3, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f7578i || !z10) {
            return false;
        }
        this.f7589v.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f7589v.getFinalY() > this.f7573d.getHeight()) {
            b();
            this.f7591z.run();
        } else {
            b();
            this.f7590y.run();
        }
        this.j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i10, int[] iArr) {
    }

    @Override // androidx.core.view.InterfaceC0901y
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13, int[] iArr) {
        onNestedScroll(view, i3, i10, i11, i12, i13);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedScrollAccepted(View view, View view2, int i3, int i10) {
        if (i10 == 0) {
            onNestedScrollAccepted(view, view2, i3);
        }
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final boolean onStartNestedScroll(View view, View view2, int i3, int i10) {
        return i10 == 0 && onStartNestedScroll(view, view2, i3);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onStopNestedScroll(View view, int i3) {
        if (i3 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i3) {
        super.onWindowSystemUiVisibilityChanged(i3);
        e();
        int i10 = this.f7579l ^ i3;
        this.f7579l = i3;
        boolean z10 = (i3 & 4) == 0;
        boolean z11 = (i3 & 256) != 0;
        InterfaceC0320d interfaceC0320d = this.f7588u;
        if (interfaceC0320d != null) {
            p107i.M m2 = (p107i.M) interfaceC0320d;
            m2.f30901o = !z11;
            if (z10 || !z11) {
                if (m2.f30902p) {
                    m2.f30902p = false;
                    m2.w(true);
                }
            } else if (!m2.f30902p) {
                m2.f30902p = true;
                m2.w(true);
            }
        }
        if ((i10 & 256) == 0 || this.f7588u == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        androidx.core.view.U.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        this.f7572b = i3;
        InterfaceC0320d interfaceC0320d = this.f7588u;
        if (interfaceC0320d != null) {
            ((p107i.M) interfaceC0320d).f30900n = i3;
        }
    }

    public void setActionBarHideOffset(int i3) {
        b();
        this.f7573d.setTranslationY(-Math.max(0, Math.min(i3, this.f7573d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0320d interfaceC0320d) {
        this.f7588u = interfaceC0320d;
        if (getWindowToken() != null) {
            ((p107i.M) this.f7588u).f30900n = this.f7572b;
            int i3 = this.f7579l;
            if (i3 != 0) {
                onWindowSystemUiVisibilityChanged(i3);
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                androidx.core.view.U.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f7577h = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f7578i) {
            this.f7578i = z10;
            if (z10) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i3) {
        e();
        u1 u1Var = (u1) this.f7574e;
        u1Var.f7969d = i3 != 0 ? kotlin.reflect.full.a.v(i3, u1Var.f7967a.getContext()) : null;
        u1Var.c();
    }

    public void setLogo(int i3) {
        e();
        u1 u1Var = (u1) this.f7574e;
        u1Var.f7970e = i3 != 0 ? kotlin.reflect.full.a.v(i3, u1Var.f7967a.getContext()) : null;
        u1Var.c();
    }

    public void setOverlayMode(boolean z10) {
        this.f7576g = z10;
    }

    @Override // androidx.appcompat.widget.InterfaceC0335k0
    public void setWindowCallback(Window.Callback callback) {
        e();
        ((u1) this.f7574e).k = callback;
    }

    @Override // androidx.appcompat.widget.InterfaceC0335k0
    public void setWindowTitle(CharSequence charSequence) {
        e();
        u1 u1Var = (u1) this.f7574e;
        if (u1Var.f7972g) {
            return;
        }
        Toolbar toolbar = u1Var.f7967a;
        u1Var.f7973h = charSequence;
        if ((u1Var.f7968b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (u1Var.f7972g) {
                AbstractC0872f0.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedPreScroll(View view, int i3, int i10, int[] iArr, int i11) {
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            onNestedScroll(view, i3, i10, i11, i12);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        p107i.M m2;
        p154m.j jVar;
        this.f7569A.f12685a = i3;
        this.k = getActionBarHideOffset();
        b();
        InterfaceC0320d interfaceC0320d = this.f7588u;
        if (interfaceC0320d == null || (jVar = (m2 = (p107i.M) interfaceC0320d).f30905s) == null) {
            return;
        }
        jVar.a();
        m2.f30905s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        if ((i3 & 2) == 0 || this.f7573d.getVisibility() != 0) {
            return false;
        }
        return this.f7578i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f7578i || this.j) {
            return;
        }
        if (this.k <= this.f7573d.getHeight()) {
            b();
            postDelayed(this.f7590y, 600L);
        } else {
            b();
            postDelayed(this.f7591z, 600L);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0322e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12) {
        int i13 = this.k + i10;
        this.k = i13;
        setActionBarHideOffset(i13);
    }

    public void setIcon(Drawable drawable) {
        e();
        u1 u1Var = (u1) this.f7574e;
        u1Var.f7969d = drawable;
        u1Var.c();
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i3) {
    }
}
