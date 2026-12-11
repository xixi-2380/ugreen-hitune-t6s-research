package com.bumptech.glide.request;

import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.load.resource.bitmap.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static f f19594s;

    public static f t() {
        if (f19594s == null) {
            f fVar = (f) new f().q(m.c, new j());
            if (fVar.f19580o && !fVar.f19581p) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            fVar.f19581p = true;
            fVar.f19580o = true;
            f19594s = fVar;
        }
        return f19594s;
    }

    @Override // com.bumptech.glide.request.a
    public final boolean equals(Object obj) {
        return (obj instanceof f) && super.equals(obj);
    }
}
