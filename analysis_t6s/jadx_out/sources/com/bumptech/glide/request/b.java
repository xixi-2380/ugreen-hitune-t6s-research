package com.bumptech.glide.request;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f19585b;
    public volatile c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f19586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RequestCoordinator$RequestState f19587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RequestCoordinator$RequestState f19588f;

    public b(Object obj, d dVar) {
        RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
        this.f19587e = requestCoordinator$RequestState;
        this.f19588f = requestCoordinator$RequestState;
        this.f19584a = obj;
        this.f19585b = dVar;
    }

    @Override // com.bumptech.glide.request.d, com.bumptech.glide.request.c
    public final boolean a() {
        boolean z10;
        synchronized (this.f19584a) {
            try {
                z10 = this.c.a() || this.f19586d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean b() {
        boolean z10;
        synchronized (this.f19584a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f19587e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.CLEARED;
                z10 = requestCoordinator$RequestState == requestCoordinator$RequestState2 && this.f19588f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final void begin() {
        synchronized (this.f19584a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f19587e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    this.f19587e = requestCoordinator$RequestState2;
                    this.c.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean c(c cVar) {
        boolean z10;
        boolean zEquals;
        RequestCoordinator$RequestState requestCoordinator$RequestState;
        synchronized (this.f19584a) {
            d dVar = this.f19585b;
            z10 = false;
            if (dVar == null || dVar.c(this)) {
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = this.f19587e;
                RequestCoordinator$RequestState requestCoordinator$RequestState3 = RequestCoordinator$RequestState.FAILED;
                if (requestCoordinator$RequestState2 != requestCoordinator$RequestState3) {
                    zEquals = cVar.equals(this.c);
                } else {
                    zEquals = cVar.equals(this.f19586d) && ((requestCoordinator$RequestState = this.f19588f) == RequestCoordinator$RequestState.SUCCESS || requestCoordinator$RequestState == requestCoordinator$RequestState3);
                }
                if (zEquals) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final void clear() {
        synchronized (this.f19584a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
                this.f19587e = requestCoordinator$RequestState;
                this.c.clear();
                if (this.f19588f != requestCoordinator$RequestState) {
                    this.f19588f = requestCoordinator$RequestState;
                    this.f19586d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean d(c cVar) {
        boolean z10;
        synchronized (this.f19584a) {
            d dVar = this.f19585b;
            z10 = dVar == null || dVar.d(this);
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public final void e(c cVar) {
        synchronized (this.f19584a) {
            try {
                if (cVar.equals(this.f19586d)) {
                    this.f19588f = RequestCoordinator$RequestState.FAILED;
                    d dVar = this.f19585b;
                    if (dVar != null) {
                        dVar.e(this);
                    }
                    return;
                }
                this.f19587e = RequestCoordinator$RequestState.FAILED;
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f19588f;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    this.f19588f = requestCoordinator$RequestState2;
                    this.f19586d.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean f(c cVar) {
        if (cVar instanceof b) {
            b bVar = (b) cVar;
            if (this.c.f(bVar.c) && this.f19586d.f(bVar.f19586d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.d
    public final void g(c cVar) {
        synchronized (this.f19584a) {
            try {
                if (cVar.equals(this.c)) {
                    this.f19587e = RequestCoordinator$RequestState.SUCCESS;
                } else if (cVar.equals(this.f19586d)) {
                    this.f19588f = RequestCoordinator$RequestState.SUCCESS;
                }
                d dVar = this.f19585b;
                if (dVar != null) {
                    dVar.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final d getRoot() {
        d root;
        synchronized (this.f19584a) {
            try {
                d dVar = this.f19585b;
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
        synchronized (this.f19584a) {
            d dVar = this.f19585b;
            z10 = (dVar == null || dVar.h(this)) && cVar.equals(this.c);
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isComplete() {
        boolean z10;
        synchronized (this.f19584a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f19587e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.SUCCESS;
                z10 = requestCoordinator$RequestState == requestCoordinator$RequestState2 || this.f19588f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f19584a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f19587e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                z10 = requestCoordinator$RequestState == requestCoordinator$RequestState2 || this.f19588f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final void pause() {
        synchronized (this.f19584a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f19587e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState == requestCoordinator$RequestState2) {
                    this.f19587e = RequestCoordinator$RequestState.PAUSED;
                    this.c.pause();
                }
                if (this.f19588f == requestCoordinator$RequestState2) {
                    this.f19588f = RequestCoordinator$RequestState.PAUSED;
                    this.f19586d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
