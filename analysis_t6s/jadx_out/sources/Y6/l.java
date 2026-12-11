package Y6;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.facebook.imagepipeline.nativecode.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6350b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6352e;

    public static l s0(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            F6.b.d("invalid data");
            return null;
        }
        ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        int length = bArr.length;
        byte[] bArrCopyOfRange = new byte[0];
        if (length - 2 > 0) {
            bArrCopyOfRange = Arrays.copyOfRange(bArr, 2, length);
        }
        l lVar = new l();
        lVar.f6351d = 0;
        lVar.f6350b = b10;
        lVar.c = b11;
        lVar.f6352e = bArrCopyOfRange;
        lVar.f6351d = bArrCopyOfRange != null ? bArrCopyOfRange.length : 0;
        return lVar;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("GattDfuRsp {");
        stringBuffer.append(String.format("\n\tresponseType=%02X , requestOpCode=%02X", Integer.valueOf(this.f6350b), Integer.valueOf(this.c)));
        stringBuffer.append("\n}");
        return stringBuffer.toString();
    }
}
