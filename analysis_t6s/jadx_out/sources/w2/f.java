package w2;

import b3.q;
import java.io.InputStream;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f38080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38081b;
    public int c;

    public f(q qVar) {
        boolean zV;
        synchronized (qVar) {
            zV = p276x2.b.v(qVar.f13825b);
        }
        if (!zV) {
            throw new IllegalArgumentException();
        }
        this.f38080a = qVar;
        this.f38081b = 0;
        this.c = 0;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f38080a.l() - this.f38081b;
    }

    @Override // java.io.InputStream
    public final void mark(int i3) {
        this.c = this.f38081b;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (available() <= 0) {
            return -1;
        }
        int i3 = this.f38081b;
        this.f38081b = i3 + 1;
        return this.f38080a.c(i3) & 255;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f38081b = this.c;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        g.a(Boolean.valueOf(j >= 0));
        int iMin = Math.min((int) j, available());
        this.f38081b += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) {
        if (i3 >= 0 && i10 >= 0 && i3 + i10 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i10 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i10);
            this.f38080a.d(this.f38081b, i3, iMin, bArr);
            this.f38081b += iMin;
            return iMin;
        }
        StringBuilder sb2 = new StringBuilder("length=");
        androidx.media3.common.d.B(sb2, bArr.length, "; regionStart=", i3, "; regionLength=");
        sb2.append(i10);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }
}
