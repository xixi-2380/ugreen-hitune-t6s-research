package p287y1;

import E1.j;
import F1.b;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;
import p298z1.a;
import p298z1.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements c, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f39293b = new ArrayList();
    public final ShapeTrimPath$Type c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f39294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f39295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f39296f;

    public v(b bVar, j jVar) {
        this.f39292a = jVar.f1209d;
        this.c = (ShapeTrimPath$Type) jVar.f1208b;
        g gVarL0 = jVar.c.L0();
        this.f39294d = gVarL0;
        g gVarL1 = ((D1.b) jVar.f1210e).L0();
        this.f39295e = gVarL1;
        g gVarL2 = ((D1.b) jVar.f1211f).L0();
        this.f39296f = gVarL2;
        bVar.g(gVarL0);
        bVar.g(gVarL1);
        bVar.g(gVarL2);
        gVarL0.a(this);
        gVarL1.a(this);
        gVarL2.a(this);
    }

    @Override // p298z1.a
    public final void a() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f39293b;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i3)).a();
            i3++;
        }
    }

    public final void d(a aVar) {
        this.f39293b.add(aVar);
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
    }
}
