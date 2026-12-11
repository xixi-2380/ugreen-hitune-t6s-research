package com.baidu.bbalbscesium.c.d;

import androidx.compose.foundation.text.o;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p167n.B;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<String, byte[]> f15869h = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15871b;
    private SecureRandom c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MessageDigest f15873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MessageDigest f15874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f15875g;

    private f(int i3, int i10, SecureRandom secureRandom, OAEPParameterSpec oAEPParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        String digestAlgorithm;
        byte[] value;
        this.f15870a = i3;
        this.f15871b = i10;
        this.c = secureRandom;
        if (i10 < 64) {
            throw new InvalidKeyException("Padded size must be at least 64");
        }
        if (i3 == 1 || i3 == 2) {
            this.f15872d = i10 - 11;
            return;
        }
        if (i3 == 3) {
            this.f15872d = i10;
            return;
        }
        if (i3 != 4) {
            throw new InvalidKeyException(B.b(i3, "Invalid padding: "));
        }
        String digestAlgorithm2 = MessageDigestAlgorithms.SHA_1;
        if (oAEPParameterSpec != null) {
            try {
                digestAlgorithm2 = oAEPParameterSpec.getDigestAlgorithm();
                String mGFAlgorithm = oAEPParameterSpec.getMGFAlgorithm();
                if (!mGFAlgorithm.equalsIgnoreCase("MGF1")) {
                    throw new InvalidAlgorithmParameterException("Unsupported MGF algo: ".concat(mGFAlgorithm));
                }
                digestAlgorithm = ((MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters()).getDigestAlgorithm();
                PSource pSource = oAEPParameterSpec.getPSource();
                String algorithm = pSource.getAlgorithm();
                if (!algorithm.equalsIgnoreCase("PSpecified")) {
                    throw new InvalidAlgorithmParameterException("Unsupported pSource algo: ".concat(algorithm));
                }
                value = ((PSource.PSpecified) pSource).getValue();
            } catch (NoSuchAlgorithmException e10) {
                throw new InvalidKeyException(o.C("Digest ", MessageDigestAlgorithms.SHA_1, " not available"), e10);
            }
        } else {
            value = null;
            digestAlgorithm = MessageDigestAlgorithms.SHA_1;
        }
        this.f15873e = MessageDigest.getInstance(digestAlgorithm2);
        this.f15874f = MessageDigest.getInstance(digestAlgorithm);
        byte[] bArrA = a(this.f15873e, value);
        this.f15875g = bArrA;
        int length = (i10 - 2) - (bArrA.length * 2);
        this.f15872d = length;
        if (length <= 0) {
            throw new InvalidKeyException(androidx.media3.common.d.h("Key is too short for encryption using OAEPPadding with ", digestAlgorithm2, " and MGF1", digestAlgorithm));
        }
    }

    private byte[] c(byte[] bArr) {
        int i3;
        int i10;
        int i11 = this.f15871b;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, i11 - bArr.length, bArr.length);
        int length = (this.f15871b - 3) - bArr.length;
        bArr2[0] = 0;
        int i12 = this.f15870a;
        bArr2[1] = (byte) i12;
        int i13 = -1;
        int i14 = 2;
        if (i12 != 1) {
            if (this.c == null) {
                this.c = b.f15858a;
            }
            byte[] bArr3 = new byte[64];
            while (true) {
                int i15 = length - 1;
                if (length <= 0) {
                    break;
                }
                while (true) {
                    if (i13 < 0) {
                        this.c.nextBytes(bArr3);
                        i13 = 63;
                    }
                    i3 = i13 - 1;
                    i10 = bArr3[i13] & 255;
                    if (i10 != 0) {
                        break;
                    }
                    i13 = i3;
                }
                bArr2[i14] = (byte) i10;
                i13 = i3;
                length = i15;
                i14++;
            }
        } else {
            while (true) {
                int i16 = length - 1;
                if (length <= 0) {
                    break;
                }
                bArr2[i14] = -1;
                i14++;
                length = i16;
            }
        }
        return bArr2;
    }

    private byte[] d(byte[] bArr) throws BadPaddingException {
        if (bArr[0] != 0) {
            throw new BadPaddingException("Data must start with zero");
        }
        if (bArr[1] != this.f15870a) {
            throw new BadPaddingException("Blocktype mismatch: " + ((int) bArr[1]));
        }
        int i3 = 2;
        while (true) {
            int i10 = i3 + 1;
            int i11 = bArr[i3] & 255;
            if (i11 == 0) {
                int length = bArr.length - i10;
                if (length > this.f15872d) {
                    throw new BadPaddingException("Padding string too short");
                }
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, bArr.length - length, bArr2, 0, length);
                return bArr2;
            }
            if (i10 == bArr.length) {
                throw new BadPaddingException("Padding string not terminated");
            }
            if (this.f15870a == 1 && i11 != 255) {
                throw new BadPaddingException(B.b(i11, "Padding byte not 0xff: "));
            }
            i3 = i10;
        }
    }

    private byte[] e(byte[] bArr) throws BadPaddingException {
        if (this.c == null) {
            this.c = b.f15858a;
        }
        int length = this.f15875g.length;
        byte[] bArr2 = new byte[length];
        this.c.nextBytes(bArr2);
        int i3 = this.f15871b;
        byte[] bArr3 = new byte[i3];
        System.arraycopy(bArr2, 0, bArr3, 1, length);
        int i10 = length + 1;
        int i11 = i3 - i10;
        int length2 = this.f15871b - bArr.length;
        System.arraycopy(this.f15875g, 0, bArr3, i10, length);
        bArr3[length2 - 1] = 1;
        System.arraycopy(bArr, 0, bArr3, length2, bArr.length);
        a(bArr3, 1, length, bArr3, i10, i11);
        a(bArr3, i10, i11, bArr3, 1, length);
        return bArr3;
    }

    private byte[] f(byte[] bArr) throws BadPaddingException {
        int length = this.f15875g.length;
        if (bArr[0] != 0) {
            throw new BadPaddingException("Data must start with zero");
        }
        int i3 = length + 1;
        int length2 = bArr.length - i3;
        a(bArr, i3, length2, bArr, 1, length);
        a(bArr, 1, length, bArr, i3, length2);
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f15875g[i10] != bArr[i3 + i10]) {
                throw new BadPaddingException("lHash mismatch");
            }
        }
        int i11 = i3 + length;
        do {
            byte b10 = bArr[i11];
            if (b10 != 0) {
                int i12 = i11 + 1;
                if (b10 != 1) {
                    throw new BadPaddingException("Padding string not terminated by 0x01 byte");
                }
                int length3 = bArr.length - i12;
                byte[] bArr2 = new byte[length3];
                System.arraycopy(bArr, i12, bArr2, 0, length3);
                return bArr2;
            }
            i11++;
        } while (i11 < bArr.length);
        throw new BadPaddingException("Padding string not terminated");
    }

    public int a() {
        return this.f15872d;
    }

    public byte[] b(byte[] bArr) throws BadPaddingException {
        if (bArr.length != this.f15871b) {
            throw new BadPaddingException("Padded length must be " + this.f15871b);
        }
        int i3 = this.f15870a;
        if (i3 == 1 || i3 == 2) {
            return d(bArr);
        }
        if (i3 == 3) {
            return bArr;
        }
        if (i3 == 4) {
            return f(bArr);
        }
        throw new AssertionError();
    }

    public static f a(int i3, int i10, SecureRandom secureRandom) {
        return new f(i3, i10, secureRandom, null);
    }

    public static f a(int i3, int i10, SecureRandom secureRandom, OAEPParameterSpec oAEPParameterSpec) {
        return new f(i3, i10, secureRandom, oAEPParameterSpec);
    }

    private void a(byte[] bArr, int i3, int i10, byte[] bArr2, int i11, int i12) throws BadPaddingException {
        byte[] bArr3 = new byte[4];
        byte[] bArr4 = new byte[20];
        while (i12 > 0) {
            this.f15874f.update(bArr, i3, i10);
            this.f15874f.update(bArr3);
            try {
                this.f15874f.digest(bArr4, 0, 20);
                for (int i13 = 0; i13 < 20 && i12 > 0; i13++) {
                    bArr2[i11] = (byte) (bArr4[i13] ^ bArr2[i11]);
                    i12--;
                    i11++;
                }
                if (i12 > 0) {
                    int i14 = 3;
                    while (true) {
                        byte b10 = (byte) (bArr3[i14] + 1);
                        bArr3[i14] = b10;
                        if (b10 != 0 || i14 <= 0) {
                            break;
                        } else {
                            i14--;
                        }
                    }
                }
            } catch (DigestException e10) {
                throw new BadPaddingException(e10.toString());
            }
        }
    }

    private static byte[] a(MessageDigest messageDigest, byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            return messageDigest.digest(bArr);
        }
        String algorithm = messageDigest.getAlgorithm();
        Map<String, byte[]> map = f15869h;
        byte[] bArr2 = map.get(algorithm);
        if (bArr2 != null) {
            return bArr2;
        }
        byte[] bArrDigest = messageDigest.digest();
        map.put(algorithm, bArrDigest);
        return bArrDigest;
    }

    public byte[] a(byte[] bArr) throws BadPaddingException {
        if (bArr.length > this.f15872d) {
            throw new BadPaddingException("Data must be shorter than " + (this.f15872d + 1) + " bytes");
        }
        int i3 = this.f15870a;
        if (i3 == 1 || i3 == 2) {
            return c(bArr);
        }
        if (i3 == 3) {
            return bArr;
        }
        if (i3 == 4) {
            return e(bArr);
        }
        throw new AssertionError();
    }

    public byte[] a(byte[] bArr, int i3, int i10) {
        return a(b.a(bArr, i3, i10));
    }
}
