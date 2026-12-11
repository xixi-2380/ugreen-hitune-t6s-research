package p071f2;

import androidx.compose.foundation.text.o;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30291b;

    public c(InputStream inputStream, long j) {
        super(inputStream);
        this.f30290a = j;
    }

    public final void a(int i3) throws IOException {
        if (i3 >= 0) {
            this.f30291b += i3;
            return;
        }
        long j = this.f30291b;
        long j2 = this.f30290a;
        if (j2 - j <= 0) {
            return;
        }
        StringBuilder sbV = o.v(j2, "Failed to read all expected data, expected: ", ", but read: ");
        sbV.append(this.f30291b);
        throw new IOException(sbV.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f30290a - ((long) this.f30291b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i3;
        i3 = super.read();
        a(i3 >= 0 ? 1 : -1);
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i3, int i10) {
        int i11;
        i11 = super.read(bArr, i3, i10);
        a(i11);
        return i11;
    }
}
