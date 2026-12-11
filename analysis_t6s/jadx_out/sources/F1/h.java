package F1;

import E1.n;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p287y1.d f1637D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final d f1638E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final p298z1.f f1639F;

    public h(w wVar, f fVar, d dVar, com.airbnb.lottie.j jVar) {
        super(wVar, fVar);
        this.f1638E = dVar;
        p287y1.d dVar2 = new p287y1.d(wVar, this, new n("__container", fVar.f1617a, false), jVar);
        this.f1637D = dVar2;
        List list = Collections.EMPTY_LIST;
        dVar2.b(list, list);
        U2.a aVar = this.f1587p.x;
        if (aVar != null) {
            this.f1639F = new p298z1.f(this, this, aVar);
        }
    }

    @Override // F1.b, C1.f
    public final void d(A3.a aVar, Object obj) {
        super.d(aVar, obj);
        PointF pointF = z.f14732a;
        p298z1.f fVar = this.f1639F;
        if (obj == 5 && fVar != null) {
            fVar.c.k(aVar);
            return;
        }
        if (obj == z.f14722E && fVar != null) {
            fVar.c(aVar);
            return;
        }
        if (obj == z.f14723F && fVar != null) {
            fVar.f39444e.k(aVar);
            return;
        }
        if (obj == z.f14724G && fVar != null) {
            fVar.f39445f.k(aVar);
        } else {
            if (obj != z.f14725H || fVar == null) {
                return;
            }
            fVar.f39446g.k(aVar);
        }
    }

    @Override // F1.b, p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        this.f1637D.f(rectF, this.f1585n, z10);
    }

    @Override // F1.b
    public final void j(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        p298z1.f fVar = this.f1639F;
        if (fVar != null) {
            bVar = fVar.b(matrix, i3);
        }
        this.f1637D.c(canvas, matrix, i3, bVar);
    }

    @Override // F1.b
    public final Ac.e k() {
        Ac.e eVar = this.f1587p.w;
        return eVar != null ? eVar : this.f1638E.f1587p.w;
    }

    @Override // F1.b
    public final void o(C1.e eVar, int i3, ArrayList arrayList, C1.e eVar2) {
        this.f1637D.e(eVar, i3, arrayList, eVar2);
    }
}
