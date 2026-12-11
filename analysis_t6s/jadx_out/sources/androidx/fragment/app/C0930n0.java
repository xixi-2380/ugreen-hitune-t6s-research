package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.fragment.app.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0930n0 extends androidx.p011lifecycle.i0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final E0.b f13053h = new E0.b(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13056e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13054b = new HashMap();
    public final HashMap c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f13055d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13057f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13058g = false;

    public C0930n0(boolean z10) {
        this.f13056e = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0930n0.class == obj.getClass()) {
            C0930n0 c0930n0 = (C0930n0) obj;
            if (this.f13054b.equals(c0930n0.f13054b) && this.c.equals(c0930n0.c) && this.f13055d.equals(c0930n0.f13055d)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.p011lifecycle.i0
    public final void f() {
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f13057f = true;
    }

    public final int hashCode() {
        return this.f13055d.hashCode() + ((this.c.hashCode() + (this.f13054b.hashCode() * 31)) * 31);
    }

    public final void i(H h10) {
        if (this.f13058g) {
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        String str = h10.mWho;
        HashMap map = this.f13054b;
        if (map.containsKey(str)) {
            return;
        }
        map.put(h10.mWho, h10);
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + h10);
        }
    }

    public final void j(H h10, boolean z10) {
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + h10);
        }
        l(h10.mWho, z10);
    }

    public final void k(String str, boolean z10) {
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        l(str, z10);
    }

    public final void l(String str, boolean z10) {
        HashMap map = this.c;
        C0930n0 c0930n0 = (C0930n0) map.get(str);
        if (c0930n0 != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c0930n0.c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c0930n0.k((String) it.next(), true);
                }
            }
            c0930n0.f();
            map.remove(str);
        }
        HashMap map2 = this.f13055d;
        androidx.p011lifecycle.n0 n0Var = (androidx.p011lifecycle.n0) map2.get(str);
        if (n0Var != null) {
            n0Var.a();
            map2.remove(str);
        }
    }

    public final void m(H h10) {
        if (this.f13058g) {
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f13054b.remove(h10.mWho) == null || !AbstractC0924k0.N(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + h10);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f13054b.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f13055d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
