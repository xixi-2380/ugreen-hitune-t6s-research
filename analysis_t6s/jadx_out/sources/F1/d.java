package F1;

import A.n;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public p298z1.d f1597D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ArrayList f1598E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final RectF f1599F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final RectF f1600G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final RectF f1601H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final I1.j f1602I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final n f1603J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public float f1604K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f1605L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p298z1.f f1606M;

    public d(w wVar, f fVar, List list, com.airbnb.lottie.j jVar) {
        b bVar;
        b hVar;
        super(wVar, fVar);
        this.f1598E = new ArrayList();
        this.f1599F = new RectF();
        this.f1600G = new RectF();
        this.f1601H = new RectF();
        this.f1602I = new I1.j();
        this.f1603J = new n(4);
        this.f1605L = true;
        D1.b bVar2 = fVar.f1632s;
        if (bVar2 != null) {
            p298z1.g gVarL0 = bVar2.L0();
            this.f1597D = gVarL0;
            g(gVarL0);
            this.f1597D.a(this);
        } else {
            this.f1597D = null;
        }
        androidx.collection.k kVar = new androidx.collection.k(jVar.j.size());
        int size = list.size() - 1;
        b bVar3 = null;
        while (true) {
            if (size < 0) {
                for (int i3 = 0; i3 < kVar.i(); i3++) {
                    b bVar4 = (b) kVar.c(kVar.f(i3));
                    if (bVar4 != null && (bVar = (b) kVar.c(bVar4.f1587p.f1621f)) != null) {
                        bVar4.f1591t = bVar;
                    }
                }
                U2.a aVar = this.f1587p.x;
                if (aVar != null) {
                    this.f1606M = new p298z1.f(this, this, aVar);
                    return;
                }
                return;
            }
            f fVar2 = (f) list.get(size);
            switch (a.f1570a[fVar2.f1620e.ordinal()]) {
                case 1:
                    hVar = new h(wVar, fVar2, this, jVar);
                    break;
                case 2:
                    hVar = new d(wVar, fVar2, (List) jVar.c.get(fVar2.f1622g), jVar);
                    break;
                case 3:
                    hVar = new i(wVar, fVar2);
                    break;
                case 4:
                    hVar = new e(wVar, fVar2);
                    break;
                case 5:
                    hVar = new g(wVar, fVar2);
                    break;
                case 6:
                    hVar = new m(wVar, fVar2);
                    break;
                default:
                    I1.d.b("Unknown layer type " + fVar2.f1620e);
                    hVar = null;
                    break;
            }
            if (hVar != null) {
                kVar.g(hVar.f1587p.f1619d, hVar);
                if (bVar3 != null) {
                    bVar3.f1590s = hVar;
                    bVar3 = null;
                } else {
                    this.f1598E.add(0, hVar);
                    int i10 = c.f1596a[fVar2.f1634u.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        bVar3 = hVar;
                    }
                }
            }
            size--;
        }
    }

    @Override // F1.b, C1.f
    public final void d(A3.a aVar, Object obj) {
        super.d(aVar, obj);
        if (obj == z.f14720C) {
            q qVar = new q(aVar, null);
            this.f1597D = qVar;
            qVar.a(this);
            g(this.f1597D);
            return;
        }
        p298z1.f fVar = this.f1606M;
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
        ArrayList arrayList = this.f1598E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.f1599F;
            rectF2.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            ((b) arrayList.get(size)).f(rectF2, this.f1585n, true);
            rectF.union(rectF2);
        }
    }

    @Override // F1.b
    public final void j(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        Canvas canvasE;
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        boolean z10 = false;
        p298z1.f fVar = this.f1606M;
        boolean z11 = (bVar == null && fVar == null) ? false : true;
        w wVar = this.f1586o;
        boolean z12 = wVar.f14710v;
        ArrayList<b> arrayList = this.f1598E;
        if ((z12 && arrayList.size() > 1 && i3 != 255) || (z11 && wVar.w)) {
            z10 = true;
        }
        int i10 = z10 ? 255 : i3;
        if (fVar != null) {
            bVar = fVar.b(matrix, i10);
        }
        boolean z13 = this.f1605L;
        f fVar2 = this.f1587p;
        RectF rectF = this.f1600G;
        if (z13 || !"__container".equals(fVar2.c)) {
            rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fVar2.f1628o, fVar2.f1629p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            for (b bVar2 : arrayList) {
                RectF rectF2 = this.f1601H;
                bVar2.f(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        I1.j jVar = this.f1602I;
        if (z10) {
            n nVar = this.f1603J;
            nVar.c = null;
            nVar.f32b = i3;
            if (bVar != null) {
                if (Color.alpha(bVar.f2564d) > 0) {
                    nVar.c = bVar;
                } else {
                    nVar.c = null;
                }
                bVar = null;
            }
            canvasE = jVar.e(canvas, rectF, nVar);
        } else {
            canvasE = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((b) arrayList.get(size)).c(canvasE, matrix, i10, bVar);
            }
        }
        if (z10) {
            jVar.c();
        }
        canvas.restore();
        AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
    }

    @Override // F1.b
    public final void o(C1.e eVar, int i3, ArrayList arrayList, C1.e eVar2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.f1598E;
            if (i10 >= arrayList2.size()) {
                return;
            }
            ((b) arrayList2.get(i10)).e(eVar, i3, arrayList, eVar2);
            i10++;
        }
    }

    @Override // F1.b
    public final void p(boolean z10) {
        super.p(z10);
        Iterator it = this.f1598E.iterator();
        while (it.hasNext()) {
            ((b) it.next()).p(z10);
        }
    }

    @Override // F1.b
    public final void q(float f10) {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        this.f1604K = f10;
        super.q(f10);
        p298z1.d dVar = this.f1597D;
        f fVar = this.f1587p;
        if (dVar != null) {
            com.airbnb.lottie.j jVar = this.f1586o.f14692a;
            f10 = ((((Float) dVar.f()).floatValue() * fVar.f1618b.f14614n) - fVar.f1618b.f14612l) / ((jVar.f14613m - jVar.f14612l) + 0.01f);
        }
        if (this.f1597D == null) {
            float f11 = fVar.f1627n;
            com.airbnb.lottie.j jVar2 = fVar.f1618b;
            f10 -= f11 / (jVar2.f14613m - jVar2.f14612l);
        }
        if (fVar.f1626m != CropImageView.DEFAULT_ASPECT_RATIO && !"__container".equals(fVar.c)) {
            f10 /= fVar.f1626m;
        }
        ArrayList arrayList = this.f1598E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((b) arrayList.get(size)).q(f10);
        }
        AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
    }
}
