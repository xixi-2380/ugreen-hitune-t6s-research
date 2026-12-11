package p071f2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30303a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30304b;

    public k(d dVar) {
        super(dVar);
        this.f30304b = Integer.MIN_VALUE;
    }

    public long a(long j) {
        int i3 = this.f30304b;
        if (i3 == 0) {
            return -1L;
        }
        return (i3 == Integer.MIN_VALUE || j <= ((long) i3)) ? j : i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        switch (this.f30303a) {
            case 0:
                int i3 = this.f30304b;
                return i3 == Integer.MIN_VALUE ? super.available() : Math.min(i3, super.available());
            default:
                return Math.min(super.available(), this.f30304b);
        }
    }

    public void c(long j) {
        int i3 = this.f30304b;
        if (i3 == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f30304b = (int) (((long) i3) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
        switch (this.f30303a) {
            case 0:
                synchronized (this) {
                    super.mark(i3);
                    this.f30304b = i3;
                }
                return;
            default:
                super.mark(i3);
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        switch (this.f30303a) {
            case 0:
                if (a(1L) == -1) {
                    return -1;
                }
                int i3 = super.read();
                c(1L);
                return i3;
            default:
                if (this.f30304b <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 < 0) {
                    return i10;
                }
                this.f30304b--;
                return i10;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.f30303a) {
            case 0:
                synchronized (this) {
                    super.reset();
                    this.f30304b = Integer.MIN_VALUE;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        switch (this.f30303a) {
            case 0:
                long jA = a(j);
                if (jA == -1) {
                    return 0L;
                }
                long jSkip = super.skip(jA);
                c(jSkip);
                return jSkip;
            default:
                long jSkip2 = super.skip(Math.min(j, this.f30304b));
                if (jSkip2 >= 0) {
                    this.f30304b = (int) (((long) this.f30304b) - jSkip2);
                }
                return jSkip2;
        }
    }

    public k(InputStream inputStream, int i3) {
        super(inputStream);
        this.f30304b = i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        switch (this.f30303a) {
            case 0:
                int iA = (int) a(i10);
                if (iA == -1) {
                    return -1;
                }
                int i11 = super.read(bArr, i3, iA);
                c(i11);
                return i11;
            default:
                int i12 = this.f30304b;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i3, Math.min(i10, i12));
                if (i13 < 0) {
                    return i13;
                }
                this.f30304b -= i13;
                return i13;
        }
    }
}
