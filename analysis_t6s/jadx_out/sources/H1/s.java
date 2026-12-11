package H1;

import android.graphics.Color;
import android.view.animation.Interpolator;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.az;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2399a = com.airbnb.lottie.parser.moshi.a.a("nm", "ind", "refId", MapBundleKey.MapObjKey.OBJ_TYPE, "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", az.aH, "ef", "sr", "st", "w", LinkFormat.HOST, "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2400b = com.airbnb.lottie.parser.moshi.a.a(LinkFormat.DOMAIN, az.av);
    public static final com.airbnb.lottie.parser.moshi.a c = com.airbnb.lottie.parser.moshi.a.a(MapBundleKey.MapObjKey.OBJ_TYPE, "nm");

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static F1.f a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        boolean z10;
        Float f10;
        String str;
        float f11;
        byte b10;
        byte b11;
        Float f12;
        String str2;
        String str3;
        Float f13;
        D1.b bVar;
        D1.b bVar2;
        D1.b bVar3;
        Float fValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        Float fValueOf2 = Float.valueOf(1.0f);
        Layer$MatteType layer$MatteType = Layer$MatteType.NONE;
        LBlendMode lBlendMode = LBlendMode.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.c();
        boolean z11 = false;
        Layer$MatteType layer$MatteType2 = layer$MatteType;
        LBlendMode lBlendMode2 = lBlendMode;
        float fR = 0.0f;
        float fR2 = 0.0f;
        float fR3 = 0.0f;
        float fR4 = 0.0f;
        float fR5 = 0.0f;
        boolean z12 = false;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        boolean zN = false;
        D1.f fVar = null;
        Layer$LayerType layer$LayerType = null;
        String strW = null;
        Ac.e eVar = null;
        U2.a aVar = null;
        D1.a aVar2 = null;
        A3.a aVar3 = null;
        D1.b bVarQ = null;
        float fR6 = 1.0f;
        long jV = 0;
        String strW2 = null;
        String strW3 = "UNSET";
        long jV2 = -1;
        while (cVar.m()) {
            boolean z13 = true;
            switch (cVar.F(f2399a)) {
                case 0:
                    strW3 = cVar.w();
                    break;
                case 1:
                    f10 = fValueOf;
                    str = strW2;
                    jV = cVar.v();
                    strW2 = str;
                    fValueOf = f10;
                    break;
                case 2:
                    strW = cVar.w();
                    break;
                case 3:
                    f10 = fValueOf;
                    str = strW2;
                    f11 = fR6;
                    int iV = cVar.v();
                    layer$LayerType = Layer$LayerType.UNKNOWN;
                    if (iV < layer$LayerType.ordinal()) {
                        layer$LayerType = Layer$LayerType.values()[iV];
                    }
                    fR6 = f11;
                    strW2 = str;
                    fValueOf = f10;
                    break;
                case 4:
                    f10 = fValueOf;
                    jV2 = cVar.v();
                    fValueOf = f10;
                    break;
                case 5:
                    f10 = fValueOf;
                    str = strW2;
                    iC = (int) (I1.l.c() * cVar.v());
                    strW2 = str;
                    fValueOf = f10;
                    break;
                case 6:
                    f10 = fValueOf;
                    str = strW2;
                    iC2 = (int) (I1.l.c() * cVar.v());
                    strW2 = str;
                    fValueOf = f10;
                    break;
                case 7:
                    f10 = fValueOf;
                    color = Color.parseColor(cVar.w());
                    fValueOf = f10;
                    break;
                case 8:
                    fVar = AbstractC0225c.c(cVar, jVar);
                    break;
                case 9:
                    f10 = fValueOf;
                    str = strW2;
                    f11 = fR6;
                    int iV2 = cVar.v();
                    if (iV2 >= Layer$MatteType.values().length) {
                        jVar.a("Unsupported matte type: " + iV2);
                    } else {
                        layer$MatteType2 = Layer$MatteType.values()[iV2];
                        int i3 = r.f2398a[layer$MatteType2.ordinal()];
                        if (i3 == 1) {
                            jVar.a("Unsupported matte type: Luma");
                        } else if (i3 == 2) {
                            jVar.a("Unsupported matte type: Luma Inverted");
                        }
                        jVar.f14616p++;
                    }
                    fR6 = f11;
                    strW2 = str;
                    fValueOf = f10;
                    break;
                case 10:
                    f10 = fValueOf;
                    str = strW2;
                    f11 = fR6;
                    char c10 = 3;
                    cVar.a();
                    while (cVar.m()) {
                        cVar.c();
                        boolean zN2 = false;
                        Mask$MaskMode mask$MaskMode = null;
                        D1.a aVar4 = null;
                        D1.a aVarS = null;
                        while (cVar.m()) {
                            String strH0 = cVar.h0();
                            strH0.getClass();
                            switch (strH0.hashCode()) {
                                case 111:
                                    b10 = !strH0.equals("o") ? (byte) -1 : (byte) 0;
                                    break;
                                case 3588:
                                    b10 = !strH0.equals("pt") ? (byte) -1 : (byte) 1;
                                    break;
                                case 104433:
                                    b10 = !strH0.equals("inv") ? (byte) -1 : (byte) 2;
                                    break;
                                case 3357091:
                                    b10 = !strH0.equals(RtspHeaders.Values.MODE) ? (byte) -1 : c10;
                                    break;
                                default:
                                    b10 = -1;
                                    break;
                            }
                            switch (b10) {
                                case 0:
                                    aVarS = Q3.l.S(cVar, jVar);
                                    break;
                                case 1:
                                    aVar4 = new D1.a(q.a(cVar, jVar, I1.l.c(), z.f2409a, false), 5);
                                    break;
                                case 2:
                                    zN2 = cVar.n();
                                    break;
                                case 3:
                                    String strW4 = cVar.w();
                                    strW4.getClass();
                                    switch (strW4.hashCode()) {
                                        case 97:
                                            b11 = !strW4.equals(az.av) ? (byte) -1 : (byte) 0;
                                            break;
                                        case GifError.ERR_NO_IMAG_DSCR /* 105 */:
                                            b11 = !strW4.equals(az.aC) ? (byte) -1 : (byte) 1;
                                            break;
                                        case 110:
                                            b11 = !strW4.equals("n") ? (byte) -1 : (byte) 2;
                                            break;
                                        case 115:
                                            b11 = !strW4.equals("s") ? (byte) -1 : c10;
                                            break;
                                        default:
                                            b11 = -1;
                                            break;
                                    }
                                    switch (b11) {
                                        case 0:
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_ADD;
                                            break;
                                        case 1:
                                            jVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_INTERSECT;
                                            break;
                                        case 2:
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_NONE;
                                            break;
                                        case 3:
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_SUBTRACT;
                                            break;
                                        default:
                                            I1.d.b("Unknown mask mode " + strH0 + ". Defaulting to Add.");
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_ADD;
                                            break;
                                    }
                                    break;
                                default:
                                    cVar.b0();
                                    break;
                            }
                            c10 = 3;
                        }
                        cVar.l();
                        arrayList.add(new E1.g(mask$MaskMode, aVar4, aVarS, zN2));
                        c10 = 3;
                    }
                    z11 = false;
                    jVar.f14616p += arrayList.size();
                    cVar.d();
                    fR6 = f11;
                    strW2 = str;
                    fValueOf = f10;
                    break;
                case 11:
                    f10 = fValueOf;
                    str = strW2;
                    f11 = fR6;
                    cVar.a();
                    while (cVar.m()) {
                        E1.b bVarA = g.a(cVar, jVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    cVar.d();
                    z11 = false;
                    fR6 = f11;
                    strW2 = str;
                    fValueOf = f10;
                    break;
                case 12:
                    f12 = fValueOf;
                    cVar.c();
                    while (cVar.m()) {
                        int iF = cVar.F(f2400b);
                        if (iF == 0) {
                            str2 = strW2;
                            aVar2 = new D1.a(q.a(cVar, jVar, I1.l.c(), h.f2377a, false), 6);
                        } else if (iF != 1) {
                            cVar.J();
                            cVar.b0();
                        } else {
                            cVar.a();
                            if (cVar.m()) {
                                com.airbnb.lottie.parser.moshi.a aVar5 = AbstractC0224b.f2363a;
                                cVar.c();
                                I2.b bVar4 = null;
                                D1.e eVar2 = null;
                                while (cVar.m()) {
                                    int iF2 = cVar.F(AbstractC0224b.f2363a);
                                    if (iF2 == 0) {
                                        String str4 = strW2;
                                        cVar.c();
                                        D1.a aVar6 = null;
                                        D1.a aVarS2 = null;
                                        D1.a aVarS3 = null;
                                        TextRangeUnits textRangeUnits = null;
                                        while (cVar.m()) {
                                            int iF3 = cVar.F(AbstractC0224b.f2364b);
                                            if (iF3 != 0) {
                                                int i10 = 1;
                                                if (iF3 == 1) {
                                                    aVarS2 = Q3.l.S(cVar, jVar);
                                                } else if (iF3 == 2) {
                                                    aVarS3 = Q3.l.S(cVar, jVar);
                                                } else if (iF3 != 3) {
                                                    cVar.J();
                                                    cVar.b0();
                                                } else {
                                                    int iV3 = cVar.v();
                                                    if (iV3 != 1) {
                                                        if (iV3 != 2) {
                                                            jVar.a("Unsupported text range units: " + iV3);
                                                            textRangeUnits = TextRangeUnits.INDEX;
                                                        } else {
                                                            i10 = 1;
                                                        }
                                                    }
                                                    textRangeUnits = iV3 == i10 ? TextRangeUnits.PERCENT : TextRangeUnits.INDEX;
                                                }
                                            } else {
                                                aVar6 = Q3.l.S(cVar, jVar);
                                            }
                                        }
                                        cVar.l();
                                        if (aVar6 == null && aVarS2 != null) {
                                            aVar6 = new D1.a(Collections.singletonList(new J1.a(0)), 2);
                                        }
                                        strW2 = str4;
                                        eVar2 = new D1.e(aVar6, aVarS2, aVarS3, textRangeUnits, 0);
                                    } else if (iF2 != 1) {
                                        cVar.J();
                                        cVar.b0();
                                    } else {
                                        cVar.c();
                                        D1.a aVarP = null;
                                        D1.b bVarQ2 = null;
                                        D1.a aVarP2 = null;
                                        D1.b bVarQ3 = null;
                                        D1.a aVarS4 = null;
                                        while (cVar.m()) {
                                            int iF4 = cVar.F(AbstractC0224b.c);
                                            if (iF4 != 0) {
                                                str3 = strW2;
                                                if (iF4 != 1) {
                                                    if (iF4 == 2) {
                                                        bVarQ3 = Q3.l.Q(cVar, jVar, true);
                                                    } else if (iF4 == 3) {
                                                        bVarQ2 = Q3.l.Q(cVar, jVar, true);
                                                    } else if (iF4 != 4) {
                                                        cVar.J();
                                                        cVar.b0();
                                                    } else {
                                                        aVarS4 = Q3.l.S(cVar, jVar);
                                                    }
                                                    strW2 = str3;
                                                } else {
                                                    aVarP2 = Q3.l.P(cVar, jVar);
                                                }
                                            } else {
                                                str3 = strW2;
                                                aVarP = Q3.l.P(cVar, jVar);
                                            }
                                            strW2 = str3;
                                        }
                                        cVar.l();
                                        I2.b bVar5 = new I2.b();
                                        bVar5.f2613a = aVarP;
                                        bVar5.f2614b = aVarP2;
                                        bVar5.c = bVarQ3;
                                        bVar5.f2615d = bVarQ2;
                                        bVar5.f2616e = aVarS4;
                                        bVar4 = bVar5;
                                        strW2 = strW2;
                                    }
                                }
                                str2 = strW2;
                                cVar.l();
                                aVar3 = new A3.a(6, bVar4, eVar2);
                            } else {
                                str2 = strW2;
                            }
                            while (cVar.m()) {
                                cVar.b0();
                            }
                            cVar.d();
                        }
                        strW2 = str2;
                    }
                    cVar.l();
                    fR6 = fR6;
                    fValueOf = f12;
                    z11 = false;
                    break;
                case 13:
                    cVar.a();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.m()) {
                        cVar.c();
                        while (cVar.m()) {
                            int iF5 = cVar.F(c);
                            if (iF5 == 0) {
                                int iV4 = cVar.v();
                                if (iV4 == 29) {
                                    com.airbnb.lottie.parser.moshi.a aVar7 = AbstractC0226d.f2367a;
                                    eVar = null;
                                    while (cVar.m()) {
                                        if (cVar.F(AbstractC0226d.f2367a) != 0) {
                                            cVar.J();
                                            cVar.b0();
                                        } else {
                                            cVar.a();
                                            while (cVar.m()) {
                                                cVar.c();
                                                boolean z14 = false;
                                                Ac.e eVar3 = null;
                                                while (cVar.m()) {
                                                    int iF6 = cVar.F(AbstractC0226d.f2368b);
                                                    if (iF6 == 0) {
                                                        z14 = cVar.v() == 0;
                                                    } else if (iF6 != z13) {
                                                        cVar.J();
                                                        cVar.b0();
                                                    } else if (z14) {
                                                        eVar3 = new Ac.e(Q3.l.Q(cVar, jVar, z13), 3);
                                                    } else {
                                                        cVar.b0();
                                                    }
                                                    z13 = true;
                                                }
                                                cVar.l();
                                                if (eVar3 != null) {
                                                    eVar = eVar3;
                                                }
                                                z13 = true;
                                            }
                                            cVar.d();
                                            z13 = true;
                                        }
                                    }
                                } else {
                                    if (iV4 == 25) {
                                        i iVar = new i();
                                        while (cVar.m()) {
                                            if (cVar.F(i.f2379f) != 0) {
                                                cVar.J();
                                                cVar.b0();
                                            } else {
                                                cVar.a();
                                                while (cVar.m()) {
                                                    cVar.c();
                                                    String strW5 = "";
                                                    while (cVar.m()) {
                                                        int iF7 = cVar.F(i.f2380g);
                                                        if (iF7 == 0) {
                                                            strW5 = cVar.w();
                                                        } else if (iF7 == 1) {
                                                            strW5.getClass();
                                                            switch (strW5) {
                                                                case "Distance":
                                                                    iVar.f2383d = Q3.l.Q(cVar, jVar, true);
                                                                    break;
                                                                case "Opacity":
                                                                    iVar.f2382b = Q3.l.Q(cVar, jVar, false);
                                                                    break;
                                                                case "Direction":
                                                                    iVar.c = Q3.l.Q(cVar, jVar, false);
                                                                    break;
                                                                case "Shadow Color":
                                                                    iVar.f2381a = Q3.l.P(cVar, jVar);
                                                                    break;
                                                                case "Softness":
                                                                    iVar.f2384e = Q3.l.Q(cVar, jVar, true);
                                                                    break;
                                                                default:
                                                                    cVar.b0();
                                                                    break;
                                                            }
                                                        } else {
                                                            cVar.J();
                                                            cVar.b0();
                                                        }
                                                    }
                                                    cVar.l();
                                                }
                                                cVar.d();
                                            }
                                        }
                                        D1.a aVar8 = iVar.f2381a;
                                        if (aVar8 == null || (bVar = iVar.f2382b) == null || (bVar2 = iVar.c) == null) {
                                            f13 = fValueOf;
                                        } else {
                                            f13 = fValueOf;
                                            D1.b bVar6 = iVar.f2383d;
                                            if (bVar6 != null && (bVar3 = iVar.f2384e) != null) {
                                                aVar = new U2.a(aVar8, bVar, bVar2, bVar6, bVar3);
                                            }
                                        }
                                        aVar = null;
                                    }
                                    fValueOf = f13;
                                    z13 = true;
                                }
                            } else if (iF5 != z13) {
                                cVar.J();
                                cVar.b0();
                            } else {
                                arrayList3.add(cVar.w());
                            }
                            f13 = fValueOf;
                            fValueOf = f13;
                            z13 = true;
                        }
                        cVar.l();
                        z13 = true;
                    }
                    f12 = fValueOf;
                    cVar.d();
                    jVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fR6 = fR6;
                    fValueOf = f12;
                    z11 = false;
                    break;
                case 14:
                    fR6 = (float) cVar.r();
                    z11 = false;
                    break;
                case 15:
                    fR5 = (float) cVar.r();
                    z11 = false;
                    break;
                case 16:
                    fR3 = (float) (cVar.r() * ((double) I1.l.c()));
                    fR6 = fR6;
                    z11 = false;
                    break;
                case 17:
                    fR4 = (float) (cVar.r() * ((double) I1.l.c()));
                    fR6 = fR6;
                    z11 = false;
                    break;
                case 18:
                    fR = (float) cVar.r();
                    break;
                case 19:
                    fR2 = (float) cVar.r();
                    break;
                case 20:
                    bVarQ = Q3.l.Q(cVar, jVar, z11);
                    break;
                case 21:
                    strW2 = cVar.w();
                    break;
                case 22:
                    zN = cVar.n();
                    break;
                case 23:
                    z12 = cVar.v() != 1 ? z11 : true;
                    break;
                case 24:
                    int iV5 = cVar.v();
                    if (iV5 < LBlendMode.values().length) {
                        lBlendMode2 = LBlendMode.values()[iV5];
                    } else {
                        jVar.a("Unsupported Blend Mode: " + iV5);
                        lBlendMode2 = LBlendMode.NORMAL;
                    }
                    break;
                default:
                    cVar.J();
                    cVar.b0();
                    f10 = fValueOf;
                    str = strW2;
                    f11 = fR6;
                    fR6 = f11;
                    strW2 = str;
                    fValueOf = f10;
                    break;
            }
        }
        Float f14 = fValueOf;
        String str5 = strW2;
        float f15 = fR6;
        cVar.l();
        ArrayList arrayList4 = new ArrayList();
        if (fR > CropImageView.DEFAULT_ASPECT_RATIO) {
            z10 = z12;
            arrayList4.add(new J1.a(jVar, f14, f14, (Interpolator) null, CropImageView.DEFAULT_ASPECT_RATIO, Float.valueOf(fR)));
        } else {
            z10 = z12;
        }
        if (fR2 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            fR2 = jVar.f14613m;
        }
        arrayList4.add(new J1.a(jVar, fValueOf2, fValueOf2, (Interpolator) null, fR, Float.valueOf(fR2)));
        arrayList4.add(new J1.a(jVar, f14, f14, (Interpolator) null, fR2, Float.valueOf(Float.MAX_VALUE)));
        if (strW3.endsWith(".ai") || "ai".equals(str5)) {
            jVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z10) {
            if (fVar == null) {
                fVar = new D1.f();
            }
            D1.f fVar2 = fVar;
            fVar2.f813m = z10;
            fVar = fVar2;
        }
        return new F1.f(arrayList2, jVar, strW3, jV, layer$LayerType, jV2, strW, arrayList, fVar, iC, iC2, color, f15, fR5, fR3, fR4, aVar2, aVar3, arrayList4, layer$MatteType2, bVarQ, zN, eVar, aVar, lBlendMode2);
    }
}
