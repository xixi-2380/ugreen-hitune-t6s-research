package org.conscrypt;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class OpenSSLBIOInputStream extends FilterInputStream {
    private long ctx;

    public OpenSSLBIOInputStream(InputStream inputStream, boolean z10) {
        super(inputStream);
        this.ctx = NativeCrypto.create_BIO_InputStream(this, z10);
    }

    public long getBioContext() {
        return this.ctx;
    }

    public int gets(byte[] bArr) throws IOException {
        int i3;
        int i10 = 0;
        if (bArr != null && bArr.length != 0) {
            while (i10 < bArr.length && (i3 = read()) != -1) {
                if (i3 != 10) {
                    bArr[i10] = (byte) i3;
                    i10++;
                } else if (i10 != 0) {
                    break;
                }
            }
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public void release() {
        NativeCrypto.BIO_free_all(this.ctx);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i10) throws IOException {
        if (i3 < 0 || i10 < 0 || i10 > bArr.length - i3) {
            throw new IndexOutOfBoundsException("Invalid bounds");
        }
        int i11 = 0;
        if (i10 == 0) {
            return 0;
        }
        do {
            int i12 = super.read(bArr, i3 + i11, (i10 - i11) - i3);
            if (i12 == -1) {
                break;
            }
            i11 += i12;
        } while (i3 + i11 < i10);
        if (i11 == 0) {
            return -1;
        }
        return i11;
    }
}
