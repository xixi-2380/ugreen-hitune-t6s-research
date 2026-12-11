package com.google.zxing.qrcode.decoder;

import A.n;
import C4.p;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f22237e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g[] f22238f = a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f22240b;
    public final n[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22241d;

    public g(int i3, int[] iArr, n... nVarArr) {
        this.f22239a = i3;
        this.f22240b = iArr;
        this.c = nVarArr;
        n nVar = nVarArr[0];
        int i10 = nVar.f32b;
        int i11 = 0;
        for (p pVar : (p[]) nVar.c) {
            i11 += (pVar.c + i10) * pVar.f619b;
        }
        this.f22241d = i11;
    }

    public static g[] a() {
        int i3 = 1;
        int i10 = 7;
        int i11 = 13;
        int i12 = 16;
        int i13 = 10;
        int i14 = 17;
        g gVar = new g(1, new int[0], new n(i10, new p[]{new p(i3, 19, i10)}, i11), new n(i13, new p[]{new p(i3, i12, i10)}, i11), new n(i11, new p[]{new p(i3, i11, i10)}, i11), new n(i14, new p[]{new p(i3, 9, i10)}, i11));
        n nVar = new n(i13, new p[]{new p(i3, 34, i10)}, i11);
        int i15 = 28;
        int i16 = 22;
        int i17 = 2;
        g gVar2 = new g(2, new int[]{6, 18}, nVar, new n(i12, new p[]{new p(i3, i15, i10)}, i11), new n(i16, new p[]{new p(i3, i16, i10)}, i11), new n(i15, new p[]{new p(i3, i12, i10)}, i11));
        int i18 = 26;
        g gVar3 = new g(3, new int[]{6, 22}, new n(15, new p[]{new p(i3, 55, i10)}, i11), new n(i18, new p[]{new p(i3, 44, i10)}, i11), new n(18, new p[]{new p(i17, i14, i10)}, i11), new n(i16, new p[]{new p(i17, i11, i10)}, i11));
        g gVar4 = new g(4, new int[]{6, 26}, new n(20, new p[]{new p(i3, 80, i10)}, i11), new n(18, new p[]{new p(i17, 32, i10)}, i11), new n(i18, new p[]{new p(i17, 24, i10)}, i11), new n(16, new p[]{new p(4, 9, i10)}, i11));
        int i19 = 2;
        g gVar5 = new g(5, new int[]{6, 30}, new n(26, new p[]{new p(i3, GifError.ERR_D_DATA_TOO_BIG, i10)}, i11), new n(24, new p[]{new p(i19, 43, i10)}, i11), new n(18, new p[]{new p(i19, 15, i10), new p(i19, 16, i10)}, i11), new n(22, new p[]{new p(i19, 11, i10), new p(i19, 12, i10)}, i11));
        int i20 = 4;
        g gVar6 = new g(6, new int[]{6, 34}, new n(18, new p[]{new p(i19, 68, i10)}, i11), new n(16, new p[]{new p(i20, 27, i10)}, i11), new n(24, new p[]{new p(i20, 19, i10)}, i11), new n(28, new p[]{new p(i20, 15, i10)}, i11));
        n nVar2 = new n(20, new p[]{new p(2, 78, i10)}, i11);
        int i21 = 4;
        n nVar3 = new n(18, new p[]{new p(i21, 31, i10)}, i11);
        int i22 = 13;
        n nVar4 = new n(18, new p[]{new p(2, 14, i10), new p(i21, 15, i10)}, i22);
        p[] pVarArr = {new p(i21, i22, i10), new p(1, 14, i10)};
        int i23 = 13;
        g gVar7 = new g(7, new int[]{6, 22, 38}, nVar2, nVar3, nVar4, new n(26, pVarArr, i23));
        int i24 = 2;
        int i25 = 22;
        g gVar8 = new g(8, new int[]{6, 24, 42}, new n(24, new p[]{new p(i24, 97, i10)}, i23), new n(22, new p[]{new p(i24, 38, i10), new p(i24, 39, i10)}, i23), new n(i25, new p[]{new p(4, 18, i10), new p(i24, 19, i10)}, 13), new n(26, new p[]{new p(4, 14, i10), new p(2, 15, i10)}, 13));
        int i26 = 2;
        int i27 = 13;
        int i28 = 4;
        int i29 = 13;
        g gVar9 = new g(9, new int[]{6, 26, 46}, new n(30, new p[]{new p(i26, 116, i10)}, i27), new n(22, new p[]{new p(3, 36, i10), new p(i26, 37, i10)}, i27), new n(20, new p[]{new p(i28, 16, i10), new p(i28, 17, i10)}, 13), new n(24, new p[]{new p(i28, 12, i10), new p(i28, i29, i10)}, i29));
        int i30 = 2;
        int i31 = 13;
        int i32 = 24;
        int i33 = 13;
        g gVar10 = new g(10, new int[]{6, 28, 50}, new n(18, new p[]{new p(i30, 68, i10), new p(i30, 69, i10)}, i31), new n(26, new p[]{new p(4, 43, i10), new p(1, 44, i10)}, i31), new n(i32, new p[]{new p(6, 19, i10), new p(2, 20, i10)}, 13), new n(28, new p[]{new p(6, 15, i10), new p(2, 16, i10)}, i33));
        int i34 = 4;
        int i35 = 13;
        g gVar11 = new g(11, new int[]{6, 30, 54}, new n(20, new p[]{new p(i34, 81, i10)}, i33), new n(30, new p[]{new p(1, 50, i10), new p(i34, 51, i10)}, i33), new n(28, new p[]{new p(i34, 22, i10), new p(i34, 23, i10)}, 13), new n(24, new p[]{new p(3, 12, i10), new p(8, i35, i10)}, i35));
        int i36 = 2;
        int i37 = 13;
        int i38 = 26;
        int i39 = 4;
        int i40 = 13;
        g gVar12 = new g(12, new int[]{6, 32, 58}, new n(24, new p[]{new p(i36, 92, i10), new p(i36, 93, i10)}, i37), new n(22, new p[]{new p(6, 36, i10), new p(i36, 37, i10)}, i37), new n(i38, new p[]{new p(4, 20, i10), new p(6, 21, i10)}, 13), new n(28, new p[]{new p(i10, 14, i10), new p(i39, 15, i10)}, i40));
        n nVar5 = new n(26, new p[]{new p(i39, GifError.ERR_WRONG_RECORD, i10)}, i40);
        n nVar6 = new n(22, new p[]{new p(8, 37, i10), new p(1, 38, i10)}, i40);
        n nVar7 = new n(24, new p[]{new p(8, 20, i10), new p(4, 21, i10)}, 13);
        int i41 = 12;
        int i42 = 13;
        g gVar13 = new g(13, new int[]{6, 34, 62}, nVar5, nVar6, nVar7, new n(22, new p[]{new p(i41, 11, i10), new p(4, i41, i10)}, i42));
        int i43 = 5;
        int i44 = 13;
        g gVar14 = new g(14, new int[]{6, 26, 46, 66}, new n(30, new p[]{new p(3, 115, i10), new p(1, 116, i10)}, i42), new n(24, new p[]{new p(4, 40, i10), new p(i43, 41, i10)}, i42), new n(20, new p[]{new p(11, 16, i10), new p(i43, 17, i10)}, 13), new n(24, new p[]{new p(11, 12, i10), new p(5, i44, i10)}, i44));
        int i45 = 5;
        p[] pVarArr2 = {new p(i45, 87, i10), new p(1, 88, i10)};
        int i46 = 13;
        n nVar8 = new n(22, pVarArr2, i46);
        int i47 = 24;
        n nVar9 = new n(i47, new p[]{new p(i45, 41, i10), new p(i45, 42, i10)}, i46);
        n nVar10 = new n(30, new p[]{new p(i45, i47, i10), new p(i10, 25, i10)}, i46);
        int i48 = 13;
        g gVar15 = new g(15, new int[]{6, 26, 48, 70}, nVar8, nVar9, nVar10, new n(24, new p[]{new p(11, 12, i10), new p(i10, i48, i10)}, i48));
        n nVar11 = new n(24, new p[]{new p(5, 98, i10), new p(1, 99, i10)}, 13);
        n nVar12 = new n(28, new p[]{new p(i10, 45, i10), new p(3, 46, i10)}, 13);
        n nVar13 = new n(24, new p[]{new p(15, 19, i10), new p(2, 20, i10)}, 13);
        int i49 = 13;
        g gVar16 = new g(16, new int[]{6, 26, 50, 74}, nVar11, nVar12, nVar13, new n(30, new p[]{new p(3, 15, i10), new p(i49, 16, i10)}, i49));
        int i50 = 1;
        int i51 = 28;
        n nVar14 = new n(i51, new p[]{new p(i50, GifError.ERR_WRONG_RECORD, i10), new p(5, GifError.ERR_D_DATA_TOO_BIG, i10)}, 13);
        n nVar15 = new n(i51, new p[]{new p(10, 46, i10), new p(i50, 47, i10)}, 13);
        int i52 = 28;
        int i53 = 28;
        g gVar17 = new g(17, new int[]{6, 30, 54, 78}, nVar14, nVar15, new n(i52, new p[]{new p(i50, 22, i10), new p(15, 23, i10)}, 13), new n(i53, new p[]{new p(2, 14, i10), new p(17, 15, i10)}, 13));
        p[] pVarArr3 = {new p(5, 120, i10), new p(1, 121, i10)};
        int i54 = 13;
        g gVar18 = new g(18, new int[]{6, 30, 56, 82}, new n(30, pVarArr3, i54), new n(26, new p[]{new p(9, 43, i10), new p(4, 44, i10)}, i54), new n(28, new p[]{new p(17, 22, i10), new p(1, 23, i10)}, 13), new n(28, new p[]{new p(2, 14, i10), new p(19, 15, i10)}, 13));
        int i55 = 3;
        int i56 = 13;
        n nVar16 = new n(28, new p[]{new p(i55, 113, i10), new p(4, UMErrorCode.E_UM_BE_FILE_OVERSIZE, i10)}, i56);
        n nVar17 = new n(26, new p[]{new p(i55, 44, i10), new p(11, 45, i10)}, i56);
        p[] pVarArr4 = {new p(17, 21, i10), new p(4, 22, i10)};
        int i57 = 13;
        g gVar19 = new g(19, new int[]{6, 30, 58, 86}, nVar16, nVar17, new n(26, pVarArr4, i57), new n(26, new p[]{new p(9, i57, i10), new p(16, 14, i10)}, 13));
        int i58 = 3;
        int i59 = 13;
        n nVar18 = new n(28, new p[]{new p(i58, GifError.ERR_WRONG_RECORD, i10), new p(5, GifError.ERR_D_DATA_TOO_BIG, i10)}, i59);
        n nVar19 = new n(26, new p[]{new p(i58, 41, i10), new p(i59, 42, i10)}, i59);
        n nVar20 = new n(30, new p[]{new p(15, 24, i10), new p(5, 25, i10)}, 13);
        int i60 = 15;
        p[] pVarArr5 = {new p(i60, i60, i10), new p(10, 16, i10)};
        int i61 = 28;
        g gVar20 = new g(20, new int[]{6, 34, 62, 90}, nVar18, nVar19, nVar20, new n(i61, pVarArr5, 13));
        int i62 = 4;
        int i63 = 13;
        int i64 = 17;
        g gVar21 = new g(21, new int[]{6, 28, 50, 72, 94}, new n(i61, new p[]{new p(i62, 116, i10), new p(i62, 117, i10)}, i63), new n(26, new p[]{new p(i64, 42, i10)}, i63), new n(28, new p[]{new p(i64, 22, i10), new p(6, 23, i10)}, 13), new n(30, new p[]{new p(19, 16, i10), new p(6, 17, i10)}, 13));
        p[] pVarArr6 = {new p(2, 111, i10), new p(i10, 112, i10)};
        int i65 = 28;
        int i66 = 13;
        n nVar21 = new n(i65, pVarArr6, i66);
        n nVar22 = new n(i65, new p[]{new p(17, 46, i10)}, i66);
        int i67 = 13;
        g gVar22 = new g(22, new int[]{6, 26, 50, 74, 98}, nVar21, nVar22, new n(30, new p[]{new p(i10, 24, i10), new p(16, 25, i10)}, i67), new n(24, new p[]{new p(34, i67, i10)}, i67));
        n nVar23 = new n(30, new p[]{new p(4, 121, i10), new p(5, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, i10)}, 13);
        int i68 = 28;
        n nVar24 = new n(i68, new p[]{new p(4, 47, i10), new p(14, 48, i10)}, 13);
        int i69 = 30;
        n nVar25 = new n(i69, new p[]{new p(11, 24, i10), new p(14, 25, i10)}, 13);
        int i70 = 16;
        g gVar23 = new g(23, new int[]{6, 30, 54, 78, 102}, nVar23, nVar24, nVar25, new n(30, new p[]{new p(i70, 15, i10), new p(14, i70, i10)}, 13));
        int i71 = 6;
        int[] iArr = {6, 28, 54, 80, GifError.ERR_D_NO_COLOR_MAP};
        int i72 = 13;
        n nVar26 = new n(30, new p[]{new p(i71, 117, i10), new p(4, 118, i10)}, i72);
        n nVar27 = new n(28, new p[]{new p(i71, 45, i10), new p(14, 46, i10)}, i72);
        p pVar = new p(11, 24, i10);
        int i73 = 16;
        int i74 = 30;
        g gVar24 = new g(24, iArr, nVar26, nVar27, new n(i74, new p[]{pVar, new p(i73, 25, i10)}, 13), new n(30, new p[]{new p(i74, i73, i10), new p(2, 17, i10)}, 13));
        int i75 = 8;
        int i76 = 13;
        n nVar28 = new n(26, new p[]{new p(i75, GifError.ERR_D_NO_COLOR_MAP, i10), new p(4, GifError.ERR_WRONG_RECORD, i10)}, i76);
        n nVar29 = new n(28, new p[]{new p(i75, 47, i10), new p(i76, 48, i10)}, i76);
        int i77 = 22;
        n nVar30 = new n(30, new p[]{new p(i10, 24, i10), new p(i77, 25, i10)}, 13);
        p pVar2 = new p(i77, 15, i10);
        int i78 = 13;
        g gVar25 = new g(25, new int[]{6, 32, 58, 84, 110}, nVar28, nVar29, nVar30, new n(30, new p[]{pVar2, new p(i78, 16, i10)}, i78));
        int[] iArr2 = {6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE};
        int i79 = 13;
        n nVar31 = new n(28, new p[]{new p(10, UMErrorCode.E_UM_BE_FILE_OVERSIZE, i10), new p(2, 115, i10)}, i79);
        int i80 = 28;
        g gVar26 = new g(26, iArr2, nVar31, new n(i80, new p[]{new p(19, 46, i10), new p(4, 47, i10)}, i79), new n(28, new p[]{new p(i80, 22, i10), new p(6, 23, i10)}, 13), new n(30, new p[]{new p(33, 16, i10), new p(4, 17, i10)}, 13));
        int i81 = 30;
        int i82 = 13;
        g gVar27 = new g(27, new int[]{6, 34, 62, 90, 118}, new n(i81, new p[]{new p(8, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, i10), new p(4, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, i10)}, i82), new n(28, new p[]{new p(22, 45, i10), new p(3, 46, i10)}, i82), new n(30, new p[]{new p(8, 23, i10), new p(26, 24, i10)}, 13), new n(30, new p[]{new p(12, 15, i10), new p(28, 16, i10)}, 13));
        int i83 = 3;
        int i84 = 13;
        g gVar28 = new g(28, new int[]{6, 26, 50, 74, 98, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL}, new n(30, new p[]{new p(i83, 117, i10), new p(10, 118, i10)}, i84), new n(28, new p[]{new p(i83, 45, i10), new p(23, 46, i10)}, i84), new n(30, new p[]{new p(4, 24, i10), new p(31, 25, i10)}, 13), new n(30, new p[]{new p(11, 15, i10), new p(31, 16, i10)}, 13));
        int i85 = 13;
        g gVar29 = new g(29, new int[]{6, 30, 54, 78, 102, 126}, new n(30, new p[]{new p(i10, 116, i10), new p(i10, 117, i10)}, i85), new n(28, new p[]{new p(21, 45, i10), new p(i10, 46, i10)}, i85), new n(30, new p[]{new p(1, 23, i10), new p(37, 24, i10)}, 13), new n(30, new p[]{new p(19, 15, i10), new p(26, 16, i10)}, 13));
        int i86 = 10;
        int i87 = 13;
        n nVar32 = new n(30, new p[]{new p(5, 115, i10), new p(i86, 116, i10)}, i87);
        n nVar33 = new n(28, new p[]{new p(19, 47, i10), new p(i86, 48, i10)}, i87);
        int i88 = 25;
        int i89 = 30;
        int i90 = 13;
        g gVar30 = new g(30, new int[]{6, 26, 52, 78, 104, 130}, nVar32, nVar33, new n(30, new p[]{new p(15, 24, i10), new p(i88, i88, i10)}, i87), new n(i89, new p[]{new p(23, 15, i10), new p(25, 16, i10)}, i90));
        int[] iArr3 = {6, 30, 56, 82, GifError.ERR_D_DATA_TOO_BIG, 134};
        n nVar34 = new n(i89, new p[]{new p(i90, 115, i10), new p(3, 116, i10)}, i90);
        n nVar35 = new n(28, new p[]{new p(2, 46, i10), new p(29, 47, i10)}, i90);
        n nVar36 = new n(30, new p[]{new p(42, 24, i10), new p(1, 25, i10)}, 13);
        p[] pVarArr7 = {new p(23, 15, i10), new p(28, 16, i10)};
        int i91 = 30;
        int i92 = 13;
        g gVar31 = new g(31, iArr3, nVar34, nVar35, nVar36, new n(i91, pVarArr7, i92));
        g gVar32 = new g(32, new int[]{6, 34, 60, 86, 112, 138}, new n(i91, new p[]{new p(17, 115, i10)}, i92), new n(28, new p[]{new p(10, 46, i10), new p(23, 47, i10)}, i92), new n(30, new p[]{new p(10, 24, i10), new p(35, 25, i10)}, 13), new n(30, new p[]{new p(19, 15, i10), new p(35, 16, i10)}, 13));
        int[] iArr4 = {6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 142};
        p[] pVarArr8 = {new p(17, 115, i10), new p(1, 116, i10)};
        int i93 = 13;
        n nVar37 = new n(30, pVarArr8, i93);
        n nVar38 = new n(28, new p[]{new p(14, 46, i10), new p(21, 47, i10)}, i93);
        n nVar39 = new n(30, new p[]{new p(29, 24, i10), new p(19, 25, i10)}, 13);
        p[] pVarArr9 = {new p(11, 15, i10), new p(46, 16, i10)};
        int i94 = 13;
        g gVar33 = new g(33, iArr4, nVar37, nVar38, nVar39, new n(30, pVarArr9, i94));
        g gVar34 = new g(34, new int[]{6, 34, 62, 90, 118, 146}, new n(30, new p[]{new p(i94, 115, i10), new p(6, 116, i10)}, i94), new n(28, new p[]{new p(14, 46, i10), new p(23, 47, i10)}, i94), new n(30, new p[]{new p(44, 24, i10), new p(i10, 25, i10)}, i94), new n(30, new p[]{new p(59, 16, i10), new p(1, 17, i10)}, 13));
        int i95 = 12;
        int i96 = 13;
        g gVar35 = new g(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new n(30, new p[]{new p(i95, 121, i10), new p(i10, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, i10)}, i96), new n(28, new p[]{new p(i95, 47, i10), new p(26, 48, i10)}, i96), new n(30, new p[]{new p(39, 24, i10), new p(14, 25, i10)}, 13), new n(30, new p[]{new p(22, 15, i10), new p(41, 16, i10)}, 13));
        int[] iArr5 = {6, 24, 50, 76, 102, 128, Opcodes.IFNE};
        int i97 = 6;
        p[] pVarArr10 = {new p(i97, 121, i10), new p(14, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, i10)};
        int i98 = 13;
        g gVar36 = new g(36, iArr5, new n(30, pVarArr10, i98), new n(28, new p[]{new p(i97, 47, i10), new p(34, 48, i10)}, i98), new n(30, new p[]{new p(46, 24, i10), new p(10, 25, i10)}, 13), new n(30, new p[]{new p(2, 15, i10), new p(64, 16, i10)}, 13));
        int[] iArr6 = {6, 28, 54, 80, GifError.ERR_D_NO_COLOR_MAP, OptionNumberRegistry.RESERVED_2, Opcodes.IFLE};
        p[] pVarArr11 = {new p(17, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, i10), new p(4, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, i10)};
        int i99 = 13;
        g gVar37 = new g(37, iArr6, new n(30, pVarArr11, i99), new n(28, new p[]{new p(29, 46, i10), new p(14, 47, i10)}, i99), new n(30, new p[]{new p(49, 24, i10), new p(10, 25, i10)}, 13), new n(30, new p[]{new p(24, 15, i10), new p(46, 16, i10)}, 13));
        int[] iArr7 = {6, 32, 58, 84, 110, OptionNumberRegistry.RESERVED_3, 162};
        p[] pVarArr12 = {new p(4, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, i10), new p(18, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, i10)};
        int i100 = 13;
        g gVar38 = new g(38, iArr7, new n(30, pVarArr12, i100), new n(28, new p[]{new p(i100, 46, i10), new p(32, 47, i10)}, i100), new n(30, new p[]{new p(48, 24, i10), new p(14, 25, i10)}, 13), new n(30, new p[]{new p(42, 15, i10), new p(32, 16, i10)}, 13));
        p[] pVarArr13 = {new p(20, 117, i10), new p(4, 118, i10)};
        int i101 = 13;
        g gVar39 = new g(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new n(30, pVarArr13, i101), new n(28, new p[]{new p(40, 47, i10), new p(i10, 48, i10)}, i101), new n(30, new p[]{new p(43, 24, i10), new p(22, 25, i10)}, 13), new n(30, new p[]{new p(10, 15, i10), new p(67, 16, i10)}, 13));
        int i102 = 13;
        int i103 = 34;
        return new g[]{gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11, gVar12, gVar13, gVar14, gVar15, gVar16, gVar17, gVar18, gVar19, gVar20, gVar21, gVar22, gVar23, gVar24, gVar25, gVar26, gVar27, gVar28, gVar29, gVar30, gVar31, gVar32, gVar33, gVar34, gVar35, gVar36, gVar37, gVar38, gVar39, new g(40, new int[]{6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 142, 170}, new n(30, new p[]{new p(19, 118, i10), new p(6, 119, i10)}, i102), new n(28, new p[]{new p(18, 47, i10), new p(31, 48, i10)}, i102), new n(30, new p[]{new p(i103, 24, i10), new p(i103, 25, i10)}, 13), new n(30, new p[]{new p(20, 15, i10), new p(61, 16, i10)}, 13))};
    }

    public static g b(int i3) {
        int i10 = Integer.MAX_VALUE;
        int i11 = 0;
        for (int i12 = 0; i12 < 34; i12++) {
            int i13 = f22237e[i12];
            if (i13 == i3) {
                return c(i12 + 7);
            }
            int iBitCount = Integer.bitCount(i13 ^ i3);
            if (iBitCount < i10) {
                i11 = i12 + 7;
                i10 = iBitCount;
            }
        }
        if (i10 <= 3) {
            return c(i11);
        }
        return null;
    }

    public static g c(int i3) {
        if (i3 < 1 || i3 > 40) {
            throw new IllegalArgumentException();
        }
        return f22238f[i3 - 1];
    }

    public final String toString() {
        return String.valueOf(this.f22239a);
    }
}
