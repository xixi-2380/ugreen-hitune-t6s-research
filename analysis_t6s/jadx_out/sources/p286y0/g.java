package p286y0;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public g(byte[] bArr) {
        super(bArr);
        this.f39109a.mark(Integer.MAX_VALUE);
    }

    public final void c(long j) throws IOException {
        int i3 = this.f39110b;
        if (i3 > j) {
            this.f39110b = 0;
            this.f39109a.reset();
        } else {
            j -= (long) i3;
        }
        a((int) j);
    }

    public g(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f39109a.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
