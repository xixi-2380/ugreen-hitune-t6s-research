package com.swmansion.rnscreens;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.p1;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.text.ReactTypefaceUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import p107i.AbstractActivityC1757j;
import p107i.AbstractC1748a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends AbstractC1385d implements ReactPointerEventsView {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final /* synthetic */ int f26085B = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f26086A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J7.f f26087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f26088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1384c f26089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26090i;
    public boolean j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f26092m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f26093n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f26094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26095p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Integer f26096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f26097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26098s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f26099t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f26100u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f26101v;
    public boolean w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f26102y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final J7.b f26103z;

    public K(ThemedReactContext context) {
        kotlin.jvm.internal.h.g(context, "context");
        J7.f fVar = new J7.f(2);
        super(context);
        this.f26087f = fVar;
        this.f26088g = new ArrayList(3);
        this.f26103z = new J7.b(this, 4);
        setVisibility(8);
        C1384c c1384c = new C1384c(context, this);
        this.f26089h = c1384c;
        this.x = c1384c.getContentInsetStart();
        this.f26102y = c1384c.getContentInsetStartWithNavigation();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            c1384c.setBackgroundColor(typedValue.data);
        }
        c1384c.setClipChildren(false);
    }

    public static void a(K k) {
        H screenFragment = k.getScreenFragment();
        if (screenFragment != null) {
            D screenStack = k.getScreenStack();
            if (screenStack == null || !kotlin.jvm.internal.h.b(screenStack.getRootScreen(), screenFragment.n())) {
                if (screenFragment.n().getNativeBackButtonDismissalEnabled()) {
                    screenFragment.r();
                    return;
                } else {
                    screenFragment.i();
                    return;
                }
            }
            androidx.fragment.app.H parentFragment = screenFragment.getParentFragment();
            if (parentFragment instanceof H) {
                H h10 = (H) parentFragment;
                if (h10.n().getNativeBackButtonDismissalEnabled()) {
                    h10.r();
                } else {
                    h10.i();
                }
            }
        }
    }

    private final C1395n getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof C1395n) {
            return (C1395n) parent;
        }
        return null;
    }

    private final D getScreenStack() {
        C1395n screen = getScreen();
        C1396o container = screen != null ? screen.getContainer() : null;
        if (container instanceof D) {
            return (D) container;
        }
        return null;
    }

    public final void b() {
        C1395n screen;
        if (getParent() == null || this.f26099t || (screen = getScreen()) == null || screen.f26185p) {
            return;
        }
        c();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c() {
        Drawable navigationIcon;
        boolean z10;
        boolean z11;
        H screenFragment;
        H screenFragment2;
        Toolbar toolbar;
        ReactContext reactContextP;
        D screenStack = getScreenStack();
        boolean z12 = screenStack == null || kotlin.jvm.internal.h.b(screenStack.getTopScreen(), getParent());
        if (this.w && z12 && !this.f26099t) {
            H screenFragment3 = getScreenFragment();
            AbstractActivityC1757j abstractActivityC1757j = (AbstractActivityC1757j) (screenFragment3 != null ? screenFragment3.getActivity() : null);
            if (abstractActivityC1757j == null) {
                return;
            }
            String str = this.f26093n;
            C1384c c1384c = this.f26089h;
            if (str != null) {
                if (str.equals("rtl")) {
                    c1384c.setLayoutDirection(1);
                } else if (kotlin.jvm.internal.h.b(this.f26093n, "ltr")) {
                    c1384c.setLayoutDirection(0);
                }
            }
            C1395n screen = getScreen();
            if (screen != null) {
                if (getContext() instanceof ReactContext) {
                    Context context = getContext();
                    kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    reactContextP = (ReactContext) context;
                } else {
                    InterfaceC1405y fragmentWrapper = screen.getFragmentWrapper();
                    reactContextP = fragmentWrapper != null ? ((ScreenFragment) fragmentWrapper).p() : null;
                }
                com.bumptech.glide.d.d0(screen, abstractActivityC1757j, reactContextP);
            }
            if (this.f26090i) {
                if (c1384c.getParent() == null || (screenFragment2 = getScreenFragment()) == null) {
                    return;
                }
                AppBarLayout appBarLayout = screenFragment2.f26076i;
                if (appBarLayout != null && (toolbar = screenFragment2.j) != null && toolbar.getParent() == appBarLayout) {
                    appBarLayout.removeView(toolbar);
                }
                screenFragment2.j = null;
                return;
            }
            if (c1384c.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                AppBarLayout appBarLayout2 = screenFragment.f26076i;
                if (appBarLayout2 != null) {
                    appBarLayout2.addView(c1384c);
                }
                H4.d dVar = new H4.d();
                dVar.f2424a = 0;
                c1384c.setLayoutParams(dVar);
                screenFragment.j = c1384c;
            }
            abstractActivityC1757j.setSupportActionBar(c1384c);
            AbstractC1748a supportActionBar = abstractActivityC1757j.getSupportActionBar();
            if (supportActionBar == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            H screenFragment4 = getScreenFragment();
            supportActionBar.m((screenFragment4 == null || !screenFragment4.q() || this.f26097r) ? false : true);
            supportActionBar.q(this.k);
            if (TextUtils.isEmpty(this.k)) {
                this.f26086A = true;
            }
            K k = c1384c.f26136U;
            c1384c.setContentInsetStartWithNavigation(k.getPreferredContentInsetStartWithNavigation());
            int preferredContentInsetStart = k.getPreferredContentInsetStart();
            int preferredContentInsetEnd = k.getPreferredContentInsetEnd();
            c1384c.d();
            c1384c.f7764t.a(preferredContentInsetStart, preferredContentInsetEnd);
            c1384c.setNavigationOnClickListener(this.f26103z);
            H screenFragment5 = getScreenFragment();
            if (screenFragment5 != null && screenFragment5.k != (z11 = this.f26098s)) {
                AppBarLayout appBarLayout3 = screenFragment5.f26076i;
                if (appBarLayout3 != null) {
                    appBarLayout3.setElevation(z11 ? 0.0f : PixelUtil.toPixelFromDIP(4.0f));
                }
                AppBarLayout appBarLayout4 = screenFragment5.f26076i;
                if (appBarLayout4 != null) {
                    appBarLayout4.setStateListAnimator(null);
                }
                screenFragment5.k = z11;
            }
            H screenFragment6 = getScreenFragment();
            if (screenFragment6 != null && screenFragment6.f26077l != (z10 = this.j)) {
                ViewGroup.LayoutParams layoutParams = screenFragment6.n().getLayoutParams();
                kotlin.jvm.internal.h.e(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                ((p026c0.e) layoutParams).b(z10 ? null : new AppBarLayout.ScrollingViewBehavior());
                screenFragment6.f26077l = z10;
            }
            TextView textViewP = com.bumptech.glide.c.p(c1384c);
            int i3 = this.f26091l;
            if (i3 != 0) {
                c1384c.setTitleTextColor(i3);
            }
            if (textViewP != null) {
                String str2 = this.f26092m;
                if (str2 != null || this.f26095p > 0) {
                    int i10 = this.f26095p;
                    AssetManager assets = getContext().getAssets();
                    kotlin.jvm.internal.h.f(assets, "getAssets(...)");
                    textViewP.setTypeface(ReactTypefaceUtils.applyStyles(null, 0, i10, str2, assets));
                }
                float f10 = this.f26094o;
                if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    textViewP.setTextSize(f10);
                }
            }
            Integer num = this.f26096q;
            if (num != null) {
                c1384c.setBackgroundColor(num.intValue());
            }
            if (this.f26101v != 0 && (navigationIcon = c1384c.getNavigationIcon()) != null) {
                navigationIcon.setColorFilter(new PorterDuffColorFilter(this.f26101v, PorterDuff.Mode.SRC_ATOP));
            }
            for (int childCount = c1384c.getChildCount() - 1; -1 < childCount; childCount--) {
                if (c1384c.getChildAt(childCount) instanceof N) {
                    c1384c.removeViewAt(childCount);
                }
            }
            ArrayList arrayList = this.f26088g;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = arrayList.get(i11);
                kotlin.jvm.internal.h.f(obj, "get(...)");
                N n6 = (N) obj;
                ScreenStackHeaderSubview$Type type = n6.getType();
                if (type == ScreenStackHeaderSubview$Type.BACK) {
                    View childAt = n6.getChildAt(0);
                    ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                    if (imageView == null) {
                        throw new JSApplicationIllegalArgumentException("Back button header config view should have Image as first child");
                    }
                    supportActionBar.o(imageView.getDrawable());
                } else {
                    p1 p1Var = new p1(-1);
                    int i12 = J.f26084a[type.ordinal()];
                    if (i12 == 1) {
                        if (!this.f26100u) {
                            c1384c.setNavigationIcon((Drawable) null);
                        }
                        c1384c.setTitle((CharSequence) null);
                        p1Var.f7925a = 8388611;
                    } else if (i12 == 2) {
                        p1Var.f7925a = 8388613;
                    } else if (i12 == 3) {
                        ((ViewGroup.MarginLayoutParams) p1Var).width = -1;
                        p1Var.f7925a = 1;
                        c1384c.setTitle((CharSequence) null);
                    }
                    n6.setLayoutParams(p1Var);
                    c1384c.addView(n6);
                }
            }
        }
    }

    public final int getConfigSubviewsCount() {
        return this.f26088g.size();
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        return (PointerEvents) this.f26087f.f2948b;
    }

    public final int getPreferredContentInsetEnd() {
        return this.x;
    }

    public final int getPreferredContentInsetStart() {
        return this.x;
    }

    public final int getPreferredContentInsetStartWithNavigation() {
        if (this.f26086A) {
            return 0;
        }
        return this.f26102y;
    }

    public final H getScreenFragment() {
        ViewParent parent = getParent();
        if (!(parent instanceof C1395n)) {
            return null;
        }
        androidx.fragment.app.H fragment = ((C1395n) parent).getFragment();
        if (fragment instanceof H) {
            return (H) fragment;
        }
        return null;
    }

    public final C1384c getToolbar() {
        return this.f26089h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w = true;
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, getId(), 1));
        }
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w = false;
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, getId(), 3));
        }
    }

    public final void setBackButtonInCustomView(boolean z10) {
        this.f26100u = z10;
    }

    public final void setBackgroundColor(Integer num) {
        this.f26096q = num;
    }

    public final void setDirection(String str) {
        this.f26093n = str;
    }

    public final void setHeaderHidden(boolean z10) {
        this.f26090i = z10;
    }

    public final void setHeaderTranslucent(boolean z10) {
        this.j = z10;
    }

    public final void setHidden(boolean z10) {
        this.f26090i = z10;
    }

    public final void setHideBackButton(boolean z10) {
        this.f26097r = z10;
    }

    public final void setHideShadow(boolean z10) {
        this.f26098s = z10;
    }

    public final void setTintColor(int i3) {
        this.f26101v = i3;
    }

    public final void setTitle(String str) {
        this.k = str;
    }

    public final void setTitleColor(int i3) {
        this.f26091l = i3;
    }

    public final void setTitleEmpty(boolean z10) {
        this.f26086A = z10;
    }

    public final void setTitleFontFamily(String str) {
        this.f26092m = str;
    }

    public final void setTitleFontSize(float f10) {
        this.f26094o = f10;
    }

    public final void setTitleFontWeight(String str) {
        this.f26095p = ReactTypefaceUtils.parseFontWeight(str);
    }

    public final void setTranslucent(boolean z10) {
        this.j = z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
    }
}
