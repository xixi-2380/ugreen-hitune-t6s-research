package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements N1.d {
    public static final p071f2.j j = new p071f2.j(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.f f19341b;
    public final N1.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N1.d f19342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f19345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N1.g f19346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N1.j f19347i;

    public C(com.bumptech.glide.load.engine.bitmap_recycle.f fVar, N1.d dVar, N1.d dVar2, int i3, int i10, N1.j jVar, Class cls, N1.g gVar) {
        this.f19341b = fVar;
        this.c = dVar;
        this.f19342d = dVar2;
        this.f19343e = i3;
        this.f19344f = i10;
        this.f19347i = jVar;
        this.f19345g = cls;
        this.f19346h = gVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        Object objE;
        com.bumptech.glide.load.engine.bitmap_recycle.f fVar = this.f19341b;
        synchronized (fVar) {
            com.bumptech.glide.load.engine.bitmap_recycle.e eVar = (com.bumptech.glide.load.engine.bitmap_recycle.e) fVar.f19369e;
            com.bumptech.glide.load.engine.bitmap_recycle.h hVarE1 = (com.bumptech.glide.load.engine.bitmap_recycle.h) ((ArrayDeque) eVar.f158b).poll();
            if (hVarE1 == null) {
                hVarE1 = eVar.E1();
            }
            com.bumptech.glide.load.engine.bitmap_recycle.d dVar = (com.bumptech.glide.load.engine.bitmap_recycle.d) hVarE1;
            dVar.f19365b = 8;
            dVar.c = byte[].class;
            objE = fVar.e(dVar, byte[].class);
        }
        byte[] bArr = (byte[]) objE;
        ByteBuffer.wrap(bArr).putInt(this.f19343e).putInt(this.f19344f).array();
        this.f19342d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        N1.j jVar = this.f19347i;
        if (jVar != null) {
            jVar.b(messageDigest);
        }
        this.f19346h.b(messageDigest);
        p071f2.j jVar2 = j;
        Class cls = this.f19345g;
        byte[] bytes = (byte[]) jVar2.a(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(N1.d.f3511a);
            jVar2.d(cls, bytes);
        }
        messageDigest.update(bytes);
        this.f19341b.i(bArr);
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        if (obj instanceof C) {
            C c = (C) obj;
            if (this.f19344f == c.f19344f && this.f19343e == c.f19343e && p071f2.n.b(this.f19347i, c.f19347i) && this.f19345g.equals(c.f19345g) && this.c.equals(c.c) && this.f19342d.equals(c.f19342d) && this.f19346h.equals(c.f19346h)) {
                return true;
            }
        }
        return false;
    }

    @Override // N1.d
    public final int hashCode() {
        int iHashCode = ((((this.f19342d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.f19343e) * 31) + this.f19344f;
        N1.j jVar = this.f19347i;
        if (jVar != null) {
            iHashCode = (iHashCode * 31) + jVar.hashCode();
        }
        return this.f19346h.f3516b.hashCode() + ((this.f19345g.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.f19342d + ", width=" + this.f19343e + ", height=" + this.f19344f + ", decodedResourceClass=" + this.f19345g + ", transformation='" + this.f19347i + "', options=" + this.f19346h + '}';
    }
}
