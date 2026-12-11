package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20440a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20441b;
    public final AutoCloseable c;

    public q(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.f20441b = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                fileOutputStream.close();
            }
            this.c = fileLockLock;
        } catch (Throwable th) {
            ((FileOutputStream) this.f20441b).close();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f20440a) {
            case 0:
                FileOutputStream fileOutputStream = (FileOutputStream) this.f20441b;
                try {
                    FileLock fileLock = (FileLock) this.c;
                    if (fileLock != null) {
                        fileLock.release();
                        break;
                    }
                    return;
                } finally {
                    fileOutputStream.close();
                }
            default:
                ((InputStream) this.c).close();
                return;
        }
    }

    public q(x xVar, InputStream inputStream) {
        this.f20441b = xVar;
        this.c = inputStream;
    }
}
