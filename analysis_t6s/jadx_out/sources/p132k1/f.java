package p132k1;

import Ba.m;
import bolts.ExecutorException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p071f2.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ExecutorService f33724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f33725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f33726i;
    public static final f j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33728b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f33730e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33727a = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f33731f = new ArrayList();

    static {
        c cVar = c.f33719d;
        f33724g = cVar.f33720a;
        f33725h = cVar.c;
        e eVar = a.f33714b.f33716a;
        new f((Boolean) null);
        f33726i = new f(Boolean.TRUE);
        j = new f(Boolean.FALSE);
        new f(0);
    }

    public f() {
    }

    public static f a(Callable callable, Executor executor) {
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = new com.ugreen.unisdk.h6magic.custom.ota.e(15);
        try {
            executor.execute(new m(eVar, 16, callable, false));
        } catch (Exception e10) {
            eVar.o(new ExecutorException(e10));
        }
        return (f) eVar.f29885b;
    }

    public static f b(Exception exc) {
        f fVar = new f();
        synchronized (fVar.f33727a) {
            try {
                if (fVar.f33728b) {
                    throw new IllegalStateException("Cannot set the error on a completed task.");
                }
                fVar.f33728b = true;
                fVar.f33730e = exc;
                fVar.f33727a.notifyAll();
                fVar.e();
                return fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.f33727a) {
            exc = this.f33730e;
        }
        return exc;
    }

    public final boolean d() {
        boolean z10;
        synchronized (this.f33727a) {
            z10 = c() != null;
        }
        return z10;
    }

    public final void e() {
        synchronized (this.f33727a) {
            Iterator it = this.f33731f.iterator();
            while (it.hasNext()) {
                try {
                    ((d) it.next()).a(this);
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f33731f = null;
        }
    }

    public final boolean f() {
        synchronized (this.f33727a) {
            try {
                if (this.f33728b) {
                    return false;
                }
                this.f33728b = true;
                this.c = true;
                this.f33727a.notifyAll();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(Object obj) {
        synchronized (this.f33727a) {
            try {
                if (this.f33728b) {
                    return false;
                }
                this.f33728b = true;
                this.f33729d = obj;
                this.f33727a.notifyAll();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public f(Boolean bool) {
        g(bool);
    }

    public f(int i3) {
        f();
    }
}
