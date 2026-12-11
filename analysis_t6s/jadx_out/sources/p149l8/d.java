package p149l8;

import Q8.l;
import com.realsil.sdk.bbpro.params.StatusIndex;
import kotlin.jvm.internal.h;
import p078fc.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f35650g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f35651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35652b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f35654e = new byte[1024];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35655f;

    public static b a(byte[] bArr) {
        if (bArr.length != 8) {
            return null;
        }
        if (bArr[0] != -85) {
            return null;
        }
        byte b10 = bArr[1];
        if ((b10 & 16) != 0 && bArr[2] == 0 && bArr[3] == 0 && bArr[4] == 0 && bArr[5] == 0) {
            return new b((b10 & 32) != 0, ((bArr[7] & 255) | (bArr[6] << 8)) & 65535);
        }
        return null;
    }

    public static byte[] b(byte[] bArr, int i3, int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        int iMin;
        byte b10;
        if (bArr != null) {
            i12 = 0;
            for (byte b11 : bArr) {
                i12 = (i12 >> 8) ^ l.f4314a[(b11 ^ i12) & 255];
            }
        } else {
            i11 = 0;
            i12 = 0;
        }
        byte[] bArr2 = new byte[i11 + 8];
        if (i11 > 2 && bArr[0] == 3 && ((b10 = bArr[2]) == 17 || b10 == 19)) {
            f35650g = false;
        }
        boolean z12 = true;
        System.arraycopy(new byte[]{StatusIndex.ANC_MODE, (byte) ((z11 ? z10 ? 48 : 16 : 0) | (f35650g ? 64 : 0)), (byte) ((i11 >> 8) & 255), (byte) (i11 & 255), (byte) ((i12 >> 8) & 255), (byte) (i12 & 255), (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)}, 0, bArr2, 0, 8);
        if (i11 != 0) {
            if (!f35650g) {
                System.arraycopy(bArr, 0, bArr2, 8, i11);
                return bArr2;
            }
            int i13 = i10 - 8;
            if (i13 <= 0 || i11 <= i13) {
                System.arraycopy(b.n(i3, bArr), 0, bArr2, 8, i11);
                return bArr2;
            }
            int i14 = 0;
            while (i14 < i11) {
                if (z12) {
                    iMin = Math.min(i13, i11 - i14);
                    z12 = false;
                } else {
                    iMin = Math.min(i10, i11 - i14);
                }
                byte[] bArr3 = new byte[iMin];
                System.arraycopy(bArr, i14, bArr3, 0, iMin);
                System.arraycopy(b.n(i3, bArr3), 0, bArr2, i14 + 8, iMin);
                i14 += iMin;
            }
        }
        return bArr2;
    }

    public final int c(byte[] bArr) {
        int i3 = this.f35655f;
        int length = bArr.length + i3;
        if (length > 1024 || length > this.f35652b) {
            Ne.b bVar = Ne.d.f3853a;
            bVar.o("Fc#TransportPacket");
            bVar.l("parseData error:length", new Object[0]);
            this.f35651a = false;
            return 2;
        }
        System.arraycopy(bArr, 0, this.f35654e, i3, bArr.length);
        this.f35655f = length;
        if (length != this.f35652b) {
            return 0;
        }
        this.f35651a = false;
        byte[] data = d();
        int i10 = this.c;
        h.g(data, "data");
        int i11 = 0;
        for (byte b10 : data) {
            i11 = (i11 >> 8) ^ l.f4314a[(b10 ^ i11) & 255];
        }
        return i11 == i10 ? 1 : 2;
    }

    public final byte[] d() {
        int i3 = this.f35655f;
        int i10 = this.f35652b;
        if (i3 == i10) {
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f35654e, 0, bArr, 0, i10);
            return f35650g ? b.n(this.f35653d, bArr) : bArr;
        }
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#TransportPacket");
        bVar.l("getRealPayload error:not integrated", new Object[0]);
        return null;
    }

    public final int e(byte[] bArr) {
        if (this.f35651a) {
            return c(bArr);
        }
        if (bArr.length < 8) {
            Ne.b bVar = Ne.d.f3853a;
            bVar.o("Fc#TransportPacket");
            bVar.l("parseHeader error:length", new Object[0]);
            return 0;
        }
        if (bArr[0] != -85) {
            Ne.b bVar2 = Ne.d.f3853a;
            bVar2.o("Fc#TransportPacket");
            bVar2.l("parseHeader error:magic", new Object[0]);
            return 0;
        }
        byte b10 = bArr[1];
        boolean z10 = (b10 & 16) != 0;
        f35650g = (b10 & 64) != 0;
        this.f35652b = ((bArr[2] << 8) | (bArr[3] & 255)) & 65535;
        this.c = ((bArr[4] << 8) | (bArr[5] & 255)) & 65535;
        this.f35653d = ((bArr[6] << 8) | (bArr[7] & 255)) & 65535;
        this.f35655f = 0;
        if (z10) {
            throw new IllegalArgumentException("parseHeader error:isAck");
        }
        this.f35651a = true;
        int length = bArr.length - 8;
        if (length <= 0) {
            return 0;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 8, bArr2, 0, length);
        return c(bArr2);
    }
}
