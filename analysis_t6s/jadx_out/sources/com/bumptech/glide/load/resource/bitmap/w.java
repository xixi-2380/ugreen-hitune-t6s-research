package com.bumptech.glide.load.resource.bitmap;

import com.iflytek.sparkchain.utils.DataUtil;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile byte[] f19561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19562b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.f f19565f;

    public w(InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        super(inputStream);
        this.f19563d = -1;
        this.f19565f = fVar;
        this.f19561a = (byte[]) fVar.c(DataUtil.SIZE_64K, byte[].class);
    }

    public static void d() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(byte[] bArr, InputStream inputStream) throws IOException {
        int i3 = this.f19563d;
        if (i3 != -1) {
            int i10 = this.f19564e - i3;
            int i11 = this.c;
            if (i10 < i11) {
                if (i3 == 0 && i11 > bArr.length && this.f19562b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i11) {
                        i11 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f19565f.c(i11, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f19561a = bArr2;
                    this.f19565f.i(bArr);
                    bArr = bArr2;
                } else if (i3 > 0) {
                    System.arraycopy(bArr, i3, bArr, 0, bArr.length - i3);
                }
                int i12 = this.f19564e - this.f19563d;
                this.f19564e = i12;
                this.f19563d = 0;
                this.f19562b = 0;
                int i13 = inputStream.read(bArr, i12, bArr.length - i12);
                int i14 = this.f19564e;
                if (i13 > 0) {
                    i14 += i13;
                }
                this.f19562b = i14;
                return i13;
            }
        }
        int i15 = inputStream.read(bArr);
        if (i15 > 0) {
            this.f19563d = -1;
            this.f19564e = 0;
            this.f19562b = i15;
        }
        return i15;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f19561a == null || inputStream == null) {
            d();
            throw null;
        }
        return (this.f19562b - this.f19564e) + inputStream.available();
    }

    public final synchronized void c() {
        if (this.f19561a != null) {
            this.f19565f.i(this.f19561a);
            this.f19561a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f19561a != null) {
            this.f19565f.i(this.f19561a);
            this.f19561a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i3) {
        this.c = Math.max(this.c, i3);
        this.f19563d = this.f19564e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f19561a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            d();
            throw null;
        }
        if (this.f19564e >= this.f19562b && a(bArr, inputStream) == -1) {
            return -1;
        }
        if (bArr != this.f19561a && (bArr = this.f19561a) == null) {
            d();
            throw null;
        }
        int i3 = this.f19562b;
        int i10 = this.f19564e;
        if (i3 - i10 <= 0) {
            return -1;
        }
        this.f19564e = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f19561a == null) {
            throw new IOException("Stream is closed");
        }
        int i3 = this.f19563d;
        if (-1 == i3) {
            final String str = "Mark has been invalidated, pos: " + this.f19564e + " markLimit: " + this.c;
            throw new IOException(str) { // from class: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream$InvalidMarkException
                private static final long serialVersionUID = -4338378848813561757L;
            };
        }
        this.f19564e = i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f19561a;
        if (bArr == null) {
            d();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            d();
            throw null;
        }
        int i3 = this.f19562b;
        int i10 = this.f19564e;
        if (i3 - i10 >= j) {
            this.f19564e = (int) (((long) i10) + j);
            return j;
        }
        long j2 = ((long) i3) - ((long) i10);
        this.f19564e = i3;
        if (this.f19563d == -1 || j > this.c) {
            long jSkip = inputStream.skip(j - j2);
            if (jSkip > 0) {
                this.f19563d = -1;
            }
            return j2 + jSkip;
        }
        if (a(bArr, inputStream) == -1) {
            return j2;
        }
        int i11 = this.f19562b;
        int i12 = this.f19564e;
        if (i11 - i12 >= j - j2) {
            this.f19564e = (int) ((((long) i12) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i11)) - ((long) i12);
        this.f19564e = i11;
        return j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i3, int i10) {
        int i11;
        int i12;
        byte[] bArr2 = this.f19561a;
        if (bArr2 == null) {
            d();
            throw null;
        }
        if (i10 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i13 = this.f19564e;
            int i14 = this.f19562b;
            if (i13 < i14) {
                int i15 = i14 - i13;
                if (i15 >= i10) {
                    i15 = i10;
                }
                System.arraycopy(bArr2, i13, bArr, i3, i15);
                this.f19564e += i15;
                if (i15 == i10 || inputStream.available() == 0) {
                    return i15;
                }
                i3 += i15;
                i11 = i10 - i15;
            } else {
                i11 = i10;
            }
            while (true) {
                if (this.f19563d == -1 && i11 >= bArr2.length) {
                    i12 = inputStream.read(bArr, i3, i11);
                    if (i12 == -1) {
                        return i11 != i10 ? i10 - i11 : -1;
                    }
                } else {
                    if (a(bArr2, inputStream) == -1) {
                        return i11 != i10 ? i10 - i11 : -1;
                    }
                    if (bArr2 != this.f19561a && (bArr2 = this.f19561a) == null) {
                        d();
                        throw null;
                    }
                    int i16 = this.f19562b;
                    int i17 = this.f19564e;
                    i12 = i16 - i17;
                    if (i12 >= i11) {
                        i12 = i11;
                    }
                    System.arraycopy(bArr2, i17, bArr, i3, i12);
                    this.f19564e += i12;
                }
                i11 -= i12;
                if (i11 == 0) {
                    return i10;
                }
                if (inputStream.available() == 0) {
                    return i10 - i11;
                }
                i3 += i12;
            }
        } else {
            d();
            throw null;
        }
    }
}
