package kotlin.reflect.jvm.internal.impl.protobuf;

import com.jieli.lib.gif.GifError;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2000f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f34520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34521b;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OutputStream f34522d;

    public C2000f(OutputStream outputStream, byte[] bArr) {
        this.f34522d = outputStream;
        this.f34520a = bArr;
        this.f34521b = bArr.length;
    }

    public static int a(int i3, int i10) {
        return c(i10) + g(i3);
    }

    public static int b(int i3, int i10) {
        return c(i10) + g(i3);
    }

    public static int c(int i3) {
        if (i3 >= 0) {
            return e(i3);
        }
        return 10;
    }

    public static int d(int i3, y yVar) {
        int iG = g(i3);
        int serializedSize = yVar.getSerializedSize();
        return e(serializedSize) + serializedSize + iG;
    }

    public static int e(int i3) {
        if ((i3 & GifError.ERR_UNKNOWN_MODE) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int f(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int g(int i3) {
        return e(i3 << 3);
    }

    public static C2000f i(OutputStream outputStream, int i3) {
        return new C2000f(outputStream, new byte[i3]);
    }

    public final void h() throws IOException {
        if (this.f34522d != null) {
            j();
        }
    }

    public final void j() throws IOException {
        OutputStream outputStream = this.f34522d;
        if (outputStream == null) {
            throw new IOException() { // from class: kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream$OutOfSpaceException
            };
        }
        outputStream.write(this.f34520a, 0, this.c);
        this.c = 0;
    }

    public final void k(int i3, int i10) throws IOException {
        v(i3, 0);
        m(i10);
    }

    public final void l(int i3, int i10) throws IOException {
        v(i3, 0);
        m(i10);
    }

    public final void m(int i3) throws IOException {
        if (i3 >= 0) {
            t(i3);
        } else {
            u(i3);
        }
    }

    public final void n(int i3, y yVar) throws IOException {
        v(i3, 2);
        t(yVar.getSerializedSize());
        yVar.writeTo(this);
    }

    public final void o(int i3) throws IOException {
        byte b10 = (byte) i3;
        if (this.c == this.f34521b) {
            j();
        }
        int i10 = this.c;
        this.c = i10 + 1;
        this.f34520a[i10] = b10;
    }

    public final void p(AbstractC1998d abstractC1998d) throws IOException {
        int size = abstractC1998d.size();
        int i3 = this.c;
        int i10 = this.f34521b;
        int i11 = i10 - i3;
        byte[] bArr = this.f34520a;
        if (i11 >= size) {
            abstractC1998d.d(bArr, 0, i3, size);
            this.c += size;
            return;
        }
        abstractC1998d.d(bArr, 0, i3, i11);
        int i12 = size - i11;
        this.c = i10;
        j();
        if (i12 <= i10) {
            abstractC1998d.d(bArr, i11, 0, i12);
            this.c = i12;
        } else {
            if (i11 < 0) {
                throw new IndexOutOfBoundsException(D0.c.i(30, i11, "Source offset < 0: "));
            }
            if (i12 < 0) {
                throw new IndexOutOfBoundsException(D0.c.i(23, i12, "Length < 0: "));
            }
            int i13 = i11 + i12;
            if (i13 > abstractC1998d.size()) {
                throw new IndexOutOfBoundsException(D0.c.i(39, i13, "Source end offset exceeded: "));
            }
            if (i12 > 0) {
                abstractC1998d.q(this.f34522d, i11, i12);
            }
        }
    }

    public final void q(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i3 = this.c;
        int i10 = this.f34521b;
        int i11 = i10 - i3;
        byte[] bArr2 = this.f34520a;
        if (i11 >= length) {
            System.arraycopy(bArr, 0, bArr2, i3, length);
            this.c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i3, i11);
        int i12 = length - i11;
        this.c = i10;
        j();
        if (i12 > i10) {
            this.f34522d.write(bArr, i11, i12);
        } else {
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            this.c = i12;
        }
    }

    public final void r(int i3) throws IOException {
        o(i3 & 255);
        o((i3 >> 8) & 255);
        o((i3 >> 16) & 255);
        o((i3 >> 24) & 255);
    }

    public final void s(long j) throws IOException {
        o(((int) j) & 255);
        o(((int) (j >> 8)) & 255);
        o(((int) (j >> 16)) & 255);
        o(((int) (j >> 24)) & 255);
        o(((int) (j >> 32)) & 255);
        o(((int) (j >> 40)) & 255);
        o(((int) (j >> 48)) & 255);
        o(((int) (j >> 56)) & 255);
    }

    public final void t(int i3) throws IOException {
        while ((i3 & GifError.ERR_UNKNOWN_MODE) != 0) {
            o((i3 & 127) | 128);
            i3 >>>= 7;
        }
        o(i3);
    }

    public final void u(long j) throws IOException {
        while (((-128) & j) != 0) {
            o((((int) j) & 127) | 128);
            j >>>= 7;
        }
        o((int) j);
    }

    public final void v(int i3, int i10) throws IOException {
        t((i3 << 3) | i10);
    }
}
