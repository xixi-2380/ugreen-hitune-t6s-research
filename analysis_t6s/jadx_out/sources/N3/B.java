package N3;

import C4.G;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3517i = 150000;
    public final long j = 20000;
    public final short k = 1024;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3519m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f3520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f3521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3522p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3523q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3524r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3526t;

    public B() {
        byte[] bArr = G.f579f;
        this.f3520n = bArr;
        this.f3521o = bArr;
    }

    @Override // N3.f
    public final void b(ByteBuffer byteBuffer) {
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f3639g.hasRemaining()) {
            int i3 = this.f3522p;
            if (i3 == 0) {
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f3520n.length));
                int iLimit2 = byteBuffer.limit() - 2;
                while (true) {
                    if (iLimit2 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (Math.abs((int) byteBuffer.getShort(iLimit2)) > this.k) {
                            int i10 = this.f3518l;
                            iPosition = ((iLimit2 / i10) * i10) + i10;
                            break;
                        }
                        iLimit2 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.f3522p = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    j(iRemaining).put(byteBuffer).flip();
                    if (iRemaining > 0) {
                        this.f3525s = true;
                    }
                }
                byteBuffer.limit(iLimit);
            } else if (i3 == 1) {
                int iLimit3 = byteBuffer.limit();
                int iK = k(byteBuffer);
                int iPosition2 = iK - byteBuffer.position();
                byte[] bArr = this.f3520n;
                int length = bArr.length;
                int i11 = this.f3523q;
                int i12 = length - i11;
                if (iK >= iLimit3 || iPosition2 >= i12) {
                    int iMin = Math.min(iPosition2, i12);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.f3520n, this.f3523q, iMin);
                    int i13 = this.f3523q + iMin;
                    this.f3523q = i13;
                    byte[] bArr2 = this.f3520n;
                    if (i13 == bArr2.length) {
                        if (this.f3525s) {
                            l(this.f3524r, bArr2);
                            this.f3526t += (long) ((this.f3523q - (this.f3524r * 2)) / this.f3518l);
                        } else {
                            this.f3526t += (long) ((i13 - this.f3524r) / this.f3518l);
                        }
                        m(byteBuffer, this.f3520n, this.f3523q);
                        this.f3523q = 0;
                        this.f3522p = 2;
                    }
                    byteBuffer.limit(iLimit3);
                } else {
                    l(i11, bArr);
                    this.f3523q = 0;
                    this.f3522p = 0;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                int iLimit4 = byteBuffer.limit();
                int iK2 = k(byteBuffer);
                byteBuffer.limit(iK2);
                this.f3526t += (long) (byteBuffer.remaining() / this.f3518l);
                m(byteBuffer, this.f3521o, this.f3524r);
                if (iK2 < iLimit4) {
                    l(this.f3524r, this.f3521o);
                    this.f3522p = 0;
                    byteBuffer.limit(iLimit4);
                }
            }
        }
    }

    @Override // N3.o
    public final C0240e f(C0240e c0240e) throws AudioProcessor$UnhandledAudioFormatException {
        if (c0240e.c == 2) {
            return this.f3519m ? c0240e : C0240e.f3585e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(c0240e);
    }

    @Override // N3.o
    public final void g() {
        if (this.f3519m) {
            C0240e c0240e = this.f3635b;
            int i3 = c0240e.f3588d;
            this.f3518l = i3;
            int i10 = c0240e.f3586a;
            int i11 = ((int) ((this.f3517i * ((long) i10)) / 1000000)) * i3;
            if (this.f3520n.length != i11) {
                this.f3520n = new byte[i11];
            }
            int i12 = ((int) ((this.j * ((long) i10)) / 1000000)) * i3;
            this.f3524r = i12;
            if (this.f3521o.length != i12) {
                this.f3521o = new byte[i12];
            }
        }
        this.f3522p = 0;
        this.f3526t = 0L;
        this.f3523q = 0;
        this.f3525s = false;
    }

    @Override // N3.o
    public final void h() {
        int i3 = this.f3523q;
        if (i3 > 0) {
            l(i3, this.f3520n);
        }
        if (this.f3525s) {
            return;
        }
        this.f3526t += (long) (this.f3524r / this.f3518l);
    }

    @Override // N3.o
    public final void i() {
        this.f3519m = false;
        this.f3524r = 0;
        byte[] bArr = G.f579f;
        this.f3520n = bArr;
        this.f3521o = bArr;
    }

    @Override // N3.o, N3.f
    public final boolean isActive() {
        return this.f3519m;
    }

    public final int k(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.k) {
                int i3 = this.f3518l;
                return (iPosition / i3) * i3;
            }
        }
        return byteBuffer.limit();
    }

    public final void l(int i3, byte[] bArr) {
        j(i3).put(bArr, 0, i3).flip();
        if (i3 > 0) {
            this.f3525s = true;
        }
    }

    public final void m(ByteBuffer byteBuffer, byte[] bArr, int i3) {
        int iMin = Math.min(byteBuffer.remaining(), this.f3524r);
        int i10 = this.f3524r - iMin;
        System.arraycopy(bArr, i3 - i10, this.f3521o, 0, i10);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f3521o, i10, iMin);
    }
}
