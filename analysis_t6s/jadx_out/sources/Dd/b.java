package Dd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements org.bouncycastle.crypto.d, org.bouncycastle.util.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1108b;
    public long c;

    public b() {
        this.f1107a = new byte[4];
        this.f1108b = 0;
    }

    @Override // org.bouncycastle.crypto.d
    public final void a(byte b10) {
        int i3 = this.f1108b;
        int i10 = i3 + 1;
        this.f1108b = i10;
        byte[] bArr = this.f1107a;
        bArr[i3] = b10;
        if (i10 == bArr.length) {
            k(0, bArr);
            this.f1108b = 0;
        }
        this.c++;
    }

    @Override // org.bouncycastle.crypto.d
    public final int e() {
        return 64;
    }

    public final void g(b bVar) {
        byte[] bArr = bVar.f1107a;
        System.arraycopy(bArr, 0, this.f1107a, 0, bArr.length);
        this.f1108b = bVar.f1108b;
        this.c = bVar.c;
    }

    public final void h() {
        long j = this.c << 3;
        byte b10 = -128;
        while (true) {
            a(b10);
            if (this.f1108b == 0) {
                j(j);
                i();
                return;
            }
            b10 = 0;
        }
    }

    public abstract void i();

    public abstract void j(long j);

    public abstract void k(int i3, byte[] bArr);

    @Override // org.bouncycastle.crypto.d
    public void reset() {
        this.c = 0L;
        this.f1108b = 0;
        int i3 = 0;
        while (true) {
            byte[] bArr = this.f1107a;
            if (i3 >= bArr.length) {
                return;
            }
            bArr[i3] = 0;
            i3++;
        }
    }

    @Override // org.bouncycastle.crypto.d
    public final void update(byte[] bArr, int i3, int i10) {
        int i11 = 0;
        int iMax = Math.max(0, i10);
        int i12 = this.f1108b;
        byte[] bArr2 = this.f1107a;
        if (i12 != 0) {
            int i13 = 0;
            while (true) {
                if (i13 >= iMax) {
                    i11 = i13;
                    break;
                }
                int i14 = this.f1108b;
                int i15 = i14 + 1;
                this.f1108b = i15;
                int i16 = i13 + 1;
                bArr2[i14] = bArr[i13 + i3];
                if (i15 == 4) {
                    k(0, bArr2);
                    this.f1108b = 0;
                    i11 = i16;
                    break;
                }
                i13 = i16;
            }
        }
        int i17 = ((iMax - i11) & (-4)) + i11;
        while (i11 < i17) {
            k(i3 + i11, bArr);
            i11 += 4;
        }
        while (i11 < iMax) {
            int i18 = this.f1108b;
            this.f1108b = i18 + 1;
            bArr2[i18] = bArr[i11 + i3];
            i11++;
        }
        this.c += (long) iMax;
    }

    public b(b bVar) {
        this.f1107a = new byte[4];
        g(bVar);
    }
}
