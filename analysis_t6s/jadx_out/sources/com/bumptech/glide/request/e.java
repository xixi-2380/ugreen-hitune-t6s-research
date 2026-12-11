package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Future, p028c2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f19589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f19590b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public GlideException f19593f;

    @Override // p028c2.e
    public final synchronized void b(Object obj) {
    }

    @Override // p028c2.e
    public final void c(g gVar) throws Throwable {
        gVar.j(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.c = true;
                notifyAll();
                c cVar = null;
                if (z10) {
                    c cVar2 = this.f19590b;
                    this.f19590b = null;
                    cVar = cVar2;
                }
                if (cVar != null) {
                    cVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p028c2.e
    public final synchronized void g(c cVar) {
        this.f19590b = cVar;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
            return i(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // p028c2.e
    public final synchronized c getRequest() {
        return this.f19590b;
    }

    @Override // p028c2.e
    public final synchronized void h(Drawable drawable) {
    }

    public final synchronized Object i(Long l3) {
        if (!isDone() && !n.i()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
        if (this.c) {
            throw new CancellationException();
        }
        if (this.f19592e) {
            throw new ExecutionException(this.f19593f);
        }
        if (this.f19591d) {
            return this.f19589a;
        }
        if (l3 == null) {
            wait(0L);
        } else if (l3.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l3.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                wait(jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.f19592e) {
            throw new ExecutionException(this.f19593f);
        }
        if (this.c) {
            throw new CancellationException();
        }
        if (!this.f19591d) {
            throw new TimeoutException();
        }
        return this.f19589a;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.c;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        return this.c || this.f19591d || this.f19592e;
    }

    public final synchronized void j(GlideException glideException) {
        this.f19592e = true;
        this.f19593f = glideException;
        notifyAll();
    }

    public final synchronized void k(Object obj) {
        this.f19591d = true;
        this.f19589a = obj;
        notifyAll();
    }

    public final String toString() {
        c cVar;
        String str;
        String strP = d1.p(super.toString(), "[status=", new StringBuilder());
        synchronized (this) {
            try {
                cVar = null;
                if (this.c) {
                    str = "CANCELLED";
                } else if (this.f19592e) {
                    str = "FAILURE";
                } else if (this.f19591d) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    cVar = this.f19590b;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cVar == null) {
            return o.o(strP, str, "]");
        }
        return strP + str + ", request=[" + cVar + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return i(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // Z1.h
    public final void onDestroy() {
    }

    @Override // Z1.h
    public final void onStart() {
    }

    @Override // Z1.h
    public final void onStop() {
    }

    @Override // p028c2.e
    public final void a(g gVar) {
    }

    @Override // p028c2.e
    public final void d(Drawable drawable) {
    }

    @Override // p028c2.e
    public final void e(Drawable drawable) {
    }
}
