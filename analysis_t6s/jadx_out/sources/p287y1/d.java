package p287y1;

import A.n;
import C1.e;
import C1.f;
import F1.b;
import I1.j;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.w;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import p298z1.a;
import p298z1.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements e, n, a, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f39191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f39192b;
    public final j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f39193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f39194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f39195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f39196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f39197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f39198i;
    public final w j;
    public ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f39199l;

    public d(w wVar, b bVar, E1.n nVar, com.airbnb.lottie.j jVar) {
        D1.f fVar;
        String str = nVar.f1220a;
        boolean z10 = nVar.c;
        List list = nVar.f1221b;
        ArrayList arrayList = new ArrayList(list.size());
        int i3 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVarA = ((E1.b) list.get(i10)).a(wVar, jVar, bVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        while (true) {
            if (i3 >= list.size()) {
                fVar = null;
                break;
            }
            E1.b bVar2 = (E1.b) list.get(i3);
            if (bVar2 instanceof D1.f) {
                fVar = (D1.f) bVar2;
                break;
            }
            i3++;
        }
        this(wVar, bVar, str, z10, arrayList, fVar);
    }

    @Override // p298z1.a
    public final void a() {
        this.j.invalidateSelf();
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f39198i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            cVar.b(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(cVar);
        }
    }

    @Override // p287y1.e
    public final void c(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        if (this.f39197h) {
            return;
        }
        Matrix matrix2 = this.f39193d;
        matrix2.set(matrix);
        p pVar = this.f39199l;
        if (pVar != null) {
            matrix2.preConcat(pVar.e());
            p298z1.d dVar = pVar.f39478p;
            i3 = (int) (((((dVar == null ? 100 : ((Integer) dVar.f()).intValue()) / 100.0f) * i3) / 255.0f) * 255.0f);
        }
        w wVar = this.j;
        boolean z10 = (wVar.f14710v && h() && i3 != 255) || (bVar != null && wVar.w && h());
        int i10 = z10 ? 255 : i3;
        j jVar = this.c;
        if (z10) {
            RectF rectF = this.f39192b;
            rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            f(rectF, matrix, true);
            n nVar = this.f39191a;
            nVar.f32b = i3;
            if (bVar != null) {
                if (Color.alpha(bVar.f2564d) > 0) {
                    nVar.c = bVar;
                } else {
                    nVar.c = null;
                }
                bVar = null;
            } else {
                nVar.c = null;
            }
            canvas = jVar.e(canvas, rectF, nVar);
        } else if (bVar != null) {
            I1.b bVar2 = new I1.b(bVar);
            bVar2.b(i10);
            bVar = bVar2;
        }
        ArrayList arrayList = this.f39198i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof e) {
                ((e) obj).c(canvas, matrix2, i10, bVar);
            }
        }
        if (z10) {
            jVar.c();
        }
    }

    @Override // C1.f
    public final void d(A3.a aVar, Object obj) {
        p pVar = this.f39199l;
        if (pVar != null) {
            pVar.c(aVar, obj);
        }
    }

    @Override // C1.f
    public final void e(e eVar, int i3, ArrayList arrayList, e eVar2) {
        String str = this.f39196g;
        if (!eVar.c(i3, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            e eVar3 = new e(eVar2);
            eVar3.f546a.add(str);
            if (eVar.a(i3, str)) {
                e eVar4 = new e(eVar3);
                eVar4.f547b = this;
                arrayList.add(eVar4);
            }
            eVar2 = eVar3;
        }
        if (!eVar.d(i3, str)) {
            return;
        }
        int iB = eVar.b(i3, str) + i3;
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.f39198i;
            if (i10 >= arrayList2.size()) {
                return;
            }
            c cVar = (c) arrayList2.get(i10);
            if (cVar instanceof f) {
                ((f) cVar).e(eVar, iB, arrayList, eVar2);
            }
            i10++;
        }
    }

    @Override // p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        Matrix matrix2 = this.f39193d;
        matrix2.set(matrix);
        p pVar = this.f39199l;
        if (pVar != null) {
            matrix2.preConcat(pVar.e());
        }
        RectF rectF2 = this.f39195f;
        rectF2.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        ArrayList arrayList = this.f39198i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof e) {
                ((e) cVar).f(rectF2, matrix2, z10);
                rectF.union(rectF2);
            }
        }
    }

    public final List g() {
        if (this.k == null) {
            this.k = new ArrayList();
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.f39198i;
                if (i3 >= arrayList.size()) {
                    break;
                }
                c cVar = (c) arrayList.get(i3);
                if (cVar instanceof n) {
                    this.k.add((n) cVar);
                }
                i3++;
            }
        }
        return this.k;
    }

    @Override // p287y1.c
    public final String getName() {
        throw null;
    }

    @Override // p287y1.n
    public final Path getPath() {
        Matrix matrix = this.f39193d;
        matrix.reset();
        p pVar = this.f39199l;
        if (pVar != null) {
            matrix.set(pVar.e());
        }
        Path path = this.f39194e;
        path.reset();
        if (!this.f39197h) {
            ArrayList arrayList = this.f39198i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) arrayList.get(size);
                if (cVar instanceof n) {
                    path.addPath(((n) cVar).getPath(), matrix);
                }
            }
        }
        return path;
    }

    public final boolean h() {
        int i3 = 0;
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f39198i;
            if (i3 >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i3) instanceof e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
            i3++;
        }
    }

    public d(w wVar, b bVar, String str, boolean z10, ArrayList arrayList, D1.f fVar) {
        this.f39191a = new n(4);
        this.f39192b = new RectF();
        this.c = new j();
        this.f39193d = new Matrix();
        this.f39194e = new Path();
        this.f39195f = new RectF();
        this.f39196g = str;
        this.j = wVar;
        this.f39197h = z10;
        this.f39198i = arrayList;
        if (fVar != null) {
            p pVar = new p(fVar);
            this.f39199l = pVar;
            pVar.a(bVar);
            pVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof j) {
                arrayList2.add((j) cVar);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList2.get(size2)).g(arrayList.listIterator(arrayList.size()));
        }
    }
}
