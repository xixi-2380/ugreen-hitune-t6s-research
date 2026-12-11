package p071f2;

import com.bumptech.glide.load.resource.bitmap.w;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {
    public static final ArrayDeque c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f30292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f30293b;

    static {
        char[] cArr = n.f30308a;
        c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f30292a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f30292a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i3) {
        this.f30292a.mark(i3);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f30292a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f30292a.read();
        } catch (IOException e10) {
            this.f30293b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f30292a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        try {
            return this.f30292a.skip(j);
        } catch (IOException e10) {
            this.f30293b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f30292a.read(bArr);
        } catch (IOException e10) {
            this.f30293b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        try {
            return this.f30292a.read(bArr, i3, i10);
        } catch (IOException e10) {
            this.f30293b = e10;
            throw e10;
        }
    }
}
