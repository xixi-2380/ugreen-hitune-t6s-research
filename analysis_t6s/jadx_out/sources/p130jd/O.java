package p130jd;

import java.io.IOException;
import java.util.Arrays;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class O extends AbstractC1924t implements InterfaceC1929y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f33641a;

    static {
        new C1907b(O.class, 0);
    }

    public O(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        int length = bArr.length;
        if ((length & 1) != 0) {
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        int i3 = length / 2;
        char[] cArr = new char[i3];
        for (int i10 = 0; i10 != i3; i10++) {
            int i11 = i10 * 2;
            cArr[i10] = (char) ((bArr[i11 + 1] & 255) | (bArr[i11] << 8));
        }
        this.f33641a = cArr;
    }

    @Override // p130jd.InterfaceC1929y
    public final String getString() {
        return new String(this.f33641a);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof O) {
            return Arrays.equals(this.f33641a, ((O) abstractC1924t).f33641a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        char[] cArr = this.f33641a;
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i3 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i3;
            }
            i3 = (i3 * 257) ^ cArr[length];
        }
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        char[] cArr = this.f33641a;
        int length = cArr.length;
        aVar.s(30, z10);
        aVar.n(length * 2);
        byte[] bArr = new byte[8];
        int i3 = length & (-4);
        int i10 = 0;
        while (i10 < i3) {
            char c = cArr[i10];
            char c10 = cArr[i10 + 1];
            char c11 = cArr[i10 + 2];
            char c12 = cArr[i10 + 3];
            i10 += 4;
            bArr[0] = (byte) (c >> '\b');
            bArr[1] = (byte) c;
            bArr[2] = (byte) (c10 >> '\b');
            bArr[3] = (byte) c10;
            bArr[4] = (byte) (c11 >> '\b');
            bArr[5] = (byte) c11;
            bArr[6] = (byte) (c12 >> '\b');
            bArr[7] = (byte) c12;
            aVar.m(bArr, 0, 8);
        }
        if (i10 < length) {
            int i11 = 0;
            do {
                char c13 = cArr[i10];
                i10++;
                int i12 = i11 + 1;
                bArr[i11] = (byte) (c13 >> '\b');
                i11 += 2;
                bArr[i12] = (byte) c13;
            } while (i10 < length);
            aVar.m(bArr, 0, i11);
        }
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33641a.length * 2, z10);
    }

    public final String toString() {
        return getString();
    }

    public O(char[] cArr) {
        this.f33641a = cArr;
    }
}
