package p287y1;

import C1.e;
import D1.f;
import E1.j;
import F1.b;
import I1.h;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p298z1.a;
import p298z1.g;
import p298z1.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements e, n, j, a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f39271a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f39272b = new Path();
    public final w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f39273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f39274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f39275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f39276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f39277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f39278i;
    public d j;

    public r(w wVar, b bVar, j jVar) {
        this.c = wVar;
        this.f39273d = bVar;
        this.f39274e = (String) jVar.f1208b;
        this.f39275f = jVar.f1209d;
        g gVarL0 = jVar.c.L0();
        this.f39276g = gVarL0;
        bVar.g(gVarL0);
        gVarL0.a(this);
        g gVarL1 = ((D1.b) jVar.f1210e).L0();
        this.f39277h = gVarL1;
        bVar.g(gVarL1);
        gVarL1.a(this);
        f fVar = (f) jVar.f1211f;
        fVar.getClass();
        p pVar = new p(fVar);
        this.f39278i = pVar;
        pVar.a(bVar);
        pVar.b(this);
    }

    @Override // p298z1.a
    public final void a() {
        this.c.invalidateSelf();
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
        this.j.b(list, list2);
    }

    @Override // p287y1.e
    public final void c(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        float fFloatValue = ((Float) this.f39276g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f39277h.f()).floatValue();
        p pVar = this.f39278i;
        float fFloatValue3 = ((Float) pVar.f39484v.f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) pVar.w.f()).floatValue() / 100.0f;
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            Matrix matrix2 = this.f39271a;
            matrix2.set(matrix);
            float f10 = i10;
            matrix2.preConcat(pVar.f(f10 + fFloatValue2));
            this.j.c(canvas, matrix2, (int) (h.f(fFloatValue3, fFloatValue4, f10 / fFloatValue) * i3), bVar);
        }
    }

    @Override // C1.f
    public final void d(A3.a aVar, Object obj) {
        if (this.f39278i.c(aVar, obj)) {
            return;
        }
        if (obj == z.f14747s) {
            this.f39276g.k(aVar);
        } else if (obj == z.f14748t) {
            this.f39277h.k(aVar);
        }
    }

    @Override // C1.f
    public final void e(e eVar, int i3, ArrayList arrayList, e eVar2) {
        h.g(eVar, i3, arrayList, eVar2, this);
        for (int i10 = 0; i10 < this.j.f39198i.size(); i10++) {
            c cVar = (c) this.j.f39198i.get(i10);
            if (cVar instanceof k) {
                h.g(eVar, i3, arrayList, eVar2, (k) cVar);
            }
        }
    }

    @Override // p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        this.j.f(rectF, matrix, z10);
    }

    @Override // p287y1.j
    public final void g(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((c) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new d(this.c, this.f39273d, "Repeater", this.f39275f, arrayList, null);
    }

    @Override // p287y1.c
    public final String getName() {
        return this.f39274e;
    }

    @Override // p287y1.n
    public final Path getPath() {
        Path path = this.j.getPath();
        Path path2 = this.f39272b;
        path2.reset();
        float fFloatValue = ((Float) this.f39276g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f39277h.f()).floatValue();
        for (int i3 = ((int) fFloatValue) - 1; i3 >= 0; i3--) {
            Matrix matrixF = this.f39278i.f(i3 + fFloatValue2);
            Matrix matrix = this.f39271a;
            matrix.set(matrixF);
            path2.addPath(path, matrix);
        }
        return path2;
    }
}
