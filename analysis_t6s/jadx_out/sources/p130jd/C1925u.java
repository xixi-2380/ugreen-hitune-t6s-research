package p130jd;

import com.realsil.sdk.bbpro.params.Mmi;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import p082g1.a;

/* JADX INFO: renamed from: jd.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1925u extends AbstractC1924t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f33701b;

    static {
        new C1907b(C1925u.class, 16);
    }

    public C1925u(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        BigInteger bigIntegerShiftLeft = null;
        long j = 0;
        for (int i3 = 0; i3 != bArr.length; i3++) {
            byte b10 = bArr[i3];
            if (j <= 72057594037927808L) {
                long j2 = j + ((long) (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        z10 = false;
                    } else {
                        stringBuffer.append('.');
                    }
                    stringBuffer.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                }
            } else {
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j) : bigIntegerShiftLeft).or(BigInteger.valueOf(b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        z10 = false;
                    } else {
                        stringBuffer.append('.');
                    }
                    stringBuffer.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        this.f33700a = stringBuffer.toString();
        this.f33701b = bArr;
    }

    public static boolean t(int i3, String str) {
        int length = str.length();
        int i10 = 0;
        while (true) {
            int i11 = length - 1;
            if (i11 < i3) {
                if (i10 == 0 || (i10 > 1 && str.charAt(length) == '0')) {
                    break;
                }
                return true;
            }
            char cCharAt = str.charAt(i11);
            if (cCharAt == '.') {
                if (i10 == 0 || (i10 > 1 && str.charAt(length) == '0')) {
                    break;
                }
                i10 = 0;
                length = i11;
            } else {
                if ('0' > cCharAt || cCharAt > '9') {
                    break;
                }
                i10++;
                length = i11;
            }
        }
        return false;
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, long j) {
        byte[] bArr = new byte[9];
        int i3 = 8;
        bArr[8] = (byte) (((int) j) & 127);
        while (j >= 128) {
            j >>= 7;
            i3--;
            bArr[i3] = (byte) (((int) j) | 128);
        }
        byteArrayOutputStream.write(bArr, i3, 9 - i3);
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i3 = iBitLength - 1;
        for (int i10 = i3; i10 >= 0; i10--) {
            bArr[i10] = (byte) (bigInteger.intValue() | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i3] = (byte) (bArr[i3] & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (this == abstractC1924t) {
            return true;
        }
        if (abstractC1924t instanceof C1925u) {
            return this.f33700a.equals(((C1925u) abstractC1924t).f33700a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return this.f33700a.hashCode();
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(13, s(), z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(s().length, z10);
    }

    public final synchronized byte[] s() {
        String strSubstring;
        try {
            if (this.f33701b == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                String str = this.f33700a;
                int i3 = 0;
                while (i3 != -1) {
                    if (i3 == -1) {
                        strSubstring = null;
                    } else {
                        int iIndexOf = str.indexOf(46, i3);
                        if (iIndexOf == -1) {
                            strSubstring = str.substring(i3);
                            i3 = -1;
                        } else {
                            strSubstring = str.substring(i3, iIndexOf);
                            i3 = iIndexOf + 1;
                        }
                    }
                    if (strSubstring.length() <= 18) {
                        u(byteArrayOutputStream, Long.parseLong(strSubstring));
                    } else {
                        v(byteArrayOutputStream, new BigInteger(strSubstring));
                    }
                }
                this.f33701b = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f33701b;
    }

    public final String toString() {
        return this.f33700a;
    }
}
