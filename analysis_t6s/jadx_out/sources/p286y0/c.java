package p286y0;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f39113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteOrder f39114b;

    public c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f39113a = outputStream;
        this.f39114b = byteOrder;
    }

    public final void a(int i3) throws IOException {
        this.f39113a.write(i3);
    }

    public final void c(int i3) throws IOException {
        ByteOrder byteOrder = this.f39114b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.f39113a;
        if (byteOrder == byteOrder2) {
            outputStream.write(i3 & 255);
            outputStream.write((i3 >>> 8) & 255);
            outputStream.write((i3 >>> 16) & 255);
            outputStream.write((i3 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((i3 >>> 24) & 255);
            outputStream.write((i3 >>> 16) & 255);
            outputStream.write((i3 >>> 8) & 255);
            outputStream.write(i3 & 255);
        }
    }

    public final void d(short s10) throws IOException {
        ByteOrder byteOrder = this.f39114b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.f39113a;
        if (byteOrder == byteOrder2) {
            outputStream.write(s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
            outputStream.write((s10 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((s10 >>> 8) & 255);
            outputStream.write(s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
        }
    }

    public final void l(long j) throws IOException {
        if (j > 4294967295L) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
        }
        c((int) j);
    }

    public final void m(int i3) throws IOException {
        if (i3 > 65535) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
        }
        d((short) i3);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.f39113a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i3, int i10) throws IOException {
        this.f39113a.write(bArr, i3, i10);
    }
}
