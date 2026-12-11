package p287y1;

import E1.h;
import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p298z1.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements n, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f39243a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f39244b = new Path();
    public final Path c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f39245d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f39246e;

    public m(h hVar) {
        this.f39246e = hVar;
    }

    public final void a(Path.Op op) {
        Path path = this.f39244b;
        path.reset();
        Path path2 = this.f39243a;
        path2.reset();
        ArrayList arrayList = this.f39245d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            n nVar = (n) arrayList.get(size);
            if (nVar instanceof d) {
                d dVar = (d) nVar;
                ArrayList arrayList2 = (ArrayList) dVar.g();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((n) arrayList2.get(size2)).getPath();
                    Matrix matrixE = dVar.f39193d;
                    p pVar = dVar.f39199l;
                    if (pVar != null) {
                        matrixE = pVar.e();
                    } else {
                        matrixE.reset();
                    }
                    path3.transform(matrixE);
                    path.addPath(path3);
                }
            } else {
                path.addPath(nVar.getPath());
            }
        }
        int i3 = 0;
        n nVar2 = (n) arrayList.get(0);
        if (nVar2 instanceof d) {
            d dVar2 = (d) nVar2;
            List listG = dVar2.g();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listG;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((n) arrayList3.get(i3)).getPath();
                Matrix matrixE2 = dVar2.f39193d;
                p pVar2 = dVar2.f39199l;
                if (pVar2 != null) {
                    matrixE2 = pVar2.e();
                } else {
                    matrixE2.reset();
                }
                path4.transform(matrixE2);
                path2.addPath(path4);
                i3++;
            }
        } else {
            path2.set(nVar2.getPath());
        }
        this.c.op(path2, path, op);
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f39245d;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((n) arrayList.get(i3)).b(list, list2);
            i3++;
        }
    }

    @Override // p287y1.j
    public final void g(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVar = (c) listIterator.previous();
            if (cVar instanceof n) {
                this.f39245d.add((n) cVar);
                listIterator.remove();
            }
        }
    }

    @Override // p287y1.n
    public final Path getPath() {
        Path path = this.c;
        path.reset();
        h hVar = this.f39246e;
        if (!hVar.f1198b) {
            int i3 = l.f39242a[hVar.f1197a.ordinal()];
            if (i3 == 1) {
                int i10 = 0;
                while (true) {
                    ArrayList arrayList = this.f39245d;
                    if (i10 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((n) arrayList.get(i10)).getPath());
                    i10++;
                }
            } else {
                if (i3 == 2) {
                    a(Path.Op.UNION);
                    return path;
                }
                if (i3 == 3) {
                    a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (i3 == 4) {
                    a(Path.Op.INTERSECT);
                    return path;
                }
                if (i3 == 5) {
                    a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
