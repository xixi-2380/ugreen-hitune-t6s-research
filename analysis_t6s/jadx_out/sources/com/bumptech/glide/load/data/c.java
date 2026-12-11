package com.bumptech.glide.load.data;

import com.iflytek.sparkchain.utils.DataUtil;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f19318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f19319b;
    public final com.bumptech.glide.load.engine.bitmap_recycle.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19320d;

    public c(FileOutputStream fileOutputStream, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        this.f19318a = fileOutputStream;
        this.c = fVar;
        this.f19319b = (byte[]) fVar.c(DataUtil.SIZE_64K, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f19318a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f19319b;
            if (bArr != null) {
                this.c.i(bArr);
                this.f19319b = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i3 = this.f19320d;
        FileOutputStream fileOutputStream = this.f19318a;
        if (i3 > 0) {
            fileOutputStream.write(this.f19319b, 0, i3);
            this.f19320d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i3) throws IOException {
        byte[] bArr = this.f19319b;
        int i10 = this.f19320d;
        int i11 = i10 + 1;
        this.f19320d = i11;
        bArr[i10] = (byte) i3;
        if (i11 != bArr.length || i11 <= 0) {
            return;
        }
        this.f19318a.write(bArr, 0, i11);
        this.f19320d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i3, int i10) throws IOException {
        int i11 = 0;
        do {
            int i12 = i10 - i11;
            int i13 = i3 + i11;
            int i14 = this.f19320d;
            FileOutputStream fileOutputStream = this.f19318a;
            if (i14 == 0 && i12 >= this.f19319b.length) {
                fileOutputStream.write(bArr, i13, i12);
                return;
            }
            int iMin = Math.min(i12, this.f19319b.length - i14);
            System.arraycopy(bArr, i13, this.f19319b, this.f19320d, iMin);
            int i15 = this.f19320d + iMin;
            this.f19320d = i15;
            i11 += iMin;
            byte[] bArr2 = this.f19319b;
            if (i15 == bArr2.length && i15 > 0) {
                fileOutputStream.write(bArr2, 0, i15);
                this.f19320d = 0;
            }
        } while (i11 < i10);
    }
}
