package androidx.core.view;

import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f12783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f12784b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    public r(Runnable runnable) {
        this.f12783a = runnable;
    }

    public final boolean a(MenuItem menuItem) {
        Iterator it = this.f12784b.iterator();
        while (it.hasNext()) {
            if (((androidx.fragment.app.Z) ((InterfaceC0897u) it.next())).f12957a.p(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void b(InterfaceC0897u interfaceC0897u) {
        this.f12784b.remove(interfaceC0897u);
        C0893q c0893q = (C0893q) this.c.remove(interfaceC0897u);
        if (c0893q != null) {
            c0893q.f12779a.c(c0893q.f12780b);
            c0893q.f12780b = null;
        }
        this.f12783a.run();
    }
}
