package P1;

import com.bumptech.glide.load.engine.A;
import com.bumptech.glide.load.engine.n;
import p071f2.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f3998d;

    @Override // p071f2.j
    public final int b(Object obj) {
        A a2 = (A) obj;
        if (a2 == null) {
            return 1;
        }
        return a2.a();
    }

    @Override // p071f2.j
    public final void c(Object obj, Object obj2) {
        A a2 = (A) obj2;
        n nVar = this.f3998d;
        if (nVar == null || a2 == null) {
            return;
        }
        nVar.f19458e.n(a2, true);
    }
}
