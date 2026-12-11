package p160m7;

import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f35885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35886b;

    public static a a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        int length = bArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = bArr[0];
        int i3 = length >= 5 ? byteBufferWrap.getInt(1) : 0;
        a aVar = new a();
        aVar.f35885a = b10;
        aVar.f35886b = i3;
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("BufferCheckEvent(0x%04X) {", 1544));
        Locale locale = Locale.US;
        Byte bValueOf = Byte.valueOf(this.f35885a);
        int i3 = this.f35886b;
        return AbstractC1141j.r(locale, "\n\tstatus=0x%02X, updateOffset=0x%08X(%d)", new Object[]{bValueOf, Integer.valueOf(i3), Integer.valueOf(i3)}, sb2, "\n}");
    }
}
