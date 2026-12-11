package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SpecialEffectsController$Operation$State f12924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SpecialEffectsController$Operation$LifecycleImpact f12925b;
    public final H c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f12926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12931i;
    public final ArrayList j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t0 f12932l;

    public J0(SpecialEffectsController$Operation$State finalState, SpecialEffectsController$Operation$LifecycleImpact lifecycleImpact, t0 t0Var) {
        kotlin.jvm.internal.h.g(finalState, "finalState");
        kotlin.jvm.internal.h.g(lifecycleImpact, "lifecycleImpact");
        H fragment = t0Var.c;
        kotlin.jvm.internal.h.f(fragment, "fragmentStateManager.fragment");
        kotlin.jvm.internal.h.g(finalState, "finalState");
        kotlin.jvm.internal.h.g(lifecycleImpact, "lifecycleImpact");
        kotlin.jvm.internal.h.g(fragment, "fragment");
        this.f12924a = finalState;
        this.f12925b = lifecycleImpact;
        this.c = fragment;
        this.f12926d = new ArrayList();
        this.f12931i = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = arrayList;
        this.f12932l = t0Var;
    }

    public final void a(ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        this.f12930h = false;
        if (this.f12927e) {
            return;
        }
        this.f12927e = true;
        if (this.j.isEmpty()) {
            b();
            return;
        }
        for (I0 i3 : kotlin.collections.s.e1(this.k)) {
            i3.getClass();
            if (!i3.f12921b) {
                i3.b(container);
            }
            i3.f12921b = true;
        }
    }

    public final void b() {
        this.f12930h = false;
        if (!this.f12928f) {
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f12928f = true;
            Iterator it = this.f12926d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.c.mTransitioning = false;
        this.f12932l.k();
    }

    public final void c(I0 effect) {
        kotlin.jvm.internal.h.g(effect, "effect");
        ArrayList arrayList = this.j;
        if (arrayList.remove(effect) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(SpecialEffectsController$Operation$State finalState, SpecialEffectsController$Operation$LifecycleImpact lifecycleImpact) {
        kotlin.jvm.internal.h.g(finalState, "finalState");
        kotlin.jvm.internal.h.g(lifecycleImpact, "lifecycleImpact");
        int i3 = M0.f12936a[lifecycleImpact.ordinal()];
        H h10 = this.c;
        if (i3 == 1) {
            if (this.f12924a == SpecialEffectsController$Operation$State.REMOVED) {
                if (AbstractC0924k0.N(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h10 + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f12925b + " to ADDING.");
                }
                this.f12924a = SpecialEffectsController$Operation$State.VISIBLE;
                this.f12925b = SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                this.f12931i = true;
                return;
            }
            return;
        }
        if (i3 == 2) {
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h10 + " mFinalState = " + this.f12924a + " -> REMOVED. mLifecycleImpact  = " + this.f12925b + " to REMOVING.");
            }
            this.f12924a = SpecialEffectsController$Operation$State.REMOVED;
            this.f12925b = SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
            this.f12931i = true;
            return;
        }
        if (i3 == 3 && this.f12924a != SpecialEffectsController$Operation$State.REMOVED) {
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h10 + " mFinalState = " + this.f12924a + " -> " + finalState + '.');
            }
            this.f12924a = finalState;
        }
    }

    public final String toString() {
        StringBuilder sbS = D0.c.s("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbS.append(this.f12924a);
        sbS.append(" lifecycleImpact = ");
        sbS.append(this.f12925b);
        sbS.append(" fragment = ");
        sbS.append(this.c);
        sbS.append('}');
        return sbS.toString();
    }
}
