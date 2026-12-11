package Y6;

import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f6360b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6362e;

    public /* synthetic */ n(int i3) {
        this.f6359a = i3;
    }

    public static n a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = bArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = bArr[0];
        int i3 = length >= 5 ? byteBufferWrap.getInt(1) : 0;
        int i10 = length >= 9 ? byteBufferWrap.getInt(5) : 0;
        int i11 = length >= 11 ? byteBufferWrap.getShort(9) & 65535 : 0;
        n nVar = new n(2);
        nVar.f6360b = b10;
        nVar.c = i3;
        nVar.f6361d = i10;
        nVar.f6362e = i11;
        return nVar;
    }

    public byte[] b() {
        int i3 = this.f6361d;
        byte b10 = this.f6360b;
        int i10 = this.f6362e;
        int i11 = this.c;
        if (i11 == 20 || i11 == 21) {
            return new byte[]{3, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), b10};
        }
        if (i11 == 0 || i11 == 18 || i11 == 19) {
            return new byte[]{3, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
        }
        if (i11 == 16) {
            return i3 >= 2 ? new byte[]{3, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), b10} : new byte[]{3, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
        }
        return i3 >= 2 ? new byte[]{3, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), b10} : new byte[]{3, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
    }

    public final String toString() {
        switch (this.f6359a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(String.format("ValidateFwImageCmd(0x%04X-0x%02X:0x%02X) {", Integer.valueOf(this.c), Integer.valueOf(this.f6361d), (byte) 3));
                return AbstractC1141j.r(Locale.US, "\n\timageId=0x%04X, flag=0x%02X", new Object[]{Integer.valueOf(this.f6362e), Byte.valueOf(this.f6360b)}, sb2, "\n}");
            case 1:
                StringBuilder sb3 = new StringBuilder("TargetImageInfoRsp {");
                Locale locale = Locale.US;
                Byte bValueOf = Byte.valueOf(this.f6360b);
                Integer numValueOf = Integer.valueOf(this.c);
                int i3 = this.f6361d;
                Integer numValueOf2 = Integer.valueOf(i3);
                Integer numValueOf3 = Integer.valueOf(i3);
                int i10 = this.f6362e;
                return AbstractC1141j.r(locale, "\n\tstatus=0x%02X,imageVersion=0x%08X, updateOffset=0x%08X(%d),bufferCheckOffset=0x%08X(%d)", new Object[]{bValueOf, numValueOf, numValueOf2, numValueOf3, Integer.valueOf(i10), Integer.valueOf(i10)}, sb3, "\n}");
            default:
                StringBuilder sb4 = new StringBuilder();
                sb4.append(String.format("GeTargetImageInfoRsp(0x%04X) {", 1543));
                Locale locale2 = Locale.US;
                Byte bValueOf2 = Byte.valueOf(this.f6360b);
                Integer numValueOf4 = Integer.valueOf(this.c);
                int i11 = this.f6361d;
                Integer numValueOf5 = Integer.valueOf(i11);
                Integer numValueOf6 = Integer.valueOf(i11);
                int i12 = this.f6362e;
                return AbstractC1141j.r(locale2, "\n\tstatus=0x%02X,imageVersion=0x%08X, updateOffset=0x%08X(%d),bufferCheckOffset=0x%08X(%d)", new Object[]{bValueOf2, numValueOf4, numValueOf5, numValueOf6, Integer.valueOf(i12), Integer.valueOf(i12)}, sb4, "\n}");
        }
    }

    public n(byte b10, int i3, int i10, int i11) {
        this.f6359a = 1;
        this.f6360b = b10;
        this.c = i3;
        this.f6361d = i10;
        this.f6362e = i11;
    }
}
