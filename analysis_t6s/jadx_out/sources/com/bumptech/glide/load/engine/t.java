package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements N1.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19486b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f19488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f19489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N1.d f19490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f19491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N1.g f19492i;
    public int j;

    public t(Object obj, N1.d dVar, int i3, int i10, Map map, Class cls, Class cls2, N1.g gVar) {
        p071f2.f.c(obj, "Argument must not be null");
        this.f19486b = obj;
        p071f2.f.c(dVar, "Signature must not be null");
        this.f19490g = dVar;
        this.c = i3;
        this.f19487d = i10;
        p071f2.f.c(map, "Argument must not be null");
        this.f19491h = map;
        p071f2.f.c(cls, "Resource class must not be null");
        this.f19488e = cls;
        p071f2.f.c(cls2, "Transcode class must not be null");
        this.f19489f = cls2;
        p071f2.f.c(gVar, "Argument must not be null");
        this.f19492i = gVar;
    }

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f19486b.equals(tVar.f19486b) && this.f19490g.equals(tVar.f19490g) && this.f19487d == tVar.f19487d && this.c == tVar.c && this.f19491h.equals(tVar.f19491h) && this.f19488e.equals(tVar.f19488e) && this.f19489f.equals(tVar.f19489f) && this.f19492i.equals(tVar.f19492i)) {
                return true;
            }
        }
        return false;
    }

    @Override // N1.d
    public final int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.f19486b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = ((((this.f19490g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.f19487d;
            this.j = iHashCode2;
            int iHashCode3 = this.f19491h.hashCode() + (iHashCode2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.f19488e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f19489f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.f19492i.f3516b.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f19486b + ", width=" + this.c + ", height=" + this.f19487d + ", resourceClass=" + this.f19488e + ", transcodeClass=" + this.f19489f + ", signature=" + this.f19490g + ", hashCode=" + this.j + ", transformations=" + this.f19491h + ", options=" + this.f19492i + '}';
    }
}
