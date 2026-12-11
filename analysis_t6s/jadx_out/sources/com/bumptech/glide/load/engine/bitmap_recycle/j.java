package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f19381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19382b;
    public Bitmap.Config c;

    public j(e eVar) {
        this.f19381a = eVar;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.h
    public final void a() {
        this.f19381a.v1(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f19382b == jVar.f19382b && n.b(this.c, jVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.f19382b * 31;
        Bitmap.Config config = this.c;
        return i3 + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return k.c(this.f19382b, this.c);
    }
}
