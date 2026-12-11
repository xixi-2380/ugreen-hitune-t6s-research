package p147l5;

import C4.p;
import N3.z;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.g;
import com.ugreen.unisdk.h6magic.utlis.f;
import com.yalantis.ucrop.view.CropImageView;
import p208q5.b;
import p208q5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f35635g = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f35636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35637b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35640f;

    public a(b bVar) {
        this.f35636a = bVar;
    }

    public static g[] b(g[] gVarArr, int i3, int i10) {
        float f10 = i10 / (i3 * 2.0f);
        g gVar = gVarArr[0];
        float f11 = gVar.f22156a;
        g gVar2 = gVarArr[2];
        float f12 = gVar2.f22156a;
        float f13 = f11 - f12;
        float f14 = gVar.f22157b;
        float f15 = gVar2.f22157b;
        float f16 = f14 - f15;
        float f17 = (f11 + f12) / 2.0f;
        float f18 = (f14 + f15) / 2.0f;
        float f19 = f13 * f10;
        float f20 = f16 * f10;
        g gVar3 = new g(f17 + f19, f18 + f20);
        g gVar4 = new g(f17 - f19, f18 - f20);
        g gVar5 = gVarArr[1];
        float f21 = gVar5.f22156a;
        g gVar6 = gVarArr[3];
        float f22 = gVar6.f22156a;
        float f23 = f21 - f22;
        float f24 = gVar5.f22157b;
        float f25 = gVar6.f22157b;
        float f26 = f24 - f25;
        float f27 = (f21 + f22) / 2.0f;
        float f28 = (f24 + f25) / 2.0f;
        float f29 = f23 * f10;
        float f30 = f10 * f26;
        return new g[]{gVar3, new g(f27 + f29, f28 + f30), gVar4, new g(f27 - f29, f28 - f30)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p135k5.a a(boolean z10) throws NotFoundException {
        g gVarB;
        g gVar;
        g gVar2;
        g gVar3;
        int iR;
        int iR2;
        char c;
        g gVarB2;
        g gVarB3;
        g gVar4;
        g gVar5;
        p pVar;
        boolean z11;
        p pVar2;
        p pVar3;
        p pVar4;
        int i3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j;
        int i16;
        b bVar = this.f35636a;
        int i17 = -1;
        int i18 = 1;
        try {
            try {
                g[] gVarArrB = new z(bVar).b();
                gVar2 = gVarArrB[0];
                gVar3 = gVarArrB[1];
                gVar = gVarArrB[2];
                gVarB = gVarArrB[3];
                while (true) {
                    i3 = pVar4.c;
                    i10 = pVar4.f619b;
                    i11 = pVar.c;
                    char c10 = c;
                    i12 = pVar.f619b;
                    if (this.f35639e >= 9) {
                        i13 = i18;
                        break;
                    }
                    p pVarE = e(pVar, z11, i18, i17);
                    int i19 = pVarE.c;
                    int i20 = pVarE.f619b;
                    p pVarE2 = e(pVar2, z11, i18, i18);
                    p pVarE3 = e(pVar3, z11, i17, i18);
                    p pVarE4 = e(pVar4, z11, i17, i17);
                    int i21 = pVarE4.c;
                    i13 = i18;
                    int i22 = pVarE4.f619b;
                    boolean z12 = z11;
                    if (this.f35639e > 2) {
                        double dW = (ve.a.w(i22, i21, i20, i19) * this.f35639e) / (ve.a.w(i10, i3, i12, i11) * (this.f35639e + 2));
                        if (dW < 0.75d || dW > 1.25d) {
                            break;
                        }
                        p pVar5 = new p(Math.max(0, i20 - 3), Math.min(bVar.f37402b - 1, i19 + 3), 8);
                        p pVar6 = new p(Math.max(0, pVarE2.f619b - 3), Math.max(0, pVarE2.c - 3), 8);
                        p pVar7 = new p(Math.min(bVar.f37401a - 1, pVarE3.f619b + 3), Math.max(0, Math.min(bVar.f37402b - 1, pVarE3.c - 3)), 8);
                        p pVar8 = new p(Math.min(bVar.f37401a - 1, i22 + 3), Math.min(bVar.f37402b - 1, i21 + 3), 8);
                        int iC = c(pVar8, pVar5);
                        if (iC == 0 || c(pVar5, pVar6) != iC || c(pVar6, pVar7) != iC || c(pVar7, pVar8) != iC) {
                            break;
                        }
                    }
                    z11 = !z12;
                    this.f35639e++;
                    pVar3 = pVarE3;
                    c = c10;
                    pVar = pVarE;
                    i18 = i13;
                    pVar4 = pVarE4;
                    pVar2 = pVarE2;
                    i17 = -1;
                }
            } catch (NotFoundException unused) {
                int i23 = bVar.f37401a / 2;
                int i24 = bVar.f37402b / 2;
                int i25 = i23 + 7;
                int i26 = i24 - 7;
                g gVarB4 = e(new p(i25, i26, 8), false, 1, -1).b();
                int i27 = i24 + 7;
                g gVarB5 = e(new p(i25, i27, 8), false, 1, 1).b();
                int i28 = i23 - 7;
                g gVarB6 = e(new p(i28, i27, 8), false, -1, 1).b();
                gVarB = e(new p(i28, i26, 8), false, -1, -1).b();
                gVar = gVarB6;
                gVar2 = gVarB4;
                gVar3 = gVarB5;
            }
            g[] gVarArrB2 = new z(bVar, 15, iR, iR2).b();
            gVar5 = gVarArrB2[0];
            gVar4 = gVarArrB2[1];
            gVarB2 = gVarArrB2[2];
            gVarB3 = gVarArrB2[3];
        } catch (NotFoundException unused2) {
            int i29 = iR + 7;
            int i30 = iR2 - 7;
            g gVarB7 = e(new p(i29, i30, 8), false, 1, -1).b();
            int i31 = iR2 + 7;
            g gVarB8 = e(new p(i29, i31, 8), false, 1, 1).b();
            int i32 = iR - 7;
            gVarB2 = e(new p(i32, i31, 8), false, -1, 1).b();
            gVarB3 = e(new p(i32, i30, 8), false, -1, -1).b();
            gVar4 = gVarB8;
            gVar5 = gVarB7;
        }
        iR = ve.a.R((((gVar2.f22156a + gVarB.f22156a) + gVar3.f22156a) + gVar.f22156a) / 4.0f);
        iR2 = ve.a.R((((gVar2.f22157b + gVarB.f22157b) + gVar3.f22157b) + gVar.f22157b) / 4.0f);
        c = 15;
        pVar = new p(ve.a.R((((gVar5.f22156a + gVarB3.f22156a) + gVar4.f22156a) + gVarB2.f22156a) / 4.0f), ve.a.R((((gVar5.f22157b + gVarB3.f22157b) + gVar4.f22157b) + gVarB2.f22157b) / 4.0f), 8);
        this.f35639e = 1;
        z11 = true;
        pVar2 = pVar;
        pVar3 = pVar2;
        pVar4 = pVar3;
        int i33 = this.f35639e;
        if (i33 != 5 && i33 != 7) {
            throw NotFoundException.getNotFoundInstance();
        }
        this.f35637b = i33 == 5 ? i13 : 0;
        int i34 = i33 * 2;
        g[] gVarArrB3 = b(new g[]{new g(i12 + 0.5f, i11 - 0.5f), new g(pVar2.f619b + 0.5f, pVar2.c + 0.5f), new g(pVar3.f619b - 0.5f, pVar3.c + 0.5f), new g(i10 - 0.5f, i3 - 0.5f)}, i34 - 3, i34);
        if (z10) {
            g gVar6 = gVarArrB3[0];
            gVarArrB3[0] = gVarArrB3[2];
            gVarArrB3[2] = gVar6;
        }
        if (!g(gVarArrB3[0]) || !g(gVarArrB3[i13]) || !g(gVarArrB3[2]) || !g(gVarArrB3[r2])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i35 = this.f35639e * 2;
        int[] iArr = {h(gVarArrB3[0], gVarArrB3[i13], i35), h(gVarArrB3[i13], gVarArrB3[2], i35), h(gVarArrB3[2], gVarArrB3[r2], i35), h(gVarArrB3[3], gVarArrB3[0], i35)};
        int i36 = 0;
        for (int i37 = 0; i37 < 4; i37++) {
            int i38 = iArr[i37];
            i36 = (i36 << 3) + ((i38 >> (i35 - 2)) << 1) + (i38 & 1);
        }
        int i39 = ((i36 & 1) << 11) + (i36 >> 1);
        for (int i40 = 0; i40 < 4; i40++) {
            if (Integer.bitCount(f35635g[i40] ^ i39) <= 2) {
                this.f35640f = i40;
                long j2 = 0;
                int i41 = 0;
                while (true) {
                    i14 = 10;
                    if (i41 >= 4) {
                        break;
                    }
                    int i42 = iArr[(this.f35640f + i41) % 4];
                    if (this.f35637b) {
                        j = j2 << 7;
                        i16 = (i42 >> 1) & 127;
                    } else {
                        j = j2 << 10;
                        i16 = ((i42 >> 2) & 992) + ((i42 >> 1) & 31);
                    }
                    j2 = j + ((long) i16);
                    i41++;
                }
                if (this.f35637b) {
                    i14 = 7;
                    i15 = 2;
                } else {
                    i15 = 4;
                }
                int i43 = i14 - i15;
                int[] iArr2 = new int[i14];
                for (int i44 = i14 - 1; i44 >= 0; i44--) {
                    iArr2[i44] = ((int) j2) & 15;
                    j2 >>= 4;
                }
                try {
                    int iG = new f(p232s5.a.k, 20).g(i43, iArr2);
                    int i45 = 0;
                    for (int i46 = 0; i46 < i15; i46++) {
                        i45 = (i45 << 4) + iArr2[i46];
                    }
                    if (this.f35637b) {
                        this.c = (i45 >> 6) + 1;
                        this.f35638d = (i45 & 63) + 1;
                    } else {
                        this.c = (i45 >> 11) + 1;
                        this.f35638d = (i45 & 2047) + 1;
                    }
                    int i47 = this.f35640f;
                    g gVar7 = gVarArrB3[i47 % 4];
                    g gVar8 = gVarArrB3[(i47 + 1) % 4];
                    g gVar9 = gVarArrB3[(i47 + 2) % 4];
                    g gVar10 = gVarArrB3[(i47 + 3) % 4];
                    int iD = d();
                    float f10 = iD / 2.0f;
                    float f11 = this.f35639e;
                    float f12 = f10 - f11;
                    float f13 = f10 + f11;
                    return new p135k5.a(kotlin.reflect.full.a.V(bVar, iD, iD, e.a(f12, f12, f13, f12, f13, f13, f12, f13, gVar7.f22156a, gVar7.f22157b, gVar8.f22156a, gVar8.f22157b, gVar9.f22156a, gVar9.f22157b, gVar10.f22156a, gVar10.f22157b)), b(gVarArrB3, this.f35639e * 2, d()), this.f35637b, this.f35638d, this.c, iG);
                } catch (ReedSolomonException unused3) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final int c(p pVar, p pVar2) {
        int i3 = pVar.f619b;
        int i10 = pVar.c;
        int i11 = pVar2.f619b;
        int i12 = pVar2.c;
        float fW = ve.a.w(i3, i10, i11, i12);
        if (fW != CropImageView.DEFAULT_ASPECT_RATIO) {
            float f10 = (i11 - i3) / fW;
            float f11 = (i12 - i10) / fW;
            float f12 = i3;
            float f13 = i10;
            b bVar = this.f35636a;
            boolean zC = bVar.c(i3, i10);
            int iFloor = (int) Math.floor(fW);
            int i13 = 0;
            for (int i14 = 0; i14 < iFloor; i14++) {
                if (bVar.c(ve.a.R(f12), ve.a.R(f13)) != zC) {
                    i13++;
                }
                f12 += f10;
                f13 += f11;
            }
            float f14 = i13 / fW;
            if (f14 <= 0.1f || f14 >= 0.9f) {
                return (f14 <= 0.1f) == zC ? 1 : -1;
            }
        }
        return 0;
    }

    public final int d() {
        if (this.f35637b) {
            return (this.c * 4) + 11;
        }
        int i3 = this.c;
        return ((((i3 * 2) + 6) / 15) * 2) + (i3 * 4) + 15;
    }

    public final p e(p pVar, boolean z10, int i3, int i10) {
        b bVar;
        int i11 = pVar.f619b + i3;
        int i12 = pVar.c;
        while (true) {
            i12 += i10;
            boolean zF = f(i11, i12);
            bVar = this.f35636a;
            if (!zF || bVar.c(i11, i12) != z10) {
                break;
            }
            i11 += i3;
        }
        int i13 = i11 - i3;
        int i14 = i12 - i10;
        while (f(i13, i14) && bVar.c(i13, i14) == z10) {
            i13 += i3;
        }
        int i15 = i13 - i3;
        while (f(i15, i14) && bVar.c(i15, i14) == z10) {
            i14 += i10;
        }
        return new p(i15, i14 - i10, 8);
    }

    public final boolean f(int i3, int i10) {
        if (i3 < 0) {
            return false;
        }
        b bVar = this.f35636a;
        return i3 < bVar.f37401a && i10 >= 0 && i10 < bVar.f37402b;
    }

    public final boolean g(g gVar) {
        return f(ve.a.R(gVar.f22156a), ve.a.R(gVar.f22157b));
    }

    public final int h(g gVar, g gVar2, int i3) {
        float f10 = gVar.f22156a;
        float f11 = gVar.f22157b;
        float f12 = gVar2.f22156a;
        float f13 = gVar2.f22157b;
        float fV = ve.a.v(f10, f11, f12, f13);
        float f14 = fV / i3;
        float f15 = gVar.f22156a;
        float f16 = ((gVar2.f22156a - f15) * f14) / fV;
        float f17 = ((f13 - f11) * f14) / fV;
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            float f18 = i11;
            if (this.f35636a.c(ve.a.R((f18 * f16) + f15), ve.a.R((f18 * f17) + f11))) {
                i10 |= 1 << ((i3 - i11) - 1);
            }
        }
        return i10;
    }
}
