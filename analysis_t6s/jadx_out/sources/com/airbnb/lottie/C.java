package com.airbnb.lottie;

import B4.RunnableC0163c;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Executor f14566e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f14567a = new LinkedHashSet(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f14568b = new LinkedHashSet(1);
    public final Handler c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile A f14569d = null;

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f14566e = new androidx.profileinstaller.b(0);
        } else {
            f14566e = Executors.newCachedThreadPool(new I1.e());
        }
    }

    public C(j jVar) {
        d(new A(jVar));
    }

    public final synchronized void a(y yVar) {
        Throwable th;
        try {
            A a2 = this.f14569d;
            if (a2 != null && (th = a2.f14564b) != null) {
                yVar.onResult(th);
            }
            this.f14568b.add(yVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(y yVar) {
        j jVar;
        try {
            A a2 = this.f14569d;
            if (a2 != null && (jVar = a2.f14563a) != null) {
                yVar.onResult(jVar);
            }
            this.f14567a.add(yVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        A a2 = this.f14569d;
        if (a2 == null) {
            return;
        }
        j jVar = a2.f14563a;
        if (jVar != null) {
            synchronized (this) {
                Iterator it = new ArrayList(this.f14567a).iterator();
                while (it.hasNext()) {
                    ((y) it.next()).onResult(jVar);
                }
            }
            return;
        }
        Throwable th = a2.f14564b;
        synchronized (this) {
            ArrayList arrayList = new ArrayList(this.f14568b);
            if (arrayList.isEmpty()) {
                I1.d.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((y) it2.next()).onResult(th);
            }
        }
    }

    public final void d(A a2) {
        if (this.f14569d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f14569d = a2;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.c.post(new RunnableC0163c(this, 24));
        }
    }

    public C(Callable callable, boolean z10) {
        if (z10) {
            try {
                d((A) callable.call());
                return;
            } catch (Throwable th) {
                d(new A(th));
                return;
            }
        }
        Executor executor = f14566e;
        B b10 = new B(callable);
        b10.f14565a = this;
        executor.execute(b10);
    }
}
