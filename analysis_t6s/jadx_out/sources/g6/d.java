package g6;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p019b6.f f30597a;

    public d(p019b6.f fVar) {
        this.f30597a = fVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        h hVar = (h) obj;
        return new p126j6.c(this.f30597a.a(hVar.f30598a.getAddress()), hVar.f30599b, hVar.c, hVar.f30601e, hVar.f30600d, hVar.f30602f);
    }
}
