package com.facebook.datasource;

import Ba.m;
import android.util.Pair;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f19920a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19922d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f19923e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19924f = CropImageView.DEFAULT_ASPECT_RATIO;
    public boolean c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractDataSource$DataSourceStatus f19921b = AbstractDataSource$DataSourceStatus.IN_PROGRESS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentLinkedQueue f19925g = new ConcurrentLinkedQueue();

    @Override // com.facebook.datasource.d
    public synchronized boolean a() {
        return this.f19922d != null;
    }

    public final synchronized Throwable c() {
        return this.f19923e;
    }

    @Override // com.facebook.datasource.d
    public boolean close() {
        synchronized (this) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                Object obj = this.f19922d;
                this.f19922d = null;
                if (obj != null) {
                    b(obj);
                }
                if (!f()) {
                    g();
                }
                synchronized (this) {
                    this.f19925g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized float d() {
        return this.f19924f;
    }

    public final synchronized boolean e() {
        return this.c;
    }

    public final synchronized boolean f() {
        return this.f19921b != AbstractDataSource$DataSourceStatus.IN_PROGRESS;
    }

    public final void g() {
        boolean z10;
        synchronized (this) {
            z10 = this.f19921b == AbstractDataSource$DataSourceStatus.FAILURE;
        }
        boolean zL = l();
        for (Pair pair : this.f19925g) {
            ((Executor) pair.second).execute(new a(this, z10, (f) pair.first, zL));
        }
    }

    @Override // com.facebook.datasource.d
    public synchronized Object getResult() {
        return this.f19922d;
    }

    public final boolean h(Throwable th, Map map) {
        boolean z10;
        synchronized (this) {
            if (this.c || this.f19921b != AbstractDataSource$DataSourceStatus.IN_PROGRESS) {
                z10 = false;
            } else {
                this.f19921b = AbstractDataSource$DataSourceStatus.FAILURE;
                this.f19923e = th;
                this.f19920a = map;
                z10 = true;
            }
        }
        if (z10) {
            g();
        }
        return z10;
    }

    public final boolean i(float f10) {
        boolean z10;
        synchronized (this) {
            z10 = false;
            if (!this.c && this.f19921b == AbstractDataSource$DataSourceStatus.IN_PROGRESS && f10 >= this.f19924f) {
                this.f19924f = f10;
                z10 = true;
            }
        }
        if (z10) {
            for (Pair pair : this.f19925g) {
                ((Executor) pair.second).execute(new m(4, this, (f) pair.first));
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x002c A[PHI: r3 r4
  0x002c: PHI (r3v7 java.lang.Object) = (r3v0 java.lang.Object), (r3v10 java.lang.Object) binds: [B:28:0x0036, B:22:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x002c: PHI (r4v4 boolean) = (r4v2 boolean), (r4v6 boolean) binds: [B:28:0x0036, B:22:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x001b -> B:33:0x003f). Please report as a decompilation issue!!! */
    public final boolean j(Object obj, boolean z10, Map map) {
        boolean z11;
        this.f19920a = map;
        Object obj2 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (this.c || this.f19921b != AbstractDataSource$DataSourceStatus.IN_PROGRESS) {
                            z11 = false;
                            if (obj != null) {
                                b(obj);
                            }
                        } else {
                            if (z10) {
                                this.f19921b = AbstractDataSource$DataSourceStatus.SUCCESS;
                                this.f19924f = 1.0f;
                            }
                            Object obj3 = this.f19922d;
                            if (obj3 != obj) {
                                try {
                                    this.f19922d = obj;
                                    obj = obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    obj2 = obj3;
                                    throw th;
                                }
                            } else {
                                obj = null;
                            }
                            z11 = true;
                            if (obj != null) {
                                b(obj);
                            }
                        }
                        if (z11) {
                            g();
                        }
                        return z11;
                    } catch (Throwable th2) {
                        obj2 = obj;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (obj2 != null) {
                b(obj2);
            }
            throw th4;
        }
    }

    public final void k(f fVar, Executor executor) {
        boolean z10;
        executor.getClass();
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                if (this.f19921b == AbstractDataSource$DataSourceStatus.IN_PROGRESS) {
                    this.f19925g.add(Pair.create(fVar, executor));
                }
                boolean z11 = a() || f() || l();
                if (z11) {
                    synchronized (this) {
                        z10 = this.f19921b == AbstractDataSource$DataSourceStatus.FAILURE;
                    }
                    executor.execute(new a(this, z10, fVar, l()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean l() {
        return e() && !f();
    }

    public void b(Object obj) {
    }
}
