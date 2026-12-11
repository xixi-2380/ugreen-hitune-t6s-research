package Dd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements org.bouncycastle.crypto.d, org.bouncycastle.util.e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long[] f1115o = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1117b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1123i;
    public long j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1124l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long[] f1125m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1126n;

    public d() {
        this.f1116a = new byte[8];
        this.f1125m = new long[80];
        this.f1117b = 0;
        reset();
    }

    public static long g(long j, long j2, long j3) {
        return ((~j) & j3) ^ (j2 & j);
    }

    public static long h(long j, long j2, long j3) {
        return ((j & j3) ^ (j & j2)) ^ (j2 & j3);
    }

    public static long i(long j) {
        return ((j >>> 39) | (j << 25)) ^ (((j << 36) | (j >>> 28)) ^ ((j << 30) | (j >>> 34)));
    }

    public static long j(long j) {
        return ((j >>> 41) | (j << 23)) ^ (((j << 50) | (j >>> 14)) ^ ((j << 46) | (j >>> 18)));
    }

    @Override // org.bouncycastle.crypto.d
    public final void a(byte b10) {
        int i3 = this.f1117b;
        int i10 = i3 + 1;
        this.f1117b = i10;
        byte[] bArr = this.f1116a;
        bArr[i3] = b10;
        if (i10 == bArr.length) {
            n(0, bArr);
            this.f1117b = 0;
        }
        this.c++;
    }

    @Override // org.bouncycastle.crypto.d
    public final int e() {
        return 128;
    }

    public final void k(d dVar) {
        byte[] bArr = dVar.f1116a;
        System.arraycopy(bArr, 0, this.f1116a, 0, bArr.length);
        this.f1117b = dVar.f1117b;
        this.c = dVar.c;
        this.f1118d = dVar.f1118d;
        this.f1119e = dVar.f1119e;
        this.f1120f = dVar.f1120f;
        this.f1121g = dVar.f1121g;
        this.f1122h = dVar.f1122h;
        this.f1123i = dVar.f1123i;
        this.j = dVar.j;
        this.k = dVar.k;
        this.f1124l = dVar.f1124l;
        long[] jArr = dVar.f1125m;
        System.arraycopy(jArr, 0, this.f1125m, 0, jArr.length);
        this.f1126n = dVar.f1126n;
    }

    public final void l() {
        long j = this.c;
        if (j > 2305843009213693951L) {
            this.f1118d += j >>> 61;
            this.c = j & 2305843009213693951L;
        }
        long j2 = this.c << 3;
        long j3 = this.f1118d;
        byte b10 = -128;
        while (true) {
            a(b10);
            if (this.f1117b == 0) {
                break;
            } else {
                b10 = 0;
            }
        }
        if (this.f1126n > 14) {
            m();
        }
        long[] jArr = this.f1125m;
        jArr[14] = j3;
        jArr[15] = j2;
        m();
    }

    public final void m() {
        long[] jArr;
        long j = this.c;
        if (j > 2305843009213693951L) {
            this.f1118d += j >>> 61;
            this.c = j & 2305843009213693951L;
        }
        int i3 = 16;
        while (true) {
            jArr = this.f1125m;
            if (i3 > 79) {
                break;
            }
            long j2 = jArr[i3 - 2];
            long j3 = ((j2 >>> 6) ^ (((j2 << 45) | (j2 >>> 19)) ^ ((j2 << 3) | (j2 >>> 61)))) + jArr[i3 - 7];
            long j9 = jArr[i3 - 15];
            jArr[i3] = j3 + ((((j9 >>> 8) | (j9 << 56)) ^ ((j9 << 63) | (j9 >>> 1))) ^ (j9 >>> 7)) + jArr[i3 - 16];
            i3++;
        }
        long j10 = this.f1119e;
        long j11 = this.f1120f;
        long j12 = this.f1121g;
        long j13 = this.f1122h;
        long j14 = this.f1123i;
        long j15 = this.j;
        long j16 = this.k;
        long j17 = j10;
        long j18 = j13;
        long j19 = j11;
        long j20 = j14;
        long j21 = j12;
        long j22 = j15;
        long j23 = this.f1124l;
        int i10 = 0;
        int i11 = 0;
        while (i10 < 10) {
            long j24 = j(j20);
            long jG = g(j20, j22, j16);
            long j25 = j20;
            long j26 = j16;
            long j27 = j22;
            long[] jArr2 = f1115o;
            int i12 = i11 + 1;
            long j28 = j24 + jG + jArr2[i11] + jArr[i11] + j23;
            long j29 = j18 + j28;
            long j30 = j19;
            long j31 = j21;
            long jI = i(j17) + h(j17, j30, j31) + j28;
            long j32 = j(j29) + g(j29, j25, j27) + jArr2[i12];
            int i13 = i11 + 2;
            long j33 = j32 + jArr[i12] + j26;
            long j34 = j31 + j33;
            long j35 = j17;
            long jI2 = i(jI) + h(jI, j35, j30) + j33;
            int i14 = i11 + 3;
            long j36 = j(j34) + g(j34, j29, j25) + jArr2[i13] + jArr[i13] + j27;
            long j37 = j30 + j36;
            long jI3 = i(jI2) + h(jI2, jI, j35) + j36;
            int i15 = i11 + 4;
            long j38 = j(j37) + g(j37, j34, j29) + jArr2[i14] + jArr[i14] + j25;
            long j39 = j35 + j38;
            long jI4 = i(jI3) + h(jI3, jI2, jI) + j38;
            int i16 = i11 + 5;
            long j40 = j(j39) + g(j39, j37, j34) + jArr2[i15] + jArr[i15] + j29;
            long j41 = jI + j40;
            long jI5 = i(jI4) + h(jI4, jI3, jI2) + j40;
            int i17 = i11 + 6;
            long j42 = j(j41) + g(j41, j39, j37) + jArr2[i16] + jArr[i16] + j34;
            long j43 = jI2 + j42;
            long jI6 = i(jI5) + h(jI5, jI4, jI3) + j42;
            int i18 = i11 + 7;
            long j44 = j(j43) + g(j43, j41, j39) + jArr2[i17] + jArr[i17] + j37;
            long j45 = jI3 + j44;
            long jI7 = i(jI6) + h(jI6, jI5, jI4) + j44;
            i11 += 8;
            long j46 = j(j45) + g(j45, j43, j41) + jArr2[i18] + jArr[i18] + j39;
            long j47 = jI4 + j46;
            long jI8 = j46 + i(jI7) + h(jI7, jI6, jI5);
            i10++;
            j22 = j45;
            j21 = jI6;
            j20 = j47;
            j23 = j41;
            j19 = jI7;
            j18 = jI5;
            j16 = j43;
            j17 = jI8;
        }
        this.f1119e += j17;
        this.f1120f += j19;
        this.f1121g += j21;
        this.f1122h += j18;
        this.f1123i += j20;
        this.j += j22;
        this.k += j16;
        this.f1124l += j23;
        this.f1126n = 0;
        for (int i19 = 0; i19 < 16; i19++) {
            jArr[i19] = 0;
        }
    }

    public final void n(int i3, byte[] bArr) {
        int i10 = this.f1126n;
        int iA = org.bouncycastle.util.d.a(i3, bArr);
        this.f1125m[i10] = (((long) org.bouncycastle.util.d.a(i3 + 4, bArr)) & 4294967295L) | ((((long) iA) & 4294967295L) << 32);
        int i11 = this.f1126n + 1;
        this.f1126n = i11;
        if (i11 == 16) {
            m();
        }
    }

    @Override // org.bouncycastle.crypto.d
    public void reset() {
        this.c = 0L;
        this.f1118d = 0L;
        int i3 = 0;
        this.f1117b = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f1116a;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = 0;
            i10++;
        }
        this.f1126n = 0;
        while (true) {
            long[] jArr = this.f1125m;
            if (i3 == jArr.length) {
                return;
            }
            jArr[i3] = 0;
            i3++;
        }
    }

    @Override // org.bouncycastle.crypto.d
    public final void update(byte[] bArr, int i3, int i10) {
        while (this.f1117b != 0 && i10 > 0) {
            a(bArr[i3]);
            i3++;
            i10--;
        }
        while (true) {
            byte[] bArr2 = this.f1116a;
            if (i10 <= bArr2.length) {
                break;
            }
            n(i3, bArr);
            i3 += bArr2.length;
            i10 -= bArr2.length;
            this.c += (long) bArr2.length;
        }
        while (i10 > 0) {
            a(bArr[i3]);
            i3++;
            i10--;
        }
    }

    public d(d dVar) {
        this.f1116a = new byte[8];
        this.f1125m = new long[80];
        k(dVar);
    }
}
