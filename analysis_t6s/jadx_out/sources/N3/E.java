package N3;

import C4.G;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class E extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3558i;
    public int j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f3560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3562o;

    @Override // N3.o, N3.f
    public final ByteBuffer a() {
        int i3;
        if (super.e() && (i3 = this.f3561n) > 0) {
            j(i3).put(this.f3560m, 0, this.f3561n).flip();
            this.f3561n = 0;
        }
        return super.a();
    }

    @Override // N3.f
    public final void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        if (i3 == 0) {
            return;
        }
        int iMin = Math.min(i3, this.f3559l);
        this.f3562o += (long) (iMin / this.f3635b.f3588d);
        this.f3559l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f3559l > 0) {
            return;
        }
        int i10 = i3 - iMin;
        int length = (this.f3561n + i10) - this.f3560m.length;
        ByteBuffer byteBufferJ = j(length);
        int iG = G.g(length, 0, this.f3561n);
        byteBufferJ.put(this.f3560m, 0, iG);
        int iG2 = G.g(length - iG, 0, i10);
        byteBuffer.limit(byteBuffer.position() + iG2);
        byteBufferJ.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i11 = i10 - iG2;
        int i12 = this.f3561n - iG;
        this.f3561n = i12;
        byte[] bArr = this.f3560m;
        System.arraycopy(bArr, iG, bArr, 0, i12);
        byteBuffer.get(this.f3560m, this.f3561n, i11);
        this.f3561n += i11;
        byteBufferJ.flip();
    }

    @Override // N3.o, N3.f
    public final boolean e() {
        return super.e() && this.f3561n == 0;
    }

    @Override // N3.o
    public final C0240e f(C0240e c0240e) throws AudioProcessor$UnhandledAudioFormatException {
        if (c0240e.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(c0240e);
        }
        this.k = true;
        return (this.f3558i == 0 && this.j == 0) ? C0240e.f3585e : c0240e;
    }

    @Override // N3.o
    public final void g() {
        if (this.k) {
            this.k = false;
            int i3 = this.j;
            int i10 = this.f3635b.f3588d;
            this.f3560m = new byte[i3 * i10];
            this.f3559l = this.f3558i * i10;
        }
        this.f3561n = 0;
    }

    @Override // N3.o
    public final void h() {
        if (this.k) {
            int i3 = this.f3561n;
            if (i3 > 0) {
                this.f3562o += (long) (i3 / this.f3635b.f3588d);
            }
            this.f3561n = 0;
        }
    }

    @Override // N3.o
    public final void i() {
        this.f3560m = G.f579f;
    }
}
