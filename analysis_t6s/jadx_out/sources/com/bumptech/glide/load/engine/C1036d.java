package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1036d implements N1.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N1.d f19398b;
    public final N1.d c;

    public C1036d(N1.d dVar, N1.d dVar2) {
        this.f19398b = dVar;
        this.c = dVar2;
    }

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        this.f19398b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        if (obj instanceof C1036d) {
            C1036d c1036d = (C1036d) obj;
            if (this.f19398b.equals(c1036d.f19398b) && this.c.equals(c1036d.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // N1.d
    public final int hashCode() {
        return this.c.hashCode() + (this.f19398b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f19398b + ", signature=" + this.c + '}';
    }
}
