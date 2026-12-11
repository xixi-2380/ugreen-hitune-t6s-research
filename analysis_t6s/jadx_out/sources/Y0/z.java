package Y0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.collection.f f6051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f6052b;

    public z(A a2, androidx.collection.f fVar) {
        this.f6052b = a2;
        this.f6051a = fVar;
    }

    @Override // Y0.y, Y0.u
    public final void a(x xVar) {
        ((ArrayList) this.f6051a.get(this.f6052b.f5945b)).remove(xVar);
        xVar.B(this);
    }
}
