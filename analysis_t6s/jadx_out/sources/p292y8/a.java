package p292y8;

import Ne.b;
import Ne.d;
import Q8.l;
import com.topstep.fitcloud.sdk.v2.model.config.FcDeviceInfo$IcType;
import java.util.Arrays;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f39367b;

    public a(byte[] bArr) {
        int length = 38;
        if (bArr != null && bArr.length >= 38) {
            length = bArr.length;
        }
        this.f39366a = length;
        this.f39367b = (bArr == null || bArr.length != length) ? null : bArr;
    }

    public final String a(int i3, int i10) {
        byte[] bArr = this.f39367b;
        if (bArr == null) {
            bArr = new byte[i10];
        } else if (i3 != 0 || i10 != bArr.length) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, i3, bArr2, 0, i10);
            bArr = bArr2;
        }
        String strG = l.g(bArr);
        h.f(strG, "internalBytes2HexStr(byteArray)");
        return strG;
    }

    public final FcDeviceInfo$IcType b() {
        int i3;
        byte[] bArr = this.f39367b;
        if (bArr != null && bArr.length > 38 && bArr.length > (i3 = (bArr[38] & 255) + 43)) {
            int i10 = bArr[i3] & 255;
            if (i10 == 1) {
                return FcDeviceInfo$IcType.IC_579X;
            }
            if (i10 != 0) {
                return FcDeviceInfo$IcType.IC_UNKNOWN;
            }
        }
        if (c(27)) {
            return FcDeviceInfo$IcType.IC_568X;
        }
        if (c(26)) {
            return FcDeviceInfo$IcType.IC_8773;
        }
        if (c(15)) {
            return FcDeviceInfo$IcType.IC_6621;
        }
        return c(8) ? FcDeviceInfo$IcType.IC_8762C : FcDeviceInfo$IcType.IC_UNKNOWN;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public final boolean c(int i3) {
        int i10;
        int i11;
        boolean zH;
        boolean z10 = true;
        byte[] bArr = this.f39367b;
        if (i3 < 256) {
            if (bArr == null || i3 > 31) {
                zH = false;
            } else {
                zH = l.h(9, i3, bArr);
            }
        } else if (i3 < 512) {
            int i12 = i3 - 256;
            if (bArr == null || i12 > 47) {
                zH = false;
            } else {
                zH = l.h(37, i12, bArr);
            }
        } else {
            int i13 = i3 - 512;
            if (bArr == null || bArr.length < 40 || (i10 = i13 / 8) >= bArr[38] || (i11 = i10 + 39) >= bArr.length || (bArr[i11] & (1 << (i13 % 8))) <= 0) {
                zH = false;
            } else {
                zH = true;
            }
        }
        if (i3 != 18 && i3 != 256 && i3 != 294) {
            z10 = zH;
        } else if (zH) {
            z10 = false;
        }
        b bVar = d.f3853a;
        bVar.o("FcDeviceInfo");
        bVar.e("feature == " + i3 + " isSupportFeature == " + z10, new Object[0]);
        return z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        h.e(obj, "null cannot be cast to non-null type com.topstep.fitcloud.sdk.v2.model.BytesModel");
        byte[] bArr = ((a) obj).f39367b;
        byte[] bArr2 = this.f39367b;
        if (bArr2 != null) {
            if (bArr == null || !Arrays.equals(bArr2, bArr)) {
                return false;
            }
        } else if (bArr != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        byte[] bArr = this.f39367b;
        if (bArr != null) {
            return Arrays.hashCode(bArr);
        }
        return 0;
    }

    public final String toString() {
        return a(0, this.f39366a);
    }
}
