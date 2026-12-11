package p107i;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.InterfaceC0320d;
import androidx.appcompat.widget.InterfaceC0337l0;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o1;
import androidx.appcompat.widget.t1;
import androidx.appcompat.widget.u1;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0882k0;
import androidx.core.view.U;
import androidx.core.view.W;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.unisdk.h6magic.utlis.g;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p095h3.c;
import p154m.a;
import p154m.b;
import p154m.j;
import p167n.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M extends AbstractC1748a implements InterfaceC0320d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AccelerateInterpolator f30888y = new AccelerateInterpolator();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final DecelerateInterpolator f30889z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f30890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f30891b;
    public ActionBarOverlayLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f30892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0337l0 f30893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f30894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f30895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public L f30897i;
    public L j;
    public c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f30899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f30900n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f30901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f30902p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f30903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f30904r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f30905s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f30906t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f30907u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final K f30908v;
    public final K w;
    public final g x;

    public M(Activity activity, boolean z10) {
        new ArrayList();
        this.f30899m = new ArrayList();
        this.f30900n = 0;
        this.f30901o = true;
        this.f30904r = true;
        this.f30908v = new K(this, 0);
        this.w = new K(this, 1);
        this.x = new g(this, 6);
        View decorView = activity.getWindow().getDecorView();
        u(decorView);
        if (z10) {
            return;
        }
        this.f30895g = decorView.findViewById(R.id.content);
    }

    @Override // p107i.AbstractC1748a
    public final boolean b() {
        o1 o1Var;
        InterfaceC0337l0 interfaceC0337l0 = this.f30893e;
        if (interfaceC0337l0 == null || (o1Var = ((u1) interfaceC0337l0).f7967a.f7740M) == null || o1Var.f7924b == null) {
            return false;
        }
        o1 o1Var2 = ((u1) interfaceC0337l0).f7967a.f7740M;
        l lVar = o1Var2 == null ? null : o1Var2.f7924b;
        if (lVar == null) {
            return true;
        }
        lVar.collapseActionView();
        return true;
    }

    @Override // p107i.AbstractC1748a
    public final void c(boolean z10) {
        if (z10 == this.f30898l) {
            return;
        }
        this.f30898l = z10;
        ArrayList arrayList = this.f30899m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // p107i.AbstractC1748a
    public final int d() {
        return ((u1) this.f30893e).f7968b;
    }

    @Override // p107i.AbstractC1748a
    public final Context e() {
        if (this.f30891b == null) {
            TypedValue typedValue = new TypedValue();
            this.f30890a.getTheme().resolveAttribute(com.ugreen.iot.R.attr.actionBarWidgetTheme, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                this.f30891b = new ContextThemeWrapper(this.f30890a, i3);
            } else {
                this.f30891b = this.f30890a;
            }
        }
        return this.f30891b;
    }

    @Override // p107i.AbstractC1748a
    public final void g() {
        v(this.f30890a.getResources().getBoolean(com.ugreen.iot.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // p107i.AbstractC1748a
    public final boolean i(int i3, KeyEvent keyEvent) {
        p167n.j jVar;
        L l3 = this.f30897i;
        if (l3 == null || (jVar = l3.f30884d) == null) {
            return false;
        }
        jVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return jVar.performShortcut(i3, keyEvent, 0);
    }

    @Override // p107i.AbstractC1748a
    public final void l(boolean z10) {
        if (this.f30896h) {
            return;
        }
        m(z10);
    }

    @Override // p107i.AbstractC1748a
    public final void m(boolean z10) {
        int i3 = z10 ? 4 : 0;
        u1 u1Var = (u1) this.f30893e;
        int i10 = u1Var.f7968b;
        this.f30896h = true;
        u1Var.a((i3 & 4) | (i10 & (-5)));
    }

    @Override // p107i.AbstractC1748a
    public final void n() {
        u1 u1Var = (u1) this.f30893e;
        u1Var.a(u1Var.f7968b & (-9));
    }

    @Override // p107i.AbstractC1748a
    public final void o(Drawable drawable) {
        u1 u1Var = (u1) this.f30893e;
        u1Var.f7971f = drawable;
        Toolbar toolbar = u1Var.f7967a;
        if ((u1Var.f7968b & 4) == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawable == null) {
            drawable = u1Var.f7978o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // p107i.AbstractC1748a
    public final void p(boolean z10) {
        j jVar;
        this.f30906t = z10;
        if (z10 || (jVar = this.f30905s) == null) {
            return;
        }
        jVar.a();
    }

    @Override // p107i.AbstractC1748a
    public final void q(CharSequence charSequence) {
        u1 u1Var = (u1) this.f30893e;
        u1Var.f7972g = true;
        Toolbar toolbar = u1Var.f7967a;
        u1Var.f7973h = charSequence;
        if ((u1Var.f7968b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (u1Var.f7972g) {
                AbstractC0872f0.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p107i.AbstractC1748a
    public final void r(CharSequence charSequence) {
        u1 u1Var = (u1) this.f30893e;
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

    @Override // p107i.AbstractC1748a
    public final b s(c cVar) {
        L l3 = this.f30897i;
        if (l3 != null) {
            l3.a();
        }
        this.c.setHideOnContentScrollEnabled(false);
        this.f30894f.e();
        L l10 = new L(this, this.f30894f.getContext(), cVar);
        p167n.j jVar = l10.f30884d;
        jVar.w();
        try {
            boolean zD = ((a) l10.f30885e.f30783b).d(l10, jVar);
            jVar.v();
            if (!zD) {
                return null;
            }
            this.f30897i = l10;
            l10.g();
            this.f30894f.c(l10);
            t(true);
            return l10;
        } catch (Throwable th) {
            jVar.v();
            throw th;
        }
    }

    public final void t(boolean z10) {
        C0882k0 c0882k0I;
        C0882k0 c0882k0I2;
        if (z10) {
            if (!this.f30903q) {
                this.f30903q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                w(false);
            }
        } else if (this.f30903q) {
            this.f30903q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            w(false);
        }
        if (!this.f30892d.isLaidOut()) {
            if (z10) {
                ((u1) this.f30893e).f7967a.setVisibility(4);
                this.f30894f.setVisibility(0);
                return;
            } else {
                ((u1) this.f30893e).f7967a.setVisibility(0);
                this.f30894f.setVisibility(8);
                return;
            }
        }
        if (z10) {
            u1 u1Var = (u1) this.f30893e;
            c0882k0I = AbstractC0872f0.a(u1Var.f7967a);
            c0882k0I.a(CropImageView.DEFAULT_ASPECT_RATIO);
            c0882k0I.c(100L);
            c0882k0I.d(new t1(u1Var, 4));
            c0882k0I2 = this.f30894f.i(0, 200L);
        } else {
            u1 u1Var2 = (u1) this.f30893e;
            C0882k0 c0882k0A = AbstractC0872f0.a(u1Var2.f7967a);
            c0882k0A.a(1.0f);
            c0882k0A.c(200L);
            c0882k0A.d(new t1(u1Var2, 0));
            c0882k0I = this.f30894f.i(8, 100L);
            c0882k0I2 = c0882k0A;
        }
        j jVar = new j();
        ArrayList arrayList = jVar.f35821a;
        arrayList.add(c0882k0I);
        View view = (View) c0882k0I.f12765a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) c0882k0I2.f12765a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c0882k0I2);
        jVar.b();
    }

    public final void u(View view) {
        InterfaceC0337l0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.ugreen.iot.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.ugreen.iot.R.id.action_bar);
        if (callbackFindViewById instanceof InterfaceC0337l0) {
            wrapper = (InterfaceC0337l0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : TmpConstant.GROUP_ROLE_UNKNOWN));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f30893e = wrapper;
        this.f30894f = (ActionBarContextView) view.findViewById(com.ugreen.iot.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.ugreen.iot.R.id.action_bar_container);
        this.f30892d = actionBarContainer;
        InterfaceC0337l0 interfaceC0337l0 = this.f30893e;
        if (interfaceC0337l0 == null || this.f30894f == null || actionBarContainer == null) {
            throw new IllegalStateException(M.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((u1) interfaceC0337l0).f7967a.getContext();
        this.f30890a = context;
        if ((((u1) this.f30893e).f7968b & 4) != 0) {
            this.f30896h = true;
        }
        int i3 = context.getApplicationInfo().targetSdkVersion;
        this.f30893e.getClass();
        v(context.getResources().getBoolean(com.ugreen.iot.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f30890a.obtainStyledAttributes(null, p092h.a.f30691a, com.ugreen.iot.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.f7576g) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f30907u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f30892d;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            W.k(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void v(boolean z10) {
        if (z10) {
            this.f30892d.setTabContainer(null);
            ((u1) this.f30893e).getClass();
        } else {
            ((u1) this.f30893e).getClass();
            this.f30892d.setTabContainer(null);
        }
        this.f30893e.getClass();
        ((u1) this.f30893e).f7967a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void w(boolean z10) {
        boolean z11 = this.f30902p;
        boolean z12 = this.f30903q;
        g gVar = this.x;
        View view = this.f30895g;
        int i3 = 1;
        if (!z12 && z11) {
            if (this.f30904r) {
                this.f30904r = false;
                j jVar = this.f30905s;
                if (jVar != null) {
                    jVar.a();
                }
                int i10 = this.f30900n;
                K k = this.f30908v;
                if (i10 != 0 || (!this.f30906t && !z10)) {
                    k.onAnimationEnd();
                    return;
                }
                this.f30892d.setAlpha(1.0f);
                this.f30892d.setTransitioning(true);
                j jVar2 = new j();
                float f10 = -this.f30892d.getHeight();
                if (z10) {
                    int[] iArr = {0, 0};
                    this.f30892d.getLocationInWindow(iArr);
                    f10 -= iArr[1];
                }
                C0882k0 c0882k0A = AbstractC0872f0.a(this.f30892d);
                c0882k0A.e(f10);
                View view2 = (View) c0882k0A.f12765a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(gVar != null ? new H4.b(i3, gVar, view2) : null);
                }
                boolean z13 = jVar2.f35824e;
                ArrayList arrayList = jVar2.f35821a;
                if (!z13) {
                    arrayList.add(c0882k0A);
                }
                if (this.f30901o && view != null) {
                    C0882k0 c0882k0A2 = AbstractC0872f0.a(view);
                    c0882k0A2.e(f10);
                    if (!jVar2.f35824e) {
                        arrayList.add(c0882k0A2);
                    }
                }
                boolean z14 = jVar2.f35824e;
                if (!z14) {
                    jVar2.c = f30888y;
                }
                if (!z14) {
                    jVar2.f35822b = 250L;
                }
                if (!z14) {
                    jVar2.f35823d = k;
                }
                this.f30905s = jVar2;
                jVar2.b();
                return;
            }
            return;
        }
        if (this.f30904r) {
            return;
        }
        this.f30904r = true;
        j jVar3 = this.f30905s;
        if (jVar3 != null) {
            jVar3.a();
        }
        this.f30892d.setVisibility(0);
        int i11 = this.f30900n;
        K k2 = this.w;
        if (i11 == 0 && (this.f30906t || z10)) {
            this.f30892d.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
            float f11 = -this.f30892d.getHeight();
            if (z10) {
                int[] iArr2 = {0, 0};
                this.f30892d.getLocationInWindow(iArr2);
                f11 -= iArr2[1];
            }
            this.f30892d.setTranslationY(f11);
            j jVar4 = new j();
            C0882k0 c0882k0A3 = AbstractC0872f0.a(this.f30892d);
            c0882k0A3.e(CropImageView.DEFAULT_ASPECT_RATIO);
            View view3 = (View) c0882k0A3.f12765a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(gVar != null ? new H4.b(i3, gVar, view3) : null);
            }
            boolean z15 = jVar4.f35824e;
            ArrayList arrayList2 = jVar4.f35821a;
            if (!z15) {
                arrayList2.add(c0882k0A3);
            }
            if (this.f30901o && view != null) {
                view.setTranslationY(f11);
                C0882k0 c0882k0A4 = AbstractC0872f0.a(view);
                c0882k0A4.e(CropImageView.DEFAULT_ASPECT_RATIO);
                if (!jVar4.f35824e) {
                    arrayList2.add(c0882k0A4);
                }
            }
            boolean z16 = jVar4.f35824e;
            if (!z16) {
                jVar4.c = f30889z;
            }
            if (!z16) {
                jVar4.f35822b = 250L;
            }
            if (!z16) {
                jVar4.f35823d = k2;
            }
            this.f30905s = jVar4;
            jVar4.b();
        } else {
            this.f30892d.setAlpha(1.0f);
            this.f30892d.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
            if (this.f30901o && view != null) {
                view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            k2.onAnimationEnd();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            U.c(actionBarOverlayLayout);
        }
    }

    public M(Dialog dialog) {
        new ArrayList();
        this.f30899m = new ArrayList();
        this.f30900n = 0;
        this.f30901o = true;
        this.f30904r = true;
        this.f30908v = new K(this, 0);
        this.w = new K(this, 1);
        this.x = new g(this, 6);
        u(dialog.getWindow().getDecorView());
    }
}
