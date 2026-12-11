package H1;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: renamed from: H1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0223a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2362a = com.airbnb.lottie.parser.moshi.a.a("k", "x", "y");

    public static D1.c a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar.B() == JsonReader$Token.BEGIN_ARRAY) {
            cVar.a();
            while (cVar.m()) {
                com.airbnb.lottie.parser.moshi.c cVar2 = cVar;
                com.airbnb.lottie.j jVar2 = jVar;
                arrayList.add(new p298z1.j(jVar2, p.b(cVar2, jVar2, I1.l.c(), C0228f.f2372e, cVar.B() == JsonReader$Token.BEGIN_OBJECT, false)));
                cVar = cVar2;
                jVar = jVar2;
            }
            cVar.d();
            q.b(arrayList);
        } else {
            arrayList.add(new J1.a(o.b(cVar, I1.l.c())));
        }
        return new D1.c(arrayList);
    }

    public static D1.g b(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        cVar.c();
        D1.c cVarA = null;
        D1.b bVarQ = null;
        boolean z10 = false;
        D1.b bVarQ2 = null;
        while (cVar.B() != JsonReader$Token.END_OBJECT) {
            int iF = cVar.F(f2362a);
            if (iF == 0) {
                cVarA = a(cVar, jVar);
            } else if (iF != 1) {
                if (iF != 2) {
                    cVar.J();
                    cVar.b0();
                } else if (cVar.B() == JsonReader$Token.STRING) {
                    cVar.b0();
                    z10 = true;
                } else {
                    bVarQ = Q3.l.Q(cVar, jVar, true);
                }
            } else if (cVar.B() == JsonReader$Token.STRING) {
                cVar.b0();
                z10 = true;
            } else {
                bVarQ2 = Q3.l.Q(cVar, jVar, true);
            }
        }
        cVar.l();
        if (z10) {
            jVar.a("Lottie doesn't support expressions.");
        }
        return cVarA != null ? cVarA : new D1.d(bVarQ2, bVarQ);
    }
}
