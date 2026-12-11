package p130jd;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.d;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends AbstractC1924t implements InterfaceC1929y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f33665b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33666a;

    static {
        new C1907b(f0.class, 22);
        f33665b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public f0(byte[] bArr) {
        this.f33666a = bArr;
    }

    public static void s(StringBuffer stringBuffer, int i3) {
        char[] cArr = f33665b;
        stringBuffer.append(cArr[(i3 >>> 4) & 15]);
        stringBuffer.append(cArr[i3 & 15]);
    }

    @Override // p130jd.InterfaceC1929y
    public final String getString() {
        int i3;
        byte[] bArr = this.f33666a;
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer(((a.h(length) + length) * 2) + 3);
        stringBuffer.append("#1C");
        if (length < 128) {
            s(stringBuffer, length);
        } else {
            byte[] bArr2 = new byte[5];
            int i10 = length;
            int i11 = 5;
            while (true) {
                i3 = i11 - 1;
                bArr2[i3] = (byte) i10;
                i10 >>>= 8;
                if (i10 == 0) {
                    break;
                }
                i11 = i3;
            }
            int i12 = i11 - 2;
            bArr2[i12] = (byte) (128 | (5 - i3));
            while (true) {
                int i13 = i12 + 1;
                s(stringBuffer, bArr2[i12]);
                if (i13 >= 5) {
                    break;
                }
                i12 = i13;
            }
        }
        for (byte b10 : bArr) {
            s(stringBuffer, b10);
        }
        return stringBuffer.toString();
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof f0) {
            return Arrays.equals(this.f33666a, ((f0) abstractC1924t).f33666a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33666a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(28, this.f33666a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33666a.length, z10);
    }

    public final String toString() {
        return getString();
    }
}
