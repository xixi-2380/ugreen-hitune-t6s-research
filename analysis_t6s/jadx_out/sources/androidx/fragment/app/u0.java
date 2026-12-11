package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13102a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13103b = new HashMap();
    public final HashMap c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0930n0 f13104d;

    public final void a(H h10) {
        if (this.f13102a.contains(h10)) {
            throw new IllegalStateException("Fragment already added: " + h10);
        }
        synchronized (this.f13102a) {
            this.f13102a.add(h10);
        }
        h10.mAdded = true;
    }

    public final H b(String str) {
        t0 t0Var = (t0) this.f13103b.get(str);
        if (t0Var != null) {
            return t0Var.c;
        }
        return null;
    }

    public final H c(String str) {
        H hFindFragmentByWho;
        for (t0 t0Var : this.f13103b.values()) {
            if (t0Var != null && (hFindFragmentByWho = t0Var.c.findFragmentByWho(str)) != null) {
                return hFindFragmentByWho;
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (t0 t0Var : this.f13103b.values()) {
            if (t0Var != null) {
                arrayList.add(t0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (t0 t0Var : this.f13103b.values()) {
            if (t0Var != null) {
                arrayList.add(t0Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.f13102a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f13102a) {
            arrayList = new ArrayList(this.f13102a);
        }
        return arrayList;
    }

    public final void g(t0 t0Var) {
        H h10 = t0Var.c;
        String str = h10.mWho;
        HashMap map = this.f13103b;
        if (map.get(str) != null) {
            return;
        }
        map.put(h10.mWho, t0Var);
        if (h10.mRetainInstanceChangedWhileDetached) {
            if (h10.mRetainInstance) {
                this.f13104d.i(h10);
            } else {
                this.f13104d.m(h10);
            }
            h10.mRetainInstanceChangedWhileDetached = false;
        }
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + h10);
        }
    }

    public final void h(t0 t0Var) {
        H h10 = t0Var.c;
        if (h10.mRetainInstance) {
            this.f13104d.m(h10);
        }
        String str = h10.mWho;
        HashMap map = this.f13103b;
        if (map.get(str) == t0Var && ((t0) map.put(h10.mWho, null)) != null && AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + h10);
        }
    }

    public final Bundle i(String str, Bundle bundle) {
        HashMap map = this.c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }
}
