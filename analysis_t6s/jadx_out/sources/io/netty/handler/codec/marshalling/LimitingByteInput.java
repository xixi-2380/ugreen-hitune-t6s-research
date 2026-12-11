package io.netty.handler.codec.marshalling;

import java.io.IOException;
import org.jboss.marshalling.ByteInput;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class LimitingByteInput implements ByteInput {
    private static final TooBigObjectException EXCEPTION = new TooBigObjectException();
    private final ByteInput input;
    private final long limit;
    private long read;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class TooBigObjectException extends IOException {
        private static final long serialVersionUID = 1;
    }

    public LimitingByteInput(ByteInput byteInput, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("The limit MUST be > 0");
        }
        this.input = byteInput;
        this.limit = j;
    }

    private int readable(int i3) {
        return (int) Math.min(i3, this.limit - this.read);
    }

    public int available() throws IOException {
        return readable(this.input.available());
    }

    public int read() throws IOException {
        if (readable(1) <= 0) {
            throw EXCEPTION;
        }
        int i3 = this.input.read();
        this.read++;
        return i3;
    }

    public long skip(long j) throws IOException {
        int i3 = readable((int) j);
        if (i3 <= 0) {
            throw EXCEPTION;
        }
        long jSkip = this.input.skip(i3);
        this.read += jSkip;
        return jSkip;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i3, int i10) throws IOException {
        int i11 = readable(i10);
        if (i11 > 0) {
            int i12 = this.input.read(bArr, i3, i11);
            this.read += (long) i12;
            return i12;
        }
        throw EXCEPTION;
    }

    public void close() throws IOException {
    }
}
