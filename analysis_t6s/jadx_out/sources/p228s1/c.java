package p228s1;

import coil.request.e;
import coil.request.k;
import coil.request.p;
import p205q1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f37573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f37574b;

    public c(a aVar, k kVar) {
        this.f37573a = aVar;
        this.f37574b = kVar;
    }

    @Override // p228s1.e
    public final void a() {
        k kVar = this.f37574b;
        boolean z10 = kVar instanceof p;
        a aVar = this.f37573a;
        if (z10) {
            aVar.e(((p) kVar).f14428a);
        } else if (kVar instanceof e) {
            aVar.e(((e) kVar).f14359a);
        }
    }
}
