package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1039a implements N1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19518b;
    public final Object c;

    public /* synthetic */ C1039a(int i3, Object obj, Object obj2) {
        this.f19517a = i3;
        this.f19518b = obj;
        this.c = obj2;
    }

    @Override // N1.h
    public final com.bumptech.glide.load.engine.A a(Object obj, int i3, int i10, N1.g gVar) {
        boolean z10;
        w wVar;
        p071f2.d dVar;
        switch (this.f19517a) {
            case 0:
                com.bumptech.glide.load.engine.A a2 = ((N1.h) this.f19518b).a(obj, i3, i10, gVar);
                Resources resources = (Resources) this.c;
                if (a2 == null) {
                    return null;
                }
                return new C1042d(resources, a2);
            case 1:
                com.bumptech.glide.load.engine.A aC = ((V1.e) this.f19518b).c((Uri) obj, gVar);
                if (aC == null) {
                    return null;
                }
                return q.a((com.bumptech.glide.load.engine.bitmap_recycle.a) this.c, (Drawable) ((V1.d) aC).get(), i3, i10);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof w) {
                    wVar = (w) inputStream;
                    z10 = false;
                } else {
                    z10 = true;
                    wVar = new w(inputStream, (com.bumptech.glide.load.engine.bitmap_recycle.f) this.c);
                }
                ArrayDeque arrayDeque = p071f2.d.c;
                synchronized (arrayDeque) {
                    dVar = (p071f2.d) arrayDeque.poll();
                    break;
                }
                if (dVar == null) {
                    dVar = new p071f2.d();
                }
                p071f2.d dVar2 = dVar;
                dVar2.f30292a = wVar;
                p071f2.k kVar = new p071f2.k(dVar2);
                y yVar = new y(0, wVar, dVar2);
                try {
                    o oVar = (o) this.f19518b;
                    C1042d c1042dA = oVar.a(new com.ugreen.unisdk.h6magic.jl.operate.c(kVar, oVar.f19548d, oVar.c), i3, i10, gVar, yVar);
                    dVar2.f30293b = null;
                    dVar2.f30292a = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(dVar2);
                        break;
                    }
                    return c1042dA;
                } finally {
                    dVar2.f30293b = null;
                    dVar2.f30292a = null;
                    ArrayDeque arrayDeque2 = p071f2.d.c;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(dVar2);
                        if (z10) {
                            wVar.c();
                        }
                    }
                }
        }
    }

    @Override // N1.h
    public final boolean b(Object obj, N1.g gVar) {
        switch (this.f19517a) {
            case 0:
                return ((N1.h) this.f19518b).b(obj, gVar);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                ((o) this.f19518b).getClass();
                return true;
        }
    }

    public C1039a(Resources resources, N1.h hVar) {
        this.f19517a = 0;
        this.c = resources;
        this.f19518b = hVar;
    }
}
