package H1;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.quick.qt.analytics.pro.az;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f2377a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2378b = com.airbnb.lottie.parser.moshi.a.a(az.aH, "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", MapBundleKey.MapObjKey.OBJ_OFFSET, "ps", LinkFormat.MAX_SIZE_ESTIMATE);

    @Override // H1.F
    public final Object c(com.airbnb.lottie.parser.moshi.b bVar, float f10) {
        DocumentData$Justification documentData$Justification = DocumentData$Justification.CENTER;
        bVar.c();
        String strW = null;
        float fR = 0.0f;
        float fR2 = 0.0f;
        float fR3 = 0.0f;
        float fR4 = 0.0f;
        int iV = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zN = true;
        String strW2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (bVar.m()) {
            switch (bVar.F(f2378b)) {
                case 0:
                    strW = bVar.w();
                    break;
                case 1:
                    strW2 = bVar.w();
                    break;
                case 2:
                    fR = (float) bVar.r();
                    break;
                case 3:
                    int iV2 = bVar.v();
                    DocumentData$Justification documentData$Justification2 = DocumentData$Justification.CENTER;
                    documentData$Justification = (iV2 <= documentData$Justification2.ordinal() && iV2 >= 0) ? DocumentData$Justification.values()[iV2] : documentData$Justification2;
                    break;
                case 4:
                    iV = bVar.v();
                    break;
                case 5:
                    fR2 = (float) bVar.r();
                    break;
                case 6:
                    fR3 = (float) bVar.r();
                    break;
                case 7:
                    iA = o.a(bVar);
                    break;
                case 8:
                    iA2 = o.a(bVar);
                    break;
                case 9:
                    fR4 = (float) bVar.r();
                    break;
                case 10:
                    zN = bVar.n();
                    break;
                case 11:
                    bVar.a();
                    pointF = new PointF(((float) bVar.r()) * f10, ((float) bVar.r()) * f10);
                    bVar.d();
                    break;
                case 12:
                    bVar.a();
                    pointF2 = new PointF(((float) bVar.r()) * f10, ((float) bVar.r()) * f10);
                    bVar.d();
                    break;
                default:
                    bVar.J();
                    bVar.b0();
                    break;
            }
        }
        bVar.l();
        C1.b bVar2 = new C1.b();
        bVar2.f529a = strW;
        bVar2.f530b = strW2;
        bVar2.c = fR;
        bVar2.f531d = documentData$Justification;
        bVar2.f532e = iV;
        bVar2.f533f = fR2;
        bVar2.f534g = fR3;
        bVar2.f535h = iA;
        bVar2.f536i = iA2;
        bVar2.j = fR4;
        bVar2.k = zN;
        bVar2.f537l = pointF;
        bVar2.f538m = pointF2;
        return bVar2;
    }
}
