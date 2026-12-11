package androidx.p011lifecycle;

import B4.z;
import android.os.Looper;
import androidx.compose.foundation.text.o;
import java.io.Serializable;
import java.util.Map;
import p179o.a;
import p189p.d;
import p189p.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class J {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f13161b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f13163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f13164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13167i;
    public final z j;

    public J(Serializable serializable) {
        this.f13160a = new Object();
        this.f13161b = new f();
        this.c = 0;
        this.f13164f = k;
        this.j = new z(this, 17);
        this.f13163e = serializable;
        this.f13165g = 0;
    }

    public static void a(String str) {
        a.h0().f36201d.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(o.C("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(I i3) {
        if (i3.f13158b) {
            if (!i3.g()) {
                i3.b(false);
                return;
            }
            int i10 = i3.c;
            int i11 = this.f13165g;
            if (i10 >= i11) {
                return;
            }
            i3.c = i11;
            i3.f13157a.a(this.f13163e);
        }
    }

    public final void c(I i3) {
        if (this.f13166h) {
            this.f13167i = true;
            return;
        }
        this.f13166h = true;
        do {
            this.f13167i = false;
            if (i3 != null) {
                b(i3);
                i3 = null;
            } else {
                f fVar = this.f13161b;
                fVar.getClass();
                d dVar = new d(fVar);
                fVar.c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((I) ((Map.Entry) dVar.next()).getValue());
                    if (this.f13167i) {
                        break;
                    }
                }
            }
        } while (this.f13167i);
        this.f13166h = false;
    }

    public final Object d() {
        Object obj = this.f13163e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void e(C c, O o3) {
        a("observe");
        if (c.getLifecycle().b() == Lifecycle$State.DESTROYED) {
            return;
        }
        H h10 = new H(this, c, o3);
        I i3 = (I) this.f13161b.b(o3, h10);
        if (i3 != null && !i3.f(c)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (i3 != null) {
            return;
        }
        c.getLifecycle().a(h10);
    }

    public final void f(O o3) {
        a("observeForever");
        G g3 = new G(this, o3);
        I i3 = (I) this.f13161b.b(o3, g3);
        if (i3 instanceof H) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (i3 != null) {
            return;
        }
        g3.b(true);
    }

    public final void g(O o3) {
        a("removeObserver");
        I i3 = (I) this.f13161b.d(o3);
        if (i3 == null) {
            return;
        }
        i3.e();
        i3.b(false);
    }

    public abstract void h(Object obj);

    public J() {
        this.f13160a = new Object();
        this.f13161b = new f();
        this.c = 0;
        Object obj = k;
        this.f13164f = obj;
        this.j = new z(this, 17);
        this.f13163e = obj;
        this.f13165g = -1;
    }
}
