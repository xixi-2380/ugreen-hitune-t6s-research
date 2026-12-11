package com.swmansion.rnscreens;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC0872f0;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.events.ScreenAnimationDelegate$AnimationType;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/swmansion/rnscreens/H;", "Lcom/swmansion/rnscreens/ScreenFragment;", "Lcom/swmansion/rnscreens/I;", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H extends ScreenFragment implements I {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f26075s = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AppBarLayout f26076i;
    public Toolbar j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26077l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f26078m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C1382a f26079n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public K5.d f26080o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public T7.d f26081p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public J7.e f26082q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J7.i f26083r;

    public H() {
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, com.swmansion.rnscreens.InterfaceC1405y
    public final boolean a() {
        int i3 = AbstractC1394m.f26171a[n().j.ordinal()];
        return i3 == 1 || i3 == 2;
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, com.swmansion.rnscreens.InterfaceC1405y
    public final void b() {
        super.b();
        K headerConfig = n().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.c();
        }
    }

    @Override // androidx.fragment.app.H
    public final Animation onCreateAnimation(int i3, boolean z10, int i10) {
        return null;
    }

    @Override // androidx.fragment.app.H
    public final Animator onCreateAnimator(int i3, boolean z10, int i10) {
        if (!p289y3.a.P(n())) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        final int i11 = 0;
        final J7.e eVarT = t(false);
        int i12 = 2;
        final int i13 = 1;
        if (z10) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, eVarT.f2946b);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.E
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator anim) {
                    switch (i11) {
                        case 0:
                            kotlin.jvm.internal.h.g(anim, "anim");
                            Object animatedValue = anim.getAnimatedValue();
                            Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
                            if (f10 != null) {
                                eVarT.f2945a.setAlpha(f10.floatValue());
                            }
                            break;
                        default:
                            kotlin.jvm.internal.h.g(anim, "anim");
                            Object animatedValue2 = anim.getAnimatedValue();
                            Float f11 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                            if (f11 != null) {
                                eVarT.f2945a.setAlpha(f11.floatValue());
                            }
                            break;
                    }
                }
            });
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new U7.a(new K5.d(this, 4), new F7.c(11)), Float.valueOf(n().getHeight()), Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO));
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.swmansion.rnscreens.F

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ H f26074b;

                {
                    this.f26074b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator anim) {
                    switch (i11) {
                        case 0:
                            kotlin.jvm.internal.h.g(anim, "anim");
                            Object animatedValue = anim.getAnimatedValue();
                            Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
                            if (f10 != null) {
                                this.f26074b.n().setTranslationY(f10.floatValue());
                            }
                            break;
                        default:
                            kotlin.jvm.internal.h.g(anim, "anim");
                            Object animatedValue2 = anim.getAnimatedValue();
                            Float f11 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                            if (f11 != null) {
                                this.f26074b.n().setTranslationY(f11.floatValue());
                            }
                            break;
                    }
                }
            });
            AnimatorSet.Builder builderPlay = n().getSheetInitialDetentIndex() > n().getSheetLargestUndimmedDetentIndex() ? animatorSet.play(valueAnimatorOfObject) : null;
            if (builderPlay != null) {
                builderPlay.with(valueAnimatorOfFloat);
            }
        } else {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(eVarT.f2945a.getAlpha(), CropImageView.DEFAULT_ASPECT_RATIO);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.E
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator anim) {
                    switch (i13) {
                        case 0:
                            kotlin.jvm.internal.h.g(anim, "anim");
                            Object animatedValue = anim.getAnimatedValue();
                            Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
                            if (f10 != null) {
                                eVarT.f2945a.setAlpha(f10.floatValue());
                            }
                            break;
                        default:
                            kotlin.jvm.internal.h.g(anim, "anim");
                            Object animatedValue2 = anim.getAnimatedValue();
                            Float f11 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                            if (f11 != null) {
                                eVarT.f2945a.setAlpha(f11.floatValue());
                            }
                            break;
                    }
                }
            });
            T7.d dVar = this.f26081p;
            if (dVar == null) {
                kotlin.jvm.internal.h.n("coordinatorLayout");
                throw null;
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, dVar.getBottom() - n().getTop());
            valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.swmansion.rnscreens.F

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ H f26074b;

                {
                    this.f26074b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator anim) {
                    switch (i13) {
                        case 0:
                            kotlin.jvm.internal.h.g(anim, "anim");
                            Object animatedValue = anim.getAnimatedValue();
                            Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
                            if (f10 != null) {
                                this.f26074b.n().setTranslationY(f10.floatValue());
                            }
                            break;
                        default:
                            kotlin.jvm.internal.h.g(anim, "anim");
                            Object animatedValue2 = anim.getAnimatedValue();
                            Float f11 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                            if (f11 != null) {
                                this.f26074b.n().setTranslationY(f11.floatValue());
                            }
                            break;
                    }
                }
            });
            animatorSet.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3);
        }
        animatorSet.addListener(new com.swmansion.rnscreens.events.c(this, new com.google.android.exoplayer2.P(n(), i12), z10 ? ScreenAnimationDelegate$AnimationType.ENTER : ScreenAnimationDelegate$AnimationType.EXIT));
        return animatorSet;
    }

    @Override // androidx.fragment.app.H
    public final void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        kotlin.jvm.internal.h.g(menu, "menu");
        kotlin.jvm.internal.h.g(inflater, "inflater");
        u(menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        p026c0.b scrollingViewBehavior;
        Integer numValueOf;
        ColorStateList colorStateList;
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        AppBarLayout appBarLayout3;
        kotlin.jvm.internal.h.g(inflater, "inflater");
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        this.f26081p = new T7.d(contextRequireContext, this);
        C1395n c1395nN = n();
        p026c0.e eVar = new p026c0.e(-1, -1);
        if (p289y3.a.P(n())) {
            scrollingViewBehavior = new BottomSheetBehavior();
        } else {
            scrollingViewBehavior = this.f26077l ? null : new AppBarLayout.ScrollingViewBehavior();
        }
        eVar.b(scrollingViewBehavior);
        c1395nN.setLayoutParams(eVar);
        T7.d dVar = this.f26081p;
        if (dVar == null) {
            kotlin.jvm.internal.h.n("coordinatorLayout");
            throw null;
        }
        C1395n c1395nN2 = n();
        p000a.a.k0(c1395nN2);
        dVar.addView(c1395nN2);
        if (p289y3.a.P(n())) {
            n().setClipToOutline(true);
            C1395n c1395nN3 = n();
            float fMax = Math.max(PixelUtil.toPixelFromDIP(c1395nN3.getSheetCornerRadius()), CropImageView.DEFAULT_ASPECT_RATIO);
            p031c5.i iVar = new p031c5.i();
            p031c5.i iVar2 = new p031c5.i();
            p031c5.a aVar = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
            p031c5.a aVar2 = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
            p031c5.e eVar2 = new p031c5.e();
            p031c5.e eVar3 = new p031c5.e();
            p031c5.e eVar4 = new p031c5.e();
            p031c5.e eVar5 = new p031c5.e();
            J.c cVarQ = Q3.l.q(0);
            p031c5.a aVar3 = new p031c5.a(fMax);
            J.c cVarQ2 = Q3.l.q(0);
            p031c5.a aVar4 = new p031c5.a(fMax);
            p031c5.k kVar = new p031c5.k();
            kVar.f14108a = cVarQ;
            kVar.f14109b = cVarQ2;
            kVar.c = iVar;
            kVar.f14110d = iVar2;
            kVar.f14111e = aVar3;
            kVar.f14112f = aVar4;
            kVar.f14113g = aVar;
            kVar.f14114h = aVar2;
            kVar.f14115i = eVar2;
            kVar.j = eVar3;
            kVar.k = eVar4;
            kVar.f14116l = eVar5;
            p031c5.g gVar = new p031c5.g(kVar);
            Drawable background = c1395nN3.getBackground();
            ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
            if (colorDrawable != null) {
                numValueOf = Integer.valueOf(colorDrawable.getColor());
            } else {
                Drawable background2 = c1395nN3.getBackground();
                p031c5.g gVar2 = background2 instanceof p031c5.g ? (p031c5.g) background2 : null;
                numValueOf = (gVar2 == null || (colorStateList = gVar2.f14079a.f14069e) == null) ? null : Integer.valueOf(colorStateList.getDefaultColor());
            }
            if (numValueOf == null) {
                r contentWrapper = c1395nN3.getContentWrapper();
                numValueOf = contentWrapper == null ? null : BackgroundStyleApplicator.getBackgroundColor(contentWrapper);
            }
            gVar.setTint(numValueOf != null ? numValueOf.intValue() : 0);
            c1395nN3.setBackground(gVar);
            n().setElevation(n().getSheetElevation());
            if (this.f26083r == null) {
                this.f26083r = new J7.i(n());
            }
            J7.i iVar3 = this.f26083r;
            kotlin.jvm.internal.h.d(iVar3);
            BottomSheetBehavior<C1395n> sheetBehavior = n().getSheetBehavior();
            kotlin.jvm.internal.h.d(sheetBehavior);
            J7.i.b(iVar3, sheetBehavior, null, 6);
            J7.e eVarT = t(true);
            float f10 = eVarT.f2946b;
            J7.a aVar5 = eVarT.f2945a;
            C1395n c1395nN4 = n();
            T7.d dVar2 = this.f26081p;
            if (dVar2 == null) {
                kotlin.jvm.internal.h.n("coordinatorLayout");
                throw null;
            }
            dVar2.addView(aVar5, 0);
            if (c1395nN4.getSheetInitialDetentIndex() > c1395nN4.getSheetLargestUndimmedDetentIndex()) {
                aVar5.setAlpha(f10);
            } else {
                aVar5.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            C1395n c1395nN5 = n();
            BottomSheetBehavior<C1395n> sheetBehavior2 = n().getSheetBehavior();
            kotlin.jvm.internal.h.d(sheetBehavior2);
            J7.d dVar3 = new J7.d(c1395nN5, aVar5, f10);
            eVarT.c = dVar3;
            sheetBehavior2.w(dVar3);
            C1396o container = n().getContainer();
            kotlin.jvm.internal.h.d(container);
            T7.d dVar4 = this.f26081p;
            if (dVar4 == null) {
                kotlin.jvm.internal.h.n("coordinatorLayout");
                throw null;
            }
            dVar4.measure(View.MeasureSpec.makeMeasureSpec(container.getWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(container.getHeight(), Pow2.MAX_POW2));
            T7.d dVar5 = this.f26081p;
            if (dVar5 == null) {
                kotlin.jvm.internal.h.n("coordinatorLayout");
                throw null;
            }
            dVar5.layout(0, 0, container.getWidth(), container.getHeight());
            AbstractC0872f0.q(n(), new G(0));
        } else {
            Context context = getContext();
            if (context != null) {
                appBarLayout = new AppBarLayout(context, null);
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setLayoutParams(new H4.d());
            } else {
                appBarLayout = null;
            }
            this.f26076i = appBarLayout;
            T7.d dVar6 = this.f26081p;
            if (dVar6 == null) {
                kotlin.jvm.internal.h.n("coordinatorLayout");
                throw null;
            }
            dVar6.addView(appBarLayout);
            if (this.k && (appBarLayout3 = this.f26076i) != null) {
                appBarLayout3.setTargetElevation(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            Toolbar toolbar = this.j;
            if (toolbar != null && (appBarLayout2 = this.f26076i) != null) {
                p000a.a.k0(toolbar);
                appBarLayout2.addView(toolbar);
            }
            setHasOptionsMenu(true);
        }
        T7.d dVar7 = this.f26081p;
        if (dVar7 != null) {
            return dVar7;
        }
        kotlin.jvm.internal.h.n("coordinatorLayout");
        throw null;
    }

    @Override // androidx.fragment.app.H
    public final void onPrepareOptionsMenu(Menu menu) {
        K headerConfig;
        kotlin.jvm.internal.h.g(menu, "menu");
        int i3 = AbstractC1394m.f26171a[n().j.ordinal()];
        if ((i3 != 1 && i3 != 2) || ((headerConfig = n().getHeaderConfig()) != null && !headerConfig.f26090i)) {
            u(menu);
        }
        super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.H
    public final void onStart() {
        View view = this.f26078m;
        if (view != null) {
            view.requestFocus();
        }
        super.onStart();
    }

    @Override // androidx.fragment.app.H
    public final void onStop() {
        PackageManager packageManager;
        Context context = getContext();
        if (context != null && (packageManager = context.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
            View viewN = n();
            while (true) {
                if (viewN == null) {
                    viewN = null;
                    break;
                } else if (viewN.isFocused()) {
                    break;
                } else {
                    viewN = viewN instanceof ViewGroup ? ((ViewGroup) viewN).getFocusedChild() : null;
                }
            }
            this.f26078m = viewN;
        }
        super.onStop();
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
    }

    public final boolean q() {
        C1396o container = n().getContainer();
        if (!(container instanceof D)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
        }
        if (!kotlin.jvm.internal.h.b(((D) container).getRootScreen(), n())) {
            return true;
        }
        androidx.fragment.app.H parentFragment = getParentFragment();
        if (parentFragment instanceof H) {
            return ((H) parentFragment).q();
        }
        return false;
    }

    public final void r() {
        C1396o container = n().getContainer();
        if (!(container instanceof D)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
        }
        D d10 = (D) container;
        d10.f26064i.add(this);
        d10.f26196d = true;
        d10.g();
    }

    public final void s() {
        if (isRemoving() && isDetached()) {
            return;
        }
        ThemedReactContext reactContext = n().getReactContext();
        int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, n().getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, n().getId(), 6));
        }
    }

    public final J7.e t(boolean z10) {
        J7.e eVar = this.f26082q;
        if (eVar == null || z10) {
            if (eVar != null) {
                BottomSheetBehavior<C1395n> sheetBehavior = n().getSheetBehavior();
                J7.d dVar = eVar.c;
                if (dVar != null && sheetBehavior != null) {
                    sheetBehavior.f21081W.remove(dVar);
                }
            }
            this.f26082q = new J7.e(n().getReactContext(), n());
        }
        J7.e eVar2 = this.f26082q;
        kotlin.jvm.internal.h.d(eVar2);
        return eVar2;
    }

    public final void u(Menu menu) {
        menu.clear();
        K headerConfig = n().getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() : 0;
        if (headerConfig == null || configSubviewsCount <= 0) {
            return;
        }
        for (int i3 = 0; i3 < configSubviewsCount; i3++) {
            Object obj = headerConfig.f26088g.get(i3);
            kotlin.jvm.internal.h.f(obj, "get(...)");
            if (((N) obj).getType() == ScreenStackHeaderSubview$Type.SEARCH_BAR) {
                Context context = getContext();
                if (this.f26079n == null && context != null) {
                    C1382a c1382a = new C1382a(context, this);
                    this.f26079n = c1382a;
                    K5.d dVar = this.f26080o;
                    if (dVar != null) {
                        dVar.invoke(c1382a);
                    }
                }
                MenuItem menuItemAdd = menu.add("");
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setActionView(this.f26079n);
                return;
            }
        }
    }
}
