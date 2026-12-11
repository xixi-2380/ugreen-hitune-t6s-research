package com.facebook.imagepipeline.platform;

import C2.a;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.MemoryFile;
import b3.q;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import p242t2.c;
import p242t2.g;
import p276x2.b;
import w2.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public class GingerbreadPurgeableDecoder extends DalvikPurgeableDecoder {
    public static Method c;

    @c
    public GingerbreadPurgeableDecoder() {
        if (a.f554a) {
            return;
        }
        try {
            if (Class.forName("com.facebook.webpsupport.WebpBitmapFactoryImpl").newInstance() != null) {
                throw new ClassCastException();
            }
        } catch (Throwable unused) {
        }
        a.f554a = true;
    }

    public static MemoryFile g(b bVar, int i3, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        p299z2.a aVar;
        f fVar = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i3);
        memoryFile.allowPurging(false);
        try {
            f fVar2 = new f((q) bVar.n());
            try {
                aVar = new p299z2.a(fVar2, i3);
                try {
                    outputStream2 = memoryFile.getOutputStream();
                    outputStream2.getClass();
                    byte[] bArr2 = new byte[4096];
                    while (true) {
                        int i10 = aVar.read(bArr2);
                        if (i10 == -1) {
                            break;
                        }
                        outputStream2.write(bArr2, 0, i10);
                    }
                    if (bArr != null) {
                        memoryFile.writeBytes(bArr, 0, i3, bArr.length);
                    }
                    bVar.close();
                    p242t2.a.b(fVar2);
                    p242t2.a.b(aVar);
                    p242t2.a.a(outputStream2);
                    return memoryFile;
                } catch (Throwable th) {
                    th = th;
                    outputStream = outputStream2;
                    fVar = fVar2;
                    bVar.close();
                    p242t2.a.b(fVar);
                    p242t2.a.b(aVar);
                    p242t2.a.a(outputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                aVar = null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            aVar = null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap c(b bVar, BitmapFactory.Options options) throws Throwable {
        h(bVar, ((q) bVar.n()).l(), null);
        throw null;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap d(b bVar, int i3, BitmapFactory.Options options) throws Throwable {
        h(bVar, i3, DalvikPurgeableDecoder.e(bVar, i3) ? null : DalvikPurgeableDecoder.f20067b);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void h(b bVar, int i3, byte[] bArr) throws Throwable {
        MemoryFile memoryFile = 0;
        try {
            try {
                try {
                    i(g(bVar, i3, bArr));
                    throw new IllegalStateException("WebpBitmapFactory is null");
                } catch (IOException e10) {
                    e = e10;
                    g.h(e);
                    throw null;
                }
            } catch (Throwable th) {
                th = th;
                memoryFile = bVar;
                if (memoryFile != 0) {
                    memoryFile.close();
                }
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
        } catch (Throwable th2) {
            th = th2;
            if (memoryFile != 0) {
                memoryFile.close();
            }
            throw th;
        }
    }

    public final void i(MemoryFile memoryFile) throws Throwable {
        Method method;
        try {
            synchronized (this) {
                if (c == null) {
                    try {
                        c = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
                    } catch (Exception e10) {
                        g.h(e10);
                        throw null;
                    }
                }
                method = c;
            }
            Object objInvoke = method.invoke(memoryFile, null);
            objInvoke.getClass();
        } catch (Exception e11) {
            g.h(e11);
            throw null;
        }
    }
}
