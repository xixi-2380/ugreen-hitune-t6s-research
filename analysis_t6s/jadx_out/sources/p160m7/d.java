package p160m7;

import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f35891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35892b;
    public final int c;

    public d(byte b10, int i3, int i10) {
        this.f35891a = b10;
        this.f35892b = i3;
        this.c = i10;
    }

    public static d a(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return new d((byte) 2, 0, 0);
        }
        int length = bArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return new d(bArr[0], length >= 3 ? (((short) (byteBufferWrap.get(2) & 255)) << 8) | ((short) (byteBufferWrap.get(1) & 255)) : 0, length >= 4 ? (((short) (byteBufferWrap.get(4) & 255)) << 8) | ((short) (byteBufferWrap.get(3) & 255)) : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("EnableBufferCheckRsp(0x%04X) {", 1541));
        Locale locale = Locale.US;
        Byte bValueOf = Byte.valueOf(this.f35891a);
        int i3 = this.f35892b;
        Integer numValueOf = Integer.valueOf(i3);
        Integer numValueOf2 = Integer.valueOf(i3);
        int i10 = this.c;
        return AbstractC1141j.r(locale, "\n\tstatus=0x%02X,maxBufferSize=0x%04X(%d), bufferCheckMtuSize=0x%04X(%d)", new Object[]{bValueOf, numValueOf, numValueOf2, Integer.valueOf(i10), Integer.valueOf(i10)}, sb2, "\n}");
    }
}
