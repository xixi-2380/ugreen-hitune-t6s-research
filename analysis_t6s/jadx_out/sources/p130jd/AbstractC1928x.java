package p130jd;

import java.io.IOException;
import java.util.Iterator;
import okhttp3.internal.CommonHttpUrl;
import org.bouncycastle.util.a;

/* JADX INFO: renamed from: jd.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1928x extends AbstractC1924t implements Iterable {
    public static final C1907b c = new C1907b(AbstractC1928x.class, 18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1912g[] f33710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33711b;

    public AbstractC1928x() {
        this.f33710a = C1913h.f33668d;
        this.f33711b = true;
    }

    public static byte[] s(InterfaceC1912g interfaceC1912g) {
        try {
            return interfaceC1912g.e().g();
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static AbstractC1928x t(Object obj) {
        if (obj == null || (obj instanceof AbstractC1928x)) {
            return (AbstractC1928x) obj;
        }
        if (obj instanceof InterfaceC1912g) {
            AbstractC1924t abstractC1924tE = ((InterfaceC1912g) obj).e();
            if (abstractC1924tE instanceof AbstractC1928x) {
                return (AbstractC1928x) abstractC1924tE;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC1928x) c.Y0((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    public static boolean u(byte[] bArr, byte[] bArr2) {
        int i3 = bArr[0] & (-33);
        int i10 = bArr2[0] & (-33);
        if (i3 != i10) {
            return i3 < i10;
        }
        int iMin = Math.min(bArr.length, bArr2.length) - 1;
        for (int i11 = 1; i11 < iMin; i11++) {
            byte b10 = bArr[i11];
            byte b11 = bArr2[i11];
            if (b10 != b11) {
                return (b10 & 255) < (b11 & 255);
            }
        }
        return (bArr[iMin] & 255) <= (bArr2[iMin] & 255);
    }

    public static void v(InterfaceC1912g[] interfaceC1912gArr) {
        int i3;
        int length = interfaceC1912gArr.length;
        if (length < 2) {
            return;
        }
        InterfaceC1912g interfaceC1912g = interfaceC1912gArr[0];
        InterfaceC1912g interfaceC1912g2 = interfaceC1912gArr[1];
        byte[] bArrS = s(interfaceC1912g);
        byte[] bArrS2 = s(interfaceC1912g2);
        if (u(bArrS2, bArrS)) {
            interfaceC1912g2 = interfaceC1912g;
            interfaceC1912g = interfaceC1912g2;
            bArrS2 = bArrS;
            bArrS = bArrS2;
        }
        for (int i10 = 2; i10 < length; i10++) {
            InterfaceC1912g interfaceC1912g3 = interfaceC1912gArr[i10];
            byte[] bArrS3 = s(interfaceC1912g3);
            if (u(bArrS2, bArrS3)) {
                interfaceC1912gArr[i10 - 2] = interfaceC1912g;
                interfaceC1912g = interfaceC1912g2;
                bArrS = bArrS2;
                interfaceC1912g2 = interfaceC1912g3;
                bArrS2 = bArrS3;
            } else if (u(bArrS, bArrS3)) {
                interfaceC1912gArr[i10 - 2] = interfaceC1912g;
                interfaceC1912g = interfaceC1912g3;
                bArrS = bArrS3;
            } else {
                int i11 = i10 - 1;
                while (true) {
                    i3 = i11 - 1;
                    if (i3 <= 0) {
                        break;
                    }
                    InterfaceC1912g interfaceC1912g4 = interfaceC1912gArr[i11 - 2];
                    if (u(s(interfaceC1912g4), bArrS3)) {
                        break;
                    }
                    interfaceC1912gArr[i3] = interfaceC1912g4;
                    i11 = i3;
                }
                interfaceC1912gArr[i3] = interfaceC1912g3;
            }
        }
        interfaceC1912gArr[length - 2] = interfaceC1912g;
        interfaceC1912gArr[length - 1] = interfaceC1912g2;
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof AbstractC1928x) {
            AbstractC1928x abstractC1928x = (AbstractC1928x) abstractC1924t;
            int length = this.f33710a.length;
            if (abstractC1928x.f33710a.length == length) {
                c0 c0Var = (c0) q();
                c0 c0Var2 = (c0) abstractC1928x.q();
                for (int i3 = 0; i3 < length; i3++) {
                    AbstractC1924t abstractC1924tE = c0Var.f33710a[i3].e();
                    AbstractC1924t abstractC1924tE2 = c0Var2.f33710a[i3].e();
                    if (abstractC1924tE == abstractC1924tE2 || abstractC1924tE.h(abstractC1924tE2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        InterfaceC1912g[] interfaceC1912gArr = this.f33710a;
        int length = interfaceC1912gArr.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode += interfaceC1912gArr[length].e().hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a(C1913h.b(this.f33710a));
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return true;
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t q() {
        boolean z10 = this.f33711b;
        InterfaceC1912g[] interfaceC1912gArr = this.f33710a;
        if (!z10) {
            interfaceC1912gArr = (InterfaceC1912g[]) interfaceC1912gArr.clone();
            v(interfaceC1912gArr);
        }
        c0 c0Var = new c0(0, true, interfaceC1912gArr);
        c0Var.f33660e = -1;
        return c0Var;
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t r() {
        return new c0(1, this.f33711b, this.f33710a);
    }

    public final String toString() {
        InterfaceC1912g[] interfaceC1912gArr = this.f33710a;
        int length = interfaceC1912gArr.length;
        if (length == 0) {
            return CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i3 = 0;
        while (true) {
            stringBuffer.append(interfaceC1912gArr[i3]);
            i3++;
            if (i3 >= length) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public AbstractC1928x(C1913h c1913h, boolean z10) {
        InterfaceC1912g[] interfaceC1912gArrD;
        int i3;
        if (c1913h == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        if (!z10 || (i3 = c1913h.f33670b) < 2) {
            interfaceC1912gArrD = c1913h.d();
        } else {
            if (i3 == 0) {
                interfaceC1912gArrD = C1913h.f33668d;
            } else {
                InterfaceC1912g[] interfaceC1912gArr = new InterfaceC1912g[i3];
                System.arraycopy(c1913h.f33669a, 0, interfaceC1912gArr, 0, i3);
                interfaceC1912gArrD = interfaceC1912gArr;
            }
            v(interfaceC1912gArrD);
        }
        this.f33710a = interfaceC1912gArrD;
        this.f33711b = z10 || interfaceC1912gArrD.length < 2;
    }

    public AbstractC1928x(b0 b0Var) {
        this.f33710a = new InterfaceC1912g[]{b0Var};
        this.f33711b = true;
    }

    public AbstractC1928x(boolean z10, InterfaceC1912g[] interfaceC1912gArr) {
        this.f33710a = interfaceC1912gArr;
        this.f33711b = z10 || interfaceC1912gArr.length < 2;
    }

    public AbstractC1928x(InterfaceC1912g[] interfaceC1912gArr) {
        for (InterfaceC1912g interfaceC1912g : interfaceC1912gArr) {
            if (interfaceC1912g == null) {
                throw new NullPointerException("'elements' cannot be null, or contain null");
            }
        }
        InterfaceC1912g[] interfaceC1912gArrB = C1913h.b(interfaceC1912gArr);
        if (interfaceC1912gArrB.length >= 2) {
            v(interfaceC1912gArrB);
        }
        this.f33710a = interfaceC1912gArrB;
        this.f33711b = true;
    }
}
