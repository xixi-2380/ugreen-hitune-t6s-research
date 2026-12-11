package p298z1;

import F1.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39465b;

    public /* synthetic */ o(Object obj, int i3) {
        this.f39464a = i3;
        this.f39465b = obj;
    }

    @Override // p298z1.a
    public final void a() {
        switch (this.f39464a) {
            case 0:
                ((p) this.f39465b).k = true;
                break;
            case 1:
                ((p) this.f39465b).k = true;
                break;
            case 2:
                ((p) this.f39465b).k = true;
                break;
            default:
                b bVar = (b) this.f39465b;
                boolean z10 = bVar.f1589r.m() == 1.0f;
                if (z10 != bVar.x) {
                    bVar.x = z10;
                    bVar.f1586o.invalidateSelf();
                }
                break;
        }
    }
}
