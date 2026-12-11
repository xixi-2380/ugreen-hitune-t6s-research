package Qd;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4330i;
    public final /* synthetic */ long[] j;
    public final /* synthetic */ int[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f4331l;

    public e(f fVar, int i3, int i10, long[] jArr, int[] iArr) {
        super(1);
        this.f4331l = fVar;
        this.f4329h = i3;
        this.f4330i = i10;
        this.j = jArr;
        this.k = iArr;
    }

    @Override // Qd.x
    public final int h() {
        return this.f4329h;
    }

    @Override // Qd.x
    public final q l(int i3) {
        int i10 = this.f4330i;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < this.f4329h; i12++) {
            long j = ((i12 ^ i3) - 1) >> 31;
            for (int i13 = 0; i13 < i10; i13++) {
                long j2 = jArr[i13];
                long[] jArr3 = this.j;
                jArr[i13] = j2 ^ (jArr3[i11 + i13] & j);
                jArr2[i13] = jArr2[i13] ^ (jArr3[(i11 + i10) + i13] & j);
            }
            i11 += i10 * 2;
        }
        f fVar = this.f4331l;
        int i14 = fVar.f4332g;
        s sVar = new s(jArr);
        int[] iArr = this.k;
        return new o(fVar, new k(i14, iArr, sVar), new k(fVar.f4332g, iArr, new s(jArr2)), 0);
    }
}
