package Z5;

import Nb.x;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p098h6.a f6624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p019b6.f f6625b;
    public final g6.m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g6.i f6626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ob.h f6627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f6628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f6629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p113i6.s f6630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Nb.o f6631i;
    public final p113i6.f j;

    public n(p113i6.s sVar, p098h6.a aVar, Nb.o oVar, p019b6.f fVar, g6.m mVar, g6.i iVar, Ob.h hVar, x xVar, a aVar2, p113i6.f fVar2) {
        new HashMap();
        this.f6624a = aVar;
        this.f6630h = sVar;
        this.f6631i = oVar;
        this.f6625b = fVar;
        this.c = mVar;
        this.f6626d = iVar;
        this.f6627e = hVar;
        this.f6629g = xVar;
        this.f6628f = aVar2;
        this.j = fVar2;
    }

    public final void finalize() throws Throwable {
        a aVar = this.f6628f;
        aVar.f6562a.shutdown();
        aVar.f6563b.h();
        aVar.c.shutdown();
        super.finalize();
    }
}
