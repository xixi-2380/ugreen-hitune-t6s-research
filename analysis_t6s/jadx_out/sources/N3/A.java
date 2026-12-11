package N3;

import C4.G;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import com.jieli.lib.gif.GifError;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A extends o {
    @Override // N3.f
    public final void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i10 = this.f3635b.c;
        if (i10 == 3) {
            i3 *= 2;
        } else if (i10 == 4) {
            i3 /= 2;
        } else if (i10 != 268435456) {
            if (i10 != 536870912) {
                if (i10 != 805306368) {
                    throw new IllegalStateException();
                }
                i3 /= 2;
            } else {
                i3 /= 3;
                i3 *= 2;
            }
        }
        ByteBuffer byteBufferJ = j(i3);
        int i11 = this.f3635b.c;
        if (i11 == 3) {
            while (iPosition < iLimit) {
                byteBufferJ.put((byte) 0);
                byteBufferJ.put((byte) ((byteBuffer.get(iPosition) & 255) + GifError.ERR_UNKNOWN_MODE));
                iPosition++;
            }
        } else if (i11 == 4) {
            while (iPosition < iLimit) {
                short sF = (short) (G.f(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferJ.put((byte) (sF & Http2CodecUtil.MAX_UNSIGNED_BYTE));
                byteBufferJ.put((byte) ((sF >> 8) & 255));
                iPosition += 4;
            }
        } else if (i11 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferJ.put(byteBuffer.get(iPosition + 1));
                byteBufferJ.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i11 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferJ.put(byteBuffer.get(iPosition + 1));
                byteBufferJ.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i11 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferJ.put(byteBuffer.get(iPosition + 2));
                byteBufferJ.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferJ.flip();
    }

    @Override // N3.o
    public final C0240e f(C0240e c0240e) throws AudioProcessor$UnhandledAudioFormatException {
        int i3 = c0240e.c;
        if (i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 805306368 || i3 == 4) {
            return i3 != 2 ? new C0240e(c0240e.f3586a, c0240e.f3587b, 2) : C0240e.f3585e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(c0240e);
    }
}
