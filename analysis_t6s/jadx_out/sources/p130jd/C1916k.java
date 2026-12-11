package p130jd;

import B5.b;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import kotlin.reflect.full.a;
import org.bouncycastle.asn1.ASN1Exception;

/* JADX INFO: renamed from: jd.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1916k extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33676b;
    public final byte[][] c;

    /* JADX WARN: Code duplicated, block: B:20:0x003c A[PHI: r3
  0x003c: PHI (r3v3 long) = (r3v1 long), (r3v4 long) binds: [B:19:0x003a, B:22:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Illegal instructions before constructor call */
    public C1916k(InputStream inputStream) {
        long size;
        int iAvailable;
        int i3 = v0.f33707b;
        if (inputStream instanceof u0) {
            iAvailable = ((u0) inputStream).f33703b;
        } else if (inputStream instanceof C1916k) {
            iAvailable = ((C1916k) inputStream).f33675a;
        } else if (inputStream instanceof ByteArrayInputStream) {
            iAvailable = ((ByteArrayInputStream) inputStream).available();
        } else if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                size = channel != null ? channel.size() : 2147483647L;
                if (size < 2147483647L) {
                    iAvailable = (int) size;
                } else {
                    size = v0.f33706a;
                    if (size > 2147483647L) {
                        iAvailable = Integer.MAX_VALUE;
                    } else {
                        iAvailable = (int) size;
                    }
                }
            } catch (IOException unused) {
            }
        } else {
            size = v0.f33706a;
            if (size > 2147483647L) {
                iAvailable = Integer.MAX_VALUE;
            } else {
                iAvailable = (int) size;
            }
        }
        this(inputStream, iAvailable, false);
    }

    public static AbstractC1924t c(int i3, p0 p0Var, byte[][] bArr) throws IOException {
        switch (i3) {
            case 1:
                return C1910e.s(d(p0Var, bArr));
            case 2:
                return new C1917l(p0Var.c());
            case 3:
                return AbstractC1908c.s(p0Var.c());
            case 4:
                return new Y(p0Var.c());
            case 5:
                if (p0Var.c().length == 0) {
                    return W.f33651a;
                }
                throw new IllegalStateException("malformed NULL encoding encountered");
            case 6:
                return C1922q.s(d(p0Var, bArr), true);
            case 7:
                return new C1920o(new U(p0Var.c()));
            case 8:
            case 9:
            case 11:
            case 14:
            case 15:
            case 16:
            case 17:
            case 29:
            default:
                throw new IOException(d1.m(i3, "unknown tag ", " encountered"));
            case 10:
                return C1914i.s(d(p0Var, bArr), true);
            case 12:
                return new e0(p0Var.c());
            case 13:
                return new C1925u(p0Var.c());
            case 18:
                return new X(p0Var.c());
            case 19:
                return new a0(p0Var.c());
            case 20:
                return new d0(p0Var.c());
            case 21:
                return new g0(p0Var.c());
            case 22:
                return new V(p0Var.c());
            case 23:
                return new C1930z(p0Var.c());
            case 24:
                return new C1915j(p0Var.c());
            case 25:
                return new U(p0Var.c());
            case 26:
                return new h0(p0Var.c());
            case 27:
                return new S(p0Var.c());
            case 28:
                return new f0(p0Var.c());
            case 30:
                int i10 = p0Var.f33689d;
                if ((i10 & 1) != 0) {
                    throw new IOException("malformed BMPString encoding encountered");
                }
                int i11 = i10 / 2;
                char[] cArr = new char[i11];
                byte[] bArr2 = new byte[8];
                int i12 = 0;
                int i13 = 0;
                while (i10 >= 8) {
                    if (a.R(p0Var, bArr2, 8) != 8) {
                        throw new EOFException("EOF encountered in middle of BMPString");
                    }
                    cArr[i13] = (char) ((bArr2[0] << 8) | (bArr2[1] & 255));
                    cArr[i13 + 1] = (char) ((bArr2[2] << 8) | (bArr2[3] & 255));
                    cArr[i13 + 2] = (char) ((bArr2[4] << 8) | (bArr2[5] & 255));
                    cArr[i13 + 3] = (char) ((bArr2[6] << 8) | (bArr2[7] & 255));
                    i13 += 4;
                    i10 -= 8;
                }
                if (i10 > 0) {
                    if (a.R(p0Var, bArr2, i10) != i10) {
                        throw new EOFException("EOF encountered in middle of BMPString");
                    }
                    do {
                        int i14 = i12 + 1;
                        int i15 = bArr2[i12] << 8;
                        i12 += 2;
                        cArr[i13] = (char) ((bArr2[i14] & 255) | i15);
                        i13++;
                    } while (i12 < i10);
                }
                if (p0Var.f33689d == 0 && i11 == i13) {
                    return new O(cArr);
                }
                throw new IllegalStateException();
        }
    }

    public static byte[] d(p0 p0Var, byte[][] bArr) throws IOException {
        int i3 = p0Var.f33689d;
        if (i3 >= bArr.length) {
            return p0Var.c();
        }
        byte[] bArr2 = bArr[i3];
        if (bArr2 == null) {
            bArr2 = new byte[i3];
            bArr[i3] = bArr2;
        }
        if (i3 != bArr2.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i3 == 0) {
            return bArr2;
        }
        int i10 = p0Var.f33703b;
        if (i3 >= i10) {
            throw new IOException(o.h(p0Var.f33689d, i10, " >= ", new StringBuilder("corrupted stream - out of bounds length found: ")));
        }
        int iR = i3 - a.R(p0Var.f33702a, bArr2, bArr2.length);
        p0Var.f33689d = iR;
        if (iR == 0) {
            p0Var.a();
            return bArr2;
        }
        throw new EOFException("DEF length " + p0Var.c + " object truncated by " + p0Var.f33689d);
    }

    public static int l(InputStream inputStream, int i3, boolean z10) {
        int i10 = inputStream.read();
        if ((i10 >>> 7) == 0) {
            return i10;
        }
        if (128 == i10) {
            return -1;
        }
        if (i10 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (255 == i10) {
            throw new IOException("invalid long form definite-length 0xFF");
        }
        int i11 = i10 & 127;
        int i12 = 0;
        int i13 = 0;
        do {
            int i14 = inputStream.read();
            if (i14 < 0) {
                throw new EOFException("EOF found reading length");
            }
            if ((i12 >>> 23) != 0) {
                throw new IOException("long form definite-length more than 31 bits");
            }
            i12 = (i12 << 8) + i14;
            i13++;
        } while (i13 < i11);
        if (i12 < i3 || z10) {
            return i12;
        }
        throw new IOException(d1.k(i12, i3, "corrupted stream - out of bounds length found: ", " >= "));
    }

    public static int n(InputStream inputStream, int i3) {
        int i10 = i3 & 31;
        if (i10 != 31) {
            return i10;
        }
        int i11 = inputStream.read();
        if (i11 < 31) {
            if (i11 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
        if ((i11 & 127) == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        int i12 = 0;
        while ((i11 & 128) != 0) {
            if ((i12 >>> 24) != 0) {
                throw new IOException("Tag number more than 31 bits");
            }
            i12 = ((i11 & 127) | i12) << 7;
            i11 = inputStream.read();
            if (i11 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
        }
        return (i11 & 127) | i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [jd.h] */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    public final AbstractC1924t a(int i3, int i10, int i11) throws IOException {
        p0 p0Var = new p0(this, i11, this.f33675a);
        if ((i3 & 224) == 0) {
            return c(i10, p0Var, this.c);
        }
        int i12 = i3 & 192;
        int i13 = 4;
        if (i12 != 0) {
            if ((i3 & 32) != 0) {
                return K.s(i12, i10, v(p0Var));
            }
            K k = new K(i13, i12, i10, new Y(p0Var.c()), 2);
            return i12 != 64 ? k : new i0(k);
        }
        ?? r8 = 0;
        if (i10 == 3) {
            ?? V = v(p0Var);
            int i14 = V.f33670b;
            AbstractC1908c[] abstractC1908cArr = new AbstractC1908c[i14];
            while (r8 != i14) {
                InterfaceC1912g interfaceC1912gC = V.c(r8);
                if (!(interfaceC1912gC instanceof AbstractC1908c)) {
                    throw new ASN1Exception("unknown object encountered in constructed BIT STRING: " + interfaceC1912gC.getClass());
                }
                abstractC1908cArr[r8] = (AbstractC1908c) interfaceC1912gC;
                r8++;
            }
            return new C(abstractC1908cArr);
        }
        if (i10 == 4) {
            C1913h c1913hV = v(p0Var);
            int i15 = c1913hV.f33670b;
            r[] rVarArr = new r[i15];
            for (int i16 = 0; i16 != i15; i16++) {
                InterfaceC1912g interfaceC1912gC2 = c1913hV.c(i16);
                if (!(interfaceC1912gC2 instanceof r)) {
                    throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + interfaceC1912gC2.getClass());
                }
                rVarArr[i16] = (r) interfaceC1912gC2;
            }
            return new F(F.t(rVarArr), rVarArr);
        }
        int i17 = 1;
        if (i10 == 8) {
            b0 b0VarA = l0.a(v(p0Var));
            b0VarA.getClass();
            return new Q(b0VarA, 1);
        }
        if (i10 == 16) {
            if (p0Var.f33689d < 1) {
                return l0.f33681a;
            }
            if (!this.f33676b) {
                return l0.a(v(p0Var));
            }
            byte[] bArrC = p0Var.c();
            t0 t0Var = new t0();
            t0Var.c = bArrC;
            return t0Var;
        }
        if (i10 != 17) {
            throw new IOException(d1.m(i10, "unknown tag ", " encountered"));
        }
        C1913h c1913hV2 = v(p0Var);
        b0 b0Var = l0.f33681a;
        if (c1913hV2.f33670b < 1) {
            return l0.f33682b;
        }
        c0 c0Var = new c0(c1913hV2, (boolean) r8, i17);
        c0Var.f33660e = -1;
        return c0Var;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [byte[][], java.io.Serializable] */
    public final AbstractC1924t m() {
        int i3 = read();
        if (i3 <= 0) {
            if (i3 != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iN = n(this, i3);
        int i10 = this.f33675a;
        int iL = l(this, i10, false);
        if (iL >= 0) {
            try {
                return a(i3, iN, iL);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        }
        if ((i3 & 32) == 0) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        b bVar = new b(i10, (Serializable) this.c, (Object) new r0(this, i10));
        int i11 = i3 & 192;
        if (i11 != 0) {
            return bVar.t(i11, iN);
        }
        if (iN == 3) {
            return D.c(bVar);
        }
        if (iN == 4) {
            return G.c(bVar);
        }
        if (iN == 8) {
            return I.c(bVar);
        }
        if (iN == 16) {
            return new H(bVar.x());
        }
        if (iN == 17) {
            return new J(bVar.x(), false);
        }
        throw new IOException("unknown BER object encountered");
    }

    public final C1913h r() {
        AbstractC1924t abstractC1924tM = m();
        if (abstractC1924tM == null) {
            return new C1913h(0);
        }
        C1913h c1913h = new C1913h();
        do {
            c1913h.a(abstractC1924tM);
            abstractC1924tM = m();
        } while (abstractC1924tM != null);
        return c1913h;
    }

    public final C1913h v(p0 p0Var) {
        int i3 = p0Var.f33689d;
        return i3 < 1 ? new C1913h(0) : new C1916k(p0Var, i3, this.f33676b, this.c).r();
    }

    public C1916k(InputStream inputStream, int i3, boolean z10) {
        this(inputStream, i3, z10, new byte[11][]);
    }

    public C1916k(InputStream inputStream, int i3, boolean z10, byte[][] bArr) {
        super(inputStream);
        this.f33675a = i3;
        this.f33676b = z10;
        this.c = bArr;
    }

    public C1916k(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length, false);
    }

    public C1916k(byte[] bArr, int i3) {
        this(new ByteArrayInputStream(bArr), bArr.length, true);
    }
}
