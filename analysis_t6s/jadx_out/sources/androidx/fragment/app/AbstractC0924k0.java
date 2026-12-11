package androidx.fragment.app;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.d1;
import androidx.core.view.InterfaceC0889o;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.Lifecycle$State;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.ReactRootView;
import com.ugreen.iot.R;
import com.ugreen.mimi.presentation.MimiProfileActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: renamed from: androidx.fragment.app.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0924k0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public H f13002A;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public androidx.activity.result.j f13005D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public androidx.activity.result.j f13006E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public androidx.activity.result.j f13007F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f13009H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f13010I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f13011J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f13012K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f13013L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ArrayList f13014M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public ArrayList f13015N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public ArrayList f13016O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public C0930n0 f13017P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13020b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f13022e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.activity.F f13024g;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final W f13033r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final W f13034s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final W f13035t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final W f13036u;
    public S x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public P f13038y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public H f13039z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13019a = new ArrayList();
    public final u0 c = new u0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f13021d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U f13023f = new U(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0903a f13025h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13026i = false;
    public final Y j = new Y(this);
    public final AtomicInteger k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f13027l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f13028m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Map f13029n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f13030o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final N f13031p = new N(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f13032q = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Z f13037v = new Z(this);
    public int w = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0904a0 f13003B = new C0904a0(this);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final b3.s f13004C = new b3.s(11);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public ArrayDeque f13008G = new ArrayDeque();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final r f13018Q = new r(this, 2);

    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.fragment.app.W] */
    /* JADX WARN: Type inference failed for: r0v18, types: [androidx.fragment.app.W] */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.fragment.app.W] */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.fragment.app.W] */
    public AbstractC0924k0() {
        final int i3 = 0;
        this.f13033r = new androidx.core.util.a(this) { // from class: androidx.fragment.app.W

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC0924k0 f12953b;

            {
                this.f12953b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                switch (i3) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0924k0 abstractC0924k0 = this.f12953b;
                        if (abstractC0924k0.P()) {
                            abstractC0924k0.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0924k0 abstractC0924k1 = this.f12953b;
                        if (abstractC0924k1.P() && num.intValue() == 80) {
                            abstractC0924k1.m(false);
                            break;
                        }
                        break;
                    case 2:
                        p055e0.i iVar = (p055e0.i) obj;
                        AbstractC0924k0 abstractC0924k2 = this.f12953b;
                        if (abstractC0924k2.P()) {
                            abstractC0924k2.n(iVar.f30159a, false);
                        }
                        break;
                    default:
                        p055e0.o oVar = (p055e0.o) obj;
                        AbstractC0924k0 abstractC0924k3 = this.f12953b;
                        if (abstractC0924k3.P()) {
                            abstractC0924k3.s(oVar.f30173a, false);
                        }
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f13034s = new androidx.core.util.a(this) { // from class: androidx.fragment.app.W

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC0924k0 f12953b;

            {
                this.f12953b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0924k0 abstractC0924k0 = this.f12953b;
                        if (abstractC0924k0.P()) {
                            abstractC0924k0.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0924k0 abstractC0924k1 = this.f12953b;
                        if (abstractC0924k1.P() && num.intValue() == 80) {
                            abstractC0924k1.m(false);
                            break;
                        }
                        break;
                    case 2:
                        p055e0.i iVar = (p055e0.i) obj;
                        AbstractC0924k0 abstractC0924k2 = this.f12953b;
                        if (abstractC0924k2.P()) {
                            abstractC0924k2.n(iVar.f30159a, false);
                        }
                        break;
                    default:
                        p055e0.o oVar = (p055e0.o) obj;
                        AbstractC0924k0 abstractC0924k3 = this.f12953b;
                        if (abstractC0924k3.P()) {
                            abstractC0924k3.s(oVar.f30173a, false);
                        }
                        break;
                }
            }
        };
        final int i11 = 2;
        this.f13035t = new androidx.core.util.a(this) { // from class: androidx.fragment.app.W

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC0924k0 f12953b;

            {
                this.f12953b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0924k0 abstractC0924k0 = this.f12953b;
                        if (abstractC0924k0.P()) {
                            abstractC0924k0.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0924k0 abstractC0924k1 = this.f12953b;
                        if (abstractC0924k1.P() && num.intValue() == 80) {
                            abstractC0924k1.m(false);
                            break;
                        }
                        break;
                    case 2:
                        p055e0.i iVar = (p055e0.i) obj;
                        AbstractC0924k0 abstractC0924k2 = this.f12953b;
                        if (abstractC0924k2.P()) {
                            abstractC0924k2.n(iVar.f30159a, false);
                        }
                        break;
                    default:
                        p055e0.o oVar = (p055e0.o) obj;
                        AbstractC0924k0 abstractC0924k3 = this.f12953b;
                        if (abstractC0924k3.P()) {
                            abstractC0924k3.s(oVar.f30173a, false);
                        }
                        break;
                }
            }
        };
        final int i12 = 3;
        this.f13036u = new androidx.core.util.a(this) { // from class: androidx.fragment.app.W

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC0924k0 f12953b;

            {
                this.f12953b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0924k0 abstractC0924k0 = this.f12953b;
                        if (abstractC0924k0.P()) {
                            abstractC0924k0.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0924k0 abstractC0924k1 = this.f12953b;
                        if (abstractC0924k1.P() && num.intValue() == 80) {
                            abstractC0924k1.m(false);
                            break;
                        }
                        break;
                    case 2:
                        p055e0.i iVar = (p055e0.i) obj;
                        AbstractC0924k0 abstractC0924k2 = this.f12953b;
                        if (abstractC0924k2.P()) {
                            abstractC0924k2.n(iVar.f30159a, false);
                        }
                        break;
                    default:
                        p055e0.o oVar = (p055e0.o) obj;
                        AbstractC0924k0 abstractC0924k3 = this.f12953b;
                        if (abstractC0924k3.P()) {
                            abstractC0924k3.s(oVar.f30173a, false);
                        }
                        break;
                }
            }
        };
    }

    public static H C(ReactRootView reactRootView) {
        H hF = F(reactRootView);
        if (hF != null) {
            return hF;
        }
        throw new IllegalStateException("View " + reactRootView + " does not have a Fragment set");
    }

    public static H F(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            H h10 = tag instanceof H ? (H) tag : null;
            if (h10 != null) {
                return h10;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static HashSet H(C0903a c0903a) {
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < c0903a.c.size(); i3++) {
            H h10 = ((v0) c0903a.c.get(i3)).f13108b;
            if (h10 != null && c0903a.f13122i) {
                hashSet.add(h10);
            }
        }
        return hashSet;
    }

    public static boolean N(int i3) {
        return Log.isLoggable("FragmentManager", i3);
    }

    public static boolean O(H h10) {
        if (h10.mHasMenu && h10.mMenuVisible) {
            return true;
        }
        boolean zO = false;
        for (H h11 : h10.mChildFragmentManager.c.e()) {
            if (h11 != null) {
                zO = O(h11);
            }
            if (zO) {
                return true;
            }
        }
        return false;
    }

    public static boolean Q(H h10) {
        if (h10 == null) {
            return true;
        }
        AbstractC0924k0 abstractC0924k0 = h10.mFragmentManager;
        return h10.equals(abstractC0924k0.f13002A) && Q(abstractC0924k0.f13039z);
    }

    public static void k0(H h10) {
        if (N(2)) {
            Log.v("FragmentManager", "show: " + h10);
        }
        if (h10.mHidden) {
            h10.mHidden = false;
            h10.mHiddenChanged = !h10.mHiddenChanged;
        }
    }

    public final void A(C0903a c0903a, boolean z10) {
        if (z10 && (this.x == null || this.f13012K)) {
            return;
        }
        y(z10);
        C0903a c0903a2 = this.f13025h;
        if (c0903a2 != null) {
            c0903a2.f12959u = false;
            c0903a2.h();
            if (N(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f13025h + " as part of execSingleAction for action " + c0903a);
            }
            this.f13025h.j(false, false);
            this.f13025h.a(this.f13014M, this.f13015N);
            Iterator it = this.f13025h.c.iterator();
            while (it.hasNext()) {
                H h10 = ((v0) it.next()).f13108b;
                if (h10 != null) {
                    h10.mTransitioning = false;
                }
            }
            this.f13025h = null;
        }
        c0903a.a(this.f13014M, this.f13015N);
        this.f13020b = true;
        try {
            Z(this.f13014M, this.f13015N);
            d();
            m0();
            if (this.f13013L) {
                this.f13013L = false;
                for (t0 t0Var : this.c.d()) {
                    H h11 = t0Var.c;
                    if (h11.mDeferStart) {
                        if (this.f13020b) {
                            this.f13013L = true;
                        } else {
                            h11.mDeferStart = false;
                            t0Var.k();
                        }
                    }
                }
            }
            this.c.f13103b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x021e A[PHI: r15
  0x021e: PHI (r15v14 int) = (r15v13 int), (r15v16 int) binds: [B:103:0x020b, B:107:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x016e  */
    public final void B(ArrayList arrayList, ArrayList arrayList2, int i3, int i10) {
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        int i13;
        int i14;
        int i15 = i3;
        boolean z12 = ((C0903a) arrayList.get(i15)).f13129r;
        ArrayList arrayList3 = this.f13016O;
        if (arrayList3 == null) {
            this.f13016O = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.f13016O;
        u0 u0Var = this.c;
        arrayList4.addAll(u0Var.f());
        H h10 = this.f13002A;
        int i16 = i15;
        boolean z13 = false;
        while (true) {
            int i17 = 1;
            if (i16 >= i10) {
                boolean z14 = z12;
                boolean z15 = z13;
                this.f13016O.clear();
                if (!z14 && this.w >= 1) {
                    for (int i18 = i15; i18 < i10; i18++) {
                        Iterator it = ((C0903a) arrayList.get(i18)).c.iterator();
                        while (it.hasNext()) {
                            H h11 = ((v0) it.next()).f13108b;
                            if (h11 != null && h11.mFragmentManager != null) {
                                u0Var.g(g(h11));
                            }
                        }
                    }
                }
                int i19 = i15;
                while (i19 < i10) {
                    C0903a c0903a = (C0903a) arrayList.get(i19);
                    if (((Boolean) arrayList2.get(i19)).booleanValue()) {
                        c0903a.g(-1);
                        AbstractC0924k0 abstractC0924k0 = c0903a.f12958t;
                        ArrayList arrayList5 = c0903a.c;
                        boolean z16 = true;
                        for (int size = arrayList5.size() - 1; size >= 0; size--) {
                            v0 v0Var = (v0) arrayList5.get(size);
                            H h12 = v0Var.f13108b;
                            if (h12 != null) {
                                h12.mBeingSaved = false;
                                h12.setPopDirection(z16);
                                int i20 = c0903a.f13121h;
                                int i21 = 8194;
                                int i22 = 4097;
                                if (i20 != 4097) {
                                    if (i20 != 8194) {
                                        i21 = 4100;
                                        if (i20 != 8197) {
                                            i22 = 4099;
                                            if (i20 != 4099) {
                                                i21 = i20 != 4100 ? 0 : com.quick.qt.analytics.pro.u.a.f24541z;
                                            } else {
                                                i21 = i22;
                                            }
                                        }
                                    } else {
                                        i21 = i22;
                                    }
                                }
                                h12.setNextTransition(i21);
                                h12.setSharedElementNames(c0903a.f13128q, c0903a.f13127p);
                            }
                            switch (v0Var.f13107a) {
                                case 1:
                                    h12.setAnimations(v0Var.f13109d, v0Var.f13110e, v0Var.f13111f, v0Var.f13112g);
                                    z16 = true;
                                    abstractC0924k0.e0(h12, true);
                                    abstractC0924k0.Y(h12);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + v0Var.f13107a);
                                case 3:
                                    h12.setAnimations(v0Var.f13109d, v0Var.f13110e, v0Var.f13111f, v0Var.f13112g);
                                    abstractC0924k0.a(h12);
                                    z16 = true;
                                    break;
                                case 4:
                                    h12.setAnimations(v0Var.f13109d, v0Var.f13110e, v0Var.f13111f, v0Var.f13112g);
                                    abstractC0924k0.getClass();
                                    k0(h12);
                                    z16 = true;
                                    break;
                                case 5:
                                    h12.setAnimations(v0Var.f13109d, v0Var.f13110e, v0Var.f13111f, v0Var.f13112g);
                                    abstractC0924k0.e0(h12, true);
                                    abstractC0924k0.M(h12);
                                    z16 = true;
                                    break;
                                case 6:
                                    h12.setAnimations(v0Var.f13109d, v0Var.f13110e, v0Var.f13111f, v0Var.f13112g);
                                    abstractC0924k0.c(h12);
                                    z16 = true;
                                    break;
                                case 7:
                                    h12.setAnimations(v0Var.f13109d, v0Var.f13110e, v0Var.f13111f, v0Var.f13112g);
                                    abstractC0924k0.e0(h12, true);
                                    abstractC0924k0.h(h12);
                                    z16 = true;
                                    break;
                                case 8:
                                    abstractC0924k0.i0(null);
                                    z16 = true;
                                    break;
                                case 9:
                                    abstractC0924k0.i0(h12);
                                    z16 = true;
                                    break;
                                case 10:
                                    abstractC0924k0.h0(h12, v0Var.f13113h);
                                    z16 = true;
                                    break;
                            }
                        }
                    } else {
                        c0903a.g(1);
                        AbstractC0924k0 abstractC0924k1 = c0903a.f12958t;
                        ArrayList arrayList6 = c0903a.c;
                        int size2 = arrayList6.size();
                        int i23 = 0;
                        while (i23 < size2) {
                            v0 v0Var2 = (v0) arrayList6.get(i23);
                            H h13 = v0Var2.f13108b;
                            if (h13 != null) {
                                h13.mBeingSaved = false;
                                h13.setPopDirection(false);
                                h13.setNextTransition(c0903a.f13121h);
                                h13.setSharedElementNames(c0903a.f13127p, c0903a.f13128q);
                            }
                            switch (v0Var2.f13107a) {
                                case 1:
                                    i19 = i19;
                                    h13.setAnimations(v0Var2.f13109d, v0Var2.f13110e, v0Var2.f13111f, v0Var2.f13112g);
                                    abstractC0924k1.e0(h13, false);
                                    abstractC0924k1.a(h13);
                                    i23++;
                                    i19 = i19;
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + v0Var2.f13107a);
                                case 3:
                                    h13.setAnimations(v0Var2.f13109d, v0Var2.f13110e, v0Var2.f13111f, v0Var2.f13112g);
                                    abstractC0924k1.Y(h13);
                                    i23++;
                                    i19 = i19;
                                    break;
                                case 4:
                                    h13.setAnimations(v0Var2.f13109d, v0Var2.f13110e, v0Var2.f13111f, v0Var2.f13112g);
                                    abstractC0924k1.M(h13);
                                    i23++;
                                    i19 = i19;
                                    break;
                                case 5:
                                    h13.setAnimations(v0Var2.f13109d, v0Var2.f13110e, v0Var2.f13111f, v0Var2.f13112g);
                                    abstractC0924k1.e0(h13, false);
                                    k0(h13);
                                    i23++;
                                    i19 = i19;
                                    break;
                                case 6:
                                    h13.setAnimations(v0Var2.f13109d, v0Var2.f13110e, v0Var2.f13111f, v0Var2.f13112g);
                                    abstractC0924k1.h(h13);
                                    i23++;
                                    i19 = i19;
                                    break;
                                case 7:
                                    h13.setAnimations(v0Var2.f13109d, v0Var2.f13110e, v0Var2.f13111f, v0Var2.f13112g);
                                    abstractC0924k1.e0(h13, false);
                                    abstractC0924k1.c(h13);
                                    i23++;
                                    i19 = i19;
                                    break;
                                case 8:
                                    abstractC0924k1.i0(h13);
                                    i23++;
                                    i19 = i19;
                                    break;
                                case 9:
                                    abstractC0924k1.i0(null);
                                    i23++;
                                    i19 = i19;
                                    break;
                                case 10:
                                    abstractC0924k1.h0(h13, v0Var2.f13114i);
                                    i23++;
                                    i19 = i19;
                                    break;
                            }
                        }
                    }
                    i19++;
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i10 - 1)).booleanValue();
                ArrayList<com.ugreen.mimi.presentation.b> arrayList7 = this.f13030o;
                if (z15 && !arrayList7.isEmpty()) {
                    LinkedHashSet<H> linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(H((C0903a) it2.next()));
                    }
                    if (this.f13025h == null) {
                        for (com.ugreen.mimi.presentation.b bVar : arrayList7) {
                            for (H h14 : linkedHashSet) {
                                bVar.getClass();
                            }
                        }
                        for (com.ugreen.mimi.presentation.b bVar2 : arrayList7) {
                            for (H h15 : linkedHashSet) {
                                bVar2.getClass();
                            }
                        }
                    }
                }
                for (int i24 = i15; i24 < i10; i24++) {
                    C0903a c0903a2 = (C0903a) arrayList.get(i24);
                    if (zBooleanValue) {
                        for (int size3 = c0903a2.c.size() - 1; size3 >= 0; size3--) {
                            H h16 = ((v0) c0903a2.c.get(size3)).f13108b;
                            if (h16 != null) {
                                g(h16).k();
                            }
                        }
                    } else {
                        Iterator it3 = c0903a2.c.iterator();
                        while (it3.hasNext()) {
                            H h17 = ((v0) it3.next()).f13108b;
                            if (h17 != null) {
                                g(h17).k();
                            }
                        }
                    }
                }
                S(this.w, true);
                for (C0933q c0933q : f(arrayList, i15, i10)) {
                    c0933q.f13077e = zBooleanValue;
                    c0933q.l();
                    c0933q.e();
                }
                while (i15 < i10) {
                    C0903a c0903a3 = (C0903a) arrayList.get(i15);
                    if (((Boolean) arrayList2.get(i15)).booleanValue() && c0903a3.f12960v >= 0) {
                        c0903a3.f12960v = -1;
                    }
                    if (c0903a3.f13130s != null) {
                        for (int i25 = 0; i25 < c0903a3.f13130s.size(); i25++) {
                            ((Runnable) c0903a3.f13130s.get(i25)).run();
                        }
                        c0903a3.f13130s = null;
                    }
                    i15++;
                }
                if (z15) {
                    for (int i26 = 0; i26 < arrayList7.size(); i26++) {
                        MimiProfileActivity mimiProfileActivity = ((com.ugreen.mimi.presentation.b) arrayList7.get(i26)).f29343a;
                        int i27 = MimiProfileActivity.j;
                        if (mimiProfileActivity.getSupportFragmentManager().I() == 0 && mimiProfileActivity.getSupportFragmentManager().D(R.id.mimi_container_fragment) == null && !mimiProfileActivity.isFinishing()) {
                            mimiProfileActivity.finish();
                        }
                    }
                    return;
                }
                return;
            }
            C0903a c0903a4 = (C0903a) arrayList.get(i16);
            if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                z10 = z12;
                i11 = i16;
                z11 = z13;
                int i28 = 1;
                ArrayList arrayList8 = this.f13016O;
                ArrayList arrayList9 = c0903a4.c;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    v0 v0Var3 = (v0) arrayList9.get(size4);
                    int i29 = v0Var3.f13107a;
                    if (i29 != i28) {
                        if (i29 != 3) {
                            switch (i29) {
                                case 6:
                                    arrayList8.add(v0Var3.f13108b);
                                    break;
                                case 8:
                                    h10 = null;
                                    break;
                                case 9:
                                    h10 = v0Var3.f13108b;
                                    break;
                                case 10:
                                    v0Var3.f13114i = v0Var3.f13113h;
                                    break;
                            }
                        } else {
                            arrayList8.add(v0Var3.f13108b);
                        }
                        size4--;
                        i28 = 1;
                    }
                    arrayList8.remove(v0Var3.f13108b);
                    size4--;
                    i28 = 1;
                }
            } else {
                ArrayList arrayList10 = this.f13016O;
                ArrayList arrayList11 = c0903a4.c;
                int i30 = 0;
                while (i30 < arrayList11.size()) {
                    v0 v0Var4 = (v0) arrayList11.get(i30);
                    boolean z17 = z12;
                    int i31 = v0Var4.f13107a;
                    if (i31 != i17) {
                        i12 = i16;
                        if (i31 != 2) {
                            if (i31 == 3 || i31 == 6) {
                                arrayList10.remove(v0Var4.f13108b);
                                H h18 = v0Var4.f13108b;
                                if (h18 == h10) {
                                    arrayList11.add(i30, new v0(9, h18));
                                    i30++;
                                    h10 = null;
                                }
                                i13 = 1;
                            } else if (i31 == 7) {
                                i13 = 1;
                            } else if (i31 == 8) {
                                arrayList11.add(i30, new v0(h10, 9, 0));
                                v0Var4.c = true;
                                i30++;
                                h10 = v0Var4.f13108b;
                            }
                            i13 = 1;
                        } else {
                            H h19 = v0Var4.f13108b;
                            int i32 = h19.mContainerId;
                            int size5 = arrayList10.size() - 1;
                            boolean z18 = false;
                            while (size5 >= 0) {
                                int i33 = size5;
                                H h20 = (H) arrayList10.get(size5);
                                boolean z19 = z13;
                                if (h20.mContainerId != i32) {
                                    i32 = i32;
                                } else if (h20 == h19) {
                                    i32 = i32;
                                    z18 = true;
                                } else {
                                    if (h20 == h10) {
                                        i14 = 0;
                                        arrayList11.add(i30, new v0(h20, 9, 0));
                                        i30++;
                                        h10 = null;
                                    } else {
                                        i14 = 0;
                                    }
                                    v0 v0Var5 = new v0(h20, 3, i14);
                                    v0Var5.f13109d = v0Var4.f13109d;
                                    v0Var5.f13111f = v0Var4.f13111f;
                                    v0Var5.f13110e = v0Var4.f13110e;
                                    v0Var5.f13112g = v0Var4.f13112g;
                                    arrayList11.add(i30, v0Var5);
                                    arrayList10.remove(h20);
                                    i30++;
                                    h10 = h10;
                                }
                                size5 = i33 - 1;
                                i32 = i32;
                                z13 = z19;
                            }
                            z13 = z13;
                            i13 = 1;
                            if (z18) {
                                arrayList11.remove(i30);
                                i30--;
                            } else {
                                v0Var4.f13107a = 1;
                                v0Var4.c = true;
                                arrayList10.add(h19);
                            }
                        }
                        i30 += i13;
                        i17 = i13;
                        z12 = z17;
                        i16 = i12;
                        z13 = z13;
                    } else {
                        i12 = i16;
                        i13 = i17;
                    }
                    z13 = z13;
                    arrayList10.add(v0Var4.f13108b);
                    i30 += i13;
                    i17 = i13;
                    z12 = z17;
                    i16 = i12;
                    z13 = z13;
                }
                z10 = z12;
                i11 = i16;
                z11 = z13;
            }
            z13 = z11 || c0903a4.f13122i;
            i16 = i11 + 1;
            z12 = z10;
        }
    }

    public final H D(int i3) {
        u0 u0Var = this.c;
        ArrayList arrayList = u0Var.f13102a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            H h10 = (H) arrayList.get(size);
            if (h10 != null && h10.mFragmentId == i3) {
                return h10;
            }
        }
        for (t0 t0Var : u0Var.f13103b.values()) {
            if (t0Var != null) {
                H h11 = t0Var.c;
                if (h11.mFragmentId == i3) {
                    return h11;
                }
            }
        }
        return null;
    }

    public final H E(String str) {
        u0 u0Var = this.c;
        ArrayList arrayList = u0Var.f13102a;
        if (str != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                H h10 = (H) arrayList.get(size);
                if (h10 != null && str.equals(h10.mTag)) {
                    return h10;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (t0 t0Var : u0Var.f13103b.values()) {
            if (t0Var != null) {
                H h11 = t0Var.c;
                if (str.equals(h11.mTag)) {
                    return h11;
                }
            }
        }
        return null;
    }

    public final void G() {
        for (C0933q c0933q : e()) {
            if (c0933q.f13078f) {
                if (N(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c0933q.f13078f = false;
                c0933q.e();
            }
        }
    }

    public final int I() {
        return this.f13021d.size() + (this.f13025h != null ? 1 : 0);
    }

    public final ViewGroup J(H h10) {
        ViewGroup viewGroup = h10.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (h10.mContainerId <= 0 || !this.f13038y.c()) {
            return null;
        }
        View viewB = this.f13038y.b(h10.mContainerId);
        if (viewB instanceof ViewGroup) {
            return (ViewGroup) viewB;
        }
        return null;
    }

    public final C0904a0 K() {
        H h10 = this.f13039z;
        return h10 != null ? h10.mFragmentManager.K() : this.f13003B;
    }

    public final b3.s L() {
        H h10 = this.f13039z;
        return h10 != null ? h10.mFragmentManager.L() : this.f13004C;
    }

    public final void M(H h10) {
        if (N(2)) {
            Log.v("FragmentManager", "hide: " + h10);
        }
        if (h10.mHidden) {
            return;
        }
        h10.mHidden = true;
        h10.mHiddenChanged = true ^ h10.mHiddenChanged;
        j0(h10);
    }

    public final boolean P() {
        H h10 = this.f13039z;
        if (h10 == null) {
            return true;
        }
        return h10.isAdded() && this.f13039z.getParentFragmentManager().P();
    }

    public final boolean R() {
        return this.f13010I || this.f13011J;
    }

    public final void S(int i3, boolean z10) {
        S s10;
        if (this.x == null && i3 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i3 != this.w) {
            this.w = i3;
            u0 u0Var = this.c;
            HashMap map = u0Var.f13103b;
            Iterator it = u0Var.f13102a.iterator();
            while (it.hasNext()) {
                t0 t0Var = (t0) map.get(((H) it.next()).mWho);
                if (t0Var != null) {
                    t0Var.k();
                }
            }
            for (t0 t0Var2 : map.values()) {
                if (t0Var2 != null) {
                    t0Var2.k();
                    H h10 = t0Var2.c;
                    if (h10.mRemoving && !h10.isInBackStack()) {
                        if (h10.mBeingSaved && !u0Var.c.containsKey(h10.mWho)) {
                            u0Var.i(h10.mWho, t0Var2.n());
                        }
                        u0Var.h(t0Var2);
                    }
                }
            }
            for (t0 t0Var3 : u0Var.d()) {
                H h11 = t0Var3.c;
                if (h11.mDeferStart) {
                    if (this.f13020b) {
                        this.f13013L = true;
                    } else {
                        h11.mDeferStart = false;
                        t0Var3.k();
                    }
                }
            }
            if (this.f13009H && (s10 = this.x) != null && this.w == 7) {
                ((L) s10).f12934e.invalidateMenu();
                this.f13009H = false;
            }
        }
    }

    public final void T() {
        if (this.x == null) {
            return;
        }
        this.f13010I = false;
        this.f13011J = false;
        this.f13017P.f13058g = false;
        for (H h10 : this.c.f()) {
            if (h10 != null) {
                h10.noteStateNotSaved();
            }
        }
    }

    public final boolean U() {
        return V(-1, 0);
    }

    public final boolean V(int i3, int i10) {
        z(false);
        y(true);
        H h10 = this.f13002A;
        if (h10 != null && i3 < 0 && h10.getChildFragmentManager().U()) {
            return true;
        }
        boolean zW = W(this.f13014M, this.f13015N, null, i3, i10);
        if (zW) {
            this.f13020b = true;
            try {
                Z(this.f13014M, this.f13015N);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        m0();
        boolean z10 = this.f13013L;
        u0 u0Var = this.c;
        if (z10) {
            this.f13013L = false;
            for (t0 t0Var : u0Var.d()) {
                H h11 = t0Var.c;
                if (h11.mDeferStart) {
                    if (this.f13020b) {
                        this.f13013L = true;
                    } else {
                        h11.mDeferStart = false;
                        t0Var.k();
                    }
                }
            }
        }
        u0Var.f13103b.values().removeAll(Collections.singleton(null));
        return zW;
    }

    public final boolean W(ArrayList arrayList, ArrayList arrayList2, String str, int i3, int i10) {
        boolean z10 = (i10 & 1) != 0;
        int size = -1;
        if (!this.f13021d.isEmpty()) {
            if (str != null || i3 >= 0) {
                int size2 = this.f13021d.size() - 1;
                while (size2 >= 0) {
                    C0903a c0903a = (C0903a) this.f13021d.get(size2);
                    if ((str != null && str.equals(c0903a.k)) || (i3 >= 0 && i3 == c0903a.f12960v)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z10) {
                    size = size2;
                    while (size > 0) {
                        C0903a c0903a2 = (C0903a) this.f13021d.get(size - 1);
                        if ((str == null || !str.equals(c0903a2.k)) && (i3 < 0 || i3 != c0903a2.f12960v)) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.f13021d.size() - 1) {
                    size = size2 + 1;
                }
            } else {
                size = z10 ? 0 : this.f13021d.size() - 1;
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f13021d.size() - 1; size3 >= size; size3--) {
            arrayList.add((C0903a) this.f13021d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void X(Bundle bundle, String str, H h10) {
        if (h10.mFragmentManager == this) {
            bundle.putString(str, h10.mWho);
        } else {
            l0(new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", h10, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void Y(H h10) {
        if (N(2)) {
            Log.v("FragmentManager", "remove: " + h10 + " nesting=" + h10.mBackStackNesting);
        }
        boolean zIsInBackStack = h10.isInBackStack();
        if (h10.mDetached && zIsInBackStack) {
            return;
        }
        u0 u0Var = this.c;
        synchronized (u0Var.f13102a) {
            u0Var.f13102a.remove(h10);
        }
        h10.mAdded = false;
        if (O(h10)) {
            this.f13009H = true;
        }
        h10.mRemoving = true;
        j0(h10);
    }

    public final void Z(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i3 = 0;
        int i10 = 0;
        while (i3 < size) {
            if (!((C0903a) arrayList.get(i3)).f13129r) {
                if (i10 != i3) {
                    B(arrayList, arrayList2, i10, i3);
                }
                i10 = i3 + 1;
                if (((Boolean) arrayList2.get(i3)).booleanValue()) {
                    while (i10 < size && ((Boolean) arrayList2.get(i10)).booleanValue() && !((C0903a) arrayList.get(i10)).f13129r) {
                        i10++;
                    }
                }
                B(arrayList, arrayList2, i3, i10);
                i3 = i10 - 1;
            }
            i3++;
        }
        if (i10 != size) {
            B(arrayList, arrayList2, i10, size);
        }
    }

    public final t0 a(H h10) {
        String str = h10.mPreviousWho;
        if (str != null) {
            A0.c.d(h10, str);
        }
        if (N(2)) {
            Log.v("FragmentManager", "add: " + h10);
        }
        t0 t0VarG = g(h10);
        h10.mFragmentManager = this;
        u0 u0Var = this.c;
        u0Var.g(t0VarG);
        if (!h10.mDetached) {
            u0Var.a(h10);
            h10.mRemoving = false;
            if (h10.mView == null) {
                h10.mHiddenChanged = false;
            }
            if (O(h10)) {
                this.f13009H = true;
            }
        }
        return t0VarG;
    }

    public final void a0(Bundle bundle) {
        N n6;
        int i3;
        boolean z10;
        int i10;
        t0 t0Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.x.f12946b.getClassLoader());
                this.f13028m.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.x.f12946b.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        u0 u0Var = this.c;
        HashMap map2 = u0Var.c;
        HashMap map3 = u0Var.f13103b;
        map2.clear();
        map2.putAll(map);
        C0928m0 c0928m0 = (C0928m0) bundle.getParcelable("state");
        if (c0928m0 == null) {
            return;
        }
        map3.clear();
        Iterator it = c0928m0.f13044a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            n6 = this.f13031p;
            i3 = 2;
            if (!zHasNext) {
                break;
            }
            Bundle bundleI = u0Var.i((String) it.next(), null);
            if (bundleI != null) {
                H h10 = (H) this.f13017P.f13054b.get(((q0) bundleI.getParcelable("state")).f13080b);
                if (h10 != null) {
                    if (N(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + h10);
                    }
                    t0Var = new t0(n6, u0Var, h10, bundleI);
                } else {
                    t0Var = new t0(this.f13031p, this.c, this.x.f12946b.getClassLoader(), K(), bundleI);
                }
                H h11 = t0Var.c;
                h11.mSavedFragmentState = bundleI;
                h11.mFragmentManager = this;
                if (N(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + h11.mWho + "): " + h11);
                }
                t0Var.l(this.x.f12946b.getClassLoader());
                u0Var.g(t0Var);
                t0Var.f13100e = this.w;
            }
        }
        C0930n0 c0930n0 = this.f13017P;
        c0930n0.getClass();
        Iterator it2 = new ArrayList(c0930n0.f13054b.values()).iterator();
        while (true) {
            z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            H h12 = (H) it2.next();
            if (map3.get(h12.mWho) == null) {
                if (N(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + h12 + " that was not found in the set of active Fragments " + c0928m0.f13044a);
                }
                this.f13017P.m(h12);
                h12.mFragmentManager = this;
                t0 t0Var2 = new t0(n6, u0Var, h12);
                t0Var2.f13100e = 1;
                t0Var2.k();
                h12.mRemoving = true;
                t0Var2.k();
            }
        }
        ArrayList<String> arrayList = c0928m0.f13045b;
        u0Var.f13102a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                H hB = u0Var.b(str3);
                if (hB == null) {
                    throw new IllegalStateException(androidx.compose.foundation.text.o.C("No instantiated fragment for (", str3, ")"));
                }
                if (N(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + hB);
                }
                u0Var.a(hB);
            }
        }
        if (c0928m0.c != null) {
            this.f13021d = new ArrayList(c0928m0.c.length);
            int i11 = 0;
            while (true) {
                C0905b[] c0905bArr = c0928m0.c;
                if (i11 >= c0905bArr.length) {
                    break;
                }
                C0905b c0905b = c0905bArr[i11];
                ArrayList arrayList2 = c0905b.f12964b;
                C0903a c0903a = new C0903a(this);
                int[] iArr = c0905b.f12963a;
                int i12 = 0;
                int i13 = 0;
                while (i12 < iArr.length) {
                    v0 v0Var = new v0();
                    int i14 = i12 + 1;
                    int i15 = i3;
                    v0Var.f13107a = iArr[i12];
                    if (N(i15)) {
                        Log.v("FragmentManager", "Instantiate " + c0903a + " op #" + i13 + " base fragment #" + iArr[i14]);
                    }
                    v0Var.f13113h = Lifecycle$State.values()[c0905b.c[i13]];
                    v0Var.f13114i = Lifecycle$State.values()[c0905b.f12965d[i13]];
                    int i16 = i12 + 2;
                    v0Var.c = iArr[i14] != 0 ? z10 : false;
                    int i17 = iArr[i16];
                    v0Var.f13109d = i17;
                    int i18 = iArr[i12 + 3];
                    v0Var.f13110e = i18;
                    int i19 = i12 + 5;
                    int i20 = iArr[i12 + 4];
                    v0Var.f13111f = i20;
                    i12 += 6;
                    int[] iArr2 = iArr;
                    int i21 = iArr2[i19];
                    v0Var.f13112g = i21;
                    c0903a.f13117d = i17;
                    c0903a.f13118e = i18;
                    c0903a.f13119f = i20;
                    c0903a.f13120g = i21;
                    c0903a.b(v0Var);
                    i13++;
                    i3 = i15;
                    iArr = iArr2;
                    z10 = true;
                }
                int i22 = i3;
                c0903a.f13121h = c0905b.f12966e;
                c0903a.k = c0905b.f12967f;
                c0903a.f13122i = true;
                c0903a.f13123l = c0905b.f12969h;
                c0903a.f13124m = c0905b.f12970i;
                c0903a.f13125n = c0905b.j;
                c0903a.f13126o = c0905b.k;
                c0903a.f13127p = c0905b.f12971l;
                c0903a.f13128q = c0905b.f12972m;
                c0903a.f13129r = c0905b.f12973n;
                c0903a.f12960v = c0905b.f12968g;
                for (int i23 = 0; i23 < arrayList2.size(); i23++) {
                    String str4 = (String) arrayList2.get(i23);
                    if (str4 != null) {
                        ((v0) c0903a.c.get(i23)).f13108b = u0Var.b(str4);
                    }
                }
                c0903a.g(1);
                if (N(i22)) {
                    StringBuilder sbP = D0.c.p(i11, "restoreAllState: back stack #", " (index ");
                    sbP.append(c0903a.f12960v);
                    sbP.append("): ");
                    sbP.append(c0903a);
                    Log.v("FragmentManager", sbP.toString());
                    PrintWriter printWriter = new PrintWriter(new G0());
                    c0903a.m("  ", printWriter, false);
                    printWriter.close();
                }
                this.f13021d.add(c0903a);
                i11++;
                i3 = i22;
                z10 = true;
            }
            i10 = 0;
        } else {
            i10 = 0;
            this.f13021d = new ArrayList();
        }
        this.k.set(c0928m0.f13046d);
        String str5 = c0928m0.f13047e;
        if (str5 != null) {
            H hB2 = u0Var.b(str5);
            this.f13002A = hB2;
            r(hB2);
        }
        ArrayList arrayList3 = c0928m0.f13048f;
        if (arrayList3 != null) {
            for (int i24 = i10; i24 < arrayList3.size(); i24++) {
                this.f13027l.put((String) arrayList3.get(i24), (C0907c) c0928m0.f13049g.get(i24));
            }
        }
        this.f13008G = new ArrayDeque(c0928m0.f13050h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(S s10, P p3, H h10) {
        String strP;
        androidx.p011lifecycle.C c;
        if (this.x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.x = s10;
        this.f13038y = p3;
        this.f13039z = h10;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f13032q;
        if (h10 != null) {
            copyOnWriteArrayList.add(new C0908c0(h10));
        } else if (s10 instanceof o0) {
            copyOnWriteArrayList.add((o0) s10);
        }
        if (this.f13039z != null) {
            m0();
        }
        if (s10 instanceof androidx.activity.H) {
            androidx.activity.H h11 = (androidx.activity.H) s10;
            androidx.activity.F onBackPressedDispatcher = h11.getOnBackPressedDispatcher();
            this.f13024g = onBackPressedDispatcher;
            if (h10 != null) {
                c = h11;
                c = h10;
            }
            c = h11;
            onBackPressedDispatcher.a(c, this.j);
        }
        if (h10 != null) {
            C0930n0 c0930n0 = h10.mFragmentManager.f13017P;
            HashMap map = c0930n0.c;
            C0930n0 c0930n1 = (C0930n0) map.get(h10.mWho);
            if (c0930n1 == null) {
                c0930n1 = new C0930n0(c0930n0.f13056e);
                map.put(h10.mWho, c0930n1);
            }
            this.f13017P = c0930n1;
        } else if (s10 instanceof androidx.p011lifecycle.o0) {
            androidx.p011lifecycle.n0 store = ((androidx.p011lifecycle.o0) s10).getViewModelStore();
            kotlin.jvm.internal.h.g(store, "store");
            C0.a defaultCreationExtras = C0.a.f521b;
            kotlin.jvm.internal.h.g(defaultCreationExtras, "defaultCreationExtras");
            com.google.common.reflect.x xVar = new com.google.common.reflect.x(store, C0930n0.f13053h, defaultCreationExtras);
            InterfaceC1944d interfaceC1944dF = ve.a.F(C0930n0.class);
            String strV = interfaceC1944dF.v();
            if (strV == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f13017P = (C0930n0) xVar.t(interfaceC1944dF, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strV));
        } else {
            this.f13017P = new C0930n0(false);
        }
        this.f13017P.f13058g = R();
        this.c.f13104d = this.f13017P;
        Object obj = this.x;
        if ((obj instanceof androidx.p012savedstate.h) && h10 == null) {
            androidx.p012savedstate.f savedStateRegistry = ((androidx.p012savedstate.h) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new I(this, 1));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                a0(bundleA);
            }
        }
        Object obj2 = this.x;
        if (obj2 instanceof androidx.activity.result.l) {
            androidx.activity.result.k activityResultRegistry = ((androidx.activity.result.l) obj2).getActivityResultRegistry();
            if (h10 != null) {
                strP = d1.p(h10.mWho, ":", new StringBuilder());
            } else {
                strP = "";
            }
            String strK = D0.c.k("FragmentManager:", strP);
            this.f13005D = activityResultRegistry.d(androidx.compose.foundation.text.o.m(strK, "StartActivityForResult"), new C0910d0(3), new X(this, 1));
            this.f13006E = activityResultRegistry.d(androidx.compose.foundation.text.o.m(strK, "StartIntentSenderForResult"), new C0910d0(0), new X(this, 2));
            this.f13007F = activityResultRegistry.d(androidx.compose.foundation.text.o.m(strK, "RequestPermissions"), new C0910d0(1), new X(this, 0));
        }
        Object obj3 = this.x;
        if (obj3 instanceof p069f0.c) {
            ((p069f0.c) obj3).addOnConfigurationChangedListener(this.f13033r);
        }
        Object obj4 = this.x;
        if (obj4 instanceof p069f0.d) {
            ((p069f0.d) obj4).addOnTrimMemoryListener(this.f13034s);
        }
        Object obj5 = this.x;
        if (obj5 instanceof p055e0.m) {
            ((p055e0.m) obj5).addOnMultiWindowModeChangedListener(this.f13035t);
        }
        Object obj6 = this.x;
        if (obj6 instanceof p055e0.n) {
            ((p055e0.n) obj6).addOnPictureInPictureModeChangedListener(this.f13036u);
        }
        Object obj7 = this.x;
        if ((obj7 instanceof InterfaceC0889o) && h10 == null) {
            ((InterfaceC0889o) obj7).addMenuProvider(this.f13037v);
        }
    }

    public final Bundle b0() {
        ArrayList arrayList;
        C0905b[] c0905bArr;
        Bundle bundle = new Bundle();
        G();
        w();
        z(true);
        this.f13010I = true;
        this.f13017P.f13058g = true;
        u0 u0Var = this.c;
        u0Var.getClass();
        HashMap map = u0Var.f13103b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (t0 t0Var : map.values()) {
            if (t0Var != null) {
                H h10 = t0Var.c;
                u0Var.i(h10.mWho, t0Var.n());
                arrayList2.add(h10.mWho);
                if (N(2)) {
                    Log.v("FragmentManager", "Saved state of " + h10 + ": " + h10.mSavedFragmentState);
                }
            }
        }
        HashMap map2 = this.c.c;
        if (!map2.isEmpty()) {
            u0 u0Var2 = this.c;
            synchronized (u0Var2.f13102a) {
                try {
                    if (u0Var2.f13102a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(u0Var2.f13102a.size());
                        for (H h11 : u0Var2.f13102a) {
                            arrayList.add(h11.mWho);
                            if (N(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + h11.mWho + "): " + h11);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = this.f13021d.size();
            if (size > 0) {
                c0905bArr = new C0905b[size];
                for (int i3 = 0; i3 < size; i3++) {
                    c0905bArr[i3] = new C0905b((C0903a) this.f13021d.get(i3));
                    if (N(2)) {
                        StringBuilder sbP = D0.c.p(i3, "saveAllState: adding back stack #", ": ");
                        sbP.append(this.f13021d.get(i3));
                        Log.v("FragmentManager", sbP.toString());
                    }
                }
            } else {
                c0905bArr = null;
            }
            C0928m0 c0928m0 = new C0928m0();
            c0928m0.f13047e = null;
            ArrayList arrayList3 = new ArrayList();
            c0928m0.f13048f = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            c0928m0.f13049g = arrayList4;
            c0928m0.f13044a = arrayList2;
            c0928m0.f13045b = arrayList;
            c0928m0.c = c0905bArr;
            c0928m0.f13046d = this.k.get();
            H h12 = this.f13002A;
            if (h12 != null) {
                c0928m0.f13047e = h12.mWho;
            }
            arrayList3.addAll(this.f13027l.keySet());
            arrayList4.addAll(this.f13027l.values());
            c0928m0.f13050h = new ArrayList(this.f13008G);
            bundle.putParcelable("state", c0928m0);
            for (String str : this.f13028m.keySet()) {
                bundle.putBundle(D0.c.k("result_", str), (Bundle) this.f13028m.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(D0.c.k("fragment_", str2), (Bundle) map2.get(str2));
            }
        } else if (N(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void c(H h10) {
        if (N(2)) {
            Log.v("FragmentManager", "attach: " + h10);
        }
        if (h10.mDetached) {
            h10.mDetached = false;
            if (h10.mAdded) {
                return;
            }
            this.c.a(h10);
            if (N(2)) {
                Log.v("FragmentManager", "add from attach: " + h10);
            }
            if (O(h10)) {
                this.f13009H = true;
            }
        }
    }

    public final G c0(H h10) {
        t0 t0Var = (t0) this.c.f13103b.get(h10.mWho);
        if (t0Var != null) {
            H h11 = t0Var.c;
            if (h11.equals(h10)) {
                if (h11.mState > -1) {
                    return new G(t0Var.n());
                }
                return null;
            }
        }
        l0(new IllegalStateException(androidx.compose.foundation.text.o.l("Fragment ", h10, " is not currently in the FragmentManager")));
        throw null;
    }

    public final void d() {
        this.f13020b = false;
        this.f13015N.clear();
        this.f13014M.clear();
    }

    public final void d0() {
        synchronized (this.f13019a) {
            try {
                if (this.f13019a.size() == 1) {
                    this.x.c.removeCallbacks(this.f13018Q);
                    this.x.c.post(this.f13018Q);
                    m0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet e() {
        C0933q c0933q;
        HashSet hashSet = new HashSet();
        Iterator it = this.c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((t0) it.next()).c.mContainer;
            if (viewGroup != null) {
                b3.s factory = L();
                kotlin.jvm.internal.h.g(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0933q) {
                    c0933q = (C0933q) tag;
                } else {
                    c0933q = new C0933q(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c0933q);
                }
                hashSet.add(c0933q);
            }
        }
        return hashSet;
    }

    public final void e0(H h10, boolean z10) {
        ViewGroup viewGroupJ = J(h10);
        if (viewGroupJ == null || !(viewGroupJ instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupJ).setDrawDisappearingViewsLast(!z10);
    }

    public final HashSet f(ArrayList arrayList, int i3, int i10) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i3 < i10) {
            Iterator it = ((C0903a) arrayList.get(i3)).c.iterator();
            while (it.hasNext()) {
                H h10 = ((v0) it.next()).f13108b;
                if (h10 != null && (viewGroup = h10.mContainer) != null) {
                    hashSet.add(C0933q.j(viewGroup, this));
                }
            }
            i3++;
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final void f0(String str, Bundle bundle) {
        C0916g0 c0916g0 = (C0916g0) this.f13029n.get(str);
        if (c0916g0 != null) {
            if (c0916g0.f12992a.b().isAtLeast(Lifecycle$State.STARTED)) {
                c0916g0.a(str, bundle);
            } else {
                this.f13028m.put(str, bundle);
            }
        } else {
            this.f13028m.put(str, bundle);
        }
        if (N(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    public final t0 g(H h10) {
        String str = h10.mWho;
        u0 u0Var = this.c;
        t0 t0Var = (t0) u0Var.f13103b.get(str);
        if (t0Var != null) {
            return t0Var;
        }
        t0 t0Var2 = new t0(this.f13031p, u0Var, h10);
        t0Var2.l(this.x.f12946b.getClassLoader());
        t0Var2.f13100e = this.w;
        return t0Var2;
    }

    public final void g0(String str, androidx.p011lifecycle.C c, p0 p0Var) {
        AbstractC0960s lifecycle = c.getLifecycle();
        if (lifecycle.b() == Lifecycle$State.DESTROYED) {
            return;
        }
        C0906b0 c0906b0 = new C0906b0(this, str, p0Var, lifecycle);
        C0916g0 c0916g0 = (C0916g0) this.f13029n.put(str, new C0916g0(lifecycle, p0Var, c0906b0));
        if (c0916g0 != null) {
            c0916g0.f12992a.c(c0916g0.c);
        }
        if (N(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + p0Var);
        }
        lifecycle.a(c0906b0);
    }

    public final void h(H h10) {
        if (N(2)) {
            Log.v("FragmentManager", "detach: " + h10);
        }
        if (h10.mDetached) {
            return;
        }
        h10.mDetached = true;
        if (h10.mAdded) {
            if (N(2)) {
                Log.v("FragmentManager", "remove from detach: " + h10);
            }
            u0 u0Var = this.c;
            synchronized (u0Var.f13102a) {
                u0Var.f13102a.remove(h10);
            }
            h10.mAdded = false;
            if (O(h10)) {
                this.f13009H = true;
            }
            j0(h10);
        }
    }

    public final void h0(H h10, Lifecycle$State lifecycle$State) {
        if (h10.equals(this.c.b(h10.mWho)) && (h10.mHost == null || h10.mFragmentManager == this)) {
            h10.mMaxState = lifecycle$State;
            return;
        }
        throw new IllegalArgumentException("Fragment " + h10 + " is not an active fragment of FragmentManager " + this);
    }

    public final void i(boolean z10, Configuration configuration) {
        if (z10 && (this.x instanceof p069f0.c)) {
            l0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (H h10 : this.c.f()) {
            if (h10 != null) {
                h10.performConfigurationChanged(configuration);
                if (z10) {
                    h10.mChildFragmentManager.i(true, configuration);
                }
            }
        }
    }

    public final void i0(H h10) {
        if (h10 != null) {
            if (!h10.equals(this.c.b(h10.mWho)) || (h10.mHost != null && h10.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + h10 + " is not an active fragment of FragmentManager " + this);
            }
        }
        H h11 = this.f13002A;
        this.f13002A = h10;
        r(h11);
        r(this.f13002A);
    }

    public final boolean j(MenuItem menuItem) {
        if (this.w < 1) {
            return false;
        }
        for (H h10 : this.c.f()) {
            if (h10 != null && h10.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void j0(H h10) {
        ViewGroup viewGroupJ = J(h10);
        if (viewGroupJ != null) {
            if (h10.getPopExitAnim() + h10.getPopEnterAnim() + h10.getExitAnim() + h10.getEnterAnim() > 0) {
                if (viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupJ.setTag(R.id.visible_removing_fragment_view_tag, h10);
                }
                ((H) viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(h10.getPopDirection());
            }
        }
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        if (this.w < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (H h10 : this.c.f()) {
            if (h10 != null && h10.isMenuVisible() && h10.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(h10);
                z10 = true;
            }
        }
        if (this.f13022e != null) {
            for (int i3 = 0; i3 < this.f13022e.size(); i3++) {
                H h11 = (H) this.f13022e.get(i3);
                if (arrayList == null || !arrayList.contains(h11)) {
                    h11.onDestroyOptionsMenu();
                }
            }
        }
        this.f13022e = arrayList;
        return z10;
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.f13012K = true;
        z(true);
        w();
        S s10 = this.x;
        boolean z10 = s10 instanceof androidx.p011lifecycle.o0;
        u0 u0Var = this.c;
        if (z10) {
            zIsChangingConfigurations = u0Var.f13104d.f13057f;
        } else {
            M m2 = s10.f12946b;
            if (m2 != null) {
                zIsChangingConfigurations = true ^ m2.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.f13027l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0907c) it.next()).f12977a.iterator();
                while (it2.hasNext()) {
                    u0Var.f13104d.k((String) it2.next(), false);
                }
            }
        }
        u(-1);
        Object obj = this.x;
        if (obj instanceof p069f0.d) {
            ((p069f0.d) obj).removeOnTrimMemoryListener(this.f13034s);
        }
        Object obj2 = this.x;
        if (obj2 instanceof p069f0.c) {
            ((p069f0.c) obj2).removeOnConfigurationChangedListener(this.f13033r);
        }
        Object obj3 = this.x;
        if (obj3 instanceof p055e0.m) {
            ((p055e0.m) obj3).removeOnMultiWindowModeChangedListener(this.f13035t);
        }
        Object obj4 = this.x;
        if (obj4 instanceof p055e0.n) {
            ((p055e0.n) obj4).removeOnPictureInPictureModeChangedListener(this.f13036u);
        }
        Object obj5 = this.x;
        if ((obj5 instanceof InterfaceC0889o) && this.f13039z == null) {
            ((InterfaceC0889o) obj5).removeMenuProvider(this.f13037v);
        }
        this.x = null;
        this.f13038y = null;
        this.f13039z = null;
        if (this.f13024g != null) {
            this.j.remove();
            this.f13024g = null;
        }
        androidx.activity.result.j jVar = this.f13005D;
        if (jVar != null) {
            jVar.b();
            this.f13006E.b();
            this.f13007F.b();
        }
    }

    public final void l0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new G0());
        S s10 = this.x;
        if (s10 == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw illegalStateException;
            }
        }
        try {
            ((L) s10).f12934e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw illegalStateException;
        }
    }

    public final void m(boolean z10) {
        if (z10 && (this.x instanceof p069f0.d)) {
            l0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (H h10 : this.c.f()) {
            if (h10 != null) {
                h10.performLowMemory();
                if (z10) {
                    h10.mChildFragmentManager.m(true);
                }
            }
        }
    }

    public final void m0() {
        synchronized (this.f13019a) {
            try {
                if (!this.f13019a.isEmpty()) {
                    this.j.setEnabled(true);
                    if (N(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z10 = I() > 0 && Q(this.f13039z);
                if (N(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z10);
                }
                this.j.setEnabled(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(boolean z10, boolean z11) {
        if (z11 && (this.x instanceof p055e0.m)) {
            l0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (H h10 : this.c.f()) {
            if (h10 != null) {
                h10.performMultiWindowModeChanged(z10);
                if (z11) {
                    h10.mChildFragmentManager.n(z10, true);
                }
            }
        }
    }

    public final void o() {
        for (H h10 : this.c.e()) {
            if (h10 != null) {
                h10.onHiddenChanged(h10.isHidden());
                h10.mChildFragmentManager.o();
            }
        }
    }

    public final boolean p(MenuItem menuItem) {
        if (this.w < 1) {
            return false;
        }
        for (H h10 : this.c.f()) {
            if (h10 != null && h10.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void q(Menu menu) {
        if (this.w < 1) {
            return;
        }
        for (H h10 : this.c.f()) {
            if (h10 != null) {
                h10.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void r(H h10) {
        if (h10 != null) {
            if (h10.equals(this.c.b(h10.mWho))) {
                h10.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void s(boolean z10, boolean z11) {
        if (z11 && (this.x instanceof p055e0.n)) {
            l0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (H h10 : this.c.f()) {
            if (h10 != null) {
                h10.performPictureInPictureModeChanged(z10);
                if (z11) {
                    h10.mChildFragmentManager.s(z10, true);
                }
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean z10 = false;
        if (this.w < 1) {
            return false;
        }
        for (H h10 : this.c.f()) {
            if (h10 != null && h10.isMenuVisible() && h10.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        H h10 = this.f13039z;
        if (h10 != null) {
            sb2.append(h10.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f13039z)));
            sb2.append("}");
        } else {
            S s10 = this.x;
            if (s10 != null) {
                sb2.append(s10.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.x)));
                sb2.append("}");
            } else {
                sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final void u(int i3) {
        try {
            this.f13020b = true;
            for (t0 t0Var : this.c.f13103b.values()) {
                if (t0Var != null) {
                    t0Var.f13100e = i3;
                }
            }
            S(i3, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0933q) it.next()).i();
            }
            this.f13020b = false;
            z(true);
        } catch (Throwable th) {
            this.f13020b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strM = androidx.compose.foundation.text.o.m(str, "    ");
        u0 u0Var = this.c;
        ArrayList arrayList = u0Var.f13102a;
        String strM2 = androidx.compose.foundation.text.o.m(str, "    ");
        HashMap map = u0Var.f13103b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (t0 t0Var : map.values()) {
                printWriter.print(str);
                if (t0Var != null) {
                    H h10 = t0Var.c;
                    printWriter.println(h10);
                    h10.dump(strM2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println(TmpConstant.GROUP_ROLE_UNKNOWN);
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i3 = 0; i3 < size2; i3++) {
                H h11 = (H) arrayList.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(h11.toString());
            }
        }
        ArrayList arrayList2 = this.f13022e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size; i10++) {
                H h12 = (H) this.f13022e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(h12.toString());
            }
        }
        int size3 = this.f13021d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size3; i11++) {
                C0903a c0903a = (C0903a) this.f13021d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c0903a.toString());
                c0903a.m(strM, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.f13019a) {
            try {
                int size4 = this.f13019a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size4; i12++) {
                        Object obj = (InterfaceC0918h0) this.f13019a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f13038y);
        if (this.f13039z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f13039z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f13010I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f13011J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f13012K);
        if (this.f13009H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f13009H);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0933q) it.next()).i();
        }
    }

    public final void x(InterfaceC0918h0 interfaceC0918h0, boolean z10) {
        if (!z10) {
            if (this.x == null) {
                if (!this.f13012K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (R()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f13019a) {
            try {
                if (this.x == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f13019a.add(interfaceC0918h0);
                    d0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z10) {
        if (this.f13020b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.x == null) {
            if (!this.f13012K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.x.c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10 && R()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f13014M == null) {
            this.f13014M = new ArrayList();
            this.f13015N = new ArrayList();
        }
    }

    public final boolean z(boolean z10) {
        boolean zA;
        C0903a c0903a;
        y(z10);
        if (!this.f13026i && (c0903a = this.f13025h) != null) {
            c0903a.f12959u = false;
            c0903a.h();
            if (N(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f13025h + " as part of execPendingActions for actions " + this.f13019a);
            }
            this.f13025h.j(false, false);
            this.f13019a.add(0, this.f13025h);
            Iterator it = this.f13025h.c.iterator();
            while (it.hasNext()) {
                H h10 = ((v0) it.next()).f13108b;
                if (h10 != null) {
                    h10.mTransitioning = false;
                }
            }
            this.f13025h = null;
        }
        boolean z11 = false;
        while (true) {
            ArrayList arrayList = this.f13014M;
            ArrayList arrayList2 = this.f13015N;
            synchronized (this.f13019a) {
                if (this.f13019a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f13019a.size();
                        zA = false;
                        for (int i3 = 0; i3 < size; i3++) {
                            zA |= ((InterfaceC0918h0) this.f13019a.get(i3)).a(arrayList, arrayList2);
                        }
                        this.f13019a.clear();
                        this.x.c.removeCallbacks(this.f13018Q);
                    } catch (Throwable th) {
                        this.f13019a.clear();
                        this.x.c.removeCallbacks(this.f13018Q);
                        throw th;
                    }
                }
            }
            if (!zA) {
                break;
            }
            this.f13020b = true;
            try {
                Z(this.f13014M, this.f13015N);
                d();
                z11 = true;
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        m0();
        if (this.f13013L) {
            this.f13013L = false;
            for (t0 t0Var : this.c.d()) {
                H h11 = t0Var.c;
                if (h11.mDeferStart) {
                    if (this.f13020b) {
                        this.f13013L = true;
                    } else {
                        h11.mDeferStart = false;
                        t0Var.k();
                    }
                }
            }
        }
        this.c.f13103b.values().removeAll(Collections.singleton(null));
        return z11;
    }
}
