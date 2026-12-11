package Vd;

import D0.c;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f5396a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f5397b = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    public static void A(int[] iArr, int[] iArr2) {
        int i3 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int i17 = iArr[8];
        int i18 = iArr[9];
        int i19 = iArr[10];
        int i20 = iArr[11];
        int i21 = iArr[12];
        int i22 = iArr[13];
        int i23 = iArr[14];
        int i24 = iArr[15];
        int i25 = i3 * 2;
        int i26 = i10 * 2;
        int i27 = i13 * 2;
        int i28 = i14 * 2;
        int i29 = i15 * 2;
        int i30 = i17 * 2;
        int i31 = i19 * 2;
        int i32 = i20 * 2;
        int i33 = i21 * 2;
        int i34 = i3 + i17;
        int i35 = i10 + i18;
        int i36 = i11 + i19;
        int i37 = i12 + i20;
        int i38 = i13 + i21;
        int i39 = i14 + i22;
        int i40 = i15 + i23;
        int i41 = i34 * 2;
        int i42 = i35 * 2;
        int i43 = i36 * 2;
        int i44 = i37 * 2;
        long j = i3;
        long j2 = j * j;
        long j3 = i16;
        long j9 = i26;
        long j10 = j3 * j9;
        long j11 = i15;
        long j12 = i11 * 2;
        long j13 = (j11 * j12) + j10;
        long j14 = i14;
        long j15 = i12 * 2;
        long j16 = (j14 * j15) + j13;
        long j17 = i13;
        long j18 = i17;
        long j19 = j18 * j18;
        long j20 = i24;
        long j21 = i18 * 2;
        long j22 = i23;
        long j23 = i31;
        long j24 = (j22 * j23) + (j20 * j21);
        long j25 = i22;
        long j26 = i32;
        long j27 = i21;
        long j28 = j27 * j27;
        long j29 = i34;
        long j30 = j29 * j29;
        long j31 = i16 + i24;
        long j32 = ((long) i42) & 4294967295L;
        long j33 = j31 * j32;
        long j34 = i40;
        long j35 = ((long) i43) & 4294967295L;
        long j36 = (j34 * j35) + j33;
        long j37 = i39;
        long j38 = ((long) i44) & 4294967295L;
        long j39 = (j37 * j38) + j36;
        long j40 = i38;
        long j41 = (j40 * j40) + j39;
        long j42 = ((j2 + j19) + j41) - ((j17 * j17) + j16);
        int i45 = ((int) j42) & 268435455;
        long j43 = j42 >>> 28;
        long j44 = (((j28 + ((j25 * j26) + j24)) + j30) - j2) + j41;
        int i46 = ((int) j44) & 268435455;
        long j45 = j44 >>> 28;
        long j46 = i10;
        long j47 = i25;
        long j48 = j46 * j47;
        long j49 = i27;
        long j50 = j14 * j49;
        long j51 = i18;
        long j52 = i30;
        long j53 = j51 * j52;
        long j54 = i33;
        long j55 = j25 * j54;
        long j56 = i35;
        long j57 = ((long) i41) & 4294967295L;
        long j58 = j56 * j57;
        long j59 = (j34 * j38) + (j31 * j35);
        long j60 = ((long) (i38 * 2)) & 4294967295L;
        long j61 = (j37 * j60) + j59;
        long j62 = (((j48 + j53) + j61) - (j50 + ((j11 * j15) + (j3 * j12)))) + j43;
        int i47 = ((int) j62) & 268435455;
        long j63 = j62 >>> 28;
        long j64 = (((j55 + ((j22 * j26) + (j20 * j23))) + j58) - j48) + j61 + j45;
        int i48 = ((int) j64) & 268435455;
        long j65 = j64 >>> 28;
        long j66 = i11;
        long j67 = (j46 * j46) + (j66 * j47);
        long j68 = (j11 * j49) + (j3 * j15);
        long j69 = i19;
        long j70 = (j51 * j51) + (j69 * j52);
        long j71 = (j22 * j54) + (j20 * j26);
        long j72 = i36;
        long j73 = (j56 * j56) + (j72 * j57);
        long j74 = (j37 * j37) + (j34 * j60) + (j31 * j38);
        long j75 = (((j67 + j70) + j74) - ((j14 * j14) + j68)) + j63;
        int i49 = ((int) j75) & 268435455;
        long j76 = j75 >>> 28;
        long j77 = ((((j25 * j25) + j71) + j73) - j67) + j74 + j65;
        int i50 = ((int) j77) & 268435455;
        long j78 = j77 >>> 28;
        long j79 = i12;
        long j80 = (j66 * j9) + (j79 * j47);
        long j81 = j3 * j49;
        long j82 = i28;
        long j83 = (j11 * j82) + j81;
        long j84 = i20;
        long j85 = (j69 * j21) + (j84 * j52);
        long j86 = j20 * j54;
        long j87 = i22 * 2;
        long j88 = (j22 * j87) + j86;
        long j89 = i37;
        long j90 = (j72 * j32) + (j89 * j57);
        long j91 = j60 * j31;
        long j92 = ((long) (i39 * 2)) & 4294967295L;
        long j93 = (j34 * j92) + j91;
        long j94 = (((j80 + j85) + j93) - j83) + j76;
        int i51 = ((int) j94) & 268435455;
        long j95 = j94 >>> 28;
        long j96 = ((j88 + j90) - j80) + j93 + j78;
        int i52 = ((int) j96) & 268435455;
        long j97 = j96 >>> 28;
        long j98 = (j66 * j66) + (j79 * j9) + (j17 * j47);
        long j99 = (j22 * j22) + (j87 * j20);
        long j100 = (j72 * j72) + (j89 * j32) + (j40 * j57);
        long j101 = (j34 * j34) + (j31 * j92);
        long j102 = (((j98 + ((j69 * j69) + ((j84 * j21) + (j27 * j52)))) + j101) - ((j11 * j11) + (j3 * j82))) + j95;
        int i53 = ((int) j102) & 268435455;
        long j103 = j102 >>> 28;
        long j104 = ((j99 + j100) - j98) + j101 + j97;
        int i54 = ((int) j104) & 268435455;
        long j105 = j104 >>> 28;
        long j106 = (j79 * j12) + (j17 * j9) + (j14 * j47);
        long j107 = (j84 * j23) + (j27 * j21) + (j25 * j52);
        long j108 = (j89 * j35) + (j40 * j32) + (j37 * j57);
        long j109 = (((long) (i40 * 2)) & 4294967295L) * j31;
        long j110 = (((j106 + j107) + j109) - (((long) i29) * j3)) + j103;
        int i55 = ((int) j110) & 268435455;
        long j111 = j110 >>> 28;
        long j112 = (((((long) (i23 * 2)) * j20) + j108) - j106) + j109 + j105;
        int i56 = ((int) j112) & 268435455;
        long j113 = j112 >>> 28;
        long j114 = (j79 * j79) + (j17 * j12) + (j14 * j9) + (j11 * j47);
        long j115 = (j89 * j89) + (j40 * j35) + (j37 * j32) + (j34 * j57);
        long j116 = j31 * j31;
        long j117 = (((j114 + ((j84 * j84) + ((j27 * j23) + ((j25 * j21) + (j22 * j52))))) + j116) - (j3 * j3)) + j111;
        int i57 = ((int) j117) & 268435455;
        long j118 = j117 >>> 28;
        long j119 = (((j20 * j20) + j115) - j114) + j116 + j113;
        long j120 = (j15 * j17) + (j14 * j12) + (j11 * j9) + (j3 * j47);
        long j121 = j25 * j23;
        long j122 = (j27 * j26) + j121 + (j22 * j21) + (j20 * j52);
        long j123 = j122 + j120 + j118;
        int i58 = ((int) j123) & 268435455;
        long j124 = (((j40 * j38) + ((j37 * j35) + ((j34 * j32) + (j31 * j57)))) - j120) + (j119 >>> 28);
        long j125 = j124 >>> 28;
        long j126 = (j123 >>> 28) + j125 + ((long) i46);
        long j127 = j125 + ((long) i45);
        iArr2[0] = ((int) j127) & 268435455;
        iArr2[1] = i47 + ((int) (j127 >>> 28));
        iArr2[2] = i49;
        iArr2[3] = i51;
        iArr2[4] = i53;
        iArr2[5] = i55;
        iArr2[6] = i57;
        iArr2[7] = i58;
        iArr2[8] = ((int) j126) & 268435455;
        iArr2[9] = i48 + ((int) (j126 >>> 28));
        iArr2[10] = i50;
        iArr2[11] = i52;
        iArr2[12] = i54;
        iArr2[13] = i56;
        iArr2[14] = ((int) j119) & 268435455;
        iArr2[15] = ((int) j124) & 268435455;
    }

    public static void B(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i3 = 0; i3 < 10; i3++) {
            iArr3[i3] = iArr[i3] - iArr2[i3];
        }
    }

    public static void C(int[] iArr, int[] iArr2, int[] iArr3) {
        int i3 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int i17 = iArr[8];
        int i18 = iArr[9];
        int i19 = iArr[10];
        int i20 = iArr[11];
        int i21 = iArr[12];
        int i22 = iArr[13];
        int i23 = iArr[14];
        int i24 = iArr[15];
        int i25 = iArr2[0];
        int i26 = iArr2[1];
        int i27 = iArr2[2];
        int i28 = iArr2[3];
        int i29 = iArr2[4];
        int i30 = iArr2[5];
        int i31 = iArr2[6];
        int i32 = iArr2[7];
        int i33 = iArr2[8];
        int i34 = iArr2[9];
        int i35 = iArr2[10];
        int i36 = iArr2[11];
        int i37 = iArr2[12];
        int i38 = iArr2[13];
        int i39 = (i10 + 536870910) - i26;
        int i40 = (i14 + 536870910) - i30;
        int i41 = (i18 + 536870910) - i34;
        int i42 = (i22 + 536870910) - i38;
        int i43 = ((i11 + 536870910) - i27) + (i39 >>> 28);
        int i44 = ((i15 + 536870910) - i31) + (i40 >>> 28);
        int i45 = ((i19 + 536870910) - i35) + (i41 >>> 28);
        int i46 = ((i23 + 536870910) - iArr2[14]) + (i42 >>> 28);
        int i47 = ((i12 + 536870910) - i28) + (i43 >>> 28);
        int i48 = ((i16 + 536870910) - i32) + (i44 >>> 28);
        int i49 = ((i20 + 536870910) - i36) + (i45 >>> 28);
        int i50 = ((i24 + 536870910) - iArr2[15]) + (i46 >>> 28);
        int i51 = i50 >>> 28;
        int i52 = ((i3 + 536870910) - i25) + i51;
        int i53 = ((i13 + 536870910) - i29) + (i47 >>> 28);
        int i54 = ((i17 + 536870908) - i33) + i51 + (i48 >>> 28);
        int i55 = ((i21 + 536870910) - i37) + (i49 >>> 28);
        iArr3[0] = i52 & 268435455;
        iArr3[1] = (i39 & 268435455) + (i52 >>> 28);
        iArr3[2] = i43 & 268435455;
        iArr3[3] = i47 & 268435455;
        iArr3[4] = i53 & 268435455;
        iArr3[5] = (i40 & 268435455) + (i53 >>> 28);
        iArr3[6] = i44 & 268435455;
        iArr3[7] = i48 & 268435455;
        iArr3[8] = i54 & 268435455;
        iArr3[9] = (i41 & 268435455) + (i54 >>> 28);
        iArr3[10] = i45 & 268435455;
        iArr3[11] = i49 & 268435455;
        iArr3[12] = i55 & 268435455;
        iArr3[13] = (i42 & 268435455) + (i55 >>> 28);
        iArr3[14] = i46 & 268435455;
        iArr3[15] = i50 & 268435455;
    }

    public static void D(int[] iArr) {
        for (int i3 = 0; i3 < 10; i3++) {
            iArr[i3] = 0;
        }
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i3 = 0; i3 < 10; i3++) {
            iArr3[i3] = iArr[i3] + iArr2[i3];
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i3 = 0; i3 < 16; i3++) {
            iArr3[i3] = iArr[i3] + iArr2[i3];
        }
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        for (int i3 = 0; i3 < 10; i3++) {
            int i10 = iArr[i3];
            int i11 = iArr2[i3];
            iArr3[i3] = i10 + i11;
            iArr4[i3] = i10 - i11;
        }
    }

    public static void d(int[] iArr) {
        int i3 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int i17 = iArr[8];
        int i18 = i11 + (i10 >> 26);
        int i19 = i13 + (i12 >> 26);
        int i20 = i16 + (i15 >> 26);
        int i21 = iArr[9] + (i17 >> 26);
        int i22 = (i12 & 67108863) + (i18 >> 25);
        int i23 = i14 + (i19 >> 25);
        int i24 = (i17 & 67108863) + (i20 >> 25);
        int i25 = ((i21 >> 25) * 38) + i3;
        int i26 = (i10 & 67108863) + (i25 >> 26);
        int i27 = (i15 & 67108863) + (i23 >> 26);
        iArr[0] = i25 & 67108863;
        iArr[1] = i26 & 67108863;
        iArr[2] = (i18 & 33554431) + (i26 >> 26);
        iArr[3] = i22 & 67108863;
        iArr[4] = (i19 & 33554431) + (i22 >> 26);
        iArr[5] = i23 & 67108863;
        iArr[6] = i27 & 67108863;
        iArr[7] = (i20 & 33554431) + (i27 >> 26);
        iArr[8] = i24 & 67108863;
        iArr[9] = (i21 & 33554431) + (i24 >> 26);
    }

    public static void e(int[] iArr) {
        int i3 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int i17 = iArr[8];
        int i18 = iArr[9];
        int i19 = iArr[10];
        int i20 = iArr[11];
        int i21 = iArr[12];
        int i22 = iArr[13];
        int i23 = i10 + (i3 >>> 28);
        int i24 = i14 + (i13 >>> 28);
        int i25 = i18 + (i17 >>> 28);
        int i26 = i22 + (i21 >>> 28);
        int i27 = i11 + (i23 >>> 28);
        int i28 = i15 + (i24 >>> 28);
        int i29 = i19 + (i25 >>> 28);
        int i30 = iArr[14] + (i26 >>> 28);
        int i31 = i12 + (i27 >>> 28);
        int i32 = i16 + (i28 >>> 28);
        int i33 = i20 + (i29 >>> 28);
        int i34 = iArr[15] + (i30 >>> 28);
        int i35 = i34 >>> 28;
        int i36 = (i3 & 268435455) + i35;
        int i37 = (i13 & 268435455) + (i31 >>> 28);
        int i38 = (i17 & 268435455) + i35 + (i32 >>> 28);
        int i39 = (i21 & 268435455) + (i33 >>> 28);
        iArr[0] = i36 & 268435455;
        iArr[1] = (i23 & 268435455) + (i36 >>> 28);
        iArr[2] = i27 & 268435455;
        iArr[3] = i31 & 268435455;
        iArr[4] = i37 & 268435455;
        iArr[5] = (i24 & 268435455) + (i37 >>> 28);
        iArr[6] = i28 & 268435455;
        iArr[7] = i32 & 268435455;
        iArr[8] = i38 & 268435455;
        iArr[9] = (i25 & 268435455) + (i38 >>> 28);
        iArr[10] = i29 & 268435455;
        iArr[11] = i33 & 268435455;
        iArr[12] = i39 & 268435455;
        iArr[13] = (i26 & 268435455) + (i39 >>> 28);
        iArr[14] = i30 & 268435455;
        iArr[15] = i34 & 268435455;
    }

    public static void f(int i3, int i10, int[] iArr, int[] iArr2) {
        for (int i11 = 0; i11 < 10; i11++) {
            int i12 = iArr2[i11];
            iArr2[i11] = i12 ^ ((iArr[i10 + i11] ^ i12) & i3);
        }
    }

    public static void g(int i3, int i10, int[] iArr, int[] iArr2) {
        for (int i11 = 0; i11 < 16; i11++) {
            int i12 = iArr2[i11];
            iArr2[i11] = i12 ^ ((iArr[i10 + i11] ^ i12) & i3);
        }
    }

    public static void h(int i3, int i10, int[] iArr, int[] iArr2) {
        for (int i11 = 0; i11 < 10; i11++) {
            iArr2[i10 + i11] = iArr[i3 + i11];
        }
    }

    public static void i(int i3, int i10, int[] iArr, int[] iArr2) {
        for (int i11 = 0; i11 < 16; i11++) {
            iArr2[i10 + i11] = iArr[i3 + i11];
        }
    }

    public static void j(int i3, int i10, int[] iArr, int[] iArr2) {
        int i11 = iArr[i3];
        int i12 = iArr[i3 + 1];
        int i13 = iArr[i3 + 2];
        int i14 = iArr[i3 + 3];
        iArr2[i10] = i11 & 67108863;
        iArr2[i10 + 1] = ((i11 >>> 26) | (i12 << 6)) & 67108863;
        iArr2[i10 + 2] = ((i12 >>> 20) | (i13 << 12)) & 33554431;
        iArr2[i10 + 3] = 67108863 & ((i14 << 19) | (i13 >>> 13));
        iArr2[i10 + 4] = i14 >>> 7;
    }

    public static void k(int i3, int i10, int[] iArr, int[] iArr2) {
        int i11 = iArr[i3];
        int i12 = iArr[i3 + 1];
        int i13 = iArr[i3 + 2];
        int i14 = iArr[i3 + 3];
        int i15 = iArr[i3 + 4];
        int i16 = iArr[i3 + 5];
        int i17 = iArr[i3 + 6];
        iArr2[i10] = i11 & 268435455;
        iArr2[i10 + 1] = ((i11 >>> 28) | (i12 << 4)) & 268435455;
        iArr2[i10 + 2] = ((i12 >>> 24) | (i13 << 8)) & 268435455;
        iArr2[i10 + 3] = ((i13 >>> 20) | (i14 << 12)) & 268435455;
        iArr2[i10 + 4] = ((i14 >>> 16) | (i15 << 16)) & 268435455;
        iArr2[i10 + 5] = ((i15 >>> 12) | (i16 << 20)) & 268435455;
        iArr2[i10 + 6] = 268435455 & ((i16 >>> 8) | (i17 << 24));
        iArr2[i10 + 7] = i17 >>> 4;
    }

    public static void l(int[] iArr, byte[] bArr) {
        q(iArr, 0, bArr, 0);
        q(iArr, 2, bArr, 7);
        q(iArr, 4, bArr, 14);
        q(iArr, 6, bArr, 21);
        q(iArr, 8, bArr, 28);
        q(iArr, 10, bArr, 35);
        q(iArr, 12, bArr, 42);
        q(iArr, 14, bArr, 49);
    }

    public static void m(int i3, int i10, int[] iArr, int[] iArr2) {
        int i11 = iArr[i3];
        int i12 = iArr[i3 + 1];
        int i13 = iArr[i3 + 2];
        int i14 = iArr[i3 + 3];
        int i15 = iArr[i3 + 4];
        iArr2[i10] = (i12 << 26) | i11;
        iArr2[i10 + 1] = (i12 >>> 6) | (i13 << 20);
        iArr2[i10 + 2] = (i13 >>> 12) | (i14 << 13);
        iArr2[i10 + 3] = (i15 << 7) | (i14 >>> 19);
    }

    public static void n(int[] iArr, int i3, byte[] bArr, int i10) {
        int i11 = iArr[i3];
        int i12 = iArr[i3 + 1];
        int i13 = iArr[i3 + 2];
        int i14 = iArr[i3 + 3];
        int i15 = iArr[i3 + 4];
        p((i12 << 26) | i11, i10, bArr);
        p((i12 >>> 6) | (i13 << 20), i10 + 4, bArr);
        p((i13 >>> 12) | (i14 << 13), i10 + 8, bArr);
        p((i15 << 7) | (i14 >>> 19), i10 + 12, bArr);
    }

    public static void o(int i3, int i10, int[] iArr, int[] iArr2) {
        int i11 = iArr[i3];
        int i12 = iArr[i3 + 1];
        int i13 = iArr[i3 + 2];
        int i14 = iArr[i3 + 3];
        int i15 = iArr[i3 + 4];
        int i16 = iArr[i3 + 5];
        int i17 = iArr[i3 + 6];
        int i18 = iArr[i3 + 7];
        iArr2[i10] = (i12 << 28) | i11;
        iArr2[i10 + 1] = (i12 >>> 4) | (i13 << 24);
        iArr2[i10 + 2] = (i13 >>> 8) | (i14 << 20);
        iArr2[i10 + 3] = (i14 >>> 12) | (i15 << 16);
        iArr2[i10 + 4] = (i15 >>> 16) | (i16 << 12);
        iArr2[i10 + 5] = (i16 >>> 20) | (i17 << 8);
        iArr2[i10 + 6] = (i18 << 4) | (i17 >>> 24);
    }

    public static void p(int i3, int i10, byte[] bArr) {
        bArr[i10] = (byte) i3;
        bArr[i10 + 1] = (byte) (i3 >>> 8);
        bArr[i10 + 2] = (byte) (i3 >>> 16);
        bArr[i10 + 3] = (byte) (i3 >>> 24);
    }

    public static void q(int[] iArr, int i3, byte[] bArr, int i10) {
        int i11 = iArr[i3];
        int i12 = iArr[i3 + 1];
        int i13 = (i12 << 28) | i11;
        bArr[i10] = (byte) i13;
        bArr[i10 + 1] = (byte) (i13 >>> 8);
        bArr[i10 + 2] = (byte) (i13 >>> 16);
        bArr[i10 + 3] = (byte) (i13 >>> 24);
        bArr[i10 + 4] = (byte) (i12 >>> 4);
        bArr[i10 + 5] = (byte) (i12 >>> 12);
        bArr[i10 + 6] = (byte) (i12 >>> 20);
    }

    public static void r(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[14];
        i(0, 0, iArr, iArr3);
        y(1, iArr3);
        y(-1, iArr3);
        o(0, 0, iArr3, iArr4);
        o(8, 7, iArr3, iArr4);
        F0.a.O(f5397b, iArr4, iArr4);
        k(0, 0, iArr4, iArr2);
        k(7, 8, iArr4, iArr2);
    }

    public static void s(int[] iArr, int[] iArr2) {
        int i3 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int i17 = iArr[8];
        int i18 = iArr[9];
        int i19 = iArr[10];
        int i20 = iArr[11];
        int i21 = iArr[12];
        int i22 = iArr[13];
        int i23 = iArr[14];
        int i24 = iArr[15];
        long j = 39081;
        long j2 = ((long) i10) * j;
        int i25 = ((int) j2) & 268435455;
        long j3 = j2 >>> 28;
        long j9 = ((long) i14) * j;
        int i26 = ((int) j9) & 268435455;
        long j10 = j9 >>> 28;
        long j11 = ((long) i18) * j;
        int i27 = ((int) j11) & 268435455;
        long j12 = j11 >>> 28;
        long j13 = ((long) i22) * j;
        int i28 = ((int) j13) & 268435455;
        long j14 = j13 >>> 28;
        long j15 = (((long) i11) * j) + j3;
        iArr2[2] = ((int) j15) & 268435455;
        long j16 = j15 >>> 28;
        long j17 = (((long) i15) * j) + j10;
        iArr2[6] = ((int) j17) & 268435455;
        long j18 = j17 >>> 28;
        long j19 = (((long) i19) * j) + j12;
        iArr2[10] = ((int) j19) & 268435455;
        long j20 = (((long) i23) * j) + j14;
        iArr2[14] = ((int) j20) & 268435455;
        long j21 = j20 >>> 28;
        long j22 = (((long) i12) * j) + j16;
        iArr2[3] = ((int) j22) & 268435455;
        long j23 = (((long) i16) * j) + j18;
        iArr2[7] = ((int) j23) & 268435455;
        long j24 = (((long) i20) * j) + (j19 >>> 28);
        iArr2[11] = ((int) j24) & 268435455;
        long j25 = j24 >>> 28;
        long j26 = (((long) i24) * j) + j21;
        iArr2[15] = ((int) j26) & 268435455;
        long j27 = j26 >>> 28;
        long j28 = (((long) i13) * j) + (j22 >>> 28);
        iArr2[4] = ((int) j28) & 268435455;
        long j29 = j28 >>> 28;
        long j30 = (((long) i17) * j) + (j23 >>> 28) + j27;
        iArr2[8] = ((int) j30) & 268435455;
        long j31 = (((long) i21) * j) + j25;
        iArr2[12] = ((int) j31) & 268435455;
        long j32 = j31 >>> 28;
        long j33 = (((long) i3) * j) + j27;
        iArr2[0] = ((int) j33) & 268435455;
        iArr2[1] = i25 + ((int) (j33 >>> 28));
        iArr2[5] = i26 + ((int) j29);
        iArr2[9] = i27 + ((int) (j30 >>> 28));
        iArr2[13] = i28 + ((int) j32);
    }

    public static void t(int[] iArr, int[] iArr2, int[] iArr3) {
        int i3 = iArr[0];
        int i10 = iArr2[0];
        int i11 = iArr[1];
        int i12 = iArr2[1];
        int i13 = iArr[2];
        int i14 = iArr2[2];
        int i15 = iArr[3];
        int i16 = iArr2[3];
        int i17 = iArr[4];
        int i18 = iArr2[4];
        int i19 = iArr[5];
        int i20 = iArr2[5];
        int i21 = iArr[6];
        int i22 = iArr2[6];
        int i23 = iArr[7];
        int i24 = iArr2[7];
        int i25 = iArr[8];
        int i26 = iArr2[8];
        int i27 = iArr[9];
        int i28 = iArr2[9];
        long j = i3;
        long j2 = i10;
        long j3 = j * j2;
        long j9 = i12;
        long j10 = j * j9;
        long j11 = i11;
        long j12 = (j11 * j2) + j10;
        long j13 = i14;
        long j14 = (j11 * j9) + (j * j13);
        long j15 = i13;
        long j16 = (j15 * j2) + j14;
        long j17 = ((j15 * j9) + (j11 * j13)) << 1;
        long j18 = i16;
        long j19 = j * j18;
        long j20 = i15;
        long jC = c.c(j20, j2, j19, j17);
        long j21 = (j15 * j13) << 1;
        long j22 = i18;
        long j23 = i17;
        long jC2 = c.c(j23, j2, (j20 * j9) + (j11 * j18) + (j * j22), j21);
        long j24 = ((j23 * j9) + ((j20 * j13) + ((j15 * j18) + (j11 * j22)))) << 1;
        long j25 = (j20 * j18) + (((j23 * j13) + (j15 * j22)) << 1);
        long j26 = (j23 * j18) + (j20 * j22);
        long j27 = (j23 * j22) << 1;
        long j28 = i19;
        long j29 = i20;
        long j30 = j28 * j29;
        long j31 = i22;
        long j32 = j28 * j31;
        long j33 = i21;
        long j34 = (j33 * j29) + j32;
        long j35 = i24;
        long j36 = (j33 * j31) + (j28 * j35);
        long j37 = i23;
        long j38 = i26;
        long j39 = j28 * j38;
        long j40 = i25;
        long jC3 = c.c(j40, j29, j39, ((j37 * j31) + (j33 * j35)) << 1);
        long j41 = i28;
        long j42 = (j40 * j31) + (j33 * j38) + (j28 * j41);
        long j43 = i27;
        long jC4 = c.c(j43, j29, j42, (j37 * j35) << 1);
        long j44 = j3 - (((j31 * j43) + ((j40 * j35) + ((j37 * j38) + (j33 * j41)))) * 76);
        long j45 = j12 - (((j40 * j38) + (((j35 * j43) + (j37 * j41)) << 1)) * 38);
        long j46 = j16 - (((j43 * j38) + (j40 * j41)) * 38);
        long j47 = jC - ((j41 * j43) * 76);
        long j48 = j24 - j30;
        long j49 = j25 - j34;
        long j50 = j26 - ((j37 * j29) + j36);
        long j51 = j27 - jC3;
        long j52 = i3 + i19;
        long j53 = i10 + i20;
        long j54 = j52 * j53;
        long j55 = i12 + i22;
        long j56 = j52 * j55;
        long j57 = i11 + i21;
        long j58 = (j57 * j53) + j56;
        long j59 = i14 + i24;
        long j60 = i13 + i23;
        long j61 = (j60 * j53) + (j57 * j55) + (j52 * j59);
        long j62 = ((j60 * j55) + (j57 * j59)) << 1;
        long j63 = i16 + i26;
        long j64 = i15 + i25;
        long jC5 = c.c(j64, j53, j52 * j63, j62);
        long j65 = i18 + i28;
        long j66 = i17 + i27;
        long jC6 = c.c(j66, j53, (j64 * j55) + (j57 * j63) + (j52 * j65), (j60 * j59) << 1);
        long j67 = ((j55 * j66) + ((j64 * j59) + ((j60 * j63) + (j57 * j65)))) << 1;
        long j68 = (j64 * j63) + (((j59 * j66) + (j60 * j65)) << 1);
        long j69 = (j66 * j63) + (j64 * j65);
        long j70 = (j65 * j66) << 1;
        long j71 = (jC5 - j47) + j51;
        int i29 = ((int) j71) & 67108863;
        long j72 = ((jC6 - jC2) - jC4) + (j71 >> 26);
        int i30 = ((int) j72) & 33554431;
        long j73 = ((((j72 >> 25) + j67) - j48) * 38) + j44;
        iArr3[0] = ((int) j73) & 67108863;
        long j74 = ((j68 - j49) * 38) + j45 + (j73 >> 26);
        iArr3[1] = ((int) j74) & 67108863;
        long j75 = ((j69 - j50) * 38) + j46 + (j74 >> 26);
        iArr3[2] = ((int) j75) & 33554431;
        long j76 = ((j70 - j51) * 38) + j47 + (j75 >> 25);
        iArr3[3] = ((int) j76) & 67108863;
        long jC7 = c.c(jC4, 38L, jC2, j76 >> 26);
        iArr3[4] = ((int) jC7) & 33554431;
        long j77 = (j54 - j44) + j48 + (jC7 >> 25);
        iArr3[5] = ((int) j77) & 67108863;
        long j78 = (j58 - j45) + j49 + (j77 >> 26);
        iArr3[6] = ((int) j78) & 67108863;
        long j79 = (j61 - j46) + j50 + (j78 >> 26);
        iArr3[7] = ((int) j79) & 33554431;
        long j80 = (j79 >> 25) + ((long) i29);
        iArr3[8] = ((int) j80) & 67108863;
        iArr3[9] = i30 + ((int) (j80 >> 26));
    }

    public static void u(int[] iArr, int[] iArr2, int[] iArr3) {
        int i3 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int i17 = iArr[8];
        int i18 = iArr[9];
        int i19 = iArr[10];
        int i20 = iArr[11];
        int i21 = iArr[12];
        int i22 = iArr[13];
        int i23 = iArr[14];
        int i24 = iArr[15];
        int i25 = iArr2[0];
        int i26 = iArr2[1];
        int i27 = iArr2[2];
        int i28 = iArr2[3];
        int i29 = iArr2[4];
        int i30 = iArr2[5];
        int i31 = iArr2[6];
        int i32 = iArr2[7];
        int i33 = iArr2[8];
        int i34 = iArr2[9];
        int i35 = iArr2[10];
        int i36 = iArr2[11];
        int i37 = iArr2[12];
        int i38 = iArr2[13];
        int i39 = iArr2[14];
        int i40 = iArr2[15];
        int i41 = i3 + i17;
        int i42 = i10 + i18;
        int i43 = i11 + i19;
        int i44 = i12 + i20;
        int i45 = i13 + i21;
        int i46 = i14 + i22;
        int i47 = i15 + i23;
        int i48 = i16 + i24;
        int i49 = i25 + i33;
        int i50 = i26 + i34;
        int i51 = i27 + i35;
        int i52 = i28 + i36;
        int i53 = i29 + i37;
        int i54 = i30 + i38;
        int i55 = i31 + i39;
        int i56 = i32 + i40;
        long j = i3;
        long j2 = i25;
        long j3 = j * j2;
        long j9 = i16;
        long j10 = i26;
        long j11 = j9 * j10;
        long j12 = i15;
        long j13 = i27;
        long j14 = (j12 * j13) + j11;
        long j15 = i14;
        long j16 = i28;
        long j17 = i13;
        long j18 = i29;
        long j19 = i12;
        long j20 = i30;
        long j21 = (j19 * j20) + (j17 * j18) + (j15 * j16) + j14;
        long j22 = i11;
        long j23 = i31;
        long j24 = i10;
        long j25 = i32;
        long j26 = j24 * j25;
        long j27 = i17;
        long j28 = i33;
        long j29 = j27 * j28;
        long j30 = i24;
        long j31 = i34;
        long j32 = j30 * j31;
        long j33 = i23;
        long j34 = i35;
        long j35 = (j33 * j34) + j32;
        long j36 = i22;
        long j37 = i36;
        long j38 = (j36 * j37) + j35;
        long j39 = i21;
        long j40 = i37;
        long j41 = (j39 * j40) + j38;
        long j42 = i20;
        long j43 = i38;
        long j44 = (j42 * j43) + j41;
        long j45 = i19;
        long j46 = i39;
        long j47 = (j45 * j46) + j44;
        long j48 = i18;
        long j49 = i40;
        long j50 = (j48 * j49) + j47;
        long j51 = i41;
        long j52 = i49;
        long j53 = j51 * j52;
        long j54 = i48;
        long j55 = i50;
        long j56 = j54 * j55;
        long j57 = i47;
        long j58 = i51;
        long j59 = (j57 * j58) + j56;
        long j60 = i46;
        long j61 = i52;
        long j62 = (j60 * j61) + j59;
        long j63 = i45;
        long j64 = i53;
        long j65 = (j63 * j64) + j62;
        long j66 = i44;
        long j67 = i54;
        long j68 = (j66 * j67) + j65;
        long j69 = i43;
        long j70 = i55;
        long j71 = (j69 * j70) + j68;
        long j72 = i42;
        long j73 = i56;
        long j74 = (j72 * j73) + j71;
        long j75 = ((j3 + j29) + j74) - (j26 + ((j22 * j23) + j21));
        int i57 = ((int) j75) & 268435455;
        long j76 = ((j50 + j53) - j3) + j74;
        int i58 = ((int) j76) & 268435455;
        long j77 = j76 >>> 28;
        long j78 = (j * j10) + (j24 * j2);
        long j79 = (j45 * j49) + (j42 * j46) + (j39 * j43) + (j36 * j40) + (j33 * j37) + (j30 * j34);
        long j80 = (j51 * j55) + (j72 * j52);
        long j81 = (j69 * j73) + (j66 * j70) + (j63 * j67) + (j60 * j64) + (j57 * j61) + (j54 * j58);
        long j82 = (((j78 + ((j27 * j31) + (j48 * j28))) + j81) - ((j22 * j25) + ((j19 * j23) + ((j17 * j20) + ((j15 * j18) + ((j12 * j16) + (j9 * j13))))))) + (j75 >>> 28);
        int i59 = ((int) j82) & 268435455;
        long j83 = j82 >>> 28;
        long j84 = ((j79 + j80) - j78) + j81 + j77;
        int i60 = ((int) j84) & 268435455;
        long j85 = j84 >>> 28;
        long j86 = (j * j13) + (j24 * j10) + (j22 * j2);
        long j87 = (j42 * j49) + (j39 * j46) + (j36 * j43) + (j33 * j40) + (j30 * j37);
        long j88 = (j51 * j58) + (j72 * j55) + (j69 * j52);
        long j89 = (j66 * j73) + (j63 * j70) + (j60 * j67) + (j57 * j64) + (j54 * j61);
        long j90 = (((j86 + ((j27 * j34) + ((j48 * j31) + (j45 * j28)))) + j89) - ((j19 * j25) + ((j17 * j23) + ((j15 * j20) + ((j12 * j18) + (j9 * j16)))))) + j83;
        int i61 = ((int) j90) & 268435455;
        long j91 = j90 >>> 28;
        long j92 = ((j87 + j88) - j86) + j89 + j85;
        int i62 = ((int) j92) & 268435455;
        long j93 = j92 >>> 28;
        long j94 = (j * j16) + (j24 * j13) + (j22 * j10) + (j19 * j2);
        long j95 = (j39 * j49) + (j36 * j46) + (j33 * j43) + (j30 * j40);
        long j96 = (j51 * j61) + (j72 * j58) + (j69 * j55) + (j66 * j52);
        long j97 = (j63 * j73) + (j60 * j70) + (j57 * j67) + (j54 * j64);
        long j98 = (((j94 + ((j27 * j37) + ((j48 * j34) + ((j45 * j31) + (j42 * j28))))) + j97) - ((j17 * j25) + ((j15 * j23) + ((j12 * j20) + (j9 * j18))))) + j91;
        int i63 = ((int) j98) & 268435455;
        long j99 = j98 >>> 28;
        long j100 = ((j95 + j96) - j94) + j97 + j93;
        int i64 = ((int) j100) & 268435455;
        long j101 = j100 >>> 28;
        long j102 = (j * j18) + (j24 * j16) + (j22 * j13) + (j19 * j10) + (j17 * j2);
        long j103 = (j36 * j49) + (j33 * j46) + (j30 * j43);
        long j104 = (j51 * j64) + (j72 * j61) + (j69 * j58) + (j66 * j55) + (j63 * j52);
        long j105 = (j60 * j73) + (j57 * j70) + (j54 * j67);
        long j106 = (((j102 + ((j27 * j40) + ((j48 * j37) + ((j45 * j34) + ((j42 * j31) + (j39 * j28)))))) + j105) - ((j15 * j25) + ((j12 * j23) + (j9 * j20)))) + j99;
        int i65 = ((int) j106) & 268435455;
        long j107 = j106 >>> 28;
        long j108 = ((j103 + j104) - j102) + j105 + j101;
        int i66 = ((int) j108) & 268435455;
        long j109 = j108 >>> 28;
        long j110 = (j * j20) + (j24 * j18) + (j22 * j16) + (j19 * j13) + (j17 * j10) + (j15 * j2);
        long j111 = (j33 * j49) + (j30 * j46);
        long j112 = (j51 * j67) + (j72 * j64) + (j69 * j61) + (j66 * j58) + (j63 * j55) + (j60 * j52);
        long j113 = (j57 * j73) + (j54 * j70);
        long j114 = (((j110 + ((j27 * j43) + ((j48 * j40) + ((j45 * j37) + ((j42 * j34) + ((j39 * j31) + (j36 * j28))))))) + j113) - ((j12 * j25) + (j9 * j23))) + j107;
        int i67 = ((int) j114) & 268435455;
        long j115 = j114 >>> 28;
        long j116 = ((j111 + j112) - j110) + j113 + j109;
        int i68 = ((int) j116) & 268435455;
        long j117 = j116 >>> 28;
        long j118 = (j * j23) + (j24 * j20) + (j22 * j18) + (j19 * j16) + (j17 * j13) + (j15 * j10) + (j12 * j2);
        long j119 = j30 * j49;
        long j120 = (j51 * j70) + (j72 * j67) + (j69 * j64) + (j66 * j61) + (j63 * j58) + (j60 * j55) + (j57 * j52);
        long j121 = j54 * j73;
        long j122 = (((j118 + ((j27 * j46) + ((j48 * j43) + ((j45 * j40) + ((j42 * j37) + ((j39 * j34) + ((j36 * j31) + (j33 * j28)))))))) + j121) - (j9 * j25)) + j115;
        int i69 = ((int) j122) & 268435455;
        long j123 = j122 >>> 28;
        long j124 = ((j119 + j120) - j118) + j121 + j117;
        long j125 = j19 * j18;
        long j126 = (j * j25) + (j24 * j23) + (j22 * j20) + j125 + (j17 * j16) + (j15 * j13) + (j12 * j10) + (j2 * j9);
        long j127 = (j27 * j49) + (j48 * j46) + (j45 * j43) + (j42 * j40) + (j39 * j37) + (j36 * j34) + (j33 * j31) + (j30 * j28) + j126 + j123;
        int i70 = ((int) j127) & 268435455;
        long j128 = (((j51 * j73) + ((j72 * j70) + ((j69 * j67) + ((j66 * j64) + ((j63 * j61) + ((j60 * j58) + ((j57 * j55) + (j54 * j52)))))))) - j126) + (j124 >>> 28);
        long j129 = j128 >>> 28;
        long j130 = (j127 >>> 28) + j129 + ((long) i58);
        long j131 = j129 + ((long) i57);
        iArr3[0] = ((int) j131) & 268435455;
        iArr3[1] = i59 + ((int) (j131 >>> 28));
        iArr3[2] = i61;
        iArr3[3] = i63;
        iArr3[4] = i65;
        iArr3[5] = i67;
        iArr3[6] = i69;
        iArr3[7] = i70;
        iArr3[8] = ((int) j130) & 268435455;
        iArr3[9] = i60 + ((int) (j130 >>> 28));
        iArr3[10] = i62;
        iArr3[11] = i64;
        iArr3[12] = i66;
        iArr3[13] = i68;
        iArr3[14] = ((int) j124) & 268435455;
        iArr3[15] = ((int) j128) & 268435455;
    }

    public static void v(int[] iArr) {
        int i3 = (iArr[9] >>> 23) & 1;
        x(i3, iArr);
        x(-i3, iArr);
    }

    public static void w(int[] iArr) {
        iArr[0] = 1;
        for (int i3 = 1; i3 < 10; i3++) {
            iArr[i3] = 0;
        }
    }

    public static void x(int i3, int[] iArr) {
        int i10 = iArr[9];
        long j = ((long) (((i10 >> 24) + i3) * 19)) + ((long) iArr[0]);
        iArr[0] = ((int) j) & 67108863;
        long j2 = (j >> 26) + ((long) iArr[1]);
        iArr[1] = ((int) j2) & 67108863;
        long j3 = (j2 >> 26) + ((long) iArr[2]);
        iArr[2] = ((int) j3) & 33554431;
        long j9 = (j3 >> 25) + ((long) iArr[3]);
        iArr[3] = ((int) j9) & 67108863;
        long j10 = (j9 >> 26) + ((long) iArr[4]);
        iArr[4] = ((int) j10) & 33554431;
        long j11 = (j10 >> 25) + ((long) iArr[5]);
        iArr[5] = ((int) j11) & 67108863;
        long j12 = (j11 >> 26) + ((long) iArr[6]);
        iArr[6] = ((int) j12) & 67108863;
        long j13 = (j12 >> 26) + ((long) iArr[7]);
        iArr[7] = 33554431 & ((int) j13);
        long j14 = (j13 >> 25) + ((long) iArr[8]);
        iArr[8] = 67108863 & ((int) j14);
        iArr[9] = (16777215 & i10) + ((int) (j14 >> 26));
    }

    public static void y(int i3, int[] iArr) {
        int i10;
        int i11 = iArr[15];
        int i12 = i11 & 268435455;
        long j = (i11 >>> 28) + i3;
        int i13 = 0;
        long j2 = j;
        while (true) {
            if (i13 >= 8) {
                break;
            }
            long j3 = j2 + (4294967295L & ((long) iArr[i13]));
            iArr[i13] = ((int) j3) & 268435455;
            j2 = j3 >> 28;
            i13++;
        }
        long j9 = j2 + j;
        for (i10 = 8; i10 < 15; i10++) {
            long j10 = j9 + (((long) iArr[i10]) & 4294967295L);
            iArr[i10] = ((int) j10) & 268435455;
            j9 = j10 >> 28;
        }
        iArr[15] = i12 + ((int) j9);
    }

    public static void z(int[] iArr, int[] iArr2) {
        int i3 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int i17 = iArr[8];
        int i18 = iArr[9];
        long j = i3;
        long j2 = j * j;
        long j3 = i10 * 2;
        long j9 = j * j3;
        long j10 = i11 * 2;
        long j11 = j * j10;
        long j12 = i10;
        long j13 = (j12 * j12) + j11;
        long j14 = i12 * 2;
        long j15 = (j * j14) + (j3 * j10);
        long j16 = i13 * 2;
        long j17 = (j12 * j14) + (j * j16) + (((long) i11) * j10);
        long j18 = (j10 * j14) + (j3 * j16);
        long j19 = j10 * j16;
        long j20 = i12;
        long j21 = (j20 * j20) + j19;
        long j22 = j20 * j16;
        long j23 = i14;
        long j24 = j23 * j23;
        long j25 = i15 * 2;
        long j26 = j23 * j25;
        long j27 = i16 * 2;
        long j28 = j23 * j27;
        long j29 = i15;
        long j30 = (j29 * j29) + j28;
        long j31 = j25 * j27;
        long j32 = i17 * 2;
        long j33 = i18 * 2;
        long j34 = (j29 * j32) + (j23 * j33) + (((long) i16) * j27);
        long j35 = (j27 * j32) + (j25 * j33);
        long j36 = j27 * j33;
        long j37 = i17;
        long j38 = j2 - (j35 * 38);
        long j39 = j9 - (((j37 * j37) + j36) * 38);
        long j40 = j13 - ((j37 * j33) * 38);
        long j41 = j15 - ((((long) i18) * j33) * 38);
        long j42 = j18 - j24;
        long j43 = j21 - j26;
        long j44 = j22 - j30;
        long j45 = (((long) i13) * j16) - ((j23 * j32) + j31);
        int i19 = i10 + i15;
        int i20 = i11 + i16;
        int i21 = i12 + i17;
        int i22 = i13 + i18;
        long j46 = i3 + i14;
        long j47 = i19 * 2;
        long j48 = j46 * j47;
        long j49 = i20 * 2;
        long j50 = i19;
        long j51 = (j50 * j50) + (j46 * j49);
        long j52 = i21 * 2;
        long j53 = i22 * 2;
        long j54 = i21;
        long j55 = ((long) i22) * j53;
        long j56 = (((j46 * j52) + (j47 * j49)) - j41) + j45;
        int i23 = ((int) j56) & 67108863;
        long j57 = ((((j50 * j52) + ((j46 * j53) + (((long) i20) * j49))) - j17) - j34) + (j56 >> 26);
        int i24 = ((int) j57) & 33554431;
        long j58 = ((((j57 >> 25) + ((j52 * j49) + (j47 * j53))) - j42) * 38) + j38;
        iArr2[0] = ((int) j58) & 67108863;
        long j59 = ((((j54 * j54) + (j49 * j53)) - j43) * 38) + j39 + (j58 >> 26);
        iArr2[1] = ((int) j59) & 67108863;
        long j60 = (((j54 * j53) - j44) * 38) + j40 + (j59 >> 26);
        iArr2[2] = ((int) j60) & 33554431;
        long j61 = ((j55 - j45) * 38) + j41 + (j60 >> 25);
        iArr2[3] = ((int) j61) & 67108863;
        long jC = c.c(j34, 38L, j17, j61 >> 26);
        iArr2[4] = ((int) jC) & 33554431;
        long j62 = ((j46 * j46) - j38) + j42 + (jC >> 25);
        iArr2[5] = ((int) j62) & 67108863;
        long j63 = (j48 - j39) + j43 + (j62 >> 26);
        iArr2[6] = ((int) j63) & 67108863;
        long j64 = (j51 - j40) + j44 + (j63 >> 26);
        iArr2[7] = ((int) j64) & 33554431;
        long j65 = (j64 >> 25) + ((long) i23);
        iArr2[8] = ((int) j65) & 67108863;
        iArr2[9] = i24 + ((int) (j65 >> 26));
    }
}
