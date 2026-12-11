package Y6;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6347b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6348d;

    public static j a(int i3, int i10, l lVar) {
        byte b10;
        short s10;
        short s11;
        boolean z10;
        if (lVar == null) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(lVar.f6352e);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b11 = 0;
        if (i3 == 16) {
            b10 = byteBufferWrap.get();
            s10 = byteBufferWrap.getShort();
            if (i10 >= 4 || lVar.f6351d < 5) {
                z10 = false;
                b11 = b10;
                s11 = 0;
            } else {
                z10 = true;
                b11 = b10;
                s11 = byteBufferWrap.getShort();
            }
        } else if (i3 == 20 || i3 == 21) {
            b10 = byteBufferWrap.get();
            s10 = byteBufferWrap.getShort();
            z10 = false;
            b11 = b10;
            s11 = 0;
        } else {
            s11 = 0;
            z10 = false;
            s10 = 0;
        }
        j jVar = new j();
        jVar.f6346a = b11;
        jVar.f6347b = s10;
        jVar.c = z10;
        jVar.f6348d = s11;
        return jVar;
    }

    public final String toString() {
        int i3 = this.f6348d;
        StringBuilder sb2 = new StringBuilder("EnableBufferCheckEvent {");
        Locale locale = Locale.US;
        Integer numValueOf = Integer.valueOf(this.f6346a);
        int i10 = this.f6347b;
        Integer numValueOf2 = Integer.valueOf(i10);
        Integer numValueOf3 = Integer.valueOf(i10);
        boolean z10 = this.c;
        sb2.append(String.format(locale, "\n\tmode=0x%02X, maxBufferCheckSize=0x%08X(%d), bufferCheckMutSizeSupported=%b)", numValueOf, numValueOf2, numValueOf3, Boolean.valueOf(z10)));
        if (z10) {
            sb2.append(String.format(locale, "\n\tbufferCheckMutSize=0x%08X(%d)", Integer.valueOf(i3), Integer.valueOf(i3)));
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}
