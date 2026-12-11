package Td;

/* JADX INFO: loaded from: classes5.dex */
public final class Y extends Qd.x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4966i;
    public final /* synthetic */ long[] j;
    public final /* synthetic */ Qd.c k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Qd.c cVar, int i3, long[] jArr, int i10) {
        super(1);
        this.f4965h = i10;
        this.k = cVar;
        this.f4966i = i3;
        this.j = jArr;
    }

    @Override // Qd.x
    public final int h() {
        switch (this.f4965h) {
            case 0:
                break;
        }
        return this.f4966i;
    }

    @Override // Qd.x
    public final Qd.q l(int i3) {
        switch (this.f4965h) {
            case 0:
                long[] jArr = new long[9];
                long[] jArr2 = new long[9];
                int i10 = 0;
                for (int i11 = 0; i11 < this.f4966i; i11++) {
                    long j = ((i11 ^ i3) - 1) >> 31;
                    for (int i12 = 0; i12 < 9; i12++) {
                        long j2 = jArr[i12];
                        long[] jArr3 = this.j;
                        jArr[i12] = j2 ^ (jArr3[i10 + i12] & j);
                        jArr2[i12] = jArr2[i12] ^ (jArr3[(i10 + 9) + i12] & j);
                    }
                    i10 += 18;
                }
                return new Qd.o((Z) this.k, new X(jArr), new X(jArr2), Z.f4967h, 17);
            default:
                long[] jArr4 = new long[9];
                long[] jArr5 = new long[9];
                int i13 = 0;
                for (int i14 = 0; i14 < this.f4966i; i14++) {
                    long j3 = ((i14 ^ i3) - 1) >> 31;
                    for (int i15 = 0; i15 < 9; i15++) {
                        long j9 = jArr4[i15];
                        long[] jArr6 = this.j;
                        jArr4[i15] = j9 ^ (jArr6[i13 + i15] & j3);
                        jArr5[i15] = jArr5[i15] ^ (jArr6[(i13 + 9) + i15] & j3);
                    }
                    i13 += 18;
                }
                return new Qd.o((a0) this.k, new X(jArr4), new X(jArr5), a0.f4972h, 18);
        }
    }
}
