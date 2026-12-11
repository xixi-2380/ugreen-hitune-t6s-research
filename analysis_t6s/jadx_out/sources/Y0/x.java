package Y0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x implements Cloneable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Animator[] f6026A = new Animator[0];

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f6027B = {2, 1, 3, 4};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final p031c5.e f6028C = new p031c5.e();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final ThreadLocal f6029D = new ThreadLocal();
    public ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f6038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u[] f6039m;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p058e3.a f6048v;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public t f6049y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f6050z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6030a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6031b = -1;
    public long c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f6032d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f6033e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f6034f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public D1.e f6035g = new D1.e(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D1.e f6036h = new D1.e(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public D f6037i = null;
    public final int[] j = f6027B;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f6040n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Animator[] f6041o = f6026A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6042p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6043q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6044r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x f6045s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f6046t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f6047u = new ArrayList();
    public p031c5.e w = f6028C;

    public static void d(D1.e eVar, View view, G g3) {
        androidx.collection.f fVar = (androidx.collection.f) eVar.f801b;
        androidx.collection.f fVar2 = (androidx.collection.f) eVar.f803e;
        SparseArray sparseArray = (SparseArray) eVar.c;
        androidx.collection.k kVar = (androidx.collection.k) eVar.f802d;
        fVar.put(view, g3);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        String strF = W.f(view);
        if (strF != null) {
            if (fVar2.containsKey(strF)) {
                fVar2.put(strF, null);
            } else {
                fVar2.put(strF, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (kVar.d(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    kVar.g(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) kVar.c(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    kVar.g(itemIdAtPosition, null);
                }
            }
        }
    }

    public static androidx.collection.f q() {
        ThreadLocal threadLocal = f6029D;
        androidx.collection.f fVar = (androidx.collection.f) threadLocal.get();
        if (fVar != null) {
            return fVar;
        }
        androidx.collection.f fVar2 = new androidx.collection.f(0);
        threadLocal.set(fVar2);
        return fVar2;
    }

    public static boolean x(G g3, G g10, String str) {
        Object obj = g3.f5956a.get(str);
        Object obj2 = g10.f5956a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A() {
        androidx.collection.f fVarQ = q();
        this.x = 0L;
        for (int i3 = 0; i3 < this.f6047u.size(); i3++) {
            Animator animator = (Animator) this.f6047u.get(i3);
            C0291q c0291q = (C0291q) fVarQ.get(animator);
            if (animator != null && c0291q != null) {
                Animator animator2 = c0291q.f6012f;
                long j = this.c;
                if (j >= 0) {
                    animator2.setDuration(j);
                }
                long j2 = this.f6031b;
                if (j2 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j2);
                }
                TimeInterpolator timeInterpolator = this.f6032d;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.f6040n.add(animator);
                this.x = Math.max(this.x, r.a(animator));
            }
        }
        this.f6047u.clear();
    }

    public x B(u uVar) {
        x xVar;
        ArrayList arrayList = this.f6046t;
        if (arrayList != null) {
            if (!arrayList.remove(uVar) && (xVar = this.f6045s) != null) {
                xVar.B(uVar);
            }
            if (this.f6046t.size() == 0) {
                this.f6046t = null;
            }
        }
        return this;
    }

    public void C(View view) {
        this.f6034f.remove(view);
    }

    public void D(View view) {
        if (this.f6043q) {
            if (!this.f6044r) {
                ArrayList arrayList = this.f6040n;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6041o);
                this.f6041o = f6026A;
                for (int i3 = size - 1; i3 >= 0; i3--) {
                    Animator animator = animatorArr[i3];
                    animatorArr[i3] = null;
                    animator.resume();
                }
                this.f6041o = animatorArr;
                y(this, w.f6025h1, false);
            }
            this.f6043q = false;
        }
    }

    public void E() {
        M();
        androidx.collection.f fVarQ = q();
        for (Animator animator : this.f6047u) {
            if (fVarQ.containsKey(animator)) {
                M();
                if (animator != null) {
                    animator.addListener(new C0290p(this, fVarQ));
                    long j = this.c;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.f6031b;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.f6032d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new J4.a(this, 3));
                    animator.start();
                }
            }
        }
        this.f6047u.clear();
        n();
    }

    public void F(long j, long j2) {
        long j3 = this.x;
        int i3 = 0;
        boolean z10 = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.f6044r = false;
            y(this, w.f6021d1, z10);
        }
        ArrayList arrayList = this.f6040n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6041o);
        this.f6041o = f6026A;
        while (i3 < size) {
            Animator animator = animatorArr[i3];
            animatorArr[i3] = null;
            r.b(animator, Math.min(Math.max(0L, j), r.a(animator)));
            i3++;
            j3 = j3;
        }
        long j9 = j3;
        this.f6041o = animatorArr;
        if ((j <= j9 || j2 > j9) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j9) {
            this.f6044r = true;
        }
        y(this, w.f6022e1, z10);
    }

    public void G(long j) {
        this.c = j;
    }

    public void H(p058e3.a aVar) {
        this.f6048v = aVar;
    }

    public void I(TimeInterpolator timeInterpolator) {
        this.f6032d = timeInterpolator;
    }

    public void J(p031c5.e eVar) {
        if (eVar == null) {
            this.w = f6028C;
        } else {
            this.w = eVar;
        }
    }

    public void L(long j) {
        this.f6031b = j;
    }

    public final void M() {
        if (this.f6042p == 0) {
            y(this, w.f6021d1, false);
            this.f6044r = false;
        }
        this.f6042p++;
    }

    public String N(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.c != -1) {
            sb2.append("dur(");
            sb2.append(this.c);
            sb2.append(") ");
        }
        if (this.f6031b != -1) {
            sb2.append("dly(");
            sb2.append(this.f6031b);
            sb2.append(") ");
        }
        if (this.f6032d != null) {
            sb2.append("interp(");
            sb2.append(this.f6032d);
            sb2.append(") ");
        }
        ArrayList arrayList = this.f6033e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6034f;
        if (size > 0 || arrayList2.size() > 0) {
            sb2.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (i3 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(arrayList.get(i3));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(arrayList2.get(i10));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public void b(u uVar) {
        if (this.f6046t == null) {
            this.f6046t = new ArrayList();
        }
        this.f6046t.add(uVar);
    }

    public void c(View view) {
        this.f6034f.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.f6040n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6041o);
        this.f6041o = f6026A;
        for (int i3 = size - 1; i3 >= 0; i3--) {
            Animator animator = animatorArr[i3];
            animatorArr[i3] = null;
            animator.cancel();
        }
        this.f6041o = animatorArr;
        y(this, w.f6023f1, false);
    }

    public abstract void e(G g3);

    public final void f(View view, boolean z10) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            G g3 = new G(view);
            if (z10) {
                h(g3);
            } else {
                e(g3);
            }
            g3.c.add(this);
            g(g3);
            if (z10) {
                d(this.f6035g, view, g3);
            } else {
                d(this.f6036h, view, g3);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                f(viewGroup.getChildAt(i3), z10);
            }
        }
    }

    public abstract void h(G g3);

    public final void i(ViewGroup viewGroup, boolean z10) {
        j(z10);
        ArrayList arrayList = this.f6033e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6034f;
        if (size <= 0 && arrayList2.size() <= 0) {
            f(viewGroup, z10);
            return;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i3)).intValue());
            if (viewFindViewById != null) {
                G g3 = new G(viewFindViewById);
                if (z10) {
                    h(g3);
                } else {
                    e(g3);
                }
                g3.c.add(this);
                g(g3);
                if (z10) {
                    d(this.f6035g, viewFindViewById, g3);
                } else {
                    d(this.f6036h, viewFindViewById, g3);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            View view = (View) arrayList2.get(i10);
            G g10 = new G(view);
            if (z10) {
                h(g10);
            } else {
                e(g10);
            }
            g10.c.add(this);
            g(g10);
            if (z10) {
                d(this.f6035g, view, g10);
            } else {
                d(this.f6036h, view, g10);
            }
        }
    }

    public final void j(boolean z10) {
        if (z10) {
            ((androidx.collection.f) this.f6035g.f801b).clear();
            ((SparseArray) this.f6035g.c).clear();
            ((androidx.collection.k) this.f6035g.f802d).b();
        } else {
            ((androidx.collection.f) this.f6036h.f801b).clear();
            ((SparseArray) this.f6036h.c).clear();
            ((androidx.collection.k) this.f6036h.f802d).b();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public x clone() {
        try {
            x xVar = (x) super.clone();
            xVar.f6047u = new ArrayList();
            xVar.f6035g = new D1.e(6);
            xVar.f6036h = new D1.e(6);
            xVar.k = null;
            xVar.f6038l = null;
            xVar.f6049y = null;
            xVar.f6045s = this;
            xVar.f6046t = null;
            return xVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Animator l(ViewGroup viewGroup, G g3, G g10) {
        return null;
    }

    public void m(ViewGroup viewGroup, D1.e eVar, D1.e eVar2, ArrayList arrayList, ArrayList arrayList2) {
        int i3;
        boolean z10;
        View view;
        G g3;
        Animator animator;
        Object obj;
        Animator animator2;
        G g10;
        androidx.collection.f fVarQ = q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z11 = p().f6049y != null;
        int i10 = 0;
        while (i10 < size) {
            G g11 = (G) arrayList.get(i10);
            G g12 = (G) arrayList2.get(i10);
            if (g11 != null && !g11.c.contains(this)) {
                g11 = null;
            }
            if (g12 != null && !g12.c.contains(this)) {
                g12 = null;
            }
            if ((g11 != null || g12 != null) && (g11 == null || g12 == null || v(g11, g12))) {
                Animator animatorL = l(viewGroup, g11, g12);
                if (animatorL != null) {
                    String str = this.f6030a;
                    if (g12 != null) {
                        view = g12.f5957b;
                        String[] strArrR = r();
                        if (strArrR != null && strArrR.length > 0) {
                            g10 = new G(view);
                            G g13 = (G) ((androidx.collection.f) eVar2.f801b).get(view);
                            i3 = size;
                            z10 = z11;
                            if (g13 != null) {
                                for (String str2 : strArrR) {
                                    g10.f5956a.put(str2, g13.f5956a.get(str2));
                                }
                            }
                            int i11 = fVarQ.c;
                            int i12 = 0;
                            while (true) {
                                if (i12 >= i11) {
                                    animator2 = animatorL;
                                    break;
                                }
                                C0291q c0291q = (C0291q) fVarQ.get((Animator) fVarQ.f(i12));
                                if (c0291q.c != null && c0291q.f6008a == view && c0291q.f6009b.equals(str) && c0291q.c.equals(g10)) {
                                    animator2 = null;
                                    break;
                                }
                                i12++;
                            }
                        } else {
                            i3 = size;
                            z10 = z11;
                            animator2 = animatorL;
                            g10 = null;
                        }
                        animator = animator2;
                        g3 = g10;
                    } else {
                        i3 = size;
                        z10 = z11;
                        view = g11.f5957b;
                        g3 = null;
                    }
                    if (animator != null) {
                        animator = animatorL;
                        WindowId windowId = viewGroup.getWindowId();
                        C0291q c0291q2 = new C0291q();
                        c0291q2.f6008a = view;
                        c0291q2.f6009b = str;
                        c0291q2.c = g3;
                        c0291q2.f6010d = windowId;
                        c0291q2.f6011e = this;
                        c0291q2.f6012f = animator;
                        if (z10) {
                            obj = animator;
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator);
                            obj = animatorSet;
                        }
                        obj = animator;
                        fVarQ.put(obj, c0291q2);
                        this.f6047u.add(obj);
                    } else {
                        animator = animatorL;
                    }
                }
                i10++;
                size = i3;
                z11 = z10;
            }
            i3 = size;
            z10 = z11;
            i10++;
            size = i3;
            z11 = z10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                C0291q c0291q3 = (C0291q) fVarQ.get((Animator) this.f6047u.get(sparseIntArray.keyAt(i13)));
                c0291q3.f6012f.setStartDelay(c0291q3.f6012f.getStartDelay() + (((long) sparseIntArray.valueAt(i13)) - Long.MAX_VALUE));
            }
        }
    }

    public final void n() {
        int i3 = this.f6042p - 1;
        this.f6042p = i3;
        if (i3 == 0) {
            y(this, w.f6022e1, false);
            for (int i10 = 0; i10 < ((androidx.collection.k) this.f6035g.f802d).i(); i10++) {
                View view = (View) ((androidx.collection.k) this.f6035g.f802d).j(i10);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i11 = 0; i11 < ((androidx.collection.k) this.f6036h.f802d).i(); i11++) {
                View view2 = (View) ((androidx.collection.k) this.f6036h.f802d).j(i11);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f6044r = true;
        }
    }

    public final G o(View view, boolean z10) {
        D d10 = this.f6037i;
        if (d10 != null) {
            return d10.o(view, z10);
        }
        ArrayList arrayList = z10 ? this.k : this.f6038l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            }
            G g3 = (G) arrayList.get(i3);
            if (g3 == null) {
                return null;
            }
            if (g3.f5957b == view) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            return (G) (z10 ? this.f6038l : this.k).get(i3);
        }
        return null;
    }

    public final x p() {
        D d10 = this.f6037i;
        return d10 != null ? d10.p() : this;
    }

    public String[] r() {
        return null;
    }

    public final G s(View view, boolean z10) {
        D d10 = this.f6037i;
        if (d10 != null) {
            return d10.s(view, z10);
        }
        return (G) ((androidx.collection.f) (z10 ? this.f6035g : this.f6036h).f801b).get(view);
    }

    public boolean t() {
        return !this.f6040n.isEmpty();
    }

    public final String toString() {
        return N("");
    }

    public boolean u() {
        return this instanceof C0280f;
    }

    public boolean v(G g3, G g10) {
        if (g3 != null && g10 != null) {
            String[] strArrR = r();
            if (strArrR != null) {
                for (String str : strArrR) {
                    if (x(g3, g10, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = g3.f5956a.keySet().iterator();
                while (it.hasNext()) {
                    if (x(g3, g10, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean w(View view) {
        int id2 = view.getId();
        ArrayList arrayList = this.f6033e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6034f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id2)) || arrayList2.contains(view);
    }

    public final void y(x xVar, w wVar, boolean z10) {
        x xVar2 = this.f6045s;
        if (xVar2 != null) {
            xVar2.y(xVar, wVar, z10);
        }
        ArrayList arrayList = this.f6046t;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f6046t.size();
        u[] uVarArr = this.f6039m;
        if (uVarArr == null) {
            uVarArr = new u[size];
        }
        this.f6039m = null;
        u[] uVarArr2 = (u[]) this.f6046t.toArray(uVarArr);
        for (int i3 = 0; i3 < size; i3++) {
            wVar.c(uVarArr2[i3], xVar, z10);
            uVarArr2[i3] = null;
        }
        this.f6039m = uVarArr2;
    }

    public void z(View view) {
        if (this.f6044r) {
            return;
        }
        ArrayList arrayList = this.f6040n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6041o);
        this.f6041o = f6026A;
        for (int i3 = size - 1; i3 >= 0; i3--) {
            Animator animator = animatorArr[i3];
            animatorArr[i3] = null;
            animator.pause();
        }
        this.f6041o = animatorArr;
        y(this, w.f6024g1, false);
        this.f6043q = true;
    }

    public void K() {
    }

    public void g(G g3) {
    }
}
