package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class v extends p095h3.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f22016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22019i;

    @Override // p095h3.d
    public final i L(char c) {
        Z(2, c);
        return this;
    }

    public final void Z(int i3, long j) {
        long j2 = this.f22016f;
        int i10 = this.f22017g;
        long j3 = ((j & 4294967295L) << i10) | j2;
        this.f22016f = j3;
        int i11 = (i3 * 8) + i10;
        this.f22017g = i11;
        this.f22018h += i3;
        if (i11 >= 32) {
            this.f22015e = Murmur3_32HashFunction.mixH1(this.f22015e, Murmur3_32HashFunction.mixK1((int) j3));
            this.f22016f >>>= 32;
            this.f22017g -= 32;
        }
    }

    @Override // com.google.common.hash.i, com.google.common.hash.w
    public final i a(int i3) {
        Z(4, i3);
        return this;
    }

    @Override // com.google.common.hash.w
    public final /* bridge */ /* synthetic */ w b(long j) {
        b(j);
        return this;
    }

    @Override // com.google.common.hash.i
    public final i e(int i3, int i10, byte[] bArr) {
        com.google.common.base.y.n(i3, i3 + i10, bArr.length);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 4;
            if (i12 > i10) {
                break;
            }
            Z(4, Murmur3_32HashFunction.getIntLittleEndian(bArr, i11 + i3));
            i11 = i12;
        }
        while (i11 < i10) {
            Z(1, bArr[i3 + i11] & 255);
            i11++;
        }
        return this;
    }

    @Override // com.google.common.hash.i
    public final g f() {
        com.google.common.base.y.r(!this.f22019i);
        this.f22019i = true;
        int iMixK1 = this.f22015e ^ Murmur3_32HashFunction.mixK1((int) this.f22016f);
        this.f22015e = iMixK1;
        return Murmur3_32HashFunction.fmix(iMixK1, this.f22018h);
    }

    @Override // com.google.common.hash.i
    public final i g(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        while (byteBuffer.remaining() >= 4) {
            a(byteBuffer.getInt());
        }
        while (byteBuffer.hasRemaining()) {
            Z(1, byteBuffer.get() & 255);
        }
        byteBuffer.order(byteOrderOrder);
        return this;
    }

    @Override // p095h3.d, com.google.common.hash.w
    /* JADX INFO: renamed from: h */
    public final i d(CharSequence charSequence, Charset charset) {
        if (!StandardCharsets.UTF_8.equals(charset)) {
            return super.d(charSequence, charset);
        }
        int length = charSequence.length();
        int i3 = 0;
        while (true) {
            int i10 = i3 + 4;
            if (i10 > length) {
                break;
            }
            char cCharAt = charSequence.charAt(i3);
            char cCharAt2 = charSequence.charAt(i3 + 1);
            char cCharAt3 = charSequence.charAt(i3 + 2);
            char cCharAt4 = charSequence.charAt(i3 + 3);
            if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                break;
            }
            Z(4, (cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24));
            i3 = i10;
        }
        while (i3 < length) {
            char cCharAt5 = charSequence.charAt(i3);
            if (cCharAt5 < 128) {
                Z(1, cCharAt5);
            } else if (cCharAt5 < 2048) {
                Z(2, Murmur3_32HashFunction.charToTwoUtf8Bytes(cCharAt5));
            } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                Z(3, Murmur3_32HashFunction.charToThreeUtf8Bytes(cCharAt5));
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i3);
                if (iCodePointAt == cCharAt5) {
                    c(charSequence.subSequence(i3, length).toString().getBytes(charset));
                    return this;
                }
                i3++;
                Z(4, Murmur3_32HashFunction.codePointToFourUtf8Bytes(iCodePointAt));
            }
            i3++;
        }
        return this;
    }

    @Override // com.google.common.hash.w
    public final w a(int i3) {
        Z(4, i3);
        return this;
    }

    @Override // com.google.common.hash.i, com.google.common.hash.w
    public final i b(long j) {
        Z(4, (int) j);
        Z(4, j >>> 32);
        return this;
    }
}
