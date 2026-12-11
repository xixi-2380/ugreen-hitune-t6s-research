package H1;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f2409a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2410b = com.airbnb.lottie.parser.moshi.a.a(az.aF, az.aE, az.aC, "o");

    @Override // H1.F
    public final Object c(com.airbnb.lottie.parser.moshi.b bVar, float f10) {
        if (bVar.B() == JsonReader$Token.BEGIN_ARRAY) {
            bVar.a();
        }
        bVar.c();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zN = false;
        while (bVar.m()) {
            int iF = bVar.F(f2410b);
            if (iF == 0) {
                zN = bVar.n();
            } else if (iF == 1) {
                arrayListC = o.c(bVar, f10);
            } else if (iF == 2) {
                arrayListC2 = o.c(bVar, f10);
            } else if (iF != 3) {
                bVar.J();
                bVar.b0();
            } else {
                arrayListC3 = o.c(bVar, f10);
            }
        }
        bVar.l();
        if (bVar.B() == JsonReader$Token.END_ARRAY) {
            bVar.d();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new E1.l(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 1; i3 < size; i3++) {
            PointF pointF2 = (PointF) arrayListC.get(i3);
            int i10 = i3 - 1;
            arrayList.add(new C1.a(I1.h.a((PointF) arrayListC.get(i10), (PointF) arrayListC3.get(i10)), I1.h.a(pointF2, (PointF) arrayListC2.get(i3)), pointF2));
        }
        if (zN) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i11 = size - 1;
            arrayList.add(new C1.a(I1.h.a((PointF) arrayListC.get(i11), (PointF) arrayListC3.get(i11)), I1.h.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new E1.l(pointF, zN, arrayList);
    }
}
