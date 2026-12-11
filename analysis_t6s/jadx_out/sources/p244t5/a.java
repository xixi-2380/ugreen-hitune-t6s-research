package p244t5;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.datamatrix.decoder.d;
import com.google.zxing.e;
import com.google.zxing.f;
import com.google.zxing.g;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p208q5.b;
import p208q5.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g[] f37731b = new g[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f37732a = new d();

    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
    @Override // com.google.zxing.e
    public final f a(com.google.zxing.a aVar, Map map) throws NotFoundException {
        c cVarA;
        g[] gVarArr;
        d dVar = this.f37732a;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            b bVarA = aVar.a();
            z zVar = new z(bVarA);
            g[] gVarArrB = ((N3.z) zVar.c).b();
            g gVar = gVarArrB[0];
            g gVar2 = gVarArrB[1];
            g gVar3 = gVarArrB[3];
            g gVar4 = gVarArrB[2];
            int iR0 = zVar.r0(gVar, gVar2);
            int iR1 = zVar.r0(gVar2, gVar3);
            int iR2 = zVar.r0(gVar3, gVar4);
            int iR3 = zVar.r0(gVar4, gVar);
            g[] gVarArr2 = {gVar4, gVar, gVar2, gVar3};
            if (iR0 > iR1) {
                gVarArr2[0] = gVar;
                gVarArr2[1] = gVar2;
                gVarArr2[2] = gVar3;
                gVarArr2[3] = gVar4;
                iR0 = iR1;
            }
            if (iR0 > iR2) {
                gVarArr2[0] = gVar2;
                gVarArr2[1] = gVar3;
                gVarArr2[2] = gVar4;
                gVarArr2[3] = gVar;
            } else {
                iR2 = iR0;
            }
            if (iR2 > iR3) {
                gVarArr2[0] = gVar3;
                gVarArr2[1] = gVar4;
                gVarArr2[2] = gVar;
                gVarArr2[3] = gVar2;
            }
            g gVar5 = gVarArr2[0];
            g gVar6 = gVarArr2[1];
            g gVar7 = gVarArr2[2];
            g gVar8 = gVarArr2[3];
            int iR4 = (zVar.r0(gVar5, gVar8) + 1) * 4;
            if (zVar.r0(z.n0(gVar6, gVar7, iR4), gVar5) < zVar.r0(z.n0(gVar7, gVar6, iR4), gVar8)) {
                gVarArr2[0] = gVar5;
                gVarArr2[1] = gVar6;
                gVarArr2[2] = gVar7;
                gVarArr2[3] = gVar8;
            } else {
                gVarArr2[0] = gVar6;
                gVarArr2[1] = gVar7;
                gVarArr2[2] = gVar8;
                gVarArr2[3] = gVar5;
            }
            g gVar9 = gVarArr2[0];
            g gVar10 = gVarArr2[1];
            g gVar11 = gVarArr2[2];
            g gVar12 = gVarArr2[3];
            int iR5 = zVar.r0(gVar9, gVar12);
            g gVarN0 = z.n0(gVar9, gVar10, (zVar.r0(gVar10, gVar12) + 1) * 4);
            g gVarN1 = z.n0(gVar11, gVar10, (iR5 + 1) * 4);
            int iR6 = zVar.r0(gVarN0, gVar12);
            int iR7 = zVar.r0(gVarN1, gVar12);
            float f10 = gVar12.f22156a;
            float f11 = gVar11.f22156a;
            float f12 = gVar10.f22156a;
            float f13 = iR6 + 1;
            float f14 = gVar12.f22157b;
            float f15 = gVar11.f22157b;
            float f16 = gVar10.f22157b;
            g gVar13 = new g(((f11 - f12) / f13) + f10, ((f15 - f16) / f13) + f14);
            float f17 = gVar9.f22156a - f12;
            float f18 = iR7 + 1;
            g gVar14 = new g((f17 / f18) + f10, ((gVar9.f22157b - f16) / f18) + f14);
            if (zVar.f0(gVar13)) {
                if (zVar.f0(gVar14) && zVar.r0(gVarN1, gVar13) + zVar.r0(gVarN0, gVar13) <= zVar.r0(gVarN1, gVar14) + zVar.r0(gVarN0, gVar14)) {
                    gVar13 = gVar14;
                }
            } else if (zVar.f0(gVar14)) {
                gVar13 = gVar14;
            } else {
                gVar13 = null;
            }
            gVarArr2[3] = gVar13;
            if (gVar13 == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            g gVar15 = gVarArr2[0];
            g gVar16 = gVarArr2[1];
            g gVar17 = gVarArr2[2];
            int iR8 = zVar.r0(gVar15, gVar13) + 1;
            g gVarN2 = z.n0(gVar15, gVar16, (zVar.r0(gVar17, gVar13) + 1) * 4);
            g gVarN3 = z.n0(gVar17, gVar16, iR8 * 4);
            int iR9 = zVar.r0(gVarN2, gVar13);
            int i3 = iR9 + 1;
            int iR10 = zVar.r0(gVarN3, gVar13);
            int i10 = iR10 + 1;
            if ((i3 & 1) == 1) {
                i3 = iR9 + 2;
            }
            if ((i10 & 1) == 1) {
                i10 = iR10 + 2;
            }
            float f19 = (((gVar15.f22156a + gVar16.f22156a) + gVar17.f22156a) + gVar13.f22156a) / 4.0f;
            float f20 = (((gVar15.f22157b + gVar16.f22157b) + gVar17.f22157b) + gVar13.f22157b) / 4.0f;
            g gVarH0 = z.h0(gVar15, f19, f20);
            g gVarH1 = z.h0(gVar16, f19, f20);
            g gVarH2 = z.h0(gVar17, f19, f20);
            g gVarH3 = z.h0(gVar13, f19, f20);
            int i11 = i10 * 4;
            int i12 = i3 * 4;
            g[] gVarArr3 = {z.n0(z.n0(gVarH0, gVarH1, i11), gVarH3, i12), z.n0(z.n0(gVarH1, gVarH0, i11), gVarH2, i12), z.n0(z.n0(gVarH2, gVarH3, i11), gVarH1, i12), z.n0(z.n0(gVarH3, gVarH2, i11), gVarH0, i12)};
            g gVar18 = gVarArr3[0];
            g gVar19 = gVarArr3[1];
            g gVar20 = gVarArr3[2];
            g gVar21 = gVarArr3[3];
            int iR11 = zVar.r0(gVar18, gVar21);
            int iMax = iR11 + 1;
            int iR12 = zVar.r0(gVar20, gVar21);
            int i13 = iR12 + 1;
            if ((iMax & 1) == 1) {
                iMax = iR11 + 2;
            }
            if ((i13 & 1) == 1) {
                i13 = iR12 + 2;
            }
            if (iMax * 4 < i13 * 6 && i13 * 4 < iMax * 6) {
                iMax = Math.max(iMax, i13);
                i13 = iMax;
            }
            float f21 = iMax - 0.5f;
            float f22 = i13 - 0.5f;
            cVarA = dVar.a(kotlin.reflect.full.a.V(bVarA, iMax, i13, p208q5.e.a(0.5f, 0.5f, f21, 0.5f, f21, f22, 0.5f, f22, gVar18.f22156a, gVar18.f22157b, gVar21.f22156a, gVar21.f22157b, gVar20.f22156a, gVar20.f22157b, gVar19.f22156a, gVar19.f22157b)));
            gVarArr = new g[]{gVar18, gVar19, gVar20, gVar21};
        } else {
            b bVarA2 = aVar.a();
            int[] iArrF = bVarA2.f();
            int[] iArrD = bVarA2.d();
            if (iArrF == null || iArrD == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i14 = bVarA2.f37401a;
            int i15 = iArrF[0];
            int i16 = iArrF[1];
            while (i15 < i14 && bVarA2.c(i15, i16)) {
                i15++;
            }
            if (i15 == i14) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i17 = iArrF[0];
            int i18 = i15 - i17;
            if (i18 == 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i19 = iArrF[1];
            int i20 = iArrD[1];
            int i21 = ((iArrD[0] - i17) + 1) / i18;
            int i22 = ((i20 - i19) + 1) / i18;
            if (i21 <= 0 || i22 <= 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i23 = i18 / 2;
            int i24 = i19 + i23;
            int i25 = i17 + i23;
            b bVar = new b(i21, i22);
            for (int i26 = 0; i26 < i22; i26++) {
                int i27 = (i26 * i18) + i24;
                for (int i28 = 0; i28 < i21; i28++) {
                    if (bVarA2.c((i28 * i18) + i25, i27)) {
                        bVar.i(i28, i26);
                    }
                }
            }
            cVarA = dVar.a(bVar);
            gVarArr = f37731b;
        }
        f fVar = new f(cVarA.f37405b, cVarA.f37404a, gVarArr, BarcodeFormat.DATA_MATRIX);
        List list = cVarA.c;
        if (list != null) {
            fVar.b(ResultMetadataType.BYTE_SEGMENTS, list);
        }
        String str = cVarA.f37406d;
        if (str != null) {
            fVar.b(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
        }
        fVar.b(ResultMetadataType.ERRORS_CORRECTED, cVarA.f37407e);
        fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]d" + cVarA.j);
        return fVar;
    }

    @Override // com.google.zxing.e
    public final void reset() {
    }
}
