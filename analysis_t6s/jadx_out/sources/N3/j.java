package N3;

import C4.G;
import com.google.android.exoplayer2.b0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D4.u f3598b;
    public final /* synthetic */ A3.e c;

    public /* synthetic */ j(D4.u uVar, A3.e eVar, int i3) {
        this.f3597a = i3;
        this.f3598b = uVar;
        this.c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3597a) {
            case 0:
                b0 b0Var = this.f3598b.f915b;
                int i3 = G.f575a;
                M3.b bVar = b0Var.f20738a.k;
                bVar.F(bVar.E(), 1008, new M3.a(4));
                break;
            default:
                D4.u uVar = this.f3598b;
                synchronized (this.c) {
                }
                b0 b0Var2 = uVar.f915b;
                int i10 = G.f575a;
                M3.b bVar2 = b0Var2.f20738a.k;
                bVar2.F(bVar2.C((p146l4.q) bVar2.c.f2555e), 1014, new E.b(12));
                break;
        }
    }
}
