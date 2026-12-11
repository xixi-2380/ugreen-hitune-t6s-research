package com.google.common.hash;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Murmur3_32HashFunction extends b implements Serializable {

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    private static final int f21996C1 = -862048943;

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    private static final int f21997C2 = 461845907;
    private static final int CHUNK_SIZE = 4;
    private static final long serialVersionUID = 0;
    private final int seed;
    private final boolean supplementaryPlaneFix;
    static final h MURMUR3_32 = new Murmur3_32HashFunction(0, false);
    static final h MURMUR3_32_FIXED = new Murmur3_32HashFunction(0, true);
    static final h GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(k.f22008a, true);

    public Murmur3_32HashFunction(int i3, boolean z10) {
        this.seed = i3;
        this.supplementaryPlaneFix = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToThreeUtf8Bytes(char c) {
        return ((long) (c >>> '\f')) | 224 | ((long) ((((c >>> 6) & 63) | 128) << 8)) | ((long) (((c & '?') | 128) << 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToTwoUtf8Bytes(char c) {
        return ((long) (c >>> 6)) | 192 | ((long) (((c & '?') | 128) << 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long codePointToFourUtf8Bytes(int i3) {
        return ((long) (i3 >>> 18)) | 240 | ((((long) ((i3 >>> 12) & 63)) | 128) << 8) | ((((long) ((i3 >>> 6) & 63)) | 128) << 16) | ((((long) (i3 & 63)) | 128) << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g fmix(int i3, int i10) {
        int i11 = i3 ^ i10;
        int i12 = (i11 ^ (i11 >>> 16)) * (-2048144789);
        int i13 = (i12 ^ (i12 >>> 13)) * (-1028477387);
        return g.fromInt(i13 ^ (i13 >>> 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getIntLittleEndian(byte[] bArr, int i3) {
        byte b10 = bArr[i3 + 3];
        byte b11 = bArr[i3 + 2];
        byte b12 = bArr[i3 + 1];
        return (bArr[i3] & 255) | (b10 << BinaryMemcacheOpcodes.FLUSHQ) | ((b11 & 255) << 16) | ((b12 & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixH1(int i3, int i10) {
        return (Integer.rotateLeft(i3 ^ i10, 13) * 5) - 430675100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixK1(int i3) {
        return Integer.rotateLeft(i3 * f21996C1, 15) * f21997C2;
    }

    public int bits() {
        return 32;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Murmur3_32HashFunction) {
            Murmur3_32HashFunction murmur3_32HashFunction = (Murmur3_32HashFunction) obj;
            if (this.seed == murmur3_32HashFunction.seed && this.supplementaryPlaneFix == murmur3_32HashFunction.supplementaryPlaneFix) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.hash.b
    public g hashBytes(byte[] bArr, int i3, int i10) {
        com.google.common.base.y.n(i3, i3 + i10, bArr.length);
        int iMixH1 = this.seed;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = i12 + 4;
            if (i13 > i10) {
                break;
            }
            iMixH1 = mixH1(iMixH1, mixK1(getIntLittleEndian(bArr, i12 + i3)));
            i12 = i13;
        }
        int i14 = i12;
        int i15 = 0;
        while (i14 < i10) {
            i11 ^= (bArr[i3 + i14] & 255) << i15;
            i14++;
            i15 += 8;
        }
        return fmix(mixK1(i11) ^ iMixH1, i10);
    }

    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.b
    public g hashInt(int i3) {
        return fmix(mixH1(this.seed, mixK1(i3)), 4);
    }

    @Override // com.google.common.hash.b
    public g hashLong(long j) {
        return fmix(mixH1(mixH1(this.seed, mixK1((int) j)), mixK1((int) (j >>> 32))), 8);
    }

    @Override // com.google.common.hash.b
    public g hashString(CharSequence charSequence, Charset charset) {
        if (!StandardCharsets.UTF_8.equals(charset)) {
            return hashBytes(charSequence.toString().getBytes(charset));
        }
        int length = charSequence.length();
        int iMixH1 = this.seed;
        int i3 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 4;
            if (i12 > length) {
                break;
            }
            char cCharAt = charSequence.charAt(i10);
            char cCharAt2 = charSequence.charAt(i10 + 1);
            char cCharAt3 = charSequence.charAt(i10 + 2);
            char cCharAt4 = charSequence.charAt(i10 + 3);
            if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                break;
            }
            iMixH1 = mixH1(iMixH1, mixK1((cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24)));
            i11 += 4;
            i10 = i12;
        }
        long jCharToThreeUtf8Bytes = 0;
        while (i10 < length) {
            char cCharAt5 = charSequence.charAt(i10);
            if (cCharAt5 < 128) {
                jCharToThreeUtf8Bytes |= ((long) cCharAt5) << i3;
                i3 += 8;
                i11++;
            } else if (cCharAt5 < 2048) {
                jCharToThreeUtf8Bytes |= charToTwoUtf8Bytes(cCharAt5) << i3;
                i3 += 16;
                i11 += 2;
            } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                jCharToThreeUtf8Bytes |= charToThreeUtf8Bytes(cCharAt5) << i3;
                i3 += 24;
                i11 += 3;
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i10);
                if (iCodePointAt == cCharAt5) {
                    return hashBytes(charSequence.toString().getBytes(charset));
                }
                i10++;
                jCharToThreeUtf8Bytes |= codePointToFourUtf8Bytes(iCodePointAt) << i3;
                if (this.supplementaryPlaneFix) {
                    i3 += 32;
                }
                i11 += 4;
            }
            if (i3 >= 32) {
                iMixH1 = mixH1(iMixH1, mixK1((int) jCharToThreeUtf8Bytes));
                jCharToThreeUtf8Bytes >>>= 32;
                i3 -= 32;
            }
            i10++;
        }
        return fmix(mixK1((int) jCharToThreeUtf8Bytes) ^ iMixH1, i11);
    }

    @Override // com.google.common.hash.b
    public g hashUnencodedChars(CharSequence charSequence) {
        int iMixK1 = this.seed;
        for (int i3 = 1; i3 < charSequence.length(); i3 += 2) {
            iMixK1 = mixH1(iMixK1, mixK1(charSequence.charAt(i3 - 1) | (charSequence.charAt(i3) << 16)));
        }
        if ((charSequence.length() & 1) == 1) {
            iMixK1 ^= mixK1(charSequence.charAt(charSequence.length() - 1));
        }
        return fmix(iMixK1, charSequence.length() * 2);
    }

    @Override // com.google.common.hash.h
    public i newHasher() {
        int i3 = this.seed;
        v vVar = new v();
        vVar.f22015e = i3;
        vVar.f22018h = 0;
        vVar.f22019i = false;
        return vVar;
    }

    public String toString() {
        return androidx.compose.foundation.text.o.p(new StringBuilder("Hashing.murmur3_32("), this.seed, ")");
    }
}
