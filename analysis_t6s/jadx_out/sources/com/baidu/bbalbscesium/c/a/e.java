package com.baidu.bbalbscesium.c.a;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f15836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15837b;
    private int c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i f15841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f15842h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15838d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15839e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15843i = 1;
    private boolean j = false;

    public e(b bVar, int i3) {
        this.f15836a = null;
        this.f15841g = null;
        this.f15842h = null;
        this.f15837b = i3;
        this.c = i3;
        this.f15840f = i3;
        this.f15836a = new byte[i3 * 2];
        this.f15842h = new d(bVar);
        this.f15841g = new h(this.f15837b);
    }

    public int a(int i3) {
        int i10 = this.f15838d + i3;
        i iVar = this.f15841g;
        if (iVar == null || this.j) {
            return i10;
        }
        int i11 = this.c;
        int i12 = this.f15837b;
        if (i11 == i12) {
            return i10 + iVar.a(i10);
        }
        int i13 = this.f15840f;
        return i10 < i13 ? i13 : (i10 + i12) - ((i10 - i13) % i12);
    }

    public int a(byte[] bArr, int i3, int i10, byte[] bArr2, int i11) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int iA;
        byte[] bArr3;
        int i12;
        i iVar;
        int iA2;
        int i13 = this.f15838d + i10;
        int i14 = this.c;
        int i15 = this.f15837b;
        if (i14 != i15) {
            int i16 = this.f15840f;
            iA = i13 < i16 ? i16 - i13 : i15 - ((i13 - i16) % i15);
        } else {
            i iVar2 = this.f15841g;
            iA = iVar2 != null ? iVar2.a(i13) : 0;
        }
        if (iA > 0 && iA != this.f15837b && this.f15841g != null && this.j) {
            throw new IllegalBlockSizeException(o.p(new StringBuilder("Input length must be multiple of "), this.f15837b, " when decrypting with padded cipher"));
        }
        boolean z10 = this.j;
        int i17 = (z10 || this.f15841g == null) ? i13 : i13 + iA;
        if (bArr2 == null) {
            throw new ShortBufferException("Output buffer is null");
        }
        int length = bArr2.length - i11;
        if (((!z10 || this.f15841g == null) && length < i17) || (z10 && length < i17 - this.f15837b)) {
            throw new ShortBufferException(d1.l(length, i17, "Output buffer too short: ", " bytes given, ", " bytes needed"));
        }
        int i18 = this.f15838d;
        if (i18 == 0 && (z10 || this.f15841g == null)) {
            bArr3 = bArr;
            i12 = i3;
        } else {
            byte[] bArr4 = new byte[i17];
            if (i18 != 0) {
                System.arraycopy(this.f15836a, 0, bArr4, 0, i18);
            }
            if (i10 != 0) {
                System.arraycopy(bArr, i3, bArr4, this.f15838d, i10);
            }
            if (!this.j && (iVar = this.f15841g) != null) {
                iVar.a(bArr4, i13, iA);
            }
            bArr3 = bArr4;
            i12 = 0;
        }
        if (this.j) {
            if (length < i17) {
                this.f15842h.b();
            }
            byte[] bArr5 = new byte[i13];
            int iA3 = a(bArr3, i12, bArr5, 0, i13);
            i iVar3 = this.f15841g;
            if (iVar3 != null && (iA3 = iVar3.b(bArr5, 0, iA3)) < 0) {
                throw new BadPaddingException("Given final block not properly padded");
            }
            if (bArr2.length - i11 < iA3) {
                this.f15842h.c();
                throw new ShortBufferException("Output buffer too short: " + (bArr2.length - i11) + " bytes given, " + iA3 + " bytes needed");
            }
            for (int i19 = 0; i19 < iA3; i19++) {
                bArr2[i11 + i19] = bArr5[i19];
            }
            iA2 = iA3;
        } else {
            iA2 = a(bArr3, i12, bArr2, i11, i17);
        }
        this.f15838d = 0;
        this.f15840f = this.f15837b;
        if (this.f15843i != 0) {
            this.f15842h.a();
        }
        return iA2;
    }

    private int a(byte[] bArr, int i3, byte[] bArr2, int i10, int i11) throws IllegalBlockSizeException {
        if (bArr == null || i11 == 0) {
            return 0;
        }
        int i12 = this.f15843i;
        if (i12 != 2 && i12 != 3 && i11 % this.c != 0 && i12 != 6) {
            if (this.f15841g != null) {
                throw new IllegalBlockSizeException(o.p(new StringBuilder("Input length (with padding) not multiple of "), this.c, " bytes"));
            }
            throw new IllegalBlockSizeException(o.p(new StringBuilder("Input length not multiple of "), this.c, " bytes"));
        }
        if (this.j) {
            this.f15842h.d(bArr, i3, i11, bArr2, i10);
            return i11;
        }
        this.f15842h.c(bArr, i3, i11, bArr2, i10);
        return i11;
    }

    public void a(int i3, byte[] bArr, byte[] bArr2, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        boolean z10 = i3 == 2 || i3 == 4;
        this.j = z10;
        if (this.f15843i == 0) {
            if (bArr2 != null) {
                throw new InvalidAlgorithmParameterException("ECB mode cannot use IV");
            }
        } else if (bArr2 == null) {
            if (z10) {
                throw new InvalidAlgorithmParameterException("Parameters missing");
            }
            if (secureRandom == null) {
                secureRandom = c.f15831a;
            }
            bArr2 = new byte[this.f15837b];
            secureRandom.nextBytes(bArr2);
        }
        this.f15838d = 0;
        this.f15840f = this.f15837b;
        this.f15842h.a(this.j, "", bArr, bArr2);
    }

    public byte[] a(byte[] bArr, int i3, int i10) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr2 = null;
        try {
            int iA = a(i10);
            byte[] bArr3 = new byte[iA];
            int iA2 = a(bArr, i3, i10, bArr3, 0);
            if (iA2 >= iA) {
                return bArr3;
            }
            bArr2 = new byte[iA2];
            if (iA2 != 0) {
                System.arraycopy(bArr3, 0, bArr2, 0, iA2);
            }
            return bArr2;
        } catch (ShortBufferException unused) {
            return bArr2;
        }
    }
}
