package com.realsil.sdk.bbpro.j;

import com.th3rdwave.safeareacontext.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25559b;

    public a(byte b10, byte[] bArr) {
        this.f25558a = b10;
        this.f25559b = bArr;
    }

    public int a() {
        byte[] bArr;
        if (3 != this.f25558a || (bArr = this.f25559b) == null || bArr.length < 4) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getShort();
    }

    public String b() {
        byte[] bArr;
        return (4 != this.f25558a || (bArr = this.f25559b) == null || bArr.length <= 0) ? "" : new String(bArr, 0, bArr.length, StandardCharsets.UTF_8).trim();
    }

    public String c() {
        byte[] bArr;
        return (2 != this.f25558a || (bArr = this.f25559b) == null || bArr.length <= 0) ? "" : new String(bArr, 0, bArr.length, StandardCharsets.UTF_8).trim();
    }

    public String d() {
        byte[] bArr;
        return (5 != this.f25558a || (bArr = this.f25559b) == null || bArr.length <= 0) ? "" : new String(bArr, 0, bArr.length, StandardCharsets.UTF_8).trim();
    }

    public String e() {
        byte[] bArr;
        return (this.f25558a != 0 || (bArr = this.f25559b) == null || bArr.length <= 0) ? "" : new String(bArr, 0, bArr.length, StandardCharsets.UTF_8).trim();
    }

    public String f() {
        byte[] bArr;
        return (1 != this.f25558a || (bArr = this.f25559b) == null || bArr.length <= 0) ? "" : new String(bArr, 0, bArr.length, StandardCharsets.UTF_8).trim();
    }

    public int g() {
        byte[] bArr = this.f25559b;
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getShort(2);
    }

    public String h() {
        byte[] bArr;
        return (6 != this.f25558a || (bArr = this.f25559b) == null || bArr.length <= 0) ? "" : new String(bArr, 0, bArr.length, StandardCharsets.UTF_8).trim();
    }

    public byte i() {
        return this.f25558a;
    }

    public String toString() {
        return String.format(Locale.US, "CfgSettingsInfo{ type=0x%04X, cfgData=%s }", Byte.valueOf(this.f25558a), g.d(this.f25559b));
    }

    public static byte[] b(byte[] bArr) {
        int length = bArr.length;
        int i3 = 0;
        for (int i10 = 0; i10 < length && bArr[i10] != 0; i10++) {
            i3++;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        return bArr2;
    }

    public static a a(byte[] bArr) {
        byte[] bArrB;
        if (bArr != null && bArr.length >= 1) {
            int length = bArr.length;
            byte b10 = bArr[0];
            if (b10 == 0) {
                if (length < 2) {
                    return null;
                }
                int i3 = bArr[1] & 255;
                if (length < i3 + 2) {
                    return null;
                }
                bArrB = new byte[i3];
                System.arraycopy(bArr, 2, bArrB, 0, i3);
            } else if (1 == b10) {
                if (length < 2) {
                    return null;
                }
                int i10 = bArr[1] & 255;
                if (length < i10 + 2) {
                    return null;
                }
                bArrB = new byte[i10];
                System.arraycopy(bArr, 2, bArrB, 0, i10);
            } else if (2 == b10) {
                if (length < 2) {
                    return null;
                }
                int i11 = bArr[1] & 255;
                if (length < i11 + 2) {
                    return null;
                }
                bArrB = new byte[i11];
                System.arraycopy(bArr, 2, bArrB, 0, i11);
            } else if (3 == b10) {
                if (length < 5) {
                    return null;
                }
                bArrB = new byte[4];
                System.arraycopy(bArr, 1, bArrB, 0, 4);
            } else if (4 == b10) {
                if (length < 2) {
                    return null;
                }
                int i12 = length - 1;
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, 1, bArr2, 0, i12);
                bArrB = b(bArr2);
            } else if (5 == b10) {
                if (length < 2) {
                    return null;
                }
                int i13 = length - 1;
                byte[] bArr3 = new byte[i13];
                System.arraycopy(bArr, 1, bArr3, 0, i13);
                bArrB = b(bArr3);
            } else {
                if (6 != b10 || length < 2) {
                    return null;
                }
                int i14 = length - 1;
                byte[] bArr4 = new byte[i14];
                System.arraycopy(bArr, 1, bArr4, 0, i14);
                bArrB = b(bArr4);
            }
            return new a(b10, bArrB);
        }
        return null;
    }
}
