package androidx.compose.ui.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0726i implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f11241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f11242b;
    public float[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f11243d;

    public C0726i(Path path) {
        this.f11241a = path;
    }

    public final void a(F.d dVar) {
        float f10 = dVar.f1555a;
        float f11 = dVar.f1557d;
        float f12 = dVar.c;
        float f13 = dVar.f1556b;
        if (Float.isNaN(f10)) {
            throw new IllegalStateException("Rect.left is NaN");
        }
        if (Float.isNaN(f13)) {
            throw new IllegalStateException("Rect.top is NaN");
        }
        if (Float.isNaN(f12)) {
            throw new IllegalStateException("Rect.right is NaN");
        }
        if (Float.isNaN(f11)) {
            throw new IllegalStateException("Rect.bottom is NaN");
        }
        if (this.f11242b == null) {
            this.f11242b = new RectF();
        }
        RectF rectF = this.f11242b;
        kotlin.jvm.internal.h.d(rectF);
        rectF.set(f10, f13, f12, f11);
        RectF rectF2 = this.f11242b;
        kotlin.jvm.internal.h.d(rectF2);
        this.f11241a.addRect(rectF2, Path.Direction.CCW);
    }

    public final void b(F.e eVar) {
        if (this.f11242b == null) {
            this.f11242b = new RectF();
        }
        RectF rectF = this.f11242b;
        kotlin.jvm.internal.h.d(rectF);
        float f10 = eVar.f1558a;
        long j = eVar.f1564h;
        long j2 = eVar.f1563g;
        long j3 = eVar.f1562f;
        long j9 = eVar.f1561e;
        rectF.set(f10, eVar.f1559b, eVar.c, eVar.f1560d);
        if (this.c == null) {
            this.c = new float[8];
        }
        float[] fArr = this.c;
        kotlin.jvm.internal.h.d(fArr);
        fArr[0] = F.a.b(j9);
        fArr[1] = F.a.c(j9);
        fArr[2] = F.a.b(j3);
        fArr[3] = F.a.c(j3);
        fArr[4] = F.a.b(j2);
        fArr[5] = F.a.c(j2);
        fArr[6] = F.a.b(j);
        fArr[7] = F.a.c(j);
        RectF rectF2 = this.f11242b;
        kotlin.jvm.internal.h.d(rectF2);
        float[] fArr2 = this.c;
        kotlin.jvm.internal.h.d(fArr2);
        this.f11241a.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public final void c(float f10, float f11) {
        this.f11241a.lineTo(f10, f11);
    }

    public final boolean d(M m2, M m3, int i3) {
        Path.Op op;
        if (i3 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i3 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i3 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i3 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(m2 instanceof C0726i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C0726i) m2).f11241a;
        if (m3 instanceof C0726i) {
            return this.f11241a.op(path, ((C0726i) m3).f11241a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void e() {
        this.f11241a.reset();
    }

    public final void f(int i3) {
        this.f11241a.setFillType(i3 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }
}
