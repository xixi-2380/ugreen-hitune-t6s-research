package Y4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends p000a.b {
    @Override // p000a.b
    public final float H(f fVar) {
        return fVar.f6196o.f6209b * 10000.0f;
    }

    @Override // p000a.b
    public final void Q(f fVar, float f10) {
        fVar.f6196o.f6209b = f10 / 10000.0f;
        fVar.invalidateSelf();
    }
}
