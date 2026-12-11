package Id;

import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: loaded from: classes5.dex */
public final class D extends AbstractC0230b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2782b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(byte[] bArr) {
        super(true);
        if (bArr.length != 32) {
            throw new IllegalArgumentException("'buf' must have length 32");
        }
        byte[] bArr2 = new byte[32];
        this.f2782b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 32);
    }

    public final E a() {
        byte[] bArr = new byte[32];
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        byte[] bArr2 = new byte[32];
        Wd.a.j(this.f2782b, bArr2);
        I2.b bVar = new I2.b(3);
        Wd.a.l(bArr2, bVar);
        int[] iArr3 = (int[]) bVar.f2613a;
        int[] iArr4 = (int[]) bVar.f2614b;
        int[] iArr5 = (int[]) bVar.c;
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int[] iArr9 = new int[10];
        Vd.a.z(iArr3, iArr7);
        Vd.a.z(iArr4, iArr8);
        Vd.a.z(iArr5, iArr9);
        Vd.a.t(iArr7, iArr8, iArr6);
        Vd.a.B(iArr8, iArr7, iArr8);
        Vd.a.t(iArr8, iArr9, iArr8);
        Vd.a.z(iArr9, iArr9);
        Vd.a.t(iArr6, Wd.a.f5584d, iArr6);
        Vd.a.a(iArr6, iArr9, iArr6);
        Vd.a.B(iArr6, iArr8, iArr6);
        Vd.a.v(iArr6);
        int i3 = 0;
        for (int i10 = 0; i10 < 10; i10++) {
            i3 |= iArr6[i10];
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) == 0) {
            throw new IllegalStateException();
        }
        Vd.a.h(0, 0, (int[]) bVar.f2614b, iArr);
        Vd.a.h(0, 0, (int[]) bVar.c, iArr2);
        Vd.a.c(iArr2, iArr, iArr, iArr2);
        int[] iArr10 = new int[10];
        int[] iArr11 = new int[8];
        Vd.a.h(0, 0, iArr2, iArr10);
        Vd.a.v(iArr10);
        Vd.a.m(0, 0, iArr10, iArr11);
        Vd.a.m(5, 4, iArr10, iArr11);
        F0.a.O(Vd.a.f5396a, iArr11, iArr11);
        Vd.a.j(0, 0, iArr11, iArr2);
        Vd.a.j(4, 5, iArr11, iArr2);
        iArr2[9] = iArr2[9] & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
        Vd.a.t(iArr, iArr2, iArr);
        Vd.a.v(iArr);
        Vd.a.n(iArr, 0, bArr, 0);
        Vd.a.n(iArr, 5, bArr, 16);
        return new E(bArr, 0);
    }
}
