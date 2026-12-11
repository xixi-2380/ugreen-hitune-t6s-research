package Id;

/* JADX INFO: loaded from: classes5.dex */
public final class F extends AbstractC0230b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2784b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(byte[] bArr) {
        super(true);
        if (bArr.length != 56) {
            throw new IllegalArgumentException("'buf' must have length 56");
        }
        byte[] bArr2 = new byte[56];
        this.f2784b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 56);
    }

    public final G a() {
        byte[] bArr = new byte[56];
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        byte[] bArr2 = new byte[57];
        Wd.a.k(this.f2784b, bArr2);
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(8);
        Wd.a.m(bArr2, cVar);
        int[] iArr3 = (int[]) cVar.f29910b;
        int[] iArr4 = (int[]) cVar.c;
        int[] iArr5 = (int[]) cVar.f29911d;
        int[] iArr6 = new int[16];
        int[] iArr7 = new int[16];
        int[] iArr8 = new int[16];
        int[] iArr9 = new int[16];
        Vd.a.A(iArr3, iArr7);
        Vd.a.A(iArr4, iArr8);
        Vd.a.A(iArr5, iArr9);
        Vd.a.u(iArr7, iArr8, iArr6);
        Vd.a.b(iArr7, iArr8, iArr7);
        Vd.a.u(iArr7, iArr9, iArr7);
        Vd.a.A(iArr9, iArr9);
        Vd.a.s(iArr6, iArr6);
        Vd.a.C(iArr6, iArr9, iArr6);
        Vd.a.b(iArr6, iArr7, iArr6);
        Vd.a.y(1, iArr6);
        Vd.a.y(-1, iArr6);
        int i3 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            i3 |= iArr6[i10];
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) == 0) {
            throw new IllegalStateException();
        }
        Vd.a.i(0, 0, (int[]) cVar.f29910b, iArr);
        Vd.a.i(0, 0, (int[]) cVar.c, iArr2);
        Vd.a.r(iArr, iArr);
        Vd.a.u(iArr, iArr2, iArr);
        Vd.a.A(iArr, iArr);
        Vd.a.y(1, iArr);
        Vd.a.y(-1, iArr);
        Vd.a.l(iArr, bArr);
        return new G(bArr, 0);
    }
}
