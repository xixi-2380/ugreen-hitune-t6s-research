package D4;

import C4.G;
import com.google.android.exoplayer2.b0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f906b;
    public final /* synthetic */ A3.e c;

    public /* synthetic */ r(u uVar, A3.e eVar, int i3) {
        this.f905a = i3;
        this.f906b = uVar;
        this.c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f905a) {
            case 0:
                u uVar = this.f906b;
                synchronized (this.c) {
                }
                b0 b0Var = uVar.f915b;
                int i3 = G.f575a;
                M3.b bVar = b0Var.f20738a.k;
                bVar.F(bVar.C((p146l4.q) bVar.c.f2555e), 1025, new E.b(16));
                break;
            default:
                b0 b0Var2 = this.f906b.f915b;
                int i10 = G.f575a;
                M3.b bVar2 = b0Var2.f20738a.k;
                bVar2.F(bVar2.E(), 1020, new E.b(4));
                break;
        }
    }
}
