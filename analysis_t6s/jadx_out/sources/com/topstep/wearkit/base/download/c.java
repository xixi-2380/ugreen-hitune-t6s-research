package com.topstep.wearkit.base.download;

import Nb.p;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f26957a;

    public c(File file) {
        this.f26957a = file;
    }

    public static void b(p pVar, InputStream input, File file, long j) throws IOException {
        h.g(input, "input");
        File file2 = new File(file.getAbsolutePath() + DiskFileUpload.postfix);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            byte[] bArr = new byte[4096];
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            long j2 = 0;
            int i3 = Integer.MIN_VALUE;
            while (true) {
                int i10 = input.read(bArr);
                ref$IntRef.element = i10;
                int i11 = -1;
                if (i10 == -1) {
                    fileOutputStream.flush();
                    if (file2.renameTo(file)) {
                        pVar.onNext(new e(100, file));
                        pVar.onComplete();
                    } else {
                        pVar.tryOnError(new FileDownloadException(0, "rename fail", null, 5, null));
                    }
                    fileOutputStream.close();
                    return;
                }
                if (pVar.isDisposed()) {
                    fileOutputStream.close();
                    return;
                }
                j2 += (long) ref$IntRef.element;
                int i12 = (int) ((j2 / j) * 100);
                if (i12 >= 0) {
                    i11 = i12 < 100 ? i12 : 99;
                }
                if (i3 != i11) {
                    pVar.onNext(new e(i11, null));
                    i3 = i11;
                }
                fileOutputStream.write(bArr, 0, ref$IntRef.element);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public abstract void a(p pVar, File file, String str);
}
