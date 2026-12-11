package Y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements w, com.google.common.base.p, Ob.g, Ob.i, androidx.compose.foundation.gestures.snapping.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6020a;

    @Override // Ob.g
    public void accept(Object obj) {
        p126j6.c cVar = (p126j6.c) obj;
        if (p019b6.g.c.f30246e) {
            p019b6.g.c("%s", cVar);
        }
    }

    @Override // com.google.common.base.p
    public Object apply(Object obj) {
        return (Y3.q) obj;
    }

    @Override // Y0.w
    public void c(u uVar, x xVar, boolean z10) {
        switch (this.f6020a) {
            case 0:
                uVar.b();
                break;
            default:
                uVar.d();
                break;
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        return ((Z5.l) obj) != Z5.l.c;
    }
}
