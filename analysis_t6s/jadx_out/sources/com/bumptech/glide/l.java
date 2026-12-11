package com.bumptech.glide;

import B4.z;
import Z1.m;
import Z1.p;
import Z1.r;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements ComponentCallbacks2, Z1.h {
    public static final com.bumptech.glide.request.f k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f19305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f19306b;
    public final Z1.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f19307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f19308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f19309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f19310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Z1.b f19311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f19312i;
    public final com.bumptech.glide.request.f j;

    static {
        com.bumptech.glide.request.f fVar = (com.bumptech.glide.request.f) new com.bumptech.glide.request.f().d(Bitmap.class);
        fVar.f19580o = true;
        k = fVar;
        ((com.bumptech.glide.request.f) new com.bumptech.glide.request.f().d(X1.d.class)).f19580o = true;
    }

    public l(b bVar, Z1.f fVar, m mVar, Context context) {
        com.bumptech.glide.request.f fVar2;
        p pVar = new p(4);
        com.facebook.imagepipeline.cache.m mVar2 = bVar.f19258f;
        this.f19309f = new r();
        z zVar = new z(this, 20);
        this.f19310g = zVar;
        this.f19305a = bVar;
        this.c = fVar;
        this.f19308e = mVar;
        this.f19307d = pVar;
        this.f19306b = context;
        Context applicationContext = context.getApplicationContext();
        k kVar = new k(this, pVar);
        mVar2.getClass();
        boolean z10 = T4.c.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z10 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        Z1.b cVar = z10 ? new Z1.c(applicationContext, kVar) : new Z1.j();
        this.f19311h = cVar;
        synchronized (bVar.f19259g) {
            if (bVar.f19259g.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            bVar.f19259g.add(this);
        }
        if (n.i()) {
            n.f().post(zVar);
        } else {
            fVar.f(this);
        }
        fVar.f(cVar);
        this.f19312i = new CopyOnWriteArrayList(bVar.c.f19276e);
        f fVar3 = bVar.c;
        synchronized (fVar3) {
            try {
                if (fVar3.j == null) {
                    fVar3.f19275d.getClass();
                    com.bumptech.glide.request.f fVar4 = new com.bumptech.glide.request.f();
                    fVar4.f19580o = true;
                    fVar3.j = fVar4;
                }
                fVar2 = fVar3.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            com.bumptech.glide.request.f fVar5 = (com.bumptech.glide.request.f) fVar2.clone();
            if (fVar5.f19580o && !fVar5.f19581p) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            fVar5.f19581p = true;
            fVar5.f19580o = true;
            this.j = fVar5;
        }
    }

    public final void f(p028c2.e eVar) {
        if (eVar == null) {
            return;
        }
        boolean zL = l(eVar);
        com.bumptech.glide.request.c request = eVar.getRequest();
        if (zL) {
            return;
        }
        b bVar = this.f19305a;
        synchronized (bVar.f19259g) {
            try {
                Iterator it = bVar.f19259g.iterator();
                while (it.hasNext()) {
                    if (((l) it.next()).l(eVar)) {
                        return;
                    }
                }
                if (request != null) {
                    eVar.g(null);
                    request.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final i i(String str) {
        return new i(this.f19305a, this, Drawable.class, this.f19306b).z(str);
    }

    public final synchronized void j() {
        p pVar = this.f19307d;
        pVar.f6472b = true;
        for (com.bumptech.glide.request.c cVar : n.e((Set) pVar.c)) {
            if (cVar.isRunning()) {
                cVar.pause();
                ((HashSet) pVar.f6473d).add(cVar);
            }
        }
    }

    public final synchronized void k() {
        p pVar = this.f19307d;
        pVar.f6472b = false;
        for (com.bumptech.glide.request.c cVar : n.e((Set) pVar.c)) {
            if (!cVar.isComplete() && !cVar.isRunning()) {
                cVar.begin();
            }
        }
        ((HashSet) pVar.f6473d).clear();
    }

    public final synchronized boolean l(p028c2.e eVar) {
        com.bumptech.glide.request.c request = eVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f19307d.d(request)) {
            return false;
        }
        this.f19309f.f6476a.remove(eVar);
        eVar.g(null);
        return true;
    }

    @Override // Z1.h
    public final synchronized void onDestroy() {
        try {
            this.f19309f.onDestroy();
            Iterator it = n.e(this.f19309f.f6476a).iterator();
            while (it.hasNext()) {
                f((p028c2.e) it.next());
            }
            this.f19309f.f6476a.clear();
            p pVar = this.f19307d;
            Iterator it2 = n.e((Set) pVar.c).iterator();
            while (it2.hasNext()) {
                pVar.d((com.bumptech.glide.request.c) it2.next());
            }
            ((HashSet) pVar.f6473d).clear();
            this.c.e(this);
            this.c.e(this.f19311h);
            n.f().removeCallbacks(this.f19310g);
            b bVar = this.f19305a;
            synchronized (bVar.f19259g) {
                if (!bVar.f19259g.contains(this)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                bVar.f19259g.remove(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // Z1.h
    public final synchronized void onStart() {
        k();
        this.f19309f.onStart();
    }

    @Override // Z1.h
    public final synchronized void onStop() {
        j();
        this.f19309f.onStop();
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f19307d + ", treeNode=" + this.f19308e + "}";
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
    }
}
