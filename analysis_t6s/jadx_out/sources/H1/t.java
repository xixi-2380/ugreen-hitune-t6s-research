package H1;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.quick.qt.analytics.pro.az;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2401a = com.airbnb.lottie.parser.moshi.a.a("w", LinkFormat.HOST, "ip", "op", "fr", az.aE, RtspHeaders.Values.LAYERS, "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2402b = com.airbnb.lottie.parser.moshi.a.a("id", RtspHeaders.Values.LAYERS, "w", LinkFormat.HOST, "p", az.aG);
    public static final com.airbnb.lottie.parser.moshi.a c = com.airbnb.lottie.parser.moshi.a.a("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2403d = com.airbnb.lottie.parser.moshi.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0045. Please report as an issue. */
    public static com.airbnb.lottie.j a(com.airbnb.lottie.parser.moshi.c cVar) throws JsonEncodingException, EOFException {
        com.airbnb.lottie.j jVar;
        int i3;
        float f10;
        com.airbnb.lottie.j jVar2;
        float f11;
        float f12;
        float fC = I1.l.c();
        androidx.collection.k kVar = new androidx.collection.k((Object) null);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        androidx.collection.E e10 = new androidx.collection.E(0);
        com.airbnb.lottie.j jVar3 = new com.airbnb.lottie.j();
        cVar.c();
        int iR = 0;
        int iR2 = 0;
        float fR = CropImageView.DEFAULT_ASPECT_RATIO;
        float fR2 = CropImageView.DEFAULT_ASPECT_RATIO;
        float fR3 = CropImageView.DEFAULT_ASPECT_RATIO;
        while (cVar.m()) {
            switch (cVar.F(f2401a)) {
                case 0:
                    iR = (int) cVar.r();
                    jVar3 = jVar3;
                    break;
                case 1:
                    iR2 = (int) cVar.r();
                    jVar3 = jVar3;
                    break;
                case 2:
                    fR2 = (float) cVar.r();
                    jVar3 = jVar3;
                    break;
                case 3:
                    fR = ((float) cVar.r()) - 0.01f;
                    jVar3 = jVar3;
                    fC = fC;
                    break;
                case 4:
                    fR3 = (float) cVar.r();
                    jVar3 = jVar3;
                    fC = fC;
                    break;
                case 5:
                    fC = fC;
                    jVar = jVar3;
                    i3 = iR2;
                    f10 = fR2;
                    String[] strArrSplit = cVar.w().split("\\.");
                    int i10 = Integer.parseInt(strArrSplit[0]);
                    int i11 = Integer.parseInt(strArrSplit[1]);
                    int i12 = Integer.parseInt(strArrSplit[2]);
                    if (i10 < 4 || (i10 <= 4 && (i11 < 4 || (i11 <= 4 && i12 < 0)))) {
                        jVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    jVar3 = jVar;
                    iR2 = i3;
                    fR2 = f10;
                    fC = fC;
                    break;
                case 6:
                    fC = fC;
                    com.airbnb.lottie.j jVar4 = jVar3;
                    i3 = iR2;
                    f10 = fR2;
                    cVar.a();
                    int i13 = 0;
                    while (cVar.m()) {
                        com.airbnb.lottie.j jVar5 = jVar4;
                        F1.f fVarA = s.a(cVar, jVar5);
                        if (fVarA.f1620e == Layer$LayerType.IMAGE) {
                            i13++;
                        }
                        arrayList.add(fVarA);
                        kVar.g(fVarA.f1619d, fVarA);
                        if (i13 > 4) {
                            I1.d.b("You have " + i13 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        jVar4 = jVar5;
                    }
                    jVar = jVar4;
                    cVar.d();
                    jVar3 = jVar;
                    iR2 = i3;
                    fR2 = f10;
                    fC = fC;
                    break;
                case 7:
                    fC = fC;
                    i3 = iR2;
                    f10 = fR2;
                    cVar.a();
                    while (cVar.m()) {
                        ArrayList arrayList3 = new ArrayList();
                        androidx.collection.k kVar2 = new androidx.collection.k((Object) null);
                        cVar.c();
                        String strW = null;
                        String strW2 = null;
                        String strW3 = null;
                        int iV = 0;
                        int iV2 = 0;
                        while (cVar.m()) {
                            int iF = cVar.F(f2402b);
                            if (iF != 0) {
                                if (iF == 1) {
                                    cVar.a();
                                    while (cVar.m()) {
                                        F1.f fVarA2 = s.a(cVar, jVar3);
                                        kVar2.g(fVarA2.f1619d, fVarA2);
                                        arrayList3.add(fVarA2);
                                        jVar3 = jVar3;
                                    }
                                    jVar2 = jVar3;
                                    cVar.d();
                                } else if (iF == 2) {
                                    iV = cVar.v();
                                } else if (iF == 3) {
                                    iV2 = cVar.v();
                                } else if (iF == 4) {
                                    strW2 = cVar.w();
                                } else if (iF != 5) {
                                    cVar.J();
                                    cVar.b0();
                                    jVar2 = jVar3;
                                } else {
                                    strW3 = cVar.w();
                                }
                                jVar3 = jVar2;
                            } else {
                                strW = cVar.w();
                            }
                        }
                        com.airbnb.lottie.j jVar6 = jVar3;
                        cVar.l();
                        if (strW2 != null) {
                            map2.put(strW, new com.airbnb.lottie.x(iV, iV2, strW, strW2, strW3));
                        } else {
                            map.put(strW, arrayList3);
                        }
                        jVar3 = jVar6;
                    }
                    cVar.d();
                    jVar = jVar3;
                    jVar3 = jVar;
                    iR2 = i3;
                    fR2 = f10;
                    fC = fC;
                    break;
                case 8:
                    fC = fC;
                    i3 = iR2;
                    float f13 = fR2;
                    cVar.c();
                    while (cVar.m()) {
                        if (cVar.F(c) != 0) {
                            cVar.J();
                            cVar.b0();
                        } else {
                            cVar.a();
                            while (cVar.m()) {
                                com.airbnb.lottie.parser.moshi.a aVar = k.f2387a;
                                cVar.c();
                                String strW4 = null;
                                String strW5 = null;
                                String strW6 = null;
                                while (cVar.m()) {
                                    int iF2 = cVar.F(k.f2387a);
                                    if (iF2 != 0) {
                                        float f14 = f13;
                                        if (iF2 == 1) {
                                            strW5 = cVar.w();
                                        } else if (iF2 == 2) {
                                            strW6 = cVar.w();
                                        } else if (iF2 != 3) {
                                            cVar.J();
                                            cVar.b0();
                                        } else {
                                            cVar.r();
                                        }
                                        f13 = f14;
                                    } else {
                                        strW4 = cVar.w();
                                    }
                                }
                                cVar.l();
                                map3.put(strW5, new C1.c(strW4, strW5, strW6));
                                f13 = f13;
                            }
                            cVar.d();
                        }
                    }
                    f10 = f13;
                    cVar.l();
                    jVar = jVar3;
                    jVar3 = jVar;
                    iR2 = i3;
                    fR2 = f10;
                    fC = fC;
                    break;
                case 9:
                    fC = fC;
                    i3 = iR2;
                    f11 = fR2;
                    cVar.a();
                    while (cVar.m()) {
                        com.airbnb.lottie.parser.moshi.a aVar2 = j.f2385a;
                        ArrayList arrayList4 = new ArrayList();
                        cVar.c();
                        double dR = 0.0d;
                        char cCharAt = 0;
                        String strW7 = null;
                        String strW8 = null;
                        while (cVar.m()) {
                            int iF3 = cVar.F(j.f2385a);
                            if (iF3 == 0) {
                                cCharAt = cVar.w().charAt(0);
                            } else if (iF3 == 1) {
                                cVar.r();
                            } else if (iF3 == 2) {
                                dR = cVar.r();
                            } else if (iF3 == 3) {
                                strW7 = cVar.w();
                            } else if (iF3 == 4) {
                                strW8 = cVar.w();
                            } else if (iF3 != 5) {
                                cVar.J();
                                cVar.b0();
                            } else {
                                cVar.c();
                                while (cVar.m()) {
                                    if (cVar.F(j.f2386b) != 0) {
                                        cVar.J();
                                        cVar.b0();
                                    } else {
                                        cVar.a();
                                        while (cVar.m()) {
                                            arrayList4.add((E1.n) g.a(cVar, jVar3));
                                        }
                                        cVar.d();
                                    }
                                }
                                cVar.l();
                            }
                        }
                        cVar.l();
                        C1.d dVar = new C1.d(arrayList4, cCharAt, dR, strW7, strW8);
                        e10.e(dVar.hashCode(), dVar);
                    }
                    cVar.d();
                    f10 = f11;
                    jVar = jVar3;
                    jVar3 = jVar;
                    iR2 = i3;
                    fR2 = f10;
                    fC = fC;
                    break;
                case 10:
                    cVar.a();
                    while (cVar.m()) {
                        cVar.c();
                        String strW9 = null;
                        float fR4 = CropImageView.DEFAULT_ASPECT_RATIO;
                        float fR5 = CropImageView.DEFAULT_ASPECT_RATIO;
                        while (cVar.m()) {
                            int iF4 = cVar.F(f2403d);
                            if (iF4 != 0) {
                                f12 = fC;
                                if (iF4 == 1) {
                                    fR2 = fR2;
                                    fR4 = (float) cVar.r();
                                } else if (iF4 != 2) {
                                    cVar.J();
                                    cVar.b0();
                                } else {
                                    fR2 = fR2;
                                    fR5 = (float) cVar.r();
                                }
                                iR2 = iR2;
                            } else {
                                f12 = fC;
                                strW9 = cVar.w();
                            }
                            fC = f12;
                        }
                        cVar.l();
                        arrayList2.add(new C1.h(strW9, fR4, fR5));
                        fR2 = fR2;
                        iR2 = iR2;
                        fC = fC;
                    }
                    fC = fC;
                    i3 = iR2;
                    f11 = fR2;
                    cVar.d();
                    f10 = f11;
                    jVar = jVar3;
                    jVar3 = jVar;
                    iR2 = i3;
                    fR2 = f10;
                    fC = fC;
                    break;
                default:
                    cVar.J();
                    cVar.b0();
                    fC = fC;
                    jVar = jVar3;
                    i3 = iR2;
                    f10 = fR2;
                    jVar3 = jVar;
                    iR2 = i3;
                    fR2 = f10;
                    fC = fC;
                    break;
            }
        }
        float f15 = fC;
        com.airbnb.lottie.j jVar7 = jVar3;
        Rect rect = new Rect(0, 0, (int) (iR * f15), (int) (iR2 * f15));
        float fC2 = I1.l.c();
        jVar7.k = rect;
        jVar7.f14612l = fR2;
        jVar7.f14613m = fR;
        jVar7.f14614n = fR3;
        jVar7.j = arrayList;
        jVar7.f14611i = kVar;
        jVar7.c = map;
        jVar7.f14606d = map2;
        jVar7.f14607e = fC2;
        jVar7.f14610h = e10;
        jVar7.f14608f = map3;
        jVar7.f14609g = arrayList2;
        return jVar7;
    }
}
