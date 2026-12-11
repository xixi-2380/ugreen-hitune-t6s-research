package Y6;

import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.facebook.imagepipeline.nativecode.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f6349b;
    public byte[] c;

    public static k s0(l lVar) {
        byte[] bArr = null;
        if (lVar == null) {
            return null;
        }
        byte[] bArr2 = lVar.f6352e;
        ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = bArr2[0];
        int length = bArr2.length - 1;
        if (length > 0) {
            bArr = new byte[length];
            System.arraycopy(bArr2, 1, bArr, 0, length);
        }
        k kVar = new k();
        kVar.f6349b = b10;
        kVar.c = bArr;
        return kVar;
    }

    public final String toString() {
        return AbstractC1141j.r(Locale.US, "\n\tstatus=0x%02X, params=%s", new Object[]{Byte.valueOf(this.f6349b), com.th3rdwave.safeareacontext.g.d(this.c)}, new StringBuilder("GattDfuNormalRsp {"), "\n}");
    }
}
