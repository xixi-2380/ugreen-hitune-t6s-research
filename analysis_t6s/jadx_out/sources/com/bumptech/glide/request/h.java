package com.bumptech.glide.request;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f19620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19621b;
    public volatile g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f19622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RequestCoordinator$RequestState f19623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RequestCoordinator$RequestState f19624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19625g;

    public h(Object obj, d dVar) {
        RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
        this.f19623e = requestCoordinator$RequestState;
        this.f19624f = requestCoordinator$RequestState;
        this.f19621b = obj;
        this.f19620a = dVar;
    }

    @Override // com.bumptech.glide.request.d, com.bumptech.glide.request.c
    public final boolean a() {
        boolean z10;
        synchronized (this.f19621b) {
            try {
                z10 = this.f19622d.a() || this.c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean b() {
        boolean z10;
        synchronized (this.f19621b) {
            z10 = this.f19623e == RequestCoordinator$RequestState.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final void begin() {
        synchronized (this.f19621b) {
            try {
                this.f19625g = true;
                try {
                    if (this.f19623e != RequestCoordinator$RequestState.SUCCESS) {
                        RequestCoordinator$RequestState requestCoordinator$RequestState = this.f19624f;
                        RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                        if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                            this.f19624f = requestCoordinator$RequestState2;
                            this.f19622d.begin();
                        }
                    }
                    if (this.f19625g) {
                        RequestCoordinator$RequestState requestCoordinator$RequestState3 = this.f19623e;
                        RequestCoordinator$RequestState requestCoordinator$RequestState4 = RequestCoordinator$RequestState.RUNNING;
                        if (requestCoordinator$RequestState3 != requestCoordinator$RequestState4) {
                            this.f19623e = requestCoordinator$RequestState4;
                            this.c.begin();
                        }
                    }
                    this.f19625g = false;
                } catch (Throwable th) {
                    this.f19625g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean c(c cVar) {
        boolean z10;
        synchronized (this.f19621b) {
            try {
                d dVar = this.f19620a;
                z10 = (dVar == null || dVar.c(this)) && cVar.equals(this.c) && !a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final void clear() {
        synchronized (this.f19621b) {
            this.f19625g = false;
            RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
            this.f19623e = requestCoordinator$RequestState;
            this.f19624f = requestCoordinator$RequestState;
            this.f19622d.clear();
            this.c.clear();
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean d(c cVar) {
        boolean z10;
        synchronized (this.f19621b) {
            try {
                d dVar = this.f19620a;
                z10 = (dVar == null || dVar.d(this)) && (cVar.equals(this.c) || this.f19623e != RequestCoordinator$RequestState.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public final void e(c cVar) {
        synchronized (this.f19621b) {
            try {
                if (!cVar.equals(this.c)) {
                    this.f19624f = RequestCoordinator$RequestState.FAILED;
                    return;
                }
                this.f19623e = RequestCoordinator$RequestState.FAILED;
                d dVar = this.f19620a;
                if (dVar != null) {
                    dVar.e(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean f(c cVar) {
        if (!(cVar instanceof h)) {
            return false;
        }
        h hVar = (h) cVar;
        if (this.c == null) {
            if (hVar.c != null) {
                return false;
            }
        } else if (!this.c.f(hVar.c)) {
            return false;
        }
        if (this.f19622d == null) {
            return hVar.f19622d == null;
        }
        return this.f19622d.f(hVar.f19622d);
    }

    @Override // com.bumptech.glide.request.d
    public final void g(c cVar) {
        synchronized (this.f19621b) {
            try {
                if (cVar.equals(this.f19622d)) {
                    this.f19624f = RequestCoordinator$RequestState.SUCCESS;
                    return;
                }
                this.f19623e = RequestCoordinator$RequestState.SUCCESS;
                d dVar = this.f19620a;
                if (dVar != null) {
                    dVar.g(this);
                }
                if (!this.f19624f.isComplete()) {
                    this.f19622d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final d getRoot() {
        d root;
        synchronized (this.f19621b) {
            try {
                d dVar = this.f19620a;
                root = dVar != null ? dVar.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.d
    public final boolean h(c cVar) {
        boolean z10;
        synchronized (this.f19621b) {
            try {
                d dVar = this.f19620a;
                z10 = (dVar == null || dVar.h(this)) && cVar.equals(this.c) && this.f19623e != RequestCoordinator$RequestState.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isComplete() {
        boolean z10;
        synchronized (this.f19621b) {
            z10 = this.f19623e == RequestCoordinator$RequestState.SUCCESS;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f19621b) {
            z10 = this.f19623e == RequestCoordinator$RequestState.RUNNING;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final void pause() {
        synchronized (this.f19621b) {
            try {
                if (!this.f19624f.isComplete()) {
                    this.f19624f = RequestCoordinator$RequestState.PAUSED;
                    this.f19622d.pause();
                }
                if (!this.f19623e.isComplete()) {
                    this.f19623e = RequestCoordinator$RequestState.PAUSED;
                    this.c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
