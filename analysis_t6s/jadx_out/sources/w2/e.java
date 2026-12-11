package w2;

import java.io.IOException;
import java.io.InputStream;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f38075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f38076b;
    public final p276x2.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38079f;

    public e(InputStream inputStream, byte[] bArr, p276x2.d dVar) {
        this.f38075a = inputStream;
        bArr.getClass();
        this.f38076b = bArr;
        dVar.getClass();
        this.c = dVar;
        this.f38077d = 0;
        this.f38078e = 0;
        this.f38079f = false;
    }

    public final void a() throws IOException {
        if (this.f38079f) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        g.e(this.f38078e <= this.f38077d);
        a();
        return this.f38075a.available() + (this.f38077d - this.f38078e);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f38079f) {
            return;
        }
        this.f38079f = true;
        this.c.release(this.f38076b);
        super.close();
    }

    public final void finalize() throws Throwable {
        if (!this.f38079f) {
            p252u2.a.f("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        g.e(this.f38078e <= this.f38077d);
        a();
        int i3 = this.f38078e;
        int i10 = this.f38077d;
        byte[] bArr = this.f38076b;
        if (i3 >= i10) {
            int i11 = this.f38075a.read(bArr);
            if (i11 <= 0) {
                return -1;
            }
            this.f38077d = i11;
            this.f38078e = 0;
        }
        int i12 = this.f38078e;
        this.f38078e = i12 + 1;
        return bArr[i12] & 255;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        g.e(this.f38078e <= this.f38077d);
        a();
        int i3 = this.f38077d;
        int i10 = this.f38078e;
        long j2 = i3 - i10;
        if (j2 >= j) {
            this.f38078e = (int) (((long) i10) + j);
            return j;
        }
        this.f38078e = i3;
        return this.f38075a.skip(j - j2) + j2;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        g.e(this.f38078e <= this.f38077d);
        a();
        int i11 = this.f38078e;
        int i12 = this.f38077d;
        byte[] bArr2 = this.f38076b;
        if (i11 >= i12) {
            int i13 = this.f38075a.read(bArr2);
            if (i13 <= 0) {
                return -1;
            }
            this.f38077d = i13;
            this.f38078e = 0;
        }
        int iMin = Math.min(this.f38077d - this.f38078e, i10);
        System.arraycopy(bArr2, this.f38078e, bArr, i3, iMin);
        this.f38078e += iMin;
        return iMin;
    }
}
