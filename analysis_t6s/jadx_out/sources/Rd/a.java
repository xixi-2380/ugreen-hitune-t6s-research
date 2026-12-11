package Rd;

import Qd.h;
import Qd.o;
import Qd.p;
import Qd.q;
import Qd.x;
import Td.A;
import Td.B;
import Td.C;
import Td.C0250a;
import Td.C0252c;
import Td.C0253d;
import Td.C0254e;
import Td.C0255f;
import Td.C0256g;
import Td.C0257h;
import Td.C0258i;
import Td.C0259j;
import Td.C0260k;
import Td.C0261l;
import Td.C0262m;
import Td.C0263n;
import Td.C0264o;
import Td.C0265p;
import Td.C0266q;
import Td.C0267s;
import Td.C0268t;
import Td.C0269u;
import Td.C0270v;
import Td.C0271w;
import Td.C0272x;
import Td.C0273y;
import Td.C0274z;
import Td.D;
import Td.E;
import Td.F;
import Td.G;
import Td.H;
import Td.I;
import Td.J;
import Td.K;
import Td.L;
import Td.M;
import Td.N;
import Td.O;
import Td.P;
import Td.Q;
import Td.S;
import Td.T;
import Td.U;
import Td.V;
import Td.W;
import Td.r;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4599i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ h k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(h hVar, int i3, Object obj, int i10) {
        super(1);
        this.f4598h = i10;
        this.k = hVar;
        this.f4599i = i3;
        this.j = obj;
    }

    @Override // Qd.x
    public final int h() {
        switch (this.f4598h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                break;
        }
        return this.f4599i;
    }

    @Override // Qd.x
    public final q l(int i3) {
        switch (this.f4598h) {
            case 0:
                int[] iArr = new int[8];
                int[] iArr2 = new int[8];
                int i10 = 0;
                for (int i11 = 0; i11 < this.f4599i; i11++) {
                    int i12 = ((i11 ^ i3) - 1) >> 31;
                    for (int i13 = 0; i13 < 8; i13++) {
                        int i14 = iArr[i13];
                        int[] iArr3 = (int[]) this.j;
                        iArr[i13] = i14 ^ (iArr3[i10 + i13] & i12);
                        iArr2[i13] = iArr2[i13] ^ (iArr3[(i10 + 8) + i13] & i12);
                    }
                    i10 += 16;
                }
                return new p((b) this.k, new d(iArr), new d(iArr2), b.k, 1);
            case 1:
                int[] iArr4 = new int[8];
                int[] iArr5 = new int[8];
                int i15 = 0;
                for (int i16 = 0; i16 < this.f4599i; i16++) {
                    int i17 = ((i16 ^ i3) - 1) >> 31;
                    for (int i18 = 0; i18 < 8; i18++) {
                        int i19 = iArr4[i18];
                        int[] iArr6 = (int[]) this.j;
                        iArr4[i18] = i19 ^ (iArr6[i15 + i18] & i17);
                        iArr5[i18] = iArr5[i18] ^ (iArr6[(i15 + 8) + i18] & i17);
                    }
                    i15 += 16;
                }
                return new p((Sd.a) this.k, new Sd.c(iArr4), new Sd.c(iArr5), Sd.a.f4770i, 2);
            case 2:
                int[] iArr7 = new int[4];
                int[] iArr8 = new int[4];
                int i20 = 0;
                for (int i21 = 0; i21 < this.f4599i; i21++) {
                    int i22 = ((i21 ^ i3) - 1) >> 31;
                    for (int i23 = 0; i23 < 4; i23++) {
                        int i24 = iArr7[i23];
                        int[] iArr9 = (int[]) this.j;
                        iArr7[i23] = i24 ^ (iArr9[i20 + i23] & i22);
                        iArr8[i23] = iArr8[i23] ^ (iArr9[(i20 + 4) + i23] & i22);
                    }
                    i20 += 8;
                }
                return new p((C0250a) this.k, new C0252c(iArr7), new C0252c(iArr8), C0250a.f4970i, 3);
            case 3:
                int[] iArr10 = new int[5];
                int[] iArr11 = new int[5];
                int i25 = 0;
                for (int i26 = 0; i26 < this.f4599i; i26++) {
                    int i27 = ((i26 ^ i3) - 1) >> 31;
                    for (int i28 = 0; i28 < 5; i28++) {
                        int i29 = iArr10[i28];
                        int[] iArr12 = (int[]) this.j;
                        iArr10[i28] = i29 ^ (iArr12[i25 + i28] & i27);
                        iArr11[i28] = iArr11[i28] ^ (iArr12[(i25 + 5) + i28] & i27);
                    }
                    i25 += 10;
                }
                return new p((C0253d) this.k, new C0257h(iArr10), new C0257h(iArr11), C0253d.f5007i, 4);
            case 4:
                int[] iArr13 = new int[5];
                int[] iArr14 = new int[5];
                int i30 = 0;
                for (int i31 = 0; i31 < this.f4599i; i31++) {
                    int i32 = ((i31 ^ i3) - 1) >> 31;
                    for (int i33 = 0; i33 < 5; i33++) {
                        int i34 = iArr13[i33];
                        int[] iArr15 = (int[]) this.j;
                        iArr13[i33] = i34 ^ (iArr15[i30 + i33] & i32);
                        iArr14[i33] = iArr14[i33] ^ (iArr15[(i30 + 5) + i33] & i32);
                    }
                    i30 += 10;
                }
                return new p((C0254e) this.k, new C0255f(iArr13), new C0255f(iArr14), C0254e.f5010i, 5);
            case 5:
                int[] iArr16 = new int[5];
                int[] iArr17 = new int[5];
                int i35 = 0;
                for (int i36 = 0; i36 < this.f4599i; i36++) {
                    int i37 = ((i36 ^ i3) - 1) >> 31;
                    for (int i38 = 0; i38 < 5; i38++) {
                        int i39 = iArr16[i38];
                        int[] iArr18 = (int[]) this.j;
                        iArr16[i38] = i39 ^ (iArr18[i35 + i38] & i37);
                        iArr17[i38] = iArr17[i38] ^ (iArr18[(i35 + 5) + i38] & i37);
                    }
                    i35 += 10;
                }
                return new p((C0256g) this.k, new C0257h(iArr16), new C0257h(iArr17), C0256g.f5015i, 6);
            case 6:
                int[] iArr19 = new int[6];
                int[] iArr20 = new int[6];
                int i40 = 0;
                for (int i41 = 0; i41 < this.f4599i; i41++) {
                    int i42 = ((i41 ^ i3) - 1) >> 31;
                    for (int i43 = 0; i43 < 6; i43++) {
                        int i44 = iArr19[i43];
                        int[] iArr21 = (int[]) this.j;
                        iArr19[i43] = i44 ^ (iArr21[i40 + i43] & i42);
                        iArr20[i43] = iArr20[i43] ^ (iArr21[(i40 + 6) + i43] & i42);
                    }
                    i40 += 12;
                }
                return new p((C0258i) this.k, new C0259j(iArr19), new C0259j(iArr20), C0258i.f5020i, 7);
            case 7:
                int[] iArr22 = new int[6];
                int[] iArr23 = new int[6];
                int i45 = 0;
                for (int i46 = 0; i46 < this.f4599i; i46++) {
                    int i47 = ((i46 ^ i3) - 1) >> 31;
                    for (int i48 = 0; i48 < 6; i48++) {
                        int i49 = iArr22[i48];
                        int[] iArr24 = (int[]) this.j;
                        iArr22[i48] = i49 ^ (iArr24[i45 + i48] & i47);
                        iArr23[i48] = iArr23[i48] ^ (iArr24[(i45 + 6) + i48] & i47);
                    }
                    i45 += 12;
                }
                return new p((C0260k) this.k, new C0261l(iArr22), new C0261l(iArr23), C0260k.f5025i, 8);
            case 8:
                int[] iArr25 = new int[7];
                int[] iArr26 = new int[7];
                int i50 = 0;
                for (int i51 = 0; i51 < this.f4599i; i51++) {
                    int i52 = ((i51 ^ i3) - 1) >> 31;
                    for (int i53 = 0; i53 < 7; i53++) {
                        int i54 = iArr25[i53];
                        int[] iArr27 = (int[]) this.j;
                        iArr25[i53] = i54 ^ (iArr27[i50 + i53] & i52);
                        iArr26[i53] = iArr26[i53] ^ (iArr27[(i50 + 7) + i53] & i52);
                    }
                    i50 += 14;
                }
                return new p((C0262m) this.k, new C0263n(iArr25), new C0263n(iArr26), C0262m.f5030i, 9);
            case 9:
                int[] iArr28 = new int[7];
                int[] iArr29 = new int[7];
                int i55 = 0;
                for (int i56 = 0; i56 < this.f4599i; i56++) {
                    int i57 = ((i56 ^ i3) - 1) >> 31;
                    for (int i58 = 0; i58 < 7; i58++) {
                        int i59 = iArr28[i58];
                        int[] iArr30 = (int[]) this.j;
                        iArr28[i58] = i59 ^ (iArr30[i55 + i58] & i57);
                        iArr29[i58] = iArr29[i58] ^ (iArr30[(i55 + 7) + i58] & i57);
                    }
                    i55 += 14;
                }
                return new p((C0264o) this.k, new C0265p(iArr28), new C0265p(iArr29), C0264o.f5035i, 10);
            case 10:
                int[] iArr31 = new int[8];
                int[] iArr32 = new int[8];
                int i60 = 0;
                for (int i61 = 0; i61 < this.f4599i; i61++) {
                    int i62 = ((i61 ^ i3) - 1) >> 31;
                    for (int i63 = 0; i63 < 8; i63++) {
                        int i64 = iArr31[i63];
                        int[] iArr33 = (int[]) this.j;
                        iArr31[i63] = i64 ^ (iArr33[i60 + i63] & i62);
                        iArr32[i63] = iArr32[i63] ^ (iArr33[(i60 + 8) + i63] & i62);
                    }
                    i60 += 16;
                }
                return new p((C0266q) this.k, new r(iArr31), new r(iArr32), C0266q.f5040i, 11);
            case 11:
                int[] iArr34 = new int[8];
                int[] iArr35 = new int[8];
                int i65 = 0;
                for (int i66 = 0; i66 < this.f4599i; i66++) {
                    int i67 = ((i66 ^ i3) - 1) >> 31;
                    for (int i68 = 0; i68 < 8; i68++) {
                        int i69 = iArr34[i68];
                        int[] iArr36 = (int[]) this.j;
                        iArr34[i68] = i69 ^ (iArr36[i65 + i68] & i67);
                        iArr35[i68] = iArr35[i68] ^ (iArr36[(i65 + 8) + i68] & i67);
                    }
                    i65 += 16;
                }
                return new p((C0267s) this.k, new C0268t(iArr34), new C0268t(iArr35), C0267s.f5045i, 12);
            case 12:
                int[] iArr37 = new int[12];
                int[] iArr38 = new int[12];
                int i70 = 0;
                for (int i71 = 0; i71 < this.f4599i; i71++) {
                    int i72 = ((i71 ^ i3) - 1) >> 31;
                    for (int i73 = 0; i73 < 12; i73++) {
                        int i74 = iArr37[i73];
                        int[] iArr39 = (int[]) this.j;
                        iArr37[i73] = i74 ^ (iArr39[i70 + i73] & i72);
                        iArr38[i73] = iArr38[i73] ^ (iArr39[(i70 + 12) + i73] & i72);
                    }
                    i70 += 24;
                }
                return new p((C0269u) this.k, new C0270v(iArr37), new C0270v(iArr38), C0269u.f5050i, 13);
            case 13:
                int[] iArr40 = new int[17];
                int[] iArr41 = new int[17];
                int i75 = 0;
                for (int i76 = 0; i76 < this.f4599i; i76++) {
                    int i77 = ((i76 ^ i3) - 1) >> 31;
                    for (int i78 = 0; i78 < 17; i78++) {
                        int i79 = iArr40[i78];
                        int[] iArr42 = (int[]) this.j;
                        iArr40[i78] = i79 ^ (iArr42[i75 + i78] & i77);
                        iArr41[i78] = iArr41[i78] ^ (iArr42[(i75 + 17) + i78] & i77);
                    }
                    i75 += 34;
                }
                return new p((C0271w) this.k, new C0272x(iArr40), new C0272x(iArr41), C0271w.f5055i, 14);
            case 14:
                long[] jArr = new long[2];
                long[] jArr2 = new long[2];
                int i80 = 0;
                for (int i81 = 0; i81 < this.f4599i; i81++) {
                    long j = ((i81 ^ i3) - 1) >> 31;
                    for (int i82 = 0; i82 < 2; i82++) {
                        long j2 = jArr[i82];
                        long[] jArr3 = (long[]) this.j;
                        jArr[i82] = j2 ^ (jArr3[i80 + i82] & j);
                        jArr2[i82] = jArr2[i82] ^ (jArr3[(i80 + 2) + i82] & j);
                    }
                    i80 += 4;
                }
                return new o((C0274z) this.k, new C0273y(jArr), new C0273y(jArr2), C0274z.f5060h, 1);
            case 15:
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[2];
                int i83 = 0;
                for (int i84 = 0; i84 < this.f4599i; i84++) {
                    long j3 = ((i84 ^ i3) - 1) >> 31;
                    for (int i85 = 0; i85 < 2; i85++) {
                        long j9 = jArr4[i85];
                        long[] jArr6 = (long[]) this.j;
                        jArr4[i85] = j9 ^ (jArr6[i83 + i85] & j3);
                        jArr5[i85] = jArr5[i85] ^ (jArr6[(i83 + 2) + i85] & j3);
                    }
                    i83 += 4;
                }
                return new o((A) this.k, new C0273y(jArr4), new C0273y(jArr5), A.f4927h, 2);
            case 16:
                long[] jArr7 = new long[3];
                long[] jArr8 = new long[3];
                int i86 = 0;
                for (int i87 = 0; i87 < this.f4599i; i87++) {
                    long j10 = ((i87 ^ i3) - 1) >> 31;
                    for (int i88 = 0; i88 < 3; i88++) {
                        long j11 = jArr7[i88];
                        long[] jArr9 = (long[]) this.j;
                        jArr7[i88] = j11 ^ (jArr9[i86 + i88] & j10);
                        jArr8[i88] = jArr8[i88] ^ (jArr9[(i86 + 3) + i88] & j10);
                    }
                    i86 += 6;
                }
                return new o((C) this.k, new B(jArr7), new B(jArr8), C.f4930h, 3);
            case 17:
                long[] jArr10 = new long[3];
                long[] jArr11 = new long[3];
                int i89 = 0;
                for (int i90 = 0; i90 < this.f4599i; i90++) {
                    long j12 = ((i90 ^ i3) - 1) >> 31;
                    for (int i91 = 0; i91 < 3; i91++) {
                        long j13 = jArr10[i91];
                        long[] jArr12 = (long[]) this.j;
                        jArr10[i91] = j13 ^ (jArr12[i89 + i91] & j12);
                        jArr11[i91] = jArr11[i91] ^ (jArr12[(i89 + 3) + i91] & j12);
                    }
                    i89 += 6;
                }
                return new o((D) this.k, new B(jArr10), new B(jArr11), D.f4932h, 4);
            case 18:
                long[] jArr13 = new long[3];
                long[] jArr14 = new long[3];
                int i92 = 0;
                for (int i93 = 0; i93 < this.f4599i; i93++) {
                    long j14 = ((i93 ^ i3) - 1) >> 31;
                    for (int i94 = 0; i94 < 3; i94++) {
                        long j15 = jArr13[i94];
                        long[] jArr15 = (long[]) this.j;
                        jArr13[i94] = j15 ^ (jArr15[i92 + i94] & j14);
                        jArr14[i94] = jArr14[i94] ^ (jArr15[(i92 + 3) + i94] & j14);
                    }
                    i92 += 6;
                }
                return new o((F) this.k, new E(jArr13), new E(jArr14), F.f4935h, 5);
            case 19:
                long[] jArr16 = new long[3];
                long[] jArr17 = new long[3];
                int i95 = 0;
                for (int i96 = 0; i96 < this.f4599i; i96++) {
                    long j16 = ((i96 ^ i3) - 1) >> 31;
                    for (int i97 = 0; i97 < 3; i97++) {
                        long j17 = jArr16[i97];
                        long[] jArr18 = (long[]) this.j;
                        jArr16[i97] = j17 ^ (jArr18[i95 + i97] & j16);
                        jArr17[i97] = jArr17[i97] ^ (jArr18[(i95 + 3) + i97] & j16);
                    }
                    i95 += 6;
                }
                return new o((G) this.k, new E(jArr16), new E(jArr17), G.f4937h, 6);
            case 20:
                long[] jArr19 = new long[3];
                long[] jArr20 = new long[3];
                int i98 = 0;
                for (int i99 = 0; i99 < this.f4599i; i99++) {
                    long j18 = ((i99 ^ i3) - 1) >> 31;
                    for (int i100 = 0; i100 < 3; i100++) {
                        long j19 = jArr19[i100];
                        long[] jArr21 = (long[]) this.j;
                        jArr19[i100] = j19 ^ (jArr21[i98 + i100] & j18);
                        jArr20[i100] = jArr20[i100] ^ (jArr21[(i98 + 3) + i100] & j18);
                    }
                    i98 += 6;
                }
                return new o((H) this.k, new E(jArr19), new E(jArr20), H.f4939h, 7);
            case 21:
                long[] jArr22 = new long[4];
                long[] jArr23 = new long[4];
                int i101 = 0;
                for (int i102 = 0; i102 < this.f4599i; i102++) {
                    long j20 = ((i102 ^ i3) - 1) >> 31;
                    for (int i103 = 0; i103 < 4; i103++) {
                        long j21 = jArr22[i103];
                        long[] jArr24 = (long[]) this.j;
                        jArr22[i103] = j21 ^ (jArr24[i101 + i103] & j20);
                        jArr23[i103] = jArr23[i103] ^ (jArr24[(i101 + 4) + i103] & j20);
                    }
                    i101 += 8;
                }
                return new o((J) this.k, new I(jArr22), new I(jArr23), J.f4942h, 8);
            case 22:
                long[] jArr25 = new long[4];
                long[] jArr26 = new long[4];
                int i104 = 0;
                for (int i105 = 0; i105 < this.f4599i; i105++) {
                    long j22 = ((i105 ^ i3) - 1) >> 31;
                    for (int i106 = 0; i106 < 4; i106++) {
                        long j23 = jArr25[i106];
                        long[] jArr27 = (long[]) this.j;
                        jArr25[i106] = j23 ^ (jArr27[i104 + i106] & j22);
                        jArr26[i106] = jArr26[i106] ^ (jArr27[(i104 + 4) + i106] & j22);
                    }
                    i104 += 8;
                }
                return new o((K) this.k, new I(jArr25), new I(jArr26), K.f4944h, 9);
            case 23:
                long[] jArr28 = new long[4];
                long[] jArr29 = new long[4];
                int i107 = 0;
                for (int i108 = 0; i108 < this.f4599i; i108++) {
                    long j24 = ((i108 ^ i3) - 1) >> 31;
                    for (int i109 = 0; i109 < 4; i109++) {
                        long j25 = jArr28[i109];
                        long[] jArr30 = (long[]) this.j;
                        jArr28[i109] = j25 ^ (jArr30[i107 + i109] & j24);
                        jArr29[i109] = jArr29[i109] ^ (jArr30[(i107 + 4) + i109] & j24);
                    }
                    i107 += 8;
                }
                return new o((M) this.k, new L(jArr28), new L(jArr29), M.f4947h, 10);
            case 24:
                long[] jArr31 = new long[4];
                long[] jArr32 = new long[4];
                int i110 = 0;
                for (int i111 = 0; i111 < this.f4599i; i111++) {
                    long j26 = ((i111 ^ i3) - 1) >> 31;
                    for (int i112 = 0; i112 < 4; i112++) {
                        long j27 = jArr31[i112];
                        long[] jArr33 = (long[]) this.j;
                        jArr31[i112] = j27 ^ (jArr33[i110 + i112] & j26);
                        jArr32[i112] = jArr32[i112] ^ (jArr33[(i110 + 4) + i112] & j26);
                    }
                    i110 += 8;
                }
                return new o((N) this.k, new L(jArr31), new L(jArr32), N.f4949h, 11);
            case 25:
                long[] jArr34 = new long[4];
                long[] jArr35 = new long[4];
                int i113 = 0;
                for (int i114 = 0; i114 < this.f4599i; i114++) {
                    long j28 = ((i114 ^ i3) - 1) >> 31;
                    for (int i115 = 0; i115 < 4; i115++) {
                        long j29 = jArr34[i115];
                        long[] jArr36 = (long[]) this.j;
                        jArr34[i115] = j29 ^ (jArr36[i113 + i115] & j28);
                        jArr35[i115] = jArr35[i115] ^ (jArr36[(i113 + 4) + i115] & j28);
                    }
                    i113 += 8;
                }
                return new o((P) this.k, new O(jArr34), new O(jArr35), P.f4952h, 12);
            case 26:
                long[] jArr37 = new long[5];
                long[] jArr38 = new long[5];
                int i116 = 0;
                for (int i117 = 0; i117 < this.f4599i; i117++) {
                    long j30 = ((i117 ^ i3) - 1) >> 31;
                    for (int i118 = 0; i118 < 5; i118++) {
                        long j31 = jArr37[i118];
                        long[] jArr39 = (long[]) this.j;
                        jArr37[i118] = j31 ^ (jArr39[i116 + i118] & j30);
                        jArr38[i118] = jArr38[i118] ^ (jArr39[(i116 + 5) + i118] & j30);
                    }
                    i116 += 10;
                }
                return new o((S) this.k, new Q(jArr37), new Q(jArr38), S.f4955h, 13);
            case 27:
                long[] jArr40 = new long[5];
                long[] jArr41 = new long[5];
                int i119 = 0;
                for (int i120 = 0; i120 < this.f4599i; i120++) {
                    long j32 = ((i120 ^ i3) - 1) >> 31;
                    for (int i121 = 0; i121 < 5; i121++) {
                        long j33 = jArr40[i121];
                        long[] jArr42 = (long[]) this.j;
                        jArr40[i121] = j33 ^ (jArr42[i119 + i121] & j32);
                        jArr41[i121] = jArr41[i121] ^ (jArr42[(i119 + 5) + i121] & j32);
                    }
                    i119 += 10;
                }
                return new o((T) this.k, new Q(jArr40), new Q(jArr41), T.f4957h, 14);
            case 28:
                long[] jArr43 = new long[7];
                long[] jArr44 = new long[7];
                int i122 = 0;
                for (int i123 = 0; i123 < this.f4599i; i123++) {
                    long j34 = ((i123 ^ i3) - 1) >> 31;
                    for (int i124 = 0; i124 < 7; i124++) {
                        long j35 = jArr43[i124];
                        long[] jArr45 = (long[]) this.j;
                        jArr43[i124] = j35 ^ (jArr45[i122 + i124] & j34);
                        jArr44[i124] = jArr44[i124] ^ (jArr45[(i122 + 7) + i124] & j34);
                    }
                    i122 += 14;
                }
                return new o((V) this.k, new U(jArr43), new U(jArr44), V.f4960h, 15);
            default:
                long[] jArr46 = new long[7];
                long[] jArr47 = new long[7];
                int i125 = 0;
                for (int i126 = 0; i126 < this.f4599i; i126++) {
                    long j36 = ((i126 ^ i3) - 1) >> 31;
                    for (int i127 = 0; i127 < 7; i127++) {
                        long j37 = jArr46[i127];
                        long[] jArr48 = (long[]) this.j;
                        jArr46[i127] = j37 ^ (jArr48[i125 + i127] & j36);
                        jArr47[i127] = jArr47[i127] ^ (jArr48[(i125 + 7) + i127] & j36);
                    }
                    i125 += 14;
                }
                return new o((W) this.k, new U(jArr46), new U(jArr47), W.f4962h, 16);
        }
    }
}
