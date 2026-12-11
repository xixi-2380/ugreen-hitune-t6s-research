package N3;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import com.yalantis.ucrop.view.CropImageView;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f3704i = Float.floatToIntBits(Float.NaN);

    @Override // N3.f
    public final void b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferJ;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i10 = this.f3635b.c;
        int i11 = f3704i;
        if (i10 == 536870912) {
            byteBufferJ = j((i3 / 3) * 4);
            while (iPosition < iLimit) {
                int iFloatToIntBits = Float.floatToIntBits((float) (((double) (((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits == i11) {
                    iFloatToIntBits = Float.floatToIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                }
                byteBufferJ.putInt(iFloatToIntBits);
                iPosition += 3;
            }
        } else {
            if (i10 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferJ = j(i3);
            while (iPosition < iLimit) {
                int iFloatToIntBits2 = Float.floatToIntBits((float) (((double) ((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits2 == i11) {
                    iFloatToIntBits2 = Float.floatToIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                }
                byteBufferJ.putInt(iFloatToIntBits2);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferJ.flip();
    }

    @Override // N3.o
    public final C0240e f(C0240e c0240e) throws AudioProcessor$UnhandledAudioFormatException {
        int i3 = c0240e.c;
        if (i3 == 536870912 || i3 == 805306368 || i3 == 4) {
            return i3 != 4 ? new C0240e(c0240e.f3586a, c0240e.f3587b, 4) : C0240e.f3585e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(c0240e);
    }
}
