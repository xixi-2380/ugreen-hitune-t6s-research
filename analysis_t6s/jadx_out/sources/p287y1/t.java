package p287y1;

import C1.e;
import E1.o;
import F1.b;
import I1.h;
import Y1.c;
import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.List;
import p298z1.a;
import p298z1.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements n, a, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39282b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f39283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f39284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39285f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f39281a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f39286g = new c(1);

    public t(w wVar, b bVar, o oVar) {
        this.f39282b = oVar.f1222a;
        this.c = oVar.f1224d;
        this.f39283d = wVar;
        l lVar = new l((List) oVar.c.f158b);
        this.f39284e = lVar;
        bVar.g(lVar);
        lVar.a(this);
    }

    @Override // p298z1.a
    public final void a() {
        this.f39285f = false;
        this.f39283d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[SYNTHETIC] */
    @Override // p287y1.c
    public final void b(List list, List list2) {
        ArrayList arrayList = null;
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i3 >= arrayList2.size()) {
                this.f39284e.f39456m = arrayList;
                return;
            }
            c cVar = (c) arrayList2.get(i3);
            if (cVar instanceof v) {
                v vVar = (v) cVar;
                if (vVar.c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    this.f39286g.f6055a.add(vVar);
                    vVar.d(this);
                } else if (!(cVar instanceof s)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    s sVar = (s) cVar;
                    sVar.f39280b.a(this);
                    arrayList.add(sVar);
                }
            } else if (!(cVar instanceof s)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                s sVar2 = (s) cVar;
                sVar2.f39280b.a(this);
                arrayList.add(sVar2);
            }
            i3++;
        }
    }

    @Override // C1.f
    public final void d(A3.a aVar, Object obj) {
        if (obj == z.f14731N) {
            this.f39284e.k(aVar);
        }
    }

    @Override // C1.f
    public final void e(e eVar, int i3, ArrayList arrayList, e eVar2) {
        h.g(eVar, i3, arrayList, eVar2, this);
    }

    @Override // p287y1.c
    public final String getName() {
        return this.f39282b;
    }

    @Override // p287y1.n
    public final Path getPath() {
        boolean z10 = this.f39285f;
        l lVar = this.f39284e;
        Path path = this.f39281a;
        if (z10 && lVar.f39436e == null) {
            return path;
        }
        path.reset();
        if (this.c) {
            this.f39285f = true;
            return path;
        }
        Path path2 = (Path) lVar.f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f39286g.a(path);
        this.f39285f = true;
        return path;
    }
}
