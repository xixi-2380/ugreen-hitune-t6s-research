package Qd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4328i;
    public final /* synthetic */ byte[] j;
    public final /* synthetic */ h k;

    public b(h hVar, int i3, int i10, byte[] bArr) {
        super(1);
        this.k = hVar;
        this.f4327h = i3;
        this.f4328i = i10;
        this.j = bArr;
    }

    @Override // Qd.x
    public final int h() {
        return this.f4327h;
    }

    @Override // Qd.x
    public final q l(int i3) {
        int i10 = this.f4328i;
        byte[] bArr = new byte[i10];
        byte[] bArr2 = new byte[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < this.f4327h; i12++) {
            int i13 = ((i12 ^ i3) - 1) >> 31;
            for (int i14 = 0; i14 < i10; i14++) {
                byte b10 = bArr[i14];
                byte[] bArr3 = this.j;
                bArr[i14] = (byte) (b10 ^ (bArr3[i11 + i14] & i13));
                bArr2[i14] = (byte) (bArr2[i14] ^ (bArr3[(i11 + i10) + i14] & i13));
            }
            i11 += i10 * 2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        h hVar = this.k;
        return hVar.d(hVar.h(bigInteger), hVar.h(new BigInteger(1, bArr2)));
    }
}
