package com.facebook.soloader;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y implements Closeable {
    public static void a(q qVar, byte[] bArr, File file) {
        RandomAccessFile randomAccessFile;
        int i3;
        StringBuilder sb2 = new StringBuilder("extracting DSO ");
        x xVar = (x) qVar.f20441b;
        InputStream inputStream = (InputStream) qVar.c;
        sb2.append(xVar.f20443a);
        String string = sb2.toString();
        if (r.f(4, "fb-UnpackingSoSource")) {
            Log.i("fb-UnpackingSoSource", string);
        }
        File file2 = new File(file, xVar.f20443a);
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                try {
                    int iAvailable = inputStream.available();
                    if (iAvailable > 1) {
                        randomAccessFile = randomAccessFile2;
                        try {
                            SysUtil$LollipopSysdeps.fallocateIfSupported(randomAccessFile2.getFD(), iAvailable);
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            try {
                                randomAccessFile.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } else {
                        randomAccessFile = randomAccessFile2;
                    }
                    int i10 = 0;
                    while (i10 < Integer.MAX_VALUE && (i3 = inputStream.read(bArr, 0, Math.min(bArr.length, Integer.MAX_VALUE - i10))) != -1) {
                        randomAccessFile.write(bArr, 0, i3);
                        i10 += i3;
                    }
                    randomAccessFile.setLength(randomAccessFile.getFilePointer());
                    if (!file2.setExecutable(true, false)) {
                        throw new IOException("cannot make file executable: " + file2);
                    }
                    randomAccessFile.close();
                    if (!file2.exists() || file2.setWritable(false)) {
                        return;
                    }
                    Log.e("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                } catch (Throwable th4) {
                    th = th4;
                    randomAccessFile = randomAccessFile2;
                }
            } catch (IOException e10) {
                Log.e("fb-UnpackingSoSource", "error extracting dso  " + file2 + " due to: " + e10);
                v.b(file2);
                throw e10;
            }
        } catch (Throwable th5) {
            if (file2.exists() && !file2.setWritable(false)) {
                Log.e("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
            }
            throw th5;
        }
    }

    public abstract x[] c();

    public abstract void d(File file);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
