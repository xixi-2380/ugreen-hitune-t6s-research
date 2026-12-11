package com.bumptech.glide.load.engine;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements p071f2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f19452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19453b;

    public /* synthetic */ m(Object obj) {
        this.f19453b = obj;
    }

    public P1.a a() {
        if (((P1.a) this.f19452a) == null) {
            synchronized (this) {
                try {
                    if (((P1.a) this.f19452a) == null) {
                        File cacheDir = ((P1.d) ((org.bouncycastle.jcajce.util.a) this.f19453b).f36565b).f3997a.getCacheDir();
                        P1.c cVar = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            cVar = new P1.c(file, 0);
                        }
                        this.f19452a = cVar;
                    }
                    if (((P1.a) this.f19452a) == null) {
                        this.f19452a = new w2.c(4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (P1.a) this.f19452a;
    }

    @Override // p071f2.g
    public Object get() {
        if (this.f19452a == null) {
            synchronized (this) {
                try {
                    if (this.f19452a == null) {
                        Object obj = ((p071f2.g) this.f19453b).get();
                        p071f2.f.c(obj, "Argument must not be null");
                        this.f19452a = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f19452a;
    }
}
