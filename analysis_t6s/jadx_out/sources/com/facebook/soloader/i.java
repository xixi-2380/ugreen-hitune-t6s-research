package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f20427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZipEntry f20428b;
    public final ZipFile c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20430e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20431f = 0;

    public i(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.c = zipFile;
        this.f20428b = zipEntry;
        this.f20429d = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f20427a = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.f20427a;
        if (inputStream != null) {
            inputStream.close();
            this.f20430e = false;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.f20430e;
    }

    @Override // com.facebook.soloader.g
    public final int p(ByteBuffer byteBuffer, long j) throws IOException {
        if (this.f20427a == null) {
            throw new IOException("InputStream is null");
        }
        int iRemaining = byteBuffer.remaining();
        long j2 = this.f20429d;
        long j3 = j2 - j;
        if (j3 <= 0) {
            return -1;
        }
        int i3 = (int) j3;
        if (iRemaining > i3) {
            iRemaining = i3;
        }
        InputStream inputStream = this.f20427a;
        ZipEntry zipEntry = this.f20428b;
        if (inputStream == null) {
            throw new IOException(zipEntry.getName() + "'s InputStream is null");
        }
        long j9 = this.f20431f;
        if (j != j9) {
            if (j > j2) {
                j = j2;
            }
            if (j >= j9) {
                inputStream.skip(j - j9);
            } else {
                inputStream.close();
                InputStream inputStream2 = this.c.getInputStream(zipEntry);
                this.f20427a = inputStream2;
                if (inputStream2 == null) {
                    throw new IOException(zipEntry.getName() + "'s InputStream is null");
                }
                inputStream2.skip(j);
            }
            this.f20431f = j;
        }
        if (byteBuffer.hasArray()) {
            this.f20427a.read(byteBuffer.array(), 0, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            byte[] bArr = new byte[iRemaining];
            this.f20427a.read(bArr, 0, iRemaining);
            byteBuffer.put(bArr, 0, iRemaining);
        }
        this.f20431f += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        return p(byteBuffer, this.f20431f);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
