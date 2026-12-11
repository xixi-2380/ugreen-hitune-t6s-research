package I1;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.widget.d1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f2581a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static int c(int i3) {
        return Math.max(0, Math.min(255, i3));
    }

    public static int d(float f10, float f11) {
        int i3 = (int) f10;
        int i10 = (int) f11;
        int i11 = i3 / i10;
        int i12 = i3 % i10;
        if (!((i3 ^ i10) >= 0) && i12 != 0) {
            i11--;
        }
        return i3 - (i10 * i11);
    }

    public static void e(E1.l lVar, Path path) {
        Path path2;
        path.reset();
        PointF pointF = lVar.f1214b;
        ArrayList arrayList = lVar.f1213a;
        path.moveTo(pointF.x, pointF.y);
        float f10 = pointF.x;
        float f11 = pointF.y;
        PointF pointF2 = f2581a;
        pointF2.set(f10, f11);
        int i3 = 0;
        while (i3 < arrayList.size()) {
            C1.a aVar = (C1.a) arrayList.get(i3);
            PointF pointF3 = aVar.f527a;
            PointF pointF4 = aVar.f528b;
            PointF pointF5 = aVar.c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i3++;
            path = path2;
        }
        Path path3 = path;
        if (lVar.c) {
            path3.close();
        }
    }

    public static float f(float f10, float f11, float f12) {
        return d1.a(f11, f10, f12, f10);
    }

    public static void g(C1.e eVar, int i3, ArrayList arrayList, C1.e eVar2, p287y1.k kVar) {
        if (eVar.a(i3, kVar.getName())) {
            String name = kVar.getName();
            C1.e eVar3 = new C1.e(eVar2);
            eVar3.f546a.add(name);
            C1.e eVar4 = new C1.e(eVar3);
            eVar4.f547b = kVar;
            arrayList.add(eVar4);
        }
    }
}
