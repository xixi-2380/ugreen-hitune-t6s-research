package com.facebook.cache.disk;

import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.common.file.FileUtils$CreateDirectoryException;
import java.io.File;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p242t2.f f19910b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p192p2.c f19911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile y f19912e;

    public i(int i3, d dVar, String str, p192p2.c cVar) {
        this.f19909a = i3;
        this.f19911d = cVar;
        this.f19910b = dVar;
        this.c = str;
        Object obj = null;
        this.f19912e = new y(obj, 2, obj, false);
    }

    @Override // com.facebook.cache.disk.f
    public final void a() {
        try {
            i().a();
        } catch (IOException e10) {
            p252u2.a.i("purgeUnexpectedResources", e10, i.class);
        }
    }

    @Override // com.facebook.cache.disk.f
    public final b b(Object obj, String str) {
        return i().b(obj, str);
    }

    @Override // com.facebook.cache.disk.f
    public final Collection c() {
        return i().c();
    }

    @Override // com.facebook.cache.disk.f
    public final void d() {
        i().d();
    }

    @Override // com.facebook.cache.disk.f
    public final long e(a aVar) {
        return i().e(aVar);
    }

    @Override // com.facebook.cache.disk.f
    public final p181o2.a f(String str, p192p2.e eVar) {
        return i().f(str, eVar);
    }

    @Override // com.facebook.cache.disk.f
    public final boolean g(String str, p192p2.e eVar) {
        return i().g(str, eVar);
    }

    public final void h() throws FileUtils$CreateDirectoryException {
        File file = new File((File) this.f19910b.get(), this.c);
        try {
            com.facebook.imagepipeline.nativecode.b.T(file);
            String absolutePath = file.getAbsolutePath();
            if (p252u2.a.f37781a.a(3)) {
                p252u2.b.b(3, i.class.getSimpleName(), "Created cache directory " + absolutePath);
            }
            this.f19912e = new y(file, 2, new c(file, this.f19909a, this.f19911d), false);
        } catch (FileUtils$CreateDirectoryException e10) {
            p192p2.c cVar = this.f19911d;
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            cVar.getClass();
            throw e10;
        }
    }

    public final synchronized f i() {
        f fVar;
        File file;
        y yVar = this.f19912e;
        if (((f) yVar.f19568b) == null || (file = (File) yVar.c) == null || !file.exists()) {
            if (((f) this.f19912e.f19568b) != null && ((File) this.f19912e.c) != null) {
                com.bumptech.glide.e.q((File) this.f19912e.c);
            }
            h();
        }
        fVar = (f) this.f19912e.f19568b;
        fVar.getClass();
        return fVar;
    }

    @Override // com.facebook.cache.disk.f
    public final boolean isExternal() {
        try {
            return i().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.facebook.cache.disk.f
    public final long remove(String str) {
        return i().remove(str);
    }
}
