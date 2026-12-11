package p146l4;

import B4.D;
import B4.n;
import C4.AbstractC0166a;
import Q3.e;
import Q3.f;
import Q3.g;
import android.os.Looper;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.J;
import com.google.android.exoplayer2.i0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: l4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2137a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f35559a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f35560b = new HashSet(1);
    public final f c = new f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f35561d = new f(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Looper f35562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i0 f35563f;

    public abstract o a(q qVar, n nVar, long j);

    public final void b(J j) {
        HashSet hashSet = this.f35560b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(j);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        c();
    }

    public final void d(J j) {
        this.f35562e.getClass();
        HashSet hashSet = this.f35560b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(j);
        if (zIsEmpty) {
            e();
        }
    }

    public abstract C f();

    public final void g(J j, D d10) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f35562e;
        AbstractC0166a.e(looper == null || looper == looperMyLooper);
        i0 i0Var = this.f35563f;
        this.f35559a.add(j);
        if (this.f35562e == null) {
            this.f35562e = looperMyLooper;
            this.f35560b.add(j);
            h(d10);
        } else if (i0Var != null) {
            d(j);
            j.a(i0Var);
        }
    }

    public abstract void h(D d10);

    public final void i(i0 i0Var) {
        this.f35563f = i0Var;
        Iterator it = this.f35559a.iterator();
        while (it.hasNext()) {
            ((J) it.next()).a(i0Var);
        }
    }

    public abstract void j(o oVar);

    public final void k(J j) {
        ArrayList arrayList = this.f35559a;
        arrayList.remove(j);
        if (!arrayList.isEmpty()) {
            b(j);
            return;
        }
        this.f35562e = null;
        this.f35563f = null;
        this.f35560b.clear();
        l();
    }

    public abstract void l();

    public final void m(g gVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList = this.f35561d.c;
        for (e eVar : copyOnWriteArrayList) {
            if (eVar.f4199a == gVar) {
                copyOnWriteArrayList.remove(eVar);
            }
        }
    }

    public final void n(u uVar) {
        CopyOnWriteArrayList<t> copyOnWriteArrayList = this.c.c;
        for (t tVar : copyOnWriteArrayList) {
            if (tVar.f35617b == uVar) {
                copyOnWriteArrayList.remove(tVar);
            }
        }
    }

    public void c() {
    }

    public void e() {
    }
}
