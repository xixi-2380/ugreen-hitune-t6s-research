package androidx.compose.ui.modifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p195p6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f11533e;

    @Override // p195p6.a
    public final boolean k(h hVar) {
        return hVar == this.f11533e.getKey();
    }

    @Override // p195p6.a
    public final Object r(h hVar) {
        if (hVar == this.f11533e.getKey()) {
            return this.f11533e.getValue();
        }
        throw new IllegalStateException("Check failed.");
    }
}
