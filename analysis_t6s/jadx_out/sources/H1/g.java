package H1;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;
import com.airbnb.lottie.model.content.PolystarShape$Type;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2376a = com.airbnb.lottie.parser.moshi.a.a(MapBundleKey.MapObjKey.OBJ_TYPE, LinkFormat.DOMAIN);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:117:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    public static E1.b a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        String strW;
        E1.b aVar;
        E1.b mVar;
        E1.b dVar;
        E1.b nVar;
        cVar.c();
        int iV = 2;
        while (true) {
            if (!cVar.m()) {
                strW = null;
                break;
            }
            int iF = cVar.F(f2376a);
            if (iF == 0) {
                strW = cVar.w();
                break;
            }
            if (iF != 1) {
                cVar.J();
                cVar.b0();
            } else {
                iV = cVar.v();
            }
        }
        if (strW == null) {
            return null;
        }
        boolean zN = false;
        switch (strW) {
            case "el":
                com.airbnb.lottie.parser.moshi.a aVar2 = AbstractC0227e.f2369a;
                boolean z10 = iV == 3;
                boolean zN2 = false;
                String strW2 = null;
                D1.g gVarB = null;
                D1.a aVarT = null;
                while (cVar.m()) {
                    int iF2 = cVar.F(AbstractC0227e.f2369a);
                    if (iF2 == 0) {
                        strW2 = cVar.w();
                    } else if (iF2 == 1) {
                        gVarB = AbstractC0223a.b(cVar, jVar);
                    } else if (iF2 == 2) {
                        aVarT = Q3.l.T(cVar, jVar);
                    } else if (iF2 == 3) {
                        zN2 = cVar.n();
                    } else if (iF2 != 4) {
                        cVar.J();
                        cVar.b0();
                    } else {
                        z10 = cVar.v() == 3;
                    }
                }
                aVar = new E1.a(strW2, gVarB, aVarT, z10, zN2);
                mVar = aVar;
                break;
            case "fl":
                com.airbnb.lottie.parser.moshi.a aVar3 = A.f2356a;
                int iV2 = 1;
                boolean zN3 = false;
                boolean zN4 = false;
                D1.a aVar4 = null;
                String strW3 = null;
                D1.a aVarP = null;
                while (cVar.m()) {
                    int iF3 = cVar.F(A.f2356a);
                    if (iF3 == 0) {
                        strW3 = cVar.w();
                    } else if (iF3 == 1) {
                        aVarP = Q3.l.P(cVar, jVar);
                    } else if (iF3 == 2) {
                        aVar4 = Q3.l.S(cVar, jVar);
                    } else if (iF3 == 3) {
                        zN3 = cVar.n();
                    } else if (iF3 == 4) {
                        iV2 = cVar.v();
                    } else if (iF3 != 5) {
                        cVar.J();
                        cVar.b0();
                    } else {
                        zN4 = cVar.n();
                    }
                }
                if (aVar4 == null) {
                    aVar4 = new D1.a(Collections.singletonList(new J1.a(100)), 2);
                }
                mVar = new E1.m(strW3, zN3, iV2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarP, aVar4, zN4);
                break;
            case "gf":
                com.airbnb.lottie.parser.moshi.a aVar5 = l.f2388a;
                Path.FillType fillType = Path.FillType.WINDING;
                boolean zN5 = false;
                D1.a aVar6 = null;
                String strW4 = null;
                GradientType gradientType = null;
                D1.a aVarR = null;
                D1.a aVarT2 = null;
                D1.a aVarT3 = null;
                while (cVar.m()) {
                    switch (cVar.F(l.f2388a)) {
                        case 0:
                            strW4 = cVar.w();
                            break;
                        case 1:
                            cVar.c();
                            int iV3 = -1;
                            while (cVar.m()) {
                                int iF4 = cVar.F(l.f2389b);
                                if (iF4 == 0) {
                                    iV3 = cVar.v();
                                } else if (iF4 != 1) {
                                    cVar.J();
                                    cVar.b0();
                                } else {
                                    aVarR = Q3.l.R(cVar, jVar, iV3);
                                }
                            }
                            cVar.l();
                            break;
                        case 2:
                            aVar6 = Q3.l.S(cVar, jVar);
                            break;
                        case 3:
                            gradientType = cVar.v() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            aVarT2 = Q3.l.T(cVar, jVar);
                            break;
                        case 5:
                            aVarT3 = Q3.l.T(cVar, jVar);
                            break;
                        case 6:
                            fillType = cVar.v() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zN5 = cVar.n();
                            break;
                        default:
                            cVar.J();
                            cVar.b0();
                            break;
                    }
                }
                if (aVar6 == null) {
                    aVar6 = new D1.a(Collections.singletonList(new J1.a(100)), 2);
                }
                dVar = new E1.d(strW4, gradientType, fillType, aVarR, aVar6, aVarT2, aVarT3, zN5);
                mVar = dVar;
                break;
            case "gr":
                com.airbnb.lottie.parser.moshi.a aVar7 = B.f2357a;
                ArrayList arrayList = new ArrayList();
                String strW5 = null;
                while (cVar.m()) {
                    int iF5 = cVar.F(B.f2357a);
                    if (iF5 == 0) {
                        strW5 = cVar.w();
                    } else if (iF5 == 1) {
                        zN = cVar.n();
                    } else if (iF5 != 2) {
                        cVar.b0();
                    } else {
                        cVar.a();
                        while (cVar.m()) {
                            E1.b bVarA = a(cVar, jVar);
                            if (bVarA != null) {
                                arrayList.add(bVarA);
                            }
                        }
                        cVar.d();
                    }
                }
                nVar = new E1.n(strW5, arrayList, zN);
                mVar = nVar;
                break;
            case "gs":
                com.airbnb.lottie.parser.moshi.a aVar8 = m.f2390a;
                ArrayList arrayList2 = new ArrayList();
                boolean zN6 = false;
                float fR = 0.0f;
                D1.a aVar9 = null;
                String strW6 = null;
                GradientType gradientType2 = null;
                D1.a aVarR2 = null;
                D1.a aVarT4 = null;
                D1.a aVarT5 = null;
                D1.b bVarQ = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType = null;
                D1.b bVar = null;
                while (cVar.m()) {
                    switch (cVar.F(m.f2390a)) {
                        case 0:
                            strW6 = cVar.w();
                            break;
                        case 1:
                            cVar.c();
                            int iV4 = -1;
                            while (cVar.m()) {
                                int iF6 = cVar.F(m.f2391b);
                                if (iF6 == 0) {
                                    iV4 = cVar.v();
                                } else if (iF6 != 1) {
                                    cVar.J();
                                    cVar.b0();
                                } else {
                                    aVarR2 = Q3.l.R(cVar, jVar, iV4);
                                }
                            }
                            cVar.l();
                            break;
                        case 2:
                            aVar9 = Q3.l.S(cVar, jVar);
                            break;
                        case 3:
                            gradientType2 = cVar.v() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            aVarT4 = Q3.l.T(cVar, jVar);
                            break;
                        case 5:
                            aVarT5 = Q3.l.T(cVar, jVar);
                            break;
                        case 6:
                            bVarQ = Q3.l.Q(cVar, jVar, true);
                            break;
                        case 7:
                            shapeStroke$LineCapType = ShapeStroke$LineCapType.values()[cVar.v() - 1];
                            break;
                        case 8:
                            shapeStroke$LineJoinType = ShapeStroke$LineJoinType.values()[cVar.v() - 1];
                            break;
                        case 9:
                            fR = (float) cVar.r();
                            break;
                        case 10:
                            zN6 = cVar.n();
                            break;
                        case 11:
                            cVar.a();
                            while (cVar.m()) {
                                cVar.c();
                                String strW7 = null;
                                D1.b bVarQ2 = null;
                                while (cVar.m()) {
                                    int iF7 = cVar.F(m.c);
                                    if (iF7 == 0) {
                                        strW7 = cVar.w();
                                    } else if (iF7 != 1) {
                                        cVar.J();
                                        cVar.b0();
                                    } else {
                                        bVarQ2 = Q3.l.Q(cVar, jVar, true);
                                    }
                                }
                                cVar.l();
                                if (strW7.equals("o")) {
                                    bVar = bVarQ2;
                                } else if (strW7.equals(LinkFormat.DOMAIN) || strW7.equals("g")) {
                                    jVar.f14615o = true;
                                    arrayList2.add(bVarQ2);
                                }
                            }
                            cVar.d();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((D1.b) arrayList2.get(0));
                            }
                            break;
                        default:
                            cVar.J();
                            cVar.b0();
                            break;
                    }
                }
                if (aVar9 == null) {
                    aVar9 = new D1.a(Collections.singletonList(new J1.a(100)), 2);
                }
                dVar = new E1.e(strW6, gradientType2, aVarR2, aVar9, aVarT4, aVarT5, bVarQ, shapeStroke$LineCapType, shapeStroke$LineJoinType, fR, arrayList2, bVar, zN6);
                mVar = dVar;
                break;
            case "mm":
                com.airbnb.lottie.parser.moshi.a aVar10 = u.f2404a;
                MergePaths$MergePathsMode mergePaths$MergePathsModeForId = null;
                String strW8 = null;
                while (cVar.m()) {
                    int iF8 = cVar.F(u.f2404a);
                    if (iF8 == 0) {
                        strW8 = cVar.w();
                    } else if (iF8 == 1) {
                        mergePaths$MergePathsModeForId = MergePaths$MergePathsMode.forId(cVar.v());
                    } else if (iF8 != 2) {
                        cVar.J();
                        cVar.b0();
                    } else {
                        zN = cVar.n();
                    }
                }
                E1.h hVar = new E1.h(strW8, mergePaths$MergePathsModeForId, zN);
                jVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                mVar = hVar;
                break;
            case "rc":
                com.airbnb.lottie.parser.moshi.a aVar11 = w.f2406a;
                boolean zN7 = false;
                String strW9 = null;
                D1.g gVarB2 = null;
                D1.a aVarT6 = null;
                D1.b bVarQ3 = null;
                while (cVar.m()) {
                    int iF9 = cVar.F(w.f2406a);
                    if (iF9 == 0) {
                        strW9 = cVar.w();
                    } else if (iF9 == 1) {
                        gVarB2 = AbstractC0223a.b(cVar, jVar);
                    } else if (iF9 == 2) {
                        aVarT6 = Q3.l.T(cVar, jVar);
                    } else if (iF9 == 3) {
                        bVarQ3 = Q3.l.Q(cVar, jVar, true);
                    } else if (iF9 != 4) {
                        cVar.b0();
                    } else {
                        zN7 = cVar.n();
                    }
                }
                aVar = new E1.j(strW9, gVarB2, aVarT6, bVarQ3, zN7);
                mVar = aVar;
                break;
            case "rd":
                com.airbnb.lottie.parser.moshi.a aVar12 = y.f2408a;
                String strW10 = null;
                D1.b bVarQ4 = null;
                while (cVar.m()) {
                    int iF10 = cVar.F(y.f2408a);
                    if (iF10 == 0) {
                        strW10 = cVar.w();
                    } else if (iF10 == 1) {
                        bVarQ4 = Q3.l.Q(cVar, jVar, true);
                    } else if (iF10 != 2) {
                        cVar.b0();
                    } else {
                        zN = cVar.n();
                    }
                }
                if (zN) {
                    mVar = null;
                    break;
                } else {
                    mVar = new E1.k(strW10, bVarQ4);
                    break;
                }
                break;
            case "rp":
                com.airbnb.lottie.parser.moshi.a aVar13 = x.f2407a;
                boolean zN8 = false;
                String strW11 = null;
                D1.b bVarQ5 = null;
                D1.b bVarQ6 = null;
                D1.f fVarC = null;
                while (cVar.m()) {
                    int iF11 = cVar.F(x.f2407a);
                    if (iF11 == 0) {
                        strW11 = cVar.w();
                    } else if (iF11 == 1) {
                        bVarQ5 = Q3.l.Q(cVar, jVar, false);
                    } else if (iF11 == 2) {
                        bVarQ6 = Q3.l.Q(cVar, jVar, false);
                    } else if (iF11 == 3) {
                        fVarC = AbstractC0225c.c(cVar, jVar);
                    } else if (iF11 != 4) {
                        cVar.b0();
                    } else {
                        zN8 = cVar.n();
                    }
                }
                aVar = new E1.j(strW11, bVarQ5, bVarQ6, fVarC, zN8);
                mVar = aVar;
                break;
            case "sh":
                com.airbnb.lottie.parser.moshi.a aVar14 = C.f2358a;
                int iV5 = 0;
                boolean zN9 = false;
                D1.a aVar15 = null;
                String strW12 = null;
                while (cVar.m()) {
                    int iF12 = cVar.F(C.f2358a);
                    if (iF12 == 0) {
                        strW12 = cVar.w();
                    } else if (iF12 == 1) {
                        iV5 = cVar.v();
                    } else if (iF12 == 2) {
                        aVar15 = new D1.a(q.a(cVar, jVar, I1.l.c(), z.f2409a, false), 5);
                    } else if (iF12 != 3) {
                        cVar.b0();
                    } else {
                        zN9 = cVar.n();
                    }
                }
                nVar = new E1.o(strW12, iV5, aVar15, zN9);
                mVar = nVar;
                break;
            case "sr":
                com.airbnb.lottie.parser.moshi.a aVar16 = v.f2405a;
                boolean z11 = iV == 3;
                boolean zN10 = false;
                String strW13 = null;
                PolystarShape$Type polystarShape$TypeForValue = null;
                D1.b bVarQ7 = null;
                D1.g gVarB3 = null;
                D1.b bVarQ8 = null;
                D1.b bVarQ9 = null;
                D1.b bVarQ10 = null;
                D1.b bVarQ11 = null;
                D1.b bVarQ12 = null;
                while (cVar.m()) {
                    switch (cVar.F(v.f2405a)) {
                        case 0:
                            strW13 = cVar.w();
                            break;
                        case 1:
                            polystarShape$TypeForValue = PolystarShape$Type.forValue(cVar.v());
                            break;
                        case 2:
                            bVarQ7 = Q3.l.Q(cVar, jVar, false);
                            break;
                        case 3:
                            gVarB3 = AbstractC0223a.b(cVar, jVar);
                            break;
                        case 4:
                            bVarQ8 = Q3.l.Q(cVar, jVar, false);
                            break;
                        case 5:
                            bVarQ10 = Q3.l.Q(cVar, jVar, true);
                            break;
                        case 6:
                            bVarQ12 = Q3.l.Q(cVar, jVar, false);
                            break;
                        case 7:
                            bVarQ9 = Q3.l.Q(cVar, jVar, true);
                            break;
                        case 8:
                            bVarQ11 = Q3.l.Q(cVar, jVar, false);
                            break;
                        case 9:
                            zN10 = cVar.n();
                            break;
                        case 10:
                            z11 = cVar.v() == 3;
                            break;
                        default:
                            cVar.J();
                            cVar.b0();
                            break;
                    }
                }
                aVar = new E1.i(strW13, polystarShape$TypeForValue, bVarQ7, gVarB3, bVarQ8, bVarQ9, bVarQ10, bVarQ11, bVarQ12, zN10, z11);
                mVar = aVar;
                break;
            case "st":
                com.airbnb.lottie.parser.moshi.a aVar17 = D.f2359a;
                ArrayList arrayList3 = new ArrayList();
                boolean zN11 = false;
                float fR2 = 0.0f;
                D1.a aVar18 = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType2 = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType2 = null;
                String strW14 = null;
                D1.b bVar2 = null;
                D1.a aVarP2 = null;
                D1.b bVarQ13 = null;
                while (cVar.m()) {
                    switch (cVar.F(D.f2359a)) {
                        case 0:
                            strW14 = cVar.w();
                            break;
                        case 1:
                            aVarP2 = Q3.l.P(cVar, jVar);
                            break;
                        case 2:
                            bVarQ13 = Q3.l.Q(cVar, jVar, true);
                            break;
                        case 3:
                            aVar18 = Q3.l.S(cVar, jVar);
                            break;
                        case 4:
                            shapeStroke$LineCapType2 = ShapeStroke$LineCapType.values()[cVar.v() - 1];
                            break;
                        case 5:
                            shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.values()[cVar.v() - 1];
                            break;
                        case 6:
                            fR2 = (float) cVar.r();
                            break;
                        case 7:
                            zN11 = cVar.n();
                            break;
                        case 8:
                            cVar.a();
                            while (cVar.m()) {
                                cVar.c();
                                String strW15 = null;
                                D1.b bVarQ14 = null;
                                while (cVar.m()) {
                                    int iF13 = cVar.F(D.f2360b);
                                    if (iF13 == 0) {
                                        strW15 = cVar.w();
                                    } else if (iF13 != 1) {
                                        cVar.J();
                                        cVar.b0();
                                    } else {
                                        bVarQ14 = Q3.l.Q(cVar, jVar, true);
                                    }
                                }
                                cVar.l();
                                strW15.getClass();
                                switch (strW15) {
                                    case "d":
                                    case "g":
                                        jVar.f14615o = true;
                                        arrayList3.add(bVarQ14);
                                        break;
                                    case "o":
                                        bVar2 = bVarQ14;
                                        break;
                                }
                            }
                            cVar.d();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((D1.b) arrayList3.get(0));
                            }
                            break;
                        default:
                            cVar.b0();
                            break;
                    }
                }
                if (aVar18 == null) {
                    aVar18 = new D1.a(Collections.singletonList(new J1.a(100)), 2);
                }
                D1.a aVar19 = aVar18;
                if (shapeStroke$LineCapType2 == null) {
                    shapeStroke$LineCapType2 = ShapeStroke$LineCapType.BUTT;
                }
                ShapeStroke$LineCapType shapeStroke$LineCapType3 = shapeStroke$LineCapType2;
                if (shapeStroke$LineJoinType2 == null) {
                    shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.MITER;
                }
                mVar = new E1.q(strW14, bVar2, arrayList3, aVarP2, aVar19, bVarQ13, shapeStroke$LineCapType3, shapeStroke$LineJoinType2, fR2, zN11);
                break;
            case "tm":
                com.airbnb.lottie.parser.moshi.a aVar20 = E.f2361a;
                boolean zN12 = false;
                String strW16 = null;
                ShapeTrimPath$Type shapeTrimPath$TypeForId = null;
                D1.b bVarQ15 = null;
                D1.b bVarQ16 = null;
                D1.b bVarQ17 = null;
                while (cVar.m()) {
                    int iF14 = cVar.F(E.f2361a);
                    if (iF14 == 0) {
                        bVarQ15 = Q3.l.Q(cVar, jVar, false);
                    } else if (iF14 == 1) {
                        bVarQ16 = Q3.l.Q(cVar, jVar, false);
                    } else if (iF14 == 2) {
                        bVarQ17 = Q3.l.Q(cVar, jVar, false);
                    } else if (iF14 == 3) {
                        strW16 = cVar.w();
                    } else if (iF14 == 4) {
                        shapeTrimPath$TypeForId = ShapeTrimPath$Type.forId(cVar.v());
                    } else if (iF14 != 5) {
                        cVar.b0();
                    } else {
                        zN12 = cVar.n();
                    }
                }
                aVar = new E1.j(strW16, shapeTrimPath$TypeForId, bVarQ15, bVarQ16, bVarQ17, zN12);
                mVar = aVar;
                break;
            case "tr":
                mVar = AbstractC0225c.c(cVar, jVar);
                break;
            default:
                I1.d.b("Unknown shape type ".concat(strW));
                mVar = null;
                break;
        }
        while (cVar.m()) {
            cVar.b0();
        }
        cVar.l();
        return mVar;
    }
}
