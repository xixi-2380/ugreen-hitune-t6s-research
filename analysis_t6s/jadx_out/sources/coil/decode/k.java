package coil.decode;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14221b;
    public final Object c;

    public k(InputStream inputStream) {
        this.f14220a = 0;
        this.c = inputStream;
        this.f14221b = Pow2.MAX_POW2;
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.f14220a) {
            case 0:
                return this.f14221b;
            default:
                return ((ByteBuffer) this.c).remaining();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f14220a) {
            case 0:
                ((InputStream) this.c).close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i3) {
        switch (this.f14220a) {
            case 1:
                synchronized (this) {
                    this.f14221b = ((ByteBuffer) this.c).position();
                }
                return;
            default:
                super.mark(i3);
                return;
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        switch (this.f14220a) {
            case 1:
                return true;
            default:
                return super.markSupported();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        switch (this.f14220a) {
            case 0:
                int i3 = ((InputStream) this.c).read(bArr);
                if (i3 == -1) {
                    this.f14221b = 0;
                }
                return i3;
            default:
                return super.read(bArr);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.f14220a) {
            case 1:
                synchronized (this) {
                    int i3 = this.f14221b;
                    if (i3 == -1) {
                        throw new IOException("Cannot reset to unset mark position");
                    }
                    ((ByteBuffer) this.c).position(i3);
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        switch (this.f14220a) {
            case 0:
                return ((InputStream) this.c).skip(j);
            default:
                ByteBuffer byteBuffer = (ByteBuffer) this.c;
                if (!byteBuffer.hasRemaining()) {
                    return -1L;
                }
                long jMin = Math.min(j, byteBuffer.remaining());
                byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
                return jMin;
        }
    }

    public k(ByteBuffer byteBuffer) {
        this.f14220a = 1;
        this.f14221b = -1;
        this.c = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.f14220a) {
            case 0:
                int i3 = ((InputStream) this.c).read();
                if (i3 == -1) {
                    this.f14221b = 0;
                }
                return i3;
            default:
                ByteBuffer byteBuffer = (ByteBuffer) this.c;
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer.get() & 255;
                }
                return -1;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        switch (this.f14220a) {
            case 0:
                int i11 = ((InputStream) this.c).read(bArr, i3, i10);
                if (i11 == -1) {
                    this.f14221b = 0;
                }
                return i11;
            default:
                ByteBuffer byteBuffer = (ByteBuffer) this.c;
                if (!byteBuffer.hasRemaining()) {
                    return -1;
                }
                int iMin = Math.min(i10, byteBuffer.remaining());
                byteBuffer.get(bArr, i3, iMin);
                return iMin;
        }
    }
}
