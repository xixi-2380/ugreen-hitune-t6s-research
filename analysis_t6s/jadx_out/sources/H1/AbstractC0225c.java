package H1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.quick.qt.analytics.pro.az;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;

/* JADX INFO: renamed from: H1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0225c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2365a = com.airbnb.lottie.parser.moshi.a.a(az.av, "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2366b = com.airbnb.lottie.parser.moshi.a.a("k");

    public static void a(D1.b bVar, com.airbnb.lottie.j jVar) {
        Float fValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        List list = (List) bVar.f158b;
        if (list.isEmpty()) {
            list.add(new J1.a(jVar, fValueOf, fValueOf, (Interpolator) null, CropImageView.DEFAULT_ASPECT_RATIO, Float.valueOf(jVar.f14613m)));
        } else if (((J1.a) list.get(0)).f2847b == null) {
            list.set(0, new J1.a(jVar, fValueOf, fValueOf, (Interpolator) null, CropImageView.DEFAULT_ASPECT_RATIO, Float.valueOf(jVar.f14613m)));
        }
    }

    public static boolean b(D1.b bVar) {
        if (bVar != null) {
            return bVar.R0() && ((Float) ((J1.a) ((List) bVar.f158b).get(0)).f2847b).floatValue() == CropImageView.DEFAULT_ASPECT_RATIO;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
    public static D1.f c(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        D1.a aVar;
        boolean z10 = cVar.B() == JsonReader$Token.BEGIN_OBJECT;
        if (z10) {
            cVar.c();
        }
        D1.c cVarA = null;
        D1.g gVarB = null;
        D1.b bVarQ = null;
        D1.a aVar2 = null;
        D1.b bVarQ2 = null;
        D1.b bVarQ3 = null;
        D1.b bVarQ4 = null;
        D1.b bVarQ5 = null;
        D1.b bVarQ6 = null;
        D1.a aVarS = null;
        D1.b bVarQ7 = null;
        D1.b bVarQ8 = null;
        while (cVar.m()) {
            switch (cVar.F(f2365a)) {
                case 0:
                    cVar.c();
                    while (cVar.m()) {
                        if (cVar.F(f2366b) != 0) {
                            cVar.J();
                            cVar.b0();
                        } else {
                            cVarA = AbstractC0223a.a(cVar, jVar);
                        }
                    }
                    cVar.l();
                    break;
                case 1:
                    gVarB = AbstractC0223a.b(cVar, jVar);
                    break;
                case 2:
                    aVar2 = new D1.a(q.a(cVar, jVar, 1.0f, C0228f.f2374g, false), 4);
                    break;
                case 3:
                    bVarQ6 = Q3.l.Q(cVar, jVar, false);
                    a(bVarQ6, jVar);
                    break;
                case 4:
                    bVarQ = Q3.l.Q(cVar, jVar, false);
                    a(bVarQ, jVar);
                    break;
                case 5:
                    aVarS = Q3.l.S(cVar, jVar);
                    break;
                case 6:
                    bVarQ7 = Q3.l.Q(cVar, jVar, false);
                    break;
                case 7:
                    bVarQ8 = Q3.l.Q(cVar, jVar, false);
                    break;
                case 8:
                    bVarQ2 = Q3.l.Q(cVar, jVar, false);
                    break;
                case 9:
                    bVarQ3 = Q3.l.Q(cVar, jVar, false);
                    break;
                case 10:
                    bVarQ4 = Q3.l.Q(cVar, jVar, false);
                    a(bVarQ4, jVar);
                    break;
                case 11:
                    bVarQ5 = Q3.l.Q(cVar, jVar, false);
                    a(bVarQ5, jVar);
                    break;
                default:
                    cVar.J();
                    cVar.b0();
                    break;
            }
        }
        if (z10) {
            cVar.l();
        }
        if (cVarA == null || (cVarA.R0() && ((PointF) ((J1.a) cVarA.f796a.get(0)).f2847b).equals(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO))) {
            cVarA = null;
        }
        D1.g gVar = (gVarB == null || (!(gVarB instanceof D1.d) && gVarB.R0() && ((PointF) ((J1.a) gVarB.P0().get(0)).f2847b).equals(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO))) ? null : gVarB;
        D1.b bVar = b(bVarQ) ? null : bVarQ;
        if (aVar2 == null) {
            aVar = null;
        } else {
            if (aVar2.R0()) {
                J1.c cVar2 = (J1.c) ((J1.a) ((List) aVar2.f158b).get(0)).f2847b;
                if (cVar2.f2865a == 1.0f && cVar2.f2866b == 1.0f) {
                    aVar = null;
                }
            }
            aVar = aVar2;
        }
        return new D1.f(cVarA, gVar, aVar, bVar, aVarS, bVarQ7, bVarQ8, (bVarQ2 == null || (bVarQ2.R0() && ((Float) ((J1.a) ((List) bVarQ2.f158b).get(0)).f2847b).floatValue() == CropImageView.DEFAULT_ASPECT_RATIO)) ? null : bVarQ2, (bVarQ3 == null || (bVarQ3.R0() && ((Float) ((J1.a) ((List) bVarQ3.f158b).get(0)).f2847b).floatValue() == CropImageView.DEFAULT_ASPECT_RATIO)) ? null : bVarQ3, b(bVarQ4) ? null : bVarQ4, b(bVarQ5) ? null : bVarQ5, b(bVarQ6) ? null : bVarQ6);
    }
}
