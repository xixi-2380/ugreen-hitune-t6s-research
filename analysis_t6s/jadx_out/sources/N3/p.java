package N3;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f3641i;
    public int[] j;

    @Override // N3.f
    public final void b(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferJ = j(((iLimit - iPosition) / this.f3635b.f3588d) * this.c.f3588d);
        while (iPosition < iLimit) {
            for (int i3 : iArr) {
                byteBufferJ.putShort(byteBuffer.getShort((i3 * 2) + iPosition));
            }
            iPosition += this.f3635b.f3588d;
        }
        byteBuffer.position(iLimit);
        byteBufferJ.flip();
    }

    @Override // N3.o
    public final C0240e f(C0240e c0240e) throws AudioProcessor$UnhandledAudioFormatException {
        int[] iArr = this.f3641i;
        if (iArr == null) {
            return C0240e.f3585e;
        }
        int i3 = c0240e.c;
        int i10 = c0240e.f3587b;
        if (i3 != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(c0240e);
        }
        boolean z10 = i10 != iArr.length;
        int i11 = 0;
        while (i11 < iArr.length) {
            int i12 = iArr[i11];
            if (i12 >= i10) {
                throw new AudioProcessor$UnhandledAudioFormatException(c0240e);
            }
            z10 |= i12 != i11;
            i11++;
        }
        return z10 ? new C0240e(c0240e.f3586a, iArr.length, 2) : C0240e.f3585e;
    }

    @Override // N3.o
    public final void g() {
        this.j = this.f3641i;
    }

    @Override // N3.o
    public final void i() {
        this.j = null;
        this.f3641i = null;
    }
}
