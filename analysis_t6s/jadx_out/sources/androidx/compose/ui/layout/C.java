package androidx.compose.ui.layout;

import android.view.ViewGroup;
import androidx.compose.runtime.AbstractC0695p;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0700s;
import androidx.compose.runtime.InterfaceC0679h;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.snapshots.C0702a;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.node.o0;
import androidx.compose.ui.platform.j1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0679h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.B f11455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC0695p f11456b;
    public e0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11458e;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11465n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11466o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f11459f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f11460g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0766x f11461h = new C0766x(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0764v f11462i = new C0764v(this);
    public final HashMap j = new HashMap();
    public final d0 k = new d0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f11463l = new LinkedHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11464m = new androidx.compose.runtime.collection.d(new Object[16]);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f11467p = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public C(androidx.compose.ui.node.B b10, e0 e0Var) {
        this.f11455a = b10;
        this.c = e0Var;
    }

    public static C0700s h(C0700s c0700s, androidx.compose.ui.node.B b10, boolean z10, AbstractC0695p abstractC0695p, androidx.compose.runtime.internal.a aVar) {
        if (c0700s == null || c0700s.f10857r) {
            ViewGroup.LayoutParams layoutParams = j1.f11966a;
            c0700s = new C0700s(abstractC0695p, new o0(b10));
        }
        if (!z10) {
            c0700s.j(aVar);
            return c0700s;
        }
        C0691n c0691n = c0700s.f10856q;
        c0691n.f10818y = 100;
        c0691n.x = true;
        c0700s.j(aVar);
        if (c0691n.f10787E || c0691n.f10818y != 100) {
            C0663c.T("Cannot disable reuse from root if it was caused by other groups");
            throw null;
        }
        c0691n.f10818y = -1;
        c0691n.x = false;
        return c0700s;
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void a() {
        e(true);
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void b() {
        e(false);
    }

    public final void c(int i3) {
        boolean z10;
        boolean z11 = false;
        this.f11465n = 0;
        int i10 = (((androidx.compose.runtime.collection.a) this.f11455a.n()).f10714a.c - this.f11466o) - 1;
        if (i3 <= i10) {
            this.k.clear();
            if (i3 <= i10) {
                int i11 = i3;
                while (true) {
                    Object obj = this.f11459f.get((androidx.compose.ui.node.B) ((androidx.compose.runtime.collection.a) this.f11455a.n()).get(i11));
                    kotlin.jvm.internal.h.d(obj);
                    this.k.f11499a.add(((C0763u) obj).f11512a);
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.c.d(this.k);
            androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
            try {
                androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
                z10 = false;
                while (i10 >= i3) {
                    try {
                        androidx.compose.ui.node.B b10 = (androidx.compose.ui.node.B) ((androidx.compose.runtime.collection.a) this.f11455a.n()).get(i10);
                        Object obj2 = this.f11459f.get(b10);
                        kotlin.jvm.internal.h.d(obj2);
                        C0763u c0763u = (C0763u) obj2;
                        Object obj3 = c0763u.f11512a;
                        if (this.k.f11499a.contains(obj3)) {
                            this.f11465n++;
                            if (((Boolean) c0763u.f11516f.getValue()).booleanValue()) {
                                androidx.compose.ui.node.J j = b10.f11548A;
                                androidx.compose.ui.node.I i12 = j.f11634o;
                                LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
                                i12.k = layoutNode$UsageByParent;
                                androidx.compose.ui.node.G g3 = j.f11635p;
                                if (g3 != null) {
                                    g3.f11587i = layoutNode$UsageByParent;
                                }
                                c0763u.f11516f.setValue(Boolean.FALSE);
                                z10 = true;
                            }
                        } else {
                            androidx.compose.ui.node.B b11 = this.f11455a;
                            b11.f11566m = true;
                            this.f11459f.remove(b10);
                            C0700s c0700s = c0763u.c;
                            if (c0700s != null) {
                                c0700s.l();
                            }
                            this.f11455a.J(i10, 1);
                            b11.f11566m = false;
                        }
                        this.f11460g.remove(obj3);
                        i10--;
                    } catch (Throwable th) {
                        androidx.compose.runtime.snapshots.g.p(gVarJ);
                        throw th;
                    }
                }
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
            } catch (Throwable th2) {
                gVarH.c();
                throw th2;
            }
        } else {
            z10 = false;
        }
        if (z10) {
            synchronized (androidx.compose.runtime.snapshots.l.c) {
                androidx.collection.w wVar = ((C0702a) androidx.compose.runtime.snapshots.l.j.get()).f10914h;
                if (wVar != null && wVar.c()) {
                    z11 = true;
                }
            }
            if (z11) {
                androidx.compose.runtime.snapshots.l.a();
            }
        }
        d();
    }

    public final void d() {
        int i3 = ((androidx.compose.runtime.collection.a) this.f11455a.n()).f10714a.c;
        HashMap map = this.f11459f;
        if (map.size() != i3) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + i3 + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i3 - this.f11465n) - this.f11466o < 0) {
            StringBuilder sbP = D0.c.p(i3, "Incorrect state. Total children ", ". Reusable children ");
            sbP.append(this.f11465n);
            sbP.append(". Precomposed children ");
            sbP.append(this.f11466o);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        HashMap map2 = this.j;
        if (map2.size() == this.f11466o) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f11466o + ". Map size " + map2.size()).toString());
    }

    public final void e(boolean z10) {
        this.f11466o = 0;
        this.j.clear();
        androidx.compose.ui.node.B b10 = this.f11455a;
        int i3 = ((androidx.compose.runtime.collection.a) b10.n()).f10714a.c;
        if (this.f11465n != i3) {
            this.f11465n = i3;
            androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
            try {
                androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
                for (int i10 = 0; i10 < i3; i10++) {
                    try {
                        androidx.compose.ui.node.B b11 = (androidx.compose.ui.node.B) ((androidx.compose.runtime.collection.a) b10.n()).get(i10);
                        C0763u c0763u = (C0763u) this.f11459f.get(b11);
                        if (c0763u != null && ((Boolean) c0763u.f11516f.getValue()).booleanValue()) {
                            androidx.compose.ui.node.J j = b11.f11548A;
                            androidx.compose.ui.node.I i11 = j.f11634o;
                            LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
                            i11.k = layoutNode$UsageByParent;
                            androidx.compose.ui.node.G g3 = j.f11635p;
                            if (g3 != null) {
                                g3.f11587i = layoutNode$UsageByParent;
                            }
                            if (z10) {
                                C0700s c0700s = c0763u.c;
                                if (c0700s != null) {
                                    c0700s.k();
                                }
                                c0763u.f11516f = C0663c.J(Boolean.FALSE, androidx.compose.runtime.T.f10671f);
                            } else {
                                c0763u.f11516f.setValue(Boolean.FALSE);
                            }
                            c0763u.f11512a = AbstractC0760q.f11509a;
                        }
                    } catch (Throwable th) {
                        androidx.compose.runtime.snapshots.g.p(gVarJ);
                        throw th;
                    }
                }
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
                this.f11460g.clear();
            } catch (Throwable th2) {
                gVarH.c();
                throw th2;
            }
        }
        d();
    }

    public final a0 f(Object obj, Function2 function2) {
        androidx.compose.ui.node.B b10 = this.f11455a;
        if (!b10.A()) {
            return new A();
        }
        d();
        if (!this.f11460g.containsKey(obj)) {
            this.f11463l.remove(obj);
            HashMap map = this.j;
            Object objI = map.get(obj);
            if (objI == null) {
                objI = i(obj);
                if (objI != null) {
                    int i3 = ((androidx.compose.runtime.collection.a) b10.n()).f10714a.i(objI);
                    int i10 = ((androidx.compose.runtime.collection.a) b10.n()).f10714a.c;
                    b10.f11566m = true;
                    b10.E(i3, i10, 1);
                    b10.f11566m = false;
                    this.f11466o++;
                } else {
                    int i11 = ((androidx.compose.runtime.collection.a) b10.n()).f10714a.c;
                    androidx.compose.ui.node.B b11 = new androidx.compose.ui.node.B(2);
                    b10.f11566m = true;
                    b10.u(i11, b11);
                    b10.f11566m = false;
                    this.f11466o++;
                    objI = b11;
                }
                map.put(obj, objI);
            }
            g((androidx.compose.ui.node.B) objI, obj, function2);
        }
        return new B(this, obj);
    }

    public final void g(androidx.compose.ui.node.B b10, Object obj, Function2 function2) {
        boolean z10;
        HashMap map = this.f11459f;
        Object obj2 = map.get(b10);
        Object obj3 = obj2;
        if (obj2 == null) {
            androidx.compose.runtime.internal.a aVar = AbstractC0749f.f11501a;
            C0763u c0763u = new C0763u();
            c0763u.f11512a = obj;
            c0763u.f11513b = aVar;
            c0763u.c = null;
            c0763u.f11516f = C0663c.J(Boolean.TRUE, androidx.compose.runtime.T.f10671f);
            map.put(b10, c0763u);
            obj3 = c0763u;
        }
        final C0763u c0763u2 = (C0763u) obj3;
        C0700s c0700s = c0763u2.c;
        if (c0700s != null) {
            synchronized (c0700s.f10845d) {
                z10 = ((androidx.collection.t) c0700s.f10853n.f234b).f8096e > 0;
            }
        } else {
            z10 = true;
        }
        if (c0763u2.f11513b != function2 || z10 || c0763u2.f11514d) {
            c0763u2.f11513b = function2;
            androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
            try {
                androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
                try {
                    androidx.compose.ui.node.B b11 = this.f11455a;
                    b11.f11566m = true;
                    final Function2 function3 = c0763u2.f11513b;
                    C0700s c0700s2 = c0763u2.c;
                    AbstractC0695p abstractC0695p = this.f11456b;
                    if (abstractC0695p == null) {
                        throw new IllegalStateException("parent composition reference not set");
                    }
                    c0763u2.c = h(c0700s2, b10, c0763u2.f11515e, abstractC0695p, new androidx.compose.runtime.internal.a(-1750409193, new Function2() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$3$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) throws Throwable {
                            invoke((InterfaceC0683j) obj4, ((Number) obj5).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j, int i3) throws Throwable {
                            if ((i3 & 11) == 2) {
                                C0691n c0691n = (C0691n) interfaceC0683j;
                                if (c0691n.z()) {
                                    c0691n.N();
                                    return;
                                }
                            }
                            Boolean bool = (Boolean) c0763u2.f11516f.getValue();
                            boolean zBooleanValue = bool.booleanValue();
                            Function2 function4 = function3;
                            C0691n c0691n2 = (C0691n) interfaceC0683j;
                            c0691n2.W(bool);
                            boolean zG = c0691n2.g(zBooleanValue);
                            if (zBooleanValue) {
                                function4.invoke(c0691n2, 0);
                            } else {
                                c0691n2.n(zG);
                            }
                            c0691n2.t();
                        }
                    }, true));
                    c0763u2.f11515e = false;
                    b11.f11566m = false;
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    gVarH.c();
                    c0763u2.f11514d = false;
                } catch (Throwable th) {
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                gVarH.c();
                throw th2;
            }
        }
    }

    public final androidx.compose.ui.node.B i(Object obj) {
        HashMap map;
        int i3;
        if (this.f11465n == 0) {
            return null;
        }
        androidx.compose.ui.node.B b10 = this.f11455a;
        int i10 = ((androidx.compose.runtime.collection.a) b10.n()).f10714a.c - this.f11466o;
        int i11 = i10 - this.f11465n;
        int i12 = i10 - 1;
        int i13 = i12;
        while (true) {
            map = this.f11459f;
            if (i13 < i11) {
                i3 = -1;
                break;
            }
            Object obj2 = map.get((androidx.compose.ui.node.B) ((androidx.compose.runtime.collection.a) b10.n()).get(i13));
            kotlin.jvm.internal.h.d(obj2);
            if (kotlin.jvm.internal.h.b(((C0763u) obj2).f11512a, obj)) {
                i3 = i13;
                break;
            }
            i13--;
        }
        if (i3 == -1) {
            while (true) {
                if (i12 < i11) {
                    i13 = i12;
                    break;
                }
                Object obj3 = map.get((androidx.compose.ui.node.B) ((androidx.compose.runtime.collection.a) b10.n()).get(i12));
                kotlin.jvm.internal.h.d(obj3);
                C0763u c0763u = (C0763u) obj3;
                Object obj4 = c0763u.f11512a;
                if (obj4 == AbstractC0760q.f11509a || this.c.l(obj, obj4)) {
                    c0763u.f11512a = obj;
                    i13 = i12;
                    i3 = i13;
                    break;
                }
                i12--;
            }
        }
        if (i3 == -1) {
            return null;
        }
        if (i13 != i11) {
            b10.f11566m = true;
            b10.E(i13, i11, 1);
            b10.f11566m = false;
        }
        this.f11465n--;
        androidx.compose.ui.node.B b11 = (androidx.compose.ui.node.B) ((androidx.compose.runtime.collection.a) b10.n()).get(i11);
        Object obj5 = map.get(b11);
        kotlin.jvm.internal.h.d(obj5);
        C0763u c0763u2 = (C0763u) obj5;
        c0763u2.f11516f = C0663c.J(Boolean.TRUE, androidx.compose.runtime.T.f10671f);
        c0763u2.f11515e = true;
        c0763u2.f11514d = true;
        return b11;
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void onRelease() {
        androidx.compose.ui.node.B b10 = this.f11455a;
        b10.f11566m = true;
        HashMap map = this.f11459f;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            C0700s c0700s = ((C0763u) it.next()).c;
            if (c0700s != null) {
                c0700s.l();
            }
        }
        b10.I();
        b10.f11566m = false;
        map.clear();
        this.f11460g.clear();
        this.f11466o = 0;
        this.f11465n = 0;
        this.j.clear();
        d();
    }
}
