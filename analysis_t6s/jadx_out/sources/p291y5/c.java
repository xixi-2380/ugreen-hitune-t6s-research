package p291y5;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.bumptech.glide.d;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.f;
import com.google.zxing.g;
import com.google.zxing.oned.h;
import com.google.zxing.oned.rss.expanded.decoders.m;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http.HttpStatusCodesKt;
import p167n.B;
import p279x5.a;
import p279x5.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {
    public static final int[] k = {7, 5, 4, 3, 1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f39356l = {4, 20, 52, 104, 204};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f39357m = {0, 348, 1388, 2948, 3988};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[][] f39358n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[][] f39359o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, Opcodes.GETFIELD, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, OptionNumberRegistry.RESERVED_4, 209, HttpStatusCodesKt.HTTP_RESET_CONTENT}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, OptionNumberRegistry.RESERVED_3, 197, Opcodes.RET, 85, 44, OptionNumberRegistry.RESERVED_2}, new int[]{Opcodes.INVOKEINTERFACE, GattError.GATT_ERROR, 188, 142, 4, 12, 36, GifError.ERR_D_DATA_TOO_BIG}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, Opcodes.IFLE, 52, 156}, new int[]{46, 138, HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE, Opcodes.NEW, 139, HttpStatusCodesKt.HTTP_PARTIAL_CONTENT, 196, 166}, new int[]{76, 17, 51, Opcodes.IFEQ, 37, 111, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, 155}, new int[]{43, 129, Opcodes.ARETURN, GifError.ERR_D_NO_COLOR_MAP, GifError.ERR_WRONG_RECORD, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, Opcodes.RETURN}, new int[]{GifError.ERR_D_NOT_ENOUGH_MEM, 116, 137, 200, Opcodes.GETSTATIC, 112, 125, Command.CMD_NFC_OPERATION}, new int[]{70, Command.CMD_RECEIVE_SPEECH_CANCEL, 208, HttpStatusCodesKt.HTTP_ACCEPTED, Opcodes.INVOKESTATIC, 130, 179, 115}, new int[]{134, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, Opcodes.DCMPL, 31, 93, 68, 204, 190}, new int[]{Opcodes.LCMP, 22, 66, Opcodes.IFNULL, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, Opcodes.IFNE, 40}, new int[]{120, Opcodes.FCMPL, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, HttpStatusCodesKt.HTTP_MULTI_STATUS, Opcodes.IFNONNULL, 175}, new int[]{103, 98, 83, 38, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 131, Opcodes.INVOKEVIRTUAL, 124}, new int[]{161, 61, Opcodes.INVOKESPECIAL, 127, 170, 88, 53, Opcodes.IF_ICMPEQ}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[][] f39360p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f39361g = new ArrayList(11);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f39362h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f39363i = new int[2];
    public boolean j;

    public static f m(List list) {
        S1.c aVar;
        int size = list.size() * 2;
        int i3 = size - 1;
        if (((a) B.a(1, list)).f39353b == null) {
            i3 = size - 2;
        }
        p208q5.a aVar2 = new p208q5.a(i3 * 12);
        int i10 = ((a) list.get(0)).f39353b.f38406a;
        int i11 = 0;
        for (int i12 = 11; i12 >= 0; i12--) {
            if (((1 << i12) & i10) != 0) {
                aVar2.g(i11);
            }
            i11++;
        }
        for (int i13 = 1; i13 < list.size(); i13++) {
            a aVar3 = (a) list.get(i13);
            int i14 = aVar3.f39352a.f38406a;
            for (int i15 = 11; i15 >= 0; i15--) {
                if (((1 << i15) & i14) != 0) {
                    aVar2.g(i11);
                }
                i11++;
            }
            b bVar = aVar3.f39353b;
            if (bVar != null) {
                int i16 = bVar.f38406a;
                for (int i17 = 11; i17 >= 0; i17--) {
                    if (((1 << i17) & i16) != 0) {
                        aVar2.g(i11);
                    }
                    i11++;
                }
            }
        }
        if (aVar2.b(1)) {
            aVar = new com.google.zxing.oned.rss.expanded.decoders.b(aVar2, 2);
        } else if (aVar2.b(2)) {
            int iC = m.c(1, 4, aVar2);
            if (iC == 4) {
                aVar = new com.google.zxing.oned.rss.expanded.decoders.a(aVar2, 0);
            } else if (iC != 5) {
                int iC2 = m.c(1, 5, aVar2);
                if (iC2 == 12) {
                    aVar = new com.google.zxing.oned.rss.expanded.decoders.b(aVar2, 0);
                } else if (iC2 != 13) {
                    switch (m.c(1, 7, aVar2)) {
                        case 56:
                            aVar = new com.google.zxing.oned.rss.expanded.decoders.c(aVar2, "310", "11");
                            break;
                        case 57:
                            aVar = new com.google.zxing.oned.rss.expanded.decoders.c(aVar2, "320", "11");
                            break;
                        case 58:
                            aVar = new com.google.zxing.oned.rss.expanded.decoders.c(aVar2, "310", "13");
                            break;
                        case 59:
                            aVar = new com.google.zxing.oned.rss.expanded.decoders.c(aVar2, "320", "13");
                            break;
                        case 60:
                            aVar = new com.google.zxing.oned.rss.expanded.decoders.c(aVar2, "310", "15");
                            break;
                        case 61:
                            aVar = new com.google.zxing.oned.rss.expanded.decoders.c(aVar2, "320", "15");
                            break;
                        case 62:
                            aVar = new com.google.zxing.oned.rss.expanded.decoders.c(aVar2, "310", "17");
                            break;
                        case 63:
                            aVar = new com.google.zxing.oned.rss.expanded.decoders.c(aVar2, "320", "17");
                            break;
                        default:
                            throw new IllegalStateException("unknown decoder: " + aVar2);
                    }
                } else {
                    aVar = new com.google.zxing.oned.rss.expanded.decoders.b(aVar2, 1);
                }
            } else {
                aVar = new com.google.zxing.oned.rss.expanded.decoders.a(aVar2, 1);
            }
        } else {
            aVar = new com.google.zxing.oned.rss.expanded.decoders.f(aVar2);
        }
        String strQ = aVar.q();
        g[] gVarArr = ((a) list.get(0)).c.c;
        g[] gVarArr2 = ((a) B.a(1, list)).c.c;
        f fVar = new f(strQ, null, new g[]{gVarArr[0], gVarArr[1], gVarArr2[0], gVarArr2[1]}, BarcodeFormat.RSS_EXPANDED);
        fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:16:0x002c A[LOOP:1: B:11:0x0017->B:16:0x002c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0031 A[SYNTHETIC] */
    public static boolean p(ArrayList arrayList, boolean z10) {
        int i3;
        for (int i10 = 0; i10 < 10; i10++) {
            int[] iArr = f39360p[i10];
            int size = arrayList.size();
            int length = iArr.length;
            if (z10) {
                if (size == length) {
                    for (i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((a) arrayList.get(i3)).c.f38408a != iArr[i3]) {
                        }
                    }
                    return true;
                }
                continue;
            } else {
                if (size <= length) {
                    while (i3 < arrayList.size()) {
                        if (((a) arrayList.get(i3)).c.f38408a != iArr[i3]) {
                        }
                    }
                    return true;
                }
                continue;
            }
        }
        return false;
    }

    @Override // com.google.zxing.oned.h
    public final f b(int i3, p208q5.a aVar, Map map) {
        this.j = false;
        try {
            return m(o(aVar, i3));
        } catch (NotFoundException unused) {
            this.j = true;
            return m(o(aVar, i3));
        }
    }

    public final boolean j() {
        ArrayList arrayList = this.f39361g;
        a aVar = (a) arrayList.get(0);
        b bVar = aVar.f39352a;
        b bVar2 = aVar.f39353b;
        if (bVar2 != null) {
            int i3 = bVar2.f38407b;
            int i10 = 2;
            for (int i11 = 1; i11 < arrayList.size(); i11++) {
                a aVar2 = (a) arrayList.get(i11);
                i3 += aVar2.f39352a.f38407b;
                int i12 = i10 + 1;
                b bVar3 = aVar2.f39353b;
                if (bVar3 != null) {
                    i3 += bVar3.f38407b;
                    i10 += 2;
                } else {
                    i10 = i12;
                }
            }
            if (AbstractC1141j.a(i10, 4, 211, i3 % 211) == bVar.f38406a) {
                return true;
            }
        }
        return false;
    }

    public final List k(int i3, ArrayList arrayList) throws NotFoundException {
        while (true) {
            ArrayList arrayList2 = this.f39362h;
            if (i3 >= arrayList2.size()) {
                throw NotFoundException.getNotFoundInstance();
            }
            b bVar = (b) arrayList2.get(i3);
            ArrayList arrayList3 = this.f39361g;
            arrayList3.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.addAll(((b) it.next()).f39354a);
            }
            arrayList3.addAll(bVar.f39354a);
            if (p(arrayList3, false)) {
                if (j()) {
                    return arrayList3;
                }
                ArrayList arrayList4 = new ArrayList(arrayList);
                arrayList4.add(bVar);
                try {
                    return k(i3 + 1, arrayList4);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i3++;
        }
    }

    public final List l(boolean z10) {
        ArrayList arrayList = this.f39362h;
        List listK = null;
        if (arrayList.size() > 25) {
            arrayList.clear();
            return null;
        }
        this.f39361g.clear();
        if (z10) {
            Collections.reverse(arrayList);
        }
        try {
            listK = k(0, new ArrayList());
        } catch (NotFoundException unused) {
        }
        if (z10) {
            Collections.reverse(arrayList);
        }
        return listK;
    }

    public final b n(p208q5.a aVar, p279x5.c cVar, boolean z10, boolean z11) throws NotFoundException {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int[][] iArr;
        int[] iArr2 = this.f38402b;
        Arrays.fill(iArr2, 0);
        if (z11) {
            h.f(cVar.f38409b[0], aVar, iArr2);
        } else {
            h.e(cVar.f38409b[1], aVar, iArr2);
            int i3 = 0;
            for (int length = iArr2.length - 1; i3 < length; length--) {
                int i10 = iArr2[i3];
                iArr2[i3] = iArr2[length];
                iArr2[length] = i10;
                i3++;
            }
        }
        float fU = ve.a.U(iArr2) / 17;
        int[] iArr3 = cVar.f38409b;
        int i11 = cVar.f38408a;
        float f10 = (iArr3[1] - iArr3[0]) / 15.0f;
        if (Math.abs(fU - f10) / f10 > 0.3f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i12 = 0;
        while (true) {
            int length2 = iArr2.length;
            float[] fArr = this.f38403d;
            float[] fArr2 = this.c;
            int[] iArr4 = this.f38405f;
            int[] iArr5 = this.f38404e;
            if (i12 >= length2) {
                int iU = ve.a.U(iArr5);
                int iU2 = ve.a.U(iArr4);
                if (iU > 13) {
                    z12 = false;
                    z13 = true;
                } else if (iU < 4) {
                    z13 = false;
                    z12 = true;
                } else {
                    z12 = false;
                    z13 = false;
                }
                if (iU2 > 13) {
                    z14 = false;
                    z15 = true;
                } else if (iU2 < 4) {
                    z15 = false;
                    z14 = true;
                } else {
                    z14 = false;
                    z15 = false;
                }
                int i13 = (iU + iU2) - 17;
                boolean z16 = (iU & 1) == 1;
                boolean z17 = (iU2 & 1) == 0;
                boolean z18 = z12;
                boolean z19 = z13;
                boolean z20 = z14;
                boolean z21 = z15;
                if (i13 != -1) {
                    if (i13 != 0) {
                        if (i13 != 1) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        if (z16) {
                            if (z17) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            z19 = true;
                        } else {
                            if (!z17) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            z21 = true;
                        }
                    } else if (z16) {
                        if (!z17) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        if (iU < iU2) {
                            z18 = true;
                            z21 = true;
                        } else {
                            z19 = true;
                            z20 = true;
                        }
                    } else if (z17) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (z16) {
                    if (z17) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z18 = true;
                } else {
                    if (!z17) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z20 = true;
                }
                if (z18) {
                    if (z19) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    a.h(iArr5, fArr2);
                }
                if (z19) {
                    a.g(iArr5, fArr2);
                }
                if (z20) {
                    if (z21) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    a.h(iArr4, fArr2);
                }
                if (z21) {
                    a.g(iArr4, fArr);
                }
                int i14 = (((i11 * 4) + (z10 ? 0 : 2)) + (!z11 ? 1 : 0)) - 1;
                int length3 = iArr5.length - 1;
                int i15 = 0;
                int i16 = 0;
                while (true) {
                    iArr = f39359o;
                    if (length3 < 0) {
                        break;
                    }
                    if (i11 != 0 || !z10 || !z11) {
                        i15 += iArr5[length3] * iArr[i14][length3 * 2];
                    }
                    i16 += iArr5[length3];
                    length3--;
                }
                int i17 = 0;
                for (int length4 = iArr4.length - 1; length4 >= 0; length4--) {
                    if (i11 != 0 || !z10 || !z11) {
                        i17 += iArr4[length4] * iArr[i14][(length4 * 2) + 1];
                    }
                }
                int i18 = i15 + i17;
                if ((i16 & 1) != 0 || i16 > 13 || i16 < 4) {
                    throw NotFoundException.getNotFoundInstance();
                }
                int i19 = (13 - i16) / 2;
                int i20 = k[i19];
                return new b((d.K(iArr5, i20, true) * f39356l[i19]) + d.K(iArr4, 9 - i20, false) + f39357m[i19], i18);
            }
            float f11 = (iArr2[i12] * 1.0f) / fU;
            int i21 = (int) (0.5f + f11);
            if (i21 < 1) {
                if (f11 < 0.3f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i21 = 1;
            } else if (i21 > 8) {
                if (f11 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i21 = 8;
            }
            int i22 = i12 / 2;
            if ((i12 & 1) == 0) {
                iArr5[i22] = i21;
                fArr2[i22] = f11 - i21;
            } else {
                iArr4[i22] = i21;
                fArr[i22] = f11 - i21;
            }
            i12++;
        }
    }

    public final List o(p208q5.a aVar, int i3) throws NotFoundException {
        boolean zEquals;
        boolean z10;
        ArrayList arrayList = this.f39361g;
        arrayList.clear();
        boolean z11 = false;
        while (!z11) {
            try {
                arrayList.add(q(aVar, arrayList, i3));
            } catch (NotFoundException e10) {
                if (arrayList.isEmpty()) {
                    throw e10;
                }
                z11 = true;
            }
        }
        if (j() && p(arrayList, true)) {
            return arrayList;
        }
        ArrayList arrayList2 = this.f39362h;
        boolean zIsEmpty = arrayList2.isEmpty();
        int i10 = 0;
        boolean zEquals2 = false;
        while (true) {
            if (i10 >= arrayList2.size()) {
                zEquals = false;
                break;
            }
            b bVar = (b) arrayList2.get(i10);
            int i11 = bVar.f39355b;
            ArrayList arrayList3 = bVar.f39354a;
            if (i11 > i3) {
                zEquals = arrayList3.equals(arrayList);
                break;
            }
            zEquals2 = arrayList3.equals(arrayList);
            i10++;
        }
        if (!zEquals && !zEquals2) {
            Iterator it = arrayList2.iterator();
            loop2: while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                b bVar2 = (b) it.next();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = true;
                        break loop2;
                    }
                    a aVar2 = (a) it2.next();
                    Iterator it3 = bVar2.f39354a.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (aVar2.equals((a) it3.next())) {
                            }
                        }
                    }
                }
            }
            if (!z10) {
                arrayList2.add(i10, new b(i3, arrayList));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    b bVar3 = (b) it4.next();
                    if (bVar3.f39354a.size() != arrayList.size()) {
                        Iterator it5 = bVar3.f39354a.iterator();
                        do {
                            if (!it5.hasNext()) {
                                it4.remove();
                                break;
                            }
                        } while (arrayList.contains((a) it5.next()));
                    }
                }
            }
        }
        if (!zIsEmpty) {
            List listL = l(false);
            if (listL != null) {
                return listL;
            }
            List listL2 = l(true);
            if (listL2 != null) {
                return listL2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:114:0x0221  */
    /* JADX WARN: Code duplicated, block: B:124:0x023f A[LOOP:0: B:10:0x001c->B:124:0x023f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01d9  */
    public final a q(p208q5.a aVar, ArrayList arrayList, int i3) throws NotFoundException {
        int i10;
        int i11;
        int i12;
        int iD;
        int i13;
        int[] iArr;
        p279x5.c cVar;
        int iC;
        b bVarN;
        int i14;
        int[] iArr2;
        int i15 = 2;
        int i16 = 0;
        int i17 = 1;
        boolean z10 = arrayList.size() % 2 == 0;
        if (this.j) {
            z10 = !z10;
        }
        int i18 = -1;
        boolean z11 = true;
        b bVarN2 = null;
        while (true) {
            int[] iArr3 = this.f38401a;
            iArr3[i16] = i16;
            iArr3[i17] = i16;
            iArr3[i15] = i16;
            int i19 = 3;
            iArr3[3] = i16;
            int i20 = aVar.f37400b;
            int i21 = i18 >= 0 ? i18 : arrayList.isEmpty() ? i16 : ((a) AbstractC1141j.k(i17, arrayList)).c.f38409b[i17];
            int i22 = arrayList.size() % i15 != 0 ? i17 : i16;
            int i23 = i15;
            if (this.j) {
                i22 ^= 1;
            }
            int i24 = i16;
            while (i21 < i20) {
                boolean zB = aVar.b(i21);
                int i25 = !zB;
                if (zB) {
                    i24 = i25;
                    break;
                }
                i21++;
                i24 = i25;
            }
            int i26 = i16;
            int i27 = i21;
            while (true) {
                if (i21 >= i20) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i10 = i16;
                if (aVar.b(i21) != i24) {
                    iArr3[i26] = iArr3[i26] + i17;
                    i11 = i17;
                    i19 = i19;
                } else {
                    if (i26 == i19) {
                        if (i22 != 0) {
                            int length = iArr3.length;
                            int i28 = i10;
                            while (true) {
                                i12 = i17;
                                if (i28 >= length / 2) {
                                    break;
                                }
                                int i29 = iArr3[i28];
                                int i30 = (length - i28) - 1;
                                iArr3[i28] = iArr3[i30];
                                iArr3[i30] = i29;
                                i28++;
                                i17 = i12;
                            }
                        } else {
                            i12 = i17;
                        }
                        if (a.i(iArr3)) {
                            break;
                        }
                        if (i22 != 0) {
                            int length2 = iArr3.length;
                            for (int i31 = 0; i31 < length2 / 2; i31++) {
                                int i32 = iArr3[i31];
                                int i33 = (length2 - i31) - 1;
                                iArr3[i31] = iArr3[i33];
                                iArr3[i33] = i32;
                            }
                        }
                        i11 = 1;
                        i10 = 0;
                        i27 = iArr3[0] + iArr3[1] + i27;
                        iArr3[0] = iArr3[i23];
                        iArr3[1] = iArr3[i19];
                        iArr3[i23] = 0;
                        iArr3[i19] = 0;
                        i26--;
                    } else {
                        i11 = i17;
                        i19 = i19;
                        i26++;
                    }
                    iArr3[i26] = i11;
                    i24 ^= 1;
                }
                i21++;
                i16 = i10;
                i19 = i19;
                i17 = i11;
            }
            int[] iArr4 = this.f39363i;
            iArr4[i10] = i27;
            iArr4[i12] = i21;
            if (z10) {
                int i34 = i27 - 1;
                while (i34 >= 0 && !aVar.b(i34)) {
                    i34--;
                }
                i27 = i34 + 1;
                i13 = iArr4[i10] - i27;
                iD = iArr4[i12];
            } else {
                iD = aVar.d(i21 + 1);
                i13 = iD - iArr4[i12];
            }
            int i35 = i27;
            System.arraycopy(iArr3, i10, iArr3, i12, iArr3.length - 1);
            iArr3[i10] = i13;
            try {
                int[][] iArr5 = f39358n;
                int i36 = 0;
                while (true) {
                    if (i36 >= 6) {
                        iArr = iArr4;
                        try {
                            throw NotFoundException.getNotFoundInstance();
                        } catch (NotFoundException unused) {
                        }
                    } else if (h.d(iArr3, iArr5[i36], 0.45f) < 0.2f) {
                        if (!arrayList.isEmpty()) {
                            int i37 = 0;
                            while (true) {
                                if (i37 < 10) {
                                    int[] iArr6 = f39360p[i37];
                                    if (arrayList.size() + 1 <= iArr6.length) {
                                        int size = arrayList.size();
                                        while (true) {
                                            if (size < iArr6.length) {
                                                if (iArr6[size] == i36) {
                                                    int i38 = 0;
                                                    while (true) {
                                                        if (i38 < arrayList.size()) {
                                                            iArr2 = iArr4;
                                                            if (iArr6[(size - i38) - 1] == ((a) arrayList.get((arrayList.size() - i38) - 1)).c.f38408a) {
                                                                i38++;
                                                                iArr4 = iArr2;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iArr2 = iArr4;
                                                }
                                                size++;
                                                iArr4 = iArr2;
                                                i36 = i36;
                                                i35 = i35;
                                                iD = iD;
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                    i37++;
                                    iArr4 = iArr4;
                                    i36 = i36;
                                    i35 = i35;
                                    iD = iD;
                                } else {
                                    iArr = iArr4;
                                }
                            }
                        }
                        iArr = iArr4;
                        if (!arrayList.isEmpty()) {
                            int[] iArr7 = ((a) AbstractC1141j.k(1, arrayList)).c.f38409b;
                            int i39 = iArr7[0];
                            int i40 = iArr7[1];
                            float f10 = ((i40 - i39) / 15.0f) * 17.0f;
                            float f11 = i40;
                            float f12 = f10 * 2.0f;
                            float f13 = (0.9f * f12) + f11;
                            float f14 = (f12 * 1.1f) + f11;
                            float f15 = i35;
                            if (f15 < f13 || f15 > f14) {
                            }
                            if (cVar == null) {
                                i14 = iArr[0];
                                if (aVar.b(i14)) {
                                    iC = aVar.c(aVar.d(i14));
                                } else {
                                    iC = aVar.d(aVar.c(i14));
                                }
                            } else {
                                try {
                                    bVarN2 = n(aVar, cVar, z10, true);
                                    z11 = false;
                                } catch (NotFoundException unused2) {
                                    int i41 = iArr[0];
                                    iC = aVar.b(i41) ? aVar.c(aVar.d(i41)) : aVar.d(aVar.c(i41));
                                    i18 = iC;
                                }
                                if (!z11) {
                                    if (arrayList.isEmpty() && ((a) AbstractC1141j.k(1, arrayList)).f39353b == null) {
                                        throw NotFoundException.getNotFoundInstance();
                                    }
                                    try {
                                        bVarN = n(aVar, cVar, z10, false);
                                    } catch (NotFoundException unused3) {
                                        bVarN = null;
                                    }
                                    return new a(bVarN2, bVarN, cVar);
                                }
                                i15 = i23;
                                i16 = 0;
                                i17 = 1;
                            }
                            i18 = iC;
                            if (!z11) {
                                if (arrayList.isEmpty()) {
                                }
                                bVarN = n(aVar, cVar, z10, false);
                                return new a(bVarN2, bVarN, cVar);
                            }
                            i15 = i23;
                            i16 = 0;
                            i17 = 1;
                        }
                        cVar = new p279x5.c(i36, i35, iD, i3, new int[]{i35, iD});
                        if (cVar == null) {
                            i14 = iArr[0];
                            if (aVar.b(i14)) {
                                iC = aVar.c(aVar.d(i14));
                            } else {
                                iC = aVar.d(aVar.c(i14));
                            }
                        } else {
                            bVarN2 = n(aVar, cVar, z10, true);
                            z11 = false;
                            if (!z11) {
                                if (arrayList.isEmpty()) {
                                }
                                bVarN = n(aVar, cVar, z10, false);
                                return new a(bVarN2, bVarN, cVar);
                            }
                            i15 = i23;
                            i16 = 0;
                            i17 = 1;
                        }
                        i18 = iC;
                        if (!z11) {
                            if (arrayList.isEmpty()) {
                            }
                            bVarN = n(aVar, cVar, z10, false);
                            return new a(bVarN2, bVarN, cVar);
                        }
                        i15 = i23;
                        i16 = 0;
                        i17 = 1;
                    } else {
                        i36++;
                    }
                    cVar = null;
                    if (cVar == null) {
                        i14 = iArr[0];
                        if (aVar.b(i14)) {
                            iC = aVar.c(aVar.d(i14));
                        } else {
                            iC = aVar.d(aVar.c(i14));
                        }
                    } else {
                        bVarN2 = n(aVar, cVar, z10, true);
                        z11 = false;
                        if (!z11) {
                            if (arrayList.isEmpty()) {
                            }
                            bVarN = n(aVar, cVar, z10, false);
                            return new a(bVarN2, bVarN, cVar);
                        }
                        i15 = i23;
                        i16 = 0;
                        i17 = 1;
                    }
                    i18 = iC;
                    if (!z11) {
                        if (arrayList.isEmpty()) {
                        }
                        bVarN = n(aVar, cVar, z10, false);
                        return new a(bVarN2, bVarN, cVar);
                    }
                    i15 = i23;
                    i16 = 0;
                    i17 = 1;
                }
            } catch (NotFoundException unused4) {
            }
        }
    }

    @Override // com.google.zxing.oned.h, com.google.zxing.e
    public final void reset() {
        this.f39361g.clear();
        this.f39362h.clear();
    }
}
