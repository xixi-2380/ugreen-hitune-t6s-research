package p130jd;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.util.d;

/* JADX INFO: renamed from: jd.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1908c extends AbstractC1924t implements InterfaceC1929y, InterfaceC1909d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1907b f33657b = new C1907b(AbstractC1908c.class, 1);
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33658a;

    public AbstractC1908c(byte[] bArr, int i3) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i3 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i3 > 7 || i3 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = (byte) i3;
        this.f33658a = bArr2;
    }

    public static AbstractC1908c s(byte[] bArr) {
        int length = bArr.length;
        if (length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int i3 = bArr[0] & 255;
        if (i3 > 0) {
            if (i3 > 7 || length < 2) {
                throw new IllegalArgumentException("invalid pad bits detected");
            }
            byte b10 = bArr[length - 1];
            if (b10 != ((byte) ((255 << i3) & b10))) {
                return new j0(bArr, false);
            }
        }
        return new P(bArr, false);
    }

    public static AbstractC1908c u(InterfaceC1912g interfaceC1912g) {
        if (interfaceC1912g == null || (interfaceC1912g instanceof AbstractC1908c)) {
            return (AbstractC1908c) interfaceC1912g;
        }
        AbstractC1924t abstractC1924tE = interfaceC1912g.e();
        if (abstractC1924tE instanceof AbstractC1908c) {
            return (AbstractC1908c) abstractC1924tE;
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(interfaceC1912g.getClass().getName()));
    }

    @Override // p130jd.InterfaceC1909d
    public final int b() {
        return this.f33658a[0] & 255;
    }

    @Override // p130jd.InterfaceC1909d
    public final InputStream f() {
        byte[] bArr = this.f33658a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    @Override // p130jd.InterfaceC1929y
    public final String getString() {
        try {
            byte[] encoded = getEncoded();
            StringBuffer stringBuffer = new StringBuffer((encoded.length * 2) + 1);
            stringBuffer.append('#');
            for (int i3 = 0; i3 != encoded.length; i3++) {
                byte b10 = encoded[i3];
                char[] cArr = c;
                stringBuffer.append(cArr[(b10 >>> 4) & 15]);
                stringBuffer.append(cArr[b10 & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (!(abstractC1924t instanceof AbstractC1908c)) {
            return false;
        }
        byte[] bArr = ((AbstractC1908c) abstractC1924t).f33658a;
        byte[] bArr2 = this.f33658a;
        int length = bArr2.length;
        if (bArr.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i3 = length - 1;
        for (int i10 = 0; i10 < i3; i10++) {
            if (bArr2[i10] != bArr[i10]) {
                return false;
            }
        }
        int i11 = 255 << (bArr2[0] & 255);
        return ((byte) (bArr2[i3] & i11)) == ((byte) (bArr[i3] & i11));
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        byte[] bArr = this.f33658a;
        if (bArr.length < 2) {
            return 1;
        }
        int i3 = 0;
        int i10 = bArr[0] & 255;
        int length = bArr.length;
        int i11 = length - 1;
        byte b10 = (byte) ((255 << i10) & bArr[i11]);
        if (bArr != null) {
            i3 = length;
            while (true) {
                i11--;
                if (i11 < 0) {
                    break;
                }
                i3 = (i3 * 257) ^ bArr[i11];
            }
        }
        return (i3 * 257) ^ b10;
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t q() {
        return new P(this.f33658a, false);
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t r() {
        return new j0(this.f33658a, false);
    }

    public final byte[] t() {
        byte[] bArr = this.f33658a;
        if (bArr.length == 1) {
            return r.c;
        }
        int i3 = bArr[0] & 255;
        byte[] bArrG = d.g(1, bArr.length, bArr);
        int length = bArrG.length - 1;
        bArrG[length] = (byte) (((byte) (255 << i3)) & bArrG[length]);
        return bArrG;
    }

    public String toString() {
        return getString();
    }

    public final byte[] v() {
        byte[] bArr = this.f33658a;
        if (bArr[0] == 0) {
            return d.g(1, bArr.length, bArr);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    public AbstractC1908c(byte[] bArr, boolean z10) {
        if (z10) {
            if (bArr == null) {
                throw new NullPointerException("'contents' cannot be null");
            }
            if (bArr.length < 1) {
                throw new IllegalArgumentException("'contents' cannot be empty");
            }
            int i3 = bArr[0] & 255;
            if (i3 > 0) {
                if (bArr.length < 2) {
                    throw new IllegalArgumentException("zero length data with non-zero pad bits");
                }
                if (i3 > 7) {
                    throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                }
            }
        }
        this.f33658a = bArr;
    }

    @Override // p130jd.q0
    public final AbstractC1924t d() {
        return this;
    }
}
