package H1;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2397a = com.airbnb.lottie.parser.moshi.a.a("k");

    public static ArrayList a(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar, float f10, F f11, boolean z10) {
        com.airbnb.lottie.parser.moshi.b bVar2;
        com.airbnb.lottie.j jVar2;
        float f12;
        F f13;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (bVar.B() == JsonReader$Token.STRING) {
            jVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        bVar.c();
        while (bVar.m()) {
            if (bVar.F(f2397a) != 0) {
                bVar.b0();
            } else if (bVar.B() == JsonReader$Token.BEGIN_ARRAY) {
                bVar.a();
                if (bVar.B() == JsonReader$Token.NUMBER) {
                    com.airbnb.lottie.parser.moshi.b bVar3 = bVar;
                    com.airbnb.lottie.j jVar3 = jVar;
                    float f14 = f10;
                    F f15 = f11;
                    boolean z12 = z10;
                    J1.a aVarB = p.b(bVar3, jVar3, f14, f15, false, z12);
                    bVar2 = bVar3;
                    jVar2 = jVar3;
                    f12 = f14;
                    f13 = f15;
                    z11 = z12;
                    arrayList.add(aVarB);
                } else {
                    bVar2 = bVar;
                    jVar2 = jVar;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                    while (bVar2.m()) {
                        arrayList.add(p.b(bVar2, jVar2, f12, f13, true, z11));
                    }
                }
                bVar2.d();
                bVar = bVar2;
                jVar = jVar2;
                f10 = f12;
                f11 = f13;
                z10 = z11;
            } else {
                com.airbnb.lottie.parser.moshi.b bVar4 = bVar;
                arrayList.add(p.b(bVar4, jVar, f10, f11, false, z10));
                bVar = bVar4;
            }
        }
        bVar.l();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i3;
        Object obj;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            i3 = size - 1;
            if (i10 >= i3) {
                break;
            }
            J1.a aVar = (J1.a) arrayList.get(i10);
            i10++;
            J1.a aVar2 = (J1.a) arrayList.get(i10);
            aVar.f2852h = Float.valueOf(aVar2.f2851g);
            if (aVar.c == null && (obj = aVar2.f2847b) != null) {
                aVar.c = obj;
                if (aVar instanceof p298z1.j) {
                    ((p298z1.j) aVar).d();
                }
            }
        }
        J1.a aVar3 = (J1.a) arrayList.get(i3);
        if ((aVar3.f2847b == null || aVar3.c == null) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
