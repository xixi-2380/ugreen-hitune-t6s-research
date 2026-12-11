package p299z2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f39488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39489b;
    public int c;

    public b(byte[] bArr, InputStream inputStream) {
        super(inputStream);
        this.f39488a = bArr;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i3) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i3);
            this.c = this.f39489b;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i3 = ((FilterInputStream) this).in.read();
        if (i3 != -1) {
            return i3;
        }
        int i10 = this.f39489b;
        byte[] bArr = this.f39488a;
        if (i10 >= bArr.length) {
            return -1;
        }
        this.f39489b = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("mark is not supported");
        }
        ((FilterInputStream) this).in.reset();
        this.f39489b = this.c;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        int i11;
        int i12 = ((FilterInputStream) this).in.read(bArr, i3, i10);
        if (i12 != -1) {
            return i12;
        }
        int i13 = 0;
        if (i10 == 0) {
            return 0;
        }
        while (i13 < i10) {
            int i14 = this.f39489b;
            byte[] bArr2 = this.f39488a;
            if (i14 >= bArr2.length) {
                i11 = -1;
            } else {
                this.f39489b = i14 + 1;
                i11 = bArr2[i14] & 255;
            }
            if (i11 == -1) {
                break;
            }
            bArr[i3 + i13] = (byte) i11;
            i13++;
        }
        if (i13 > 0) {
            return i13;
        }
        return -1;
    }
}
