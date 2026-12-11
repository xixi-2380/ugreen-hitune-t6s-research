package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements N1.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N1.j f19551b;
    public final boolean c;

    public r(N1.j jVar, boolean z10) {
        this.f19551b = jVar;
        this.c = z10;
    }

    @Override // N1.j
    public final com.bumptech.glide.load.engine.A a(Context context, com.bumptech.glide.load.engine.A a2, int i3, int i10) {
        com.bumptech.glide.load.engine.bitmap_recycle.a aVar = com.bumptech.glide.b.a(context).f19254a;
        Drawable drawable = (Drawable) a2.get();
        C1042d c1042dA = q.a(aVar, drawable, i3, i10);
        if (c1042dA != null) {
            com.bumptech.glide.load.engine.A a10 = this.f19551b.a(context, c1042dA, i3, i10);
            if (!a10.equals(c1042dA)) {
                return new C1042d(context.getResources(), a10);
            }
            a10.recycle();
            return a2;
        }
        if (!this.c) {
            return a2;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        this.f19551b.b(messageDigest);
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f19551b.equals(((r) obj).f19551b);
        }
        return false;
    }

    @Override // N1.d
    public final int hashCode() {
        return this.f19551b.hashCode();
    }
}
