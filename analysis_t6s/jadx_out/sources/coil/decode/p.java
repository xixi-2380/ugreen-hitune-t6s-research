package coil.decode;

import java.io.EOFException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends ForwardingSource {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteString f14230b = ByteString.INSTANCE.decodeHex("0021F904");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Buffer f14231a;

    public p(BufferedSource bufferedSource) {
        super(bufferedSource);
        this.f14231a = new Buffer();
    }

    public final boolean a(long j) {
        Buffer buffer = this.f14231a;
        if (buffer.size() >= j) {
            return true;
        }
        long size = j - buffer.size();
        return super.read(buffer, size) == size;
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer buffer, long j) throws EOFException {
        long j2;
        long j3;
        a(j);
        Buffer buffer2 = this.f14231a;
        long j9 = 0;
        if (buffer2.size() == 0) {
            return j == 0 ? 0L : -1L;
        }
        long j10 = 0;
        while (true) {
            long jIndexOf = -1;
            while (true) {
                ByteString byteString = f14230b;
                jIndexOf = buffer2.indexOf(byteString.getByte(0), jIndexOf + 1);
                if (jIndexOf == -1) {
                    j2 = j9;
                    break;
                }
                j2 = j9;
                if (a(byteString.size()) && buffer2.rangeEquals(jIndexOf, byteString)) {
                    break;
                }
                j9 = j2;
            }
            if (jIndexOf == -1) {
                break;
            }
            long j11 = buffer2.read(buffer, jIndexOf + ((long) 4));
            if (j11 < j2) {
                j11 = j2;
            }
            j10 += j11;
            if (a(5L) && buffer2.getByte(4L) == 0 && (((buffer2.getByte(2L) & 255) << 8) | (buffer2.getByte(1L) & 255)) < 2) {
                buffer.writeByte((int) buffer2.getByte(j2));
                buffer.writeByte(10);
                buffer.writeByte(0);
                buffer2.skip(3L);
            }
            j9 = 0;
        }
        if (j10 < j) {
            long j12 = buffer2.read(buffer, j - j10);
            j3 = 0;
            if (j12 < 0) {
                j12 = 0;
            }
            j10 += j12;
        } else {
            j3 = 0;
        }
        if (j10 == j3) {
            return -1L;
        }
        return j10;
    }
}
