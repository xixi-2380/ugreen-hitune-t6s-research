package androidx.fragment.app;

import android.util.Log;
import androidx.activity.C0299b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends androidx.activity.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0924k0 f12956a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(AbstractC0924k0 abstractC0924k0) {
        super(false);
        this.f12956a = abstractC0924k0;
    }

    @Override // androidx.activity.A
    public final void handleOnBackCancelled() {
        boolean zN = AbstractC0924k0.N(3);
        AbstractC0924k0 abstractC0924k0 = this.f12956a;
        if (zN) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + abstractC0924k0);
        }
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + abstractC0924k0.f13025h);
        }
        C0903a c0903a = abstractC0924k0.f13025h;
        if (c0903a != null) {
            c0903a.f12959u = false;
            c0903a.h();
            C0903a c0903a2 = abstractC0924k0.f13025h;
            RunnableC0929n runnableC0929n = new RunnableC0929n(abstractC0924k0, 4);
            if (c0903a2.f13130s == null) {
                c0903a2.f13130s = new ArrayList();
            }
            c0903a2.f13130s.add(runnableC0929n);
            abstractC0924k0.f13025h.i();
            abstractC0924k0.f13026i = true;
            abstractC0924k0.z(true);
            abstractC0924k0.G();
            abstractC0924k0.f13026i = false;
            abstractC0924k0.f13025h = null;
        }
    }

    @Override // androidx.activity.A
    public final void handleOnBackPressed() {
        boolean zN = AbstractC0924k0.N(3);
        AbstractC0924k0 abstractC0924k0 = this.f12956a;
        if (zN) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + abstractC0924k0);
        }
        Y y6 = abstractC0924k0.j;
        ArrayList<com.ugreen.mimi.presentation.b> arrayList = abstractC0924k0.f13030o;
        abstractC0924k0.f13026i = true;
        abstractC0924k0.z(true);
        abstractC0924k0.f13026i = false;
        if (abstractC0924k0.f13025h == null) {
            if (y6.isEnabled()) {
                if (AbstractC0924k0.N(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                abstractC0924k0.U();
                return;
            } else {
                if (AbstractC0924k0.N(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                abstractC0924k0.f13024g.c();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet<H> linkedHashSet = new LinkedHashSet(AbstractC0924k0.H(abstractC0924k0.f13025h));
            for (com.ugreen.mimi.presentation.b bVar : arrayList) {
                for (H h10 : linkedHashSet) {
                    bVar.getClass();
                }
            }
        }
        Iterator it = abstractC0924k0.f13025h.c.iterator();
        while (it.hasNext()) {
            H h11 = ((v0) it.next()).f13108b;
            if (h11 != null) {
                h11.mTransitioning = false;
            }
        }
        for (C0933q c0933q : abstractC0924k0.f(new ArrayList(Collections.singletonList(abstractC0924k0.f13025h)), 0, 1)) {
            ArrayList arrayList2 = c0933q.c;
            if (AbstractC0924k0.N(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            c0933q.m(arrayList2);
            c0933q.c(arrayList2);
        }
        Iterator it2 = abstractC0924k0.f13025h.c.iterator();
        while (it2.hasNext()) {
            H h12 = ((v0) it2.next()).f13108b;
            if (h12 != null && h12.mContainer == null) {
                abstractC0924k0.g(h12).k();
            }
        }
        abstractC0924k0.f13025h = null;
        abstractC0924k0.m0();
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + y6.isEnabled() + " for  FragmentManager " + abstractC0924k0);
        }
    }

    @Override // androidx.activity.A
    public final void handleOnBackProgressed(C0299b backEvent) {
        boolean zN = AbstractC0924k0.N(2);
        AbstractC0924k0 abstractC0924k0 = this.f12956a;
        if (zN) {
            Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + abstractC0924k0);
        }
        if (abstractC0924k0.f13025h != null) {
            for (C0933q c0933q : abstractC0924k0.f(new ArrayList(Collections.singletonList(abstractC0924k0.f13025h)), 0, 1)) {
                c0933q.getClass();
                kotlin.jvm.internal.h.g(backEvent, "backEvent");
                if (AbstractC0924k0.N(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.c);
                }
                ArrayList arrayList = c0933q.c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    kotlin.collections.y.l0(((J0) it.next()).k, arrayList2);
                }
                List listE1 = kotlin.collections.s.e1(kotlin.collections.s.j1(arrayList2));
                int size = listE1.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((I0) listE1.get(i3)).d(backEvent, c0933q.f13074a);
                }
            }
            Iterator it2 = abstractC0924k0.f13030o.iterator();
            while (it2.hasNext()) {
                ((com.ugreen.mimi.presentation.b) it2.next()).getClass();
            }
        }
    }

    @Override // androidx.activity.A
    public final void handleOnBackStarted(C0299b c0299b) {
        boolean zN = AbstractC0924k0.N(3);
        AbstractC0924k0 abstractC0924k0 = this.f12956a;
        if (zN) {
            Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + abstractC0924k0);
        }
        abstractC0924k0.w();
        abstractC0924k0.x(new C0922j0(abstractC0924k0), false);
    }
}
