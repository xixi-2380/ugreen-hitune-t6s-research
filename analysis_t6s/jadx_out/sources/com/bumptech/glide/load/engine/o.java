package com.bumptech.glide.load.engine;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.request.g f19462b;
    public final /* synthetic */ r c;

    public /* synthetic */ o(r rVar, com.bumptech.glide.request.g gVar, int i3) {
        this.f19461a = i3;
        this.c = rVar;
        this.f19462b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19461a) {
            case 0:
                com.bumptech.glide.request.g gVar = this.f19462b;
                gVar.f19600b.a();
                synchronized (gVar.c) {
                    synchronized (this.c) {
                        try {
                            if (((ArrayList) this.c.f19467a.f19466b).contains(new p(this.f19462b, p071f2.f.f30296b))) {
                                r rVar = this.c;
                                com.bumptech.glide.request.g gVar2 = this.f19462b;
                                rVar.getClass();
                                try {
                                    gVar2.g(rVar.f19480q, 5);
                                } catch (Throwable th) {
                                    throw new CallbackException(th);
                                }
                            }
                            this.c.d();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return;
            default:
                com.bumptech.glide.request.g gVar3 = this.f19462b;
                gVar3.f19600b.a();
                synchronized (gVar3.c) {
                    synchronized (this.c) {
                        try {
                            if (((ArrayList) this.c.f19467a.f19466b).contains(new p(this.f19462b, p071f2.f.f30296b))) {
                                this.c.f19482s.b();
                                r rVar2 = this.c;
                                com.bumptech.glide.request.g gVar4 = this.f19462b;
                                rVar2.getClass();
                                try {
                                    gVar4.h(rVar2.f19482s, rVar2.f19478o, rVar2.f19485v);
                                    this.c.h(this.f19462b);
                                } catch (Throwable th3) {
                                    throw new CallbackException(th3);
                                }
                            }
                            this.c.d();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
        }
    }
}
