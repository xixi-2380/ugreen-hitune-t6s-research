package p299z2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39487b;

    public a(InputStream inputStream, int i3) {
        super(inputStream);
        if (i3 < 0) {
            throw new IllegalArgumentException("limit must be >= 0");
        }
        this.f39486a = i3;
        this.f39487b = -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return Math.min(((FilterInputStream) this).in.available(), this.f39486a);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i3) {
        if (((FilterInputStream) this).in.markSupported()) {
            ((FilterInputStream) this).in.mark(i3);
            this.f39487b = this.f39486a;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.f39486a == 0) {
            return -1;
        }
        int i3 = ((FilterInputStream) this).in.read();
        if (i3 != -1) {
            this.f39486a--;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("mark is not supported");
        }
        if (this.f39487b == -1) {
            throw new IOException("mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f39486a = this.f39487b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(Math.min(j, this.f39486a));
        this.f39486a = (int) (((long) this.f39486a) - jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        int i11 = this.f39486a;
        if (i11 == 0) {
            return -1;
        }
        int i12 = ((FilterInputStream) this).in.read(bArr, i3, Math.min(i10, i11));
        if (i12 > 0) {
            this.f39486a -= i12;
        }
        return i12;
    }
}
