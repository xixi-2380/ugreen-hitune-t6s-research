package org.apache.commons.codec.binary;

import androidx.compose.foundation.text.o;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class BaseNCodecInputStream extends FilterInputStream {
    private final BaseNCodec baseNCodec;
    private final BaseNCodec.Context context;
    private final boolean doEncode;
    private final byte[] singleByte;

    public BaseNCodecInputStream(InputStream inputStream, BaseNCodec baseNCodec, boolean z10) {
        super(inputStream);
        this.singleByte = new byte[1];
        this.context = new BaseNCodec.Context();
        this.doEncode = z10;
        this.baseNCodec = baseNCodec;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        return !this.context.eof ? 1 : 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i3 = read(this.singleByte, 0, 1);
        while (i3 == 0) {
            i3 = read(this.singleByte, 0, 1);
        }
        if (i3 <= 0) {
            return -1;
        }
        byte b10 = this.singleByte[0];
        return b10 < 0 ? b10 + 256 : b10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        throw new IOException("mark/reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        int i3;
        if (j < 0) {
            throw new IllegalArgumentException(o.i(j, "Negative skip length: "));
        }
        byte[] bArr = new byte[512];
        long j2 = j;
        while (j2 > 0 && (i3 = read(bArr, 0, (int) Math.min(512, j2))) != -1) {
            j2 -= (long) i3;
        }
        return j - j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i10) throws IOException {
        bArr.getClass();
        if (i3 >= 0 && i10 >= 0) {
            if (i3 > bArr.length || i3 + i10 > bArr.length) {
                throw new IndexOutOfBoundsException();
            }
            if (i10 == 0) {
                return 0;
            }
            int results = 0;
            while (results == 0) {
                if (!this.baseNCodec.hasData(this.context)) {
                    byte[] bArr2 = new byte[this.doEncode ? 4096 : 8192];
                    int i11 = ((FilterInputStream) this).in.read(bArr2);
                    if (this.doEncode) {
                        this.baseNCodec.encode(bArr2, 0, i11, this.context);
                    } else {
                        this.baseNCodec.decode(bArr2, 0, i11, this.context);
                    }
                }
                results = this.baseNCodec.readResults(bArr, i3, i10, this.context);
            }
            return results;
        }
        throw new IndexOutOfBoundsException();
    }
}
