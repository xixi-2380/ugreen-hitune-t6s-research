package com.facebook.cache.disk;

import C4.C0171f;
import android.os.Environment;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.common.file.FileUtils$CreateDirectoryException;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f19881f = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f19882g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f19883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19884b;
    public final File c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p192p2.c f19885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A2.c f19886e;

    public c(File file, int i3, p192p2.c cVar) {
        this.f19883a = file;
        boolean zContains = false;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                try {
                    zContains = file.getCanonicalPath().contains(externalStorageDirectory.toString());
                } catch (IOException unused) {
                    CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                    cVar.getClass();
                }
            }
        } catch (Exception unused2) {
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory2 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            cVar.getClass();
        }
        this.f19884b = zContains;
        File file2 = new File(this.f19883a, B.b(i3, "v2.ols100."));
        this.c = file2;
        this.f19885d = cVar;
        File file3 = this.f19883a;
        if (!file3.exists()) {
            com.facebook.imagepipeline.nativecode.b.T(file2);
        } else if (!file2.exists()) {
            com.bumptech.glide.e.q(file3);
            try {
                com.facebook.imagepipeline.nativecode.b.T(file2);
            } catch (FileUtils$CreateDirectoryException unused3) {
                p192p2.c cVar2 = this.f19885d;
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory3 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                Objects.toString(file2);
                cVar2.getClass();
            }
        }
        this.f19886e = A2.c.f46a;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public static C1.i h(c cVar, File file) {
        C1.i iVar;
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf <= 0) {
            iVar = null;
        } else {
            String strSubstring = name.substring(iLastIndexOf);
            String str = ".cnt";
            if (!".cnt".equals(strSubstring)) {
                str = DiskFileUpload.postfix.equals(strSubstring) ? DiskFileUpload.postfix : null;
            }
            if (str == null) {
                iVar = null;
            } else {
                String strSubstring2 = name.substring(0, iLastIndexOf);
                if (str.equals(DiskFileUpload.postfix)) {
                    int iLastIndexOf2 = strSubstring2.lastIndexOf(46);
                    if (iLastIndexOf2 <= 0) {
                        iVar = null;
                    } else {
                        strSubstring2 = strSubstring2.substring(0, iLastIndexOf2);
                    }
                }
                iVar = new C1.i(str, strSubstring2);
            }
        }
        if (iVar != null && new File(cVar.j(iVar.c)).equals(file.getParentFile())) {
            return iVar;
        }
        return null;
    }

    @Override // com.facebook.cache.disk.f
    public final void a() {
        com.bumptech.glide.e.U(this.f19883a, new C0171f(this, 5));
    }

    @Override // com.facebook.cache.disk.f
    public final b b(Object obj, String str) throws IOException {
        File file = new File(j(str));
        boolean zExists = file.exists();
        p192p2.c cVar = this.f19885d;
        if (!zExists) {
            try {
                com.facebook.imagepipeline.nativecode.b.T(file);
            } catch (FileUtils$CreateDirectoryException e10) {
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                cVar.getClass();
                throw e10;
            }
        }
        try {
            return new b(this, str, File.createTempFile(str.concat("."), DiskFileUpload.postfix, file));
        } catch (IOException e11) {
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory2 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            cVar.getClass();
            throw e11;
        }
    }

    @Override // com.facebook.cache.disk.f
    public final Collection c() {
        y yVar = new y(this);
        com.bumptech.glide.e.U(this.c, yVar);
        return Collections.unmodifiableList((ArrayList) yVar.f19568b);
    }

    @Override // com.facebook.cache.disk.f
    public final void d() {
        File[] fileArrListFiles = this.f19883a.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                com.bumptech.glide.e.q(file);
            }
        }
    }

    @Override // com.facebook.cache.disk.f
    public final long e(a aVar) {
        File file = aVar.f19877b.f36233a;
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    @Override // com.facebook.cache.disk.f
    public final p181o2.a f(String str, p192p2.e eVar) {
        File fileI = i(str);
        if (!fileI.exists()) {
            return null;
        }
        this.f19886e.getClass();
        fileI.setLastModified(System.currentTimeMillis());
        return new p181o2.a(fileI);
    }

    @Override // com.facebook.cache.disk.f
    public final boolean g(String str, p192p2.e eVar) {
        return i(str).exists();
    }

    public final File i(String str) {
        return new File(o.u(o.w(j(str)), File.separator, str, ".cnt"));
    }

    @Override // com.facebook.cache.disk.f
    public final boolean isExternal() {
        return this.f19884b;
    }

    public final String j(String str) {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.c);
        return d1.p(File.separator, strValueOf, sb2);
    }

    @Override // com.facebook.cache.disk.f
    public final long remove(String str) {
        File fileI = i(str);
        if (!fileI.exists()) {
            return 0L;
        }
        long length = fileI.length();
        if (fileI.delete()) {
            return length;
        }
        return -1L;
    }
}
