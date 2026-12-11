package Y0;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.E0;
import androidx.fragment.app.RunnableC0927m;
import androidx.fragment.app.RunnableC0929n;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: Y0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C0288n extends E0 {
    @Override // androidx.fragment.app.E0
    public final void a(View view, Object obj) {
        ((x) obj).c(view);
    }

    @Override // androidx.fragment.app.E0
    public final void b(Object obj, ArrayList arrayList) {
        x xVar = (x) obj;
        if (xVar == null) {
            return;
        }
        int i3 = 0;
        if (xVar instanceof D) {
            D d10 = (D) xVar;
            int size = d10.f5950E.size();
            while (i3 < size) {
                b(d10.P(i3), arrayList);
                i3++;
            }
            return;
        }
        if (E0.k(xVar.f6033e) && E0.k(xVar.f6034f)) {
            int size2 = arrayList.size();
            while (i3 < size2) {
                xVar.c((View) arrayList.get(i3));
                i3++;
            }
        }
    }

    @Override // androidx.fragment.app.E0
    public final void c(Object obj) {
        t tVar = (t) obj;
        tVar.g();
        tVar.f6016d.a(tVar.f6019g.x + 1);
    }

    @Override // androidx.fragment.app.E0
    public final void d(Object obj, RunnableC0927m runnableC0927m) {
        t tVar = (t) obj;
        tVar.f6018f = runnableC0927m;
        tVar.g();
        tVar.f6016d.a(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.fragment.app.E0
    public final void e(ViewGroup viewGroup, Object obj) {
        B.a(viewGroup, (x) obj);
    }

    @Override // androidx.fragment.app.E0
    public final boolean g(Object obj) {
        return obj instanceof x;
    }

    @Override // androidx.fragment.app.E0
    public final Object h(Object obj) {
        if (obj != null) {
            return ((x) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.E0
    public final Object i(ViewGroup viewGroup, Object obj) {
        x xVar = (x) obj;
        ArrayList arrayList = B.c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!xVar.u()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        arrayList.add(viewGroup);
        x xVarClone = xVar.clone();
        D d10 = new D();
        d10.O(xVarClone);
        B.c(viewGroup, d10);
        viewGroup.setTag(R.id.transition_current_scene, null);
        A a2 = new A();
        a2.f5944a = d10;
        a2.f5945b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(a2);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(a2);
        viewGroup.invalidate();
        t tVar = new t(d10);
        d10.f6049y = tVar;
        d10.b(tVar);
        return d10.f6049y;
    }

    @Override // androidx.fragment.app.E0
    public final boolean l() {
        return true;
    }

    @Override // androidx.fragment.app.E0
    public final boolean m(Object obj) {
        boolean zU = ((x) obj).u();
        if (!zU) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zU;
    }

    @Override // androidx.fragment.app.E0
    public final Object n(Object obj, Object obj2, Object obj3) {
        x xVar = (x) obj;
        x xVar2 = (x) obj2;
        x xVar3 = (x) obj3;
        if (xVar != null && xVar2 != null) {
            D d10 = new D();
            d10.O(xVar);
            d10.O(xVar2);
            d10.S(1);
            xVar = d10;
        } else if (xVar == null) {
            xVar = xVar2 != null ? xVar2 : null;
        }
        if (xVar3 == null) {
            return xVar;
        }
        D d11 = new D();
        if (xVar != null) {
            d11.O(xVar);
        }
        d11.O(xVar3);
        return d11;
    }

    @Override // androidx.fragment.app.E0
    public final Object o(Object obj, Object obj2) {
        D d10 = new D();
        if (obj != null) {
            d10.O((x) obj);
        }
        d10.O((x) obj2);
        return d10;
    }

    @Override // androidx.fragment.app.E0
    public final void p(Object obj, View view, ArrayList arrayList) {
        ((x) obj).b(new C0285k(view, arrayList));
    }

    @Override // androidx.fragment.app.E0
    public final void q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((x) obj).b(new C0286l(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.E0
    public final void r(Object obj, float f10) {
        t tVar = (t) obj;
        boolean z10 = tVar.f6015b;
        if (z10) {
            D d10 = tVar.f6019g;
            long j = d10.x;
            long j2 = (long) (f10 * j);
            if (j2 == 0) {
                j2 = 1;
            }
            if (j2 == j) {
                j2 = j - 1;
            }
            if (tVar.f6016d != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            long j3 = tVar.f6014a;
            if (j2 == j3 || !z10) {
                return;
            }
            if (!tVar.c) {
                if (j2 == 0 && j3 > 0) {
                    j2 = -1;
                } else if (j2 == j && j3 < j) {
                    j2 = j + 1;
                }
                if (j2 != j3) {
                    d10.F(j2, j3);
                    tVar.f6014a = j2;
                }
            }
            B5.b bVar = tVar.f6017e;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            int i3 = (bVar.f319a + 1) % 20;
            bVar.f319a = i3;
            ((long[]) bVar.f320b)[i3] = jCurrentAnimationTimeMillis;
            ((float[]) bVar.c)[i3] = j2;
        }
    }

    @Override // androidx.fragment.app.E0
    public final void s(View view, Object obj) {
        if (view != null) {
            E0.j(view, new Rect());
            ((x) obj).H(new C0284j());
        }
    }

    @Override // androidx.fragment.app.E0
    public final void t(Object obj, Rect rect) {
        ((x) obj).H(new C0284j());
    }

    @Override // androidx.fragment.app.E0
    public final void u(androidx.fragment.app.H h10, Object obj, Qd.m mVar, Runnable runnable) {
        v(obj, mVar, null, runnable);
    }

    @Override // androidx.fragment.app.E0
    public final void v(Object obj, Qd.m mVar, RunnableC0929n runnableC0929n, Runnable runnable) {
        x xVar = (x) obj;
        C0283i c0283i = new C0283i((Runnable) runnableC0929n, xVar, runnable);
        synchronized (mVar) {
            while (mVar.f4348b) {
                try {
                    try {
                        mVar.wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (((C0283i) mVar.c) != c0283i) {
                mVar.c = c0283i;
                if (mVar.f4347a) {
                    Runnable runnable2 = (Runnable) c0283i.f5997a;
                    x xVar2 = (x) c0283i.c;
                    Runnable runnable3 = (Runnable) c0283i.f5998b;
                    if (runnable2 == null) {
                        xVar2.cancel();
                        runnable3.run();
                    } else {
                        runnable2.run();
                    }
                }
            }
        }
        xVar.b(new C0287m(runnable));
    }

    @Override // androidx.fragment.app.E0
    public final void w(Object obj, View view, ArrayList arrayList) {
        D d10 = (D) obj;
        ArrayList arrayList2 = d10.f6034f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            E0.f((View) arrayList.get(i3), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(d10, arrayList);
    }

    @Override // androidx.fragment.app.E0
    public final void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        D d10 = (D) obj;
        if (d10 != null) {
            ArrayList arrayList3 = d10.f6034f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            z(d10, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.E0
    public final Object y(Object obj) {
        if (obj == null) {
            return null;
        }
        D d10 = new D();
        d10.O((x) obj);
        return d10;
    }

    public final void z(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        x xVar = (x) obj;
        int i3 = 0;
        if (xVar instanceof D) {
            D d10 = (D) xVar;
            int size = d10.f5950E.size();
            while (i3 < size) {
                z(d10.P(i3), arrayList, arrayList2);
                i3++;
            }
            return;
        }
        if (E0.k(xVar.f6033e)) {
            ArrayList arrayList3 = xVar.f6034f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i3 < size2) {
                    xVar.c((View) arrayList2.get(i3));
                    i3++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    xVar.C((View) arrayList.get(size3));
                }
            }
        }
    }
}
