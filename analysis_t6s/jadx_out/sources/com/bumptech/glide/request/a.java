package com.bumptech.glide.request;

import N1.j;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.l;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.r;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.lib.gif.GifError;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19569a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19572e;
    public boolean j;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f19580o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19581p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f19583r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f19570b = l.f19450e;
    public Priority c = Priority.NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19573f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19574g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19575h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N1.d f19576i = p057e2.a.f30196b;
    public boolean k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public N1.g f19577l = new N1.g();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p071f2.b f19578m = new p071f2.b(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Class f19579n = Object.class;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f19582q = true;

    public static boolean g(int i3, int i10) {
        return (i3 & i10) != 0;
    }

    public a b(a aVar) {
        if (this.f19581p) {
            return clone().b(aVar);
        }
        int i3 = aVar.f19569a;
        if (g(aVar.f19569a, 1048576)) {
            this.f19583r = aVar.f19583r;
        }
        if (g(aVar.f19569a, 4)) {
            this.f19570b = aVar.f19570b;
        }
        if (g(aVar.f19569a, 8)) {
            this.c = aVar.c;
        }
        if (g(aVar.f19569a, 16)) {
            this.f19571d = 0;
            this.f19569a &= -33;
        }
        if (g(aVar.f19569a, 32)) {
            this.f19571d = aVar.f19571d;
            this.f19569a &= -17;
        }
        if (g(aVar.f19569a, 64)) {
            this.f19572e = 0;
            this.f19569a &= GifError.ERR_UNKNOWN_CHIP;
        }
        if (g(aVar.f19569a, 128)) {
            this.f19572e = aVar.f19572e;
            this.f19569a &= -65;
        }
        if (g(aVar.f19569a, 256)) {
            this.f19573f = aVar.f19573f;
        }
        if (g(aVar.f19569a, 512)) {
            this.f19575h = aVar.f19575h;
            this.f19574g = aVar.f19574g;
        }
        if (g(aVar.f19569a, 1024)) {
            this.f19576i = aVar.f19576i;
        }
        if (g(aVar.f19569a, 4096)) {
            this.f19579n = aVar.f19579n;
        }
        if (g(aVar.f19569a, 8192)) {
            this.f19569a &= -16385;
        }
        if (g(aVar.f19569a, 16384)) {
            this.f19569a &= -8193;
        }
        if (g(aVar.f19569a, DataUtil.SIZE_64K)) {
            this.k = aVar.k;
        }
        if (g(aVar.f19569a, 131072)) {
            this.j = aVar.j;
        }
        if (g(aVar.f19569a, 2048)) {
            this.f19578m.putAll(aVar.f19578m);
            this.f19582q = aVar.f19582q;
        }
        if (!this.k) {
            this.f19578m.clear();
            int i10 = this.f19569a;
            this.j = false;
            this.f19569a = i10 & (-133121);
            this.f19582q = true;
        }
        this.f19569a |= aVar.f19569a;
        this.f19577l.f3516b.g(aVar.f19577l.f3516b);
        l();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            N1.g gVar = new N1.g();
            aVar.f19577l = gVar;
            gVar.f3516b.g(this.f19577l.f3516b);
            p071f2.b bVar = new p071f2.b(0);
            aVar.f19578m = bVar;
            bVar.putAll(this.f19578m);
            aVar.f19580o = false;
            aVar.f19581p = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final a d(Class cls) {
        if (this.f19581p) {
            return clone().d(cls);
        }
        this.f19579n = cls;
        this.f19569a |= 4096;
        l();
        return this;
    }

    public final a e(l lVar) {
        if (this.f19581p) {
            return clone().e(lVar);
        }
        this.f19570b = lVar;
        this.f19569a |= 4;
        l();
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Float.compare(1.0f, 1.0f) != 0 || this.f19571d != aVar.f19571d) {
            return false;
        }
        char[] cArr = n.f30308a;
        return this.f19572e == aVar.f19572e && this.f19573f == aVar.f19573f && this.f19574g == aVar.f19574g && this.f19575h == aVar.f19575h && this.j == aVar.j && this.k == aVar.k && this.f19570b.equals(aVar.f19570b) && this.c == aVar.c && this.f19577l.equals(aVar.f19577l) && this.f19578m.equals(aVar.f19578m) && this.f19579n.equals(aVar.f19579n) && n.b(this.f19576i, aVar.f19576i);
    }

    public final a f(int i3) {
        if (this.f19581p) {
            return clone().f(i3);
        }
        this.f19571d = i3;
        this.f19569a = (this.f19569a | 32) & (-17);
        l();
        return this;
    }

    public final a h(m mVar, com.bumptech.glide.load.resource.bitmap.e eVar) {
        if (this.f19581p) {
            return clone().h(mVar, eVar);
        }
        m(m.f19537g, mVar);
        return p(eVar, false);
    }

    public int hashCode() {
        char[] cArr = n.f30308a;
        return n.h(n.h(n.h(n.h(n.h(n.h(n.h(n.g(0, n.g(0, n.g(this.k ? 1 : 0, n.g(this.j ? 1 : 0, n.g(this.f19575h, n.g(this.f19574g, n.g(this.f19573f ? 1 : 0, n.h(n.g(0, n.h(n.g(this.f19572e, n.h(n.g(this.f19571d, n.g(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.f19570b), this.c), this.f19577l), this.f19578m), this.f19579n), this.f19576i), null);
    }

    public final a i(int i3, int i10) {
        if (this.f19581p) {
            return clone().i(i3, i10);
        }
        this.f19575h = i3;
        this.f19574g = i10;
        this.f19569a |= 512;
        l();
        return this;
    }

    public final a j(int i3) {
        if (this.f19581p) {
            return clone().j(i3);
        }
        this.f19572e = i3;
        this.f19569a = (this.f19569a | 128) & (-65);
        l();
        return this;
    }

    public final a k(Priority priority) {
        if (this.f19581p) {
            return clone().k(priority);
        }
        p071f2.f.c(priority, "Argument must not be null");
        this.c = priority;
        this.f19569a |= 8;
        l();
        return this;
    }

    public final void l() {
        if (this.f19580o) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final a m(N1.f fVar, Object obj) {
        if (this.f19581p) {
            return clone().m(fVar, obj);
        }
        p071f2.f.b(fVar);
        this.f19577l.f3516b.put(fVar, obj);
        l();
        return this;
    }

    public final a n(p057e2.b bVar) {
        if (this.f19581p) {
            return clone().n(bVar);
        }
        this.f19576i = bVar;
        this.f19569a |= 1024;
        l();
        return this;
    }

    public final a o() {
        if (this.f19581p) {
            return clone().o();
        }
        this.f19573f = false;
        this.f19569a |= 256;
        l();
        return this;
    }

    public final a p(j jVar, boolean z10) {
        if (this.f19581p) {
            return clone().p(jVar, z10);
        }
        r rVar = new r(jVar, z10);
        r(Bitmap.class, jVar, z10);
        r(Drawable.class, rVar, z10);
        r(BitmapDrawable.class, rVar, z10);
        r(X1.d.class, new X1.e(jVar), z10);
        l();
        return this;
    }

    public final a q(m mVar, com.bumptech.glide.load.resource.bitmap.e eVar) {
        if (this.f19581p) {
            return clone().q(mVar, eVar);
        }
        m(m.f19537g, mVar);
        return p(eVar, true);
    }

    public final a r(Class cls, j jVar, boolean z10) {
        if (this.f19581p) {
            return clone().r(cls, jVar, z10);
        }
        p071f2.f.b(jVar);
        this.f19578m.put(cls, jVar);
        int i3 = this.f19569a;
        this.k = true;
        this.f19569a = 67584 | i3;
        this.f19582q = false;
        if (z10) {
            this.f19569a = i3 | 198656;
            this.j = true;
        }
        l();
        return this;
    }

    public final a s() {
        if (this.f19581p) {
            return clone().s();
        }
        this.f19583r = true;
        this.f19569a |= 1048576;
        l();
        return this;
    }
}
