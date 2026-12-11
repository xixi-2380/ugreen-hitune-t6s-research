package X1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.l;
import java.util.ArrayList;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M1.d f5618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f5619b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f5620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.a f5621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.i f5624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f5625i;
    public boolean j;
    public f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f5626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f5627m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5628n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5630p;

    public h(com.bumptech.glide.b bVar, M1.d dVar, int i3, int i10, Bitmap bitmap) {
        com.bumptech.glide.load.engine.bitmap_recycle.a aVar = bVar.f19254a;
        com.bumptech.glide.f fVar = bVar.c;
        Context baseContext = fVar.getBaseContext();
        l lVarF = com.bumptech.glide.b.b(baseContext).f(baseContext);
        Context baseContext2 = fVar.getBaseContext();
        l lVarF2 = com.bumptech.glide.b.b(baseContext2).f(baseContext2);
        lVarF2.getClass();
        com.bumptech.glide.i iVarU = new com.bumptech.glide.i(lVarF2.f19305a, lVarF2, Bitmap.class, lVarF2.f19306b).b(l.k).b(((com.bumptech.glide.request.f) ((com.bumptech.glide.request.f) ((com.bumptech.glide.request.f) new com.bumptech.glide.request.f().e(com.bumptech.glide.load.engine.l.f19448b)).s()).o()).i(i3, i10));
        this.c = new ArrayList();
        this.f5620d = lVarF;
        Handler handler = new Handler(Looper.getMainLooper(), new P5.a(this, 1));
        this.f5621e = aVar;
        this.f5619b = handler;
        this.f5624h = iVarU;
        this.f5618a = dVar;
        c(T1.c.f4809b, bitmap);
    }

    public final void a() {
        int i3;
        int i10;
        if (!this.f5622f || this.f5623g) {
            return;
        }
        f fVar = this.f5627m;
        if (fVar != null) {
            this.f5627m = null;
            b(fVar);
            return;
        }
        this.f5623g = true;
        M1.d dVar = this.f5618a;
        M1.b bVar = dVar.f3306l;
        int i11 = bVar.c;
        if (i11 <= 0 || (i10 = dVar.k) < 0) {
            i3 = 0;
        } else {
            i3 = (i10 < 0 || i10 >= i11) ? -1 : ((M1.a) bVar.f3290e.get(i10)).f3286i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i3);
        int i12 = (dVar.k + 1) % dVar.f3306l.c;
        dVar.k = i12;
        this.k = new f(this.f5619b, i12, jUptimeMillis);
        com.bumptech.glide.i iVarZ = this.f5624h.b((com.bumptech.glide.request.f) new com.bumptech.glide.request.f().n(new p057e2.b(Double.valueOf(Math.random())))).z(dVar);
        iVarZ.y(this.k, null, iVarZ, p071f2.f.f30295a);
    }

    public final void b(f fVar) {
        this.f5623g = false;
        boolean z10 = this.j;
        Handler handler = this.f5619b;
        if (z10) {
            handler.obtainMessage(2, fVar).sendToTarget();
            return;
        }
        if (!this.f5622f) {
            this.f5627m = fVar;
            return;
        }
        if (fVar.f5617g != null) {
            Bitmap bitmap = this.f5626l;
            if (bitmap != null) {
                this.f5621e.e(bitmap);
                this.f5626l = null;
            }
            f fVar2 = this.f5625i;
            this.f5625i = fVar;
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                d dVar = (d) ((g) arrayList.get(size));
                Object callback = dVar.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    dVar.stop();
                    dVar.invalidateSelf();
                } else {
                    dVar.invalidateSelf();
                    h hVar = (h) dVar.f5603a.f5602b;
                    f fVar3 = hVar.f5625i;
                    if ((fVar3 != null ? fVar3.f5615e : -1) == hVar.f5618a.f3306l.c - 1) {
                        dVar.f5607f++;
                    }
                    int i3 = dVar.f5608g;
                    if (i3 != -1 && dVar.f5607f >= i3) {
                        dVar.stop();
                    }
                }
            }
            if (fVar2 != null) {
                handler.obtainMessage(2, fVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(N1.j jVar, Bitmap bitmap) {
        p071f2.f.c(jVar, "Argument must not be null");
        p071f2.f.c(bitmap, "Argument must not be null");
        this.f5626l = bitmap;
        this.f5624h = this.f5624h.b(new com.bumptech.glide.request.f().p(jVar, true));
        this.f5628n = n.c(bitmap);
        this.f5629o = bitmap.getWidth();
        this.f5630p = bitmap.getHeight();
    }
}
