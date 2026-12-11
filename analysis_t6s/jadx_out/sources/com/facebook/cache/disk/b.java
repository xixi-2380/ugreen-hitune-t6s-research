package com.facebook.cache.disk;

import android.content.Context;
import androidx.compose.foundation.text.o;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.common.file.FileUtils$ParentDirNotFoundException;
import com.facebook.common.file.FileUtils$RenameException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f19879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19880b;
    public final Object c;

    public b(Context context) {
        this.f19880b = new p192p2.d(14);
        this.c = context;
    }

    public p181o2.a a() throws FileUtils$RenameException {
        c cVar = (c) this.c;
        cVar.f19886e.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        File fileI = cVar.i((String) this.f19879a);
        try {
            com.facebook.imagepipeline.nativecode.b.Y((File) this.f19880b, fileI);
            if (fileI.exists()) {
                fileI.setLastModified(jCurrentTimeMillis);
            }
            return new p181o2.a(fileI);
        } catch (FileUtils$RenameException e10) {
            Throwable cause = e10.getCause();
            if (cause == null || (cause instanceof FileUtils$ParentDirNotFoundException) || (cause instanceof FileNotFoundException)) {
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            } else {
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory2 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            }
            p192p2.c cVar2 = cVar.f19885d;
            int i3 = c.f19882g;
            cVar2.getClass();
            throw e10;
        }
    }

    public void b(F8.d dVar) throws IOException {
        File file = (File) this.f19880b;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                p242t2.b bVar = new p242t2.b(fileOutputStream);
                bVar.f37725a = 0L;
                Z2.g gVar = (Z2.g) dVar.f1727b;
                com.facebook.imagepipeline.cache.d dVar2 = (com.facebook.imagepipeline.cache.d) dVar.c;
                kotlin.jvm.internal.h.d(gVar);
                InputStream inputStreamM = gVar.m();
                if (inputStreamM == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                dVar2.c.r(inputStreamM, bVar);
                bVar.flush();
                final long j = bVar.f37725a;
                fileOutputStream.close();
                if (file.length() == j) {
                    return;
                }
                final long length = file.length();
                throw new IOException(j, length) { // from class: com.facebook.cache.disk.DefaultDiskStorage$IncompleteFileException
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        StringBuilder sbV = o.v(j, "File was not written completely. Expected: ", ", found: ");
                        sbV.append(length);
                        super(sbV.toString());
                    }
                };
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e10) {
            p192p2.c cVar = ((c) this.c).f19885d;
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            int i3 = c.f19882g;
            cVar.getClass();
            throw e10;
        }
    }

    public b(c cVar, String str, File file) {
        this.c = cVar;
        this.f19879a = str;
        this.f19880b = file;
    }
}
