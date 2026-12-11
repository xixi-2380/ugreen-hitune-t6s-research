package N7;

import B4.RunnableC0163c;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.C0896t;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.facebook.react.ReactRootView;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.ThemedReactContext;
import com.google.common.reflect.x;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends FrameLayout implements c, Q7.b, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final /* synthetic */ y[] f3778B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final h f3779A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThemedReactContext f3780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f3781b;
    public final p154m.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L4.e f3782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f3783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f3784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0924k0 f3785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f3786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f3787i;
    public boolean j;
    public Q7.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final x f3788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f3789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l f3790n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l f3791o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final l f3792p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l f3793q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l f3794r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l f3795s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final l f3796t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final l f3797u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l f3798v;
    public final l w;
    public final l x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l f3799y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final l f3800z;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(m.class, "tabBarBackgroundColor", "getTabBarBackgroundColor()Ljava/lang/Integer;", 0);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f3778B = new y[]{lVar.e(mutablePropertyReference1Impl), androidx.compose.foundation.text.o.y(m.class, "tabBarItemActiveIndicatorColor", "getTabBarItemActiveIndicatorColor()Ljava/lang/Integer;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "isTabBarItemActiveIndicatorEnabled", "isTabBarItemActiveIndicatorEnabled()Z", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemIconColor", "getTabBarItemIconColor()Ljava/lang/Integer;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemTitleFontFamily", "getTabBarItemTitleFontFamily()Ljava/lang/String;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemIconColorActive", "getTabBarItemIconColorActive()Ljava/lang/Integer;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemTitleFontColor", "getTabBarItemTitleFontColor()Ljava/lang/Integer;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemTitleFontColorActive", "getTabBarItemTitleFontColorActive()Ljava/lang/Integer;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemTitleFontSize", "getTabBarItemTitleFontSize()Ljava/lang/Float;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemTitleFontSizeActive", "getTabBarItemTitleFontSizeActive()Ljava/lang/Float;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemTitleFontWeight", "getTabBarItemTitleFontWeight()Ljava/lang/String;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemTitleFontStyle", "getTabBarItemTitleFontStyle()Ljava/lang/String;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemRippleColor", "getTabBarItemRippleColor()Ljava/lang/Integer;", 0, lVar), androidx.compose.foundation.text.o.y(m.class, "tabBarItemLabelVisibilityMode", "getTabBarItemLabelVisibilityMode()Ljava/lang/String;", 0, lVar)};
    }

    public m(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f3780a = themedReactContext;
        this.f3781b = new k(this);
        p154m.d dVar = new p154m.d(themedReactContext, R.style.Theme_Material3_DayNight_NoActionBar);
        this.c = dVar;
        L4.e eVar = new L4.e(dVar);
        com.ugreen.unisdk.h6magic.jl.operate.c cVarI = com.google.android.material.internal.k.i(eVar.getContext(), null, F4.a.f1698e, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, new int[0]);
        TypedArray typedArray = (TypedArray) cVarI.c;
        eVar.setItemHorizontalTranslationEnabled(typedArray.getBoolean(2, true));
        if (typedArray.hasValue(0)) {
            eVar.setMinimumHeight(typedArray.getDimensionPixelSize(0, 0));
        }
        typedArray.getBoolean(1, true);
        cVarI.v();
        com.google.android.material.internal.k.d(eVar, new p183o6.a(3));
        eVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        this.f3782d = eVar;
        FrameLayout frameLayout = new FrameLayout(themedReactContext);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        A3.e eVar2 = M7.a.f3413a;
        A3.e eVar3 = M7.a.f3413a;
        int i3 = eVar3.f55b;
        int i10 = i3 + 2;
        eVar3.f55b = i10;
        if (i10 % 10 == 1) {
            eVar3.f55b = i3 + 4;
        }
        frameLayout.setId(i3);
        this.f3783e = frameLayout;
        ArrayList arrayList = new ArrayList();
        this.f3786h = arrayList;
        this.f3788l = new x(dVar, eVar, arrayList);
        this.f3789m = new l(this, 5);
        this.f3790n = new l(this, 6);
        this.f3791o = new l(this);
        this.f3792p = new l(this, 8);
        this.f3793q = new l(this, 9);
        this.f3794r = new l(this, 10);
        this.f3795s = new l(this, 11);
        this.f3796t = new l(this, 12);
        this.f3797u = new l(this, 13);
        this.f3798v = new l(this, 0);
        this.w = new l(this, 1);
        this.x = new l(this, 2);
        this.f3799y = new l(this, 3);
        this.f3800z = new l(this, 4);
        addView(frameLayout);
        addView(eVar);
        eVar.addOnLayoutChangeListener(new g());
        eVar.setOnItemSelectedListener(new D4.k(this, 4));
        this.f3779A = new h(this, 0);
    }

    public static final void a(m mVar) {
        mVar.f3788l.M(mVar);
        L4.e eVar = mVar.f3782d;
        Integer selectedTabScreenFragmentId = mVar.getSelectedTabScreenFragmentId();
        if (selectedTabScreenFragmentId == null) {
            throw new IllegalStateException("[RNScreens] A single selected tab must be present");
        }
        eVar.setSelectedItemId(selectedTabScreenFragmentId.intValue());
        mVar.post(new RunnableC0163c(mVar, 14));
    }

    public static final void b(m mVar, Object obj, Object obj2) {
        mVar.getClass();
        if (kotlin.jvm.internal.h.b(obj2, obj)) {
            return;
        }
        k kVar = mVar.f3781b;
        kVar.c = true;
        kVar.c();
    }

    public static final void c(m mVar) {
        Object next;
        Iterator it = mVar.f3786h.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((e) next).f3766b.k);
        if (next == null) {
            throw new IllegalStateException("[RNScreens] No focused tab present");
        }
        e eVar = (e) next;
        if (mVar.getRequireFragmentManager().c.f().size() > 1) {
            throw new IllegalStateException("[RNScreens] There can be only a single focused tab");
        }
        List listF = mVar.getRequireFragmentManager().c.f();
        kotlin.jvm.internal.h.f(listF, "getFragments(...)");
        H h10 = (H) s.E0(listF);
        if (eVar == h10) {
            return;
        }
        AbstractC0924k0 requireFragmentManager = mVar.getRequireFragmentManager();
        requireFragmentManager.getClass();
        C0903a c0903a = new C0903a(requireFragmentManager);
        c0903a.f13129r = true;
        if (h10 != null) {
            c0903a.o(h10);
        }
        c0903a.d(mVar.f3783e.getId(), eVar, null, 1);
        c0903a.k();
    }

    private final AbstractC0924k0 getRequireFragmentManager() {
        AbstractC0924k0 abstractC0924k0 = this.f3785g;
        if (abstractC0924k0 != null) {
            return abstractC0924k0;
        }
        throw new IllegalStateException("[RNScreens] Nullish fragment manager");
    }

    private final Integer getSelectedTabScreenFragmentId() {
        ArrayList arrayList = this.f3786h;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((e) it.next()).f3766b.k) {
                return Integer.valueOf(i3);
            }
            i3++;
        }
        i3 = -1;
        return Integer.valueOf(i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            return super.dispatchApplyWindowInsets(windowInsets);
        }
        if (!(windowInsets != null ? windowInsets.isConsumed() : true)) {
            C0896t c0896t = new C0896t(this, 1);
            while (c0896t.hasNext()) {
                ((View) c0896t.next()).dispatchApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }

    public final o getEventEmitter$react_native_screens_release() {
        o oVar = this.f3784f;
        if (oVar != null) {
            return oVar;
        }
        kotlin.jvm.internal.h.n("eventEmitter");
        throw null;
    }

    public Q7.a getInterfaceInsets() {
        return new Q7.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, this.f3782d.getHeight());
    }

    public final ThemedReactContext getReactContext() {
        return this.f3780a;
    }

    public final Integer getTabBarBackgroundColor() {
        return (Integer) this.f3789m.getValue(this, f3778B[0]);
    }

    public final Integer getTabBarItemActiveIndicatorColor() {
        return (Integer) this.f3790n.getValue(this, f3778B[1]);
    }

    public final Integer getTabBarItemIconColor() {
        return (Integer) this.f3792p.getValue(this, f3778B[3]);
    }

    public final Integer getTabBarItemIconColorActive() {
        return (Integer) this.f3794r.getValue(this, f3778B[5]);
    }

    public final String getTabBarItemLabelVisibilityMode() {
        return (String) this.f3800z.getValue(this, f3778B[13]);
    }

    public final Integer getTabBarItemRippleColor() {
        return (Integer) this.f3799y.getValue(this, f3778B[12]);
    }

    public final Integer getTabBarItemTitleFontColor() {
        return (Integer) this.f3795s.getValue(this, f3778B[6]);
    }

    public final Integer getTabBarItemTitleFontColorActive() {
        return (Integer) this.f3796t.getValue(this, f3778B[7]);
    }

    public final String getTabBarItemTitleFontFamily() {
        return (String) this.f3793q.getValue(this, f3778B[4]);
    }

    public final Float getTabBarItemTitleFontSize() {
        return (Float) this.f3797u.getValue(this, f3778B[8]);
    }

    public final Float getTabBarItemTitleFontSizeActive() {
        return (Float) this.f3798v.getValue(this, f3778B[9]);
    }

    public final String getTabBarItemTitleFontStyle() {
        return (String) this.x.getValue(this, f3778B[11]);
    }

    public final String getTabBarItemTitleFontWeight() {
        return (String) this.w.getValue(this, f3778B[10]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z10;
        boolean z11;
        AbstractC0924k0 supportFragmentManager;
        String message = "TabsHost [" + getId() + "] attached to window";
        kotlin.jvm.internal.h.g(message, "message");
        super.onAttachedToWindow();
        ViewParent parent = this;
        while (true) {
            z10 = parent instanceof ReactRootView;
            if (z10 || (parent instanceof L7.b) || parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
            kotlin.jvm.internal.h.f(parent, "getParent(...)");
        }
        if (parent instanceof L7.b) {
            H associatedFragment = ((L7.b) parent).getAssociatedFragment();
            if (associatedFragment == null) {
                throw new IllegalStateException(("[RNScreens] Parent fragment providing view " + parent + " returned nullish fragment").toString());
            }
            supportFragmentManager = associatedFragment.getChildFragmentManager();
        } else {
            if (!z10) {
                throw new IllegalStateException("[RNScreens] Expected parent to be a ReactRootView, instead found: ".concat(parent.getClass().getName()).toString());
            }
            ReactRootView reactRootView = (ReactRootView) parent;
            Context context = reactRootView.getContext();
            while (true) {
                z11 = context instanceof M;
                if (z11 || !(context instanceof ContextWrapper)) {
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (!z11) {
                throw new IllegalStateException("[RNScreens] In order to use react-native-screens components your app's activity need to extend ReactActivity");
            }
            M m2 = (M) context;
            if (m2.getSupportFragmentManager().c.f().isEmpty()) {
                supportFragmentManager = m2.getSupportFragmentManager();
            } else {
                try {
                    supportFragmentManager = AbstractC0924k0.C(reactRootView).getChildFragmentManager();
                } catch (IllegalStateException unused) {
                    supportFragmentManager = m2.getSupportFragmentManager();
                }
            }
        }
        if (supportFragmentManager == null) {
            throw new IllegalStateException("[RNScreens] Nullish fragment manager - can't run container operations");
        }
        this.f3785g = supportFragmentManager;
        k kVar = this.f3781b;
        kVar.b();
        m mVar = (m) kVar.f3775d;
        kVar.f3773a = false;
        if (kVar.f3774b) {
            kVar.f3774b = false;
            c(mVar);
        }
        if (kVar.c) {
            kVar.c = false;
            a(mVar);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration != null) {
            int i3 = configuration.uiMode & 48;
            Integer num = this.f3787i;
            if (num != null && i3 == num.intValue()) {
                return;
            }
            p154m.d dVar = this.c;
            if (i3 == 16) {
                dVar.setTheme(R.style.Theme_Material3_Light_NoActionBar);
            } else if (i3 != 32) {
                dVar.setTheme(R.style.Theme_Material3_DayNight_NoActionBar);
            } else {
                dVar.setTheme(R.style.Theme_Material3_Dark_NoActionBar);
            }
            this.f3788l.M(this);
            this.f3787i = Integer.valueOf(i3);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        Q7.c cVar;
        if (!(view instanceof L4.e)) {
            throw new IllegalArgumentException(("[RNScreens] TabsHost's onLayoutChange expects BottomNavigationView, received " + view + " instead").toString());
        }
        int i17 = i12 - i10;
        if (i17 == i16 - i14 || (cVar = this.k) == null) {
            return;
        }
        Q7.a aVar = new Q7.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, i17);
        if (aVar.equals(cVar.f4287b)) {
            return;
        }
        cVar.f4287b = aVar;
        if (cVar.f4291g.containsInterface()) {
            cVar.f4288d = true;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        h hVar;
        super.requestLayout();
        if (this.j || (hVar = this.f3779A) == null) {
            return;
        }
        this.j = true;
        ReactChoreographer.INSTANCE.getInstance().postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, hVar);
    }

    public final void setEventEmitter$react_native_screens_release(o oVar) {
        kotlin.jvm.internal.h.g(oVar, "<set-?>");
        this.f3784f = oVar;
    }

    public void setOnInterfaceInsetsChangeListener(Q7.c listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        if (this.k == null) {
            this.f3782d.addOnLayoutChangeListener(this);
        }
        this.k = listener;
    }

    public final void setTabBarBackgroundColor(Integer num) {
        this.f3789m.setValue(this, f3778B[0], num);
    }

    public final void setTabBarItemActiveIndicatorColor(Integer num) {
        this.f3790n.setValue(this, f3778B[1], num);
    }

    public final void setTabBarItemActiveIndicatorEnabled(boolean z10) {
        this.f3791o.setValue(this, f3778B[2], Boolean.valueOf(z10));
    }

    public final void setTabBarItemIconColor(Integer num) {
        this.f3792p.setValue(this, f3778B[3], num);
    }

    public final void setTabBarItemIconColorActive(Integer num) {
        this.f3794r.setValue(this, f3778B[5], num);
    }

    public final void setTabBarItemLabelVisibilityMode(String str) {
        this.f3800z.setValue(this, f3778B[13], str);
    }

    public final void setTabBarItemRippleColor(Integer num) {
        this.f3799y.setValue(this, f3778B[12], num);
    }

    public final void setTabBarItemTitleFontColor(Integer num) {
        this.f3795s.setValue(this, f3778B[6], num);
    }

    public final void setTabBarItemTitleFontColorActive(Integer num) {
        this.f3796t.setValue(this, f3778B[7], num);
    }

    public final void setTabBarItemTitleFontFamily(String str) {
        this.f3793q.setValue(this, f3778B[4], str);
    }

    public final void setTabBarItemTitleFontSize(Float f10) {
        this.f3797u.setValue(this, f3778B[8], f10);
    }

    public final void setTabBarItemTitleFontSizeActive(Float f10) {
        this.f3798v.setValue(this, f3778B[9], f10);
    }

    public final void setTabBarItemTitleFontStyle(String str) {
        this.x.setValue(this, f3778B[11], str);
    }

    public final void setTabBarItemTitleFontWeight(String str) {
        this.w.setValue(this, f3778B[10], str);
    }
}
