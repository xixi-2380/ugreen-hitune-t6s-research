package N3;

import C4.G;
import com.google.android.exoplayer2.b0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D4.u f3596b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ i(D4.u uVar, Exception exc, int i3) {
        this.f3595a = i3;
        this.f3596b = uVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f3595a;
        D4.u uVar = this.f3596b;
        switch (i3) {
            case 0:
                b0 b0Var = uVar.f915b;
                int i10 = G.f575a;
                M3.b bVar = b0Var.f20738a.k;
                bVar.F(bVar.E(), 1037, new M3.a(15));
                break;
            default:
                b0 b0Var2 = uVar.f915b;
                int i11 = G.f575a;
                M3.b bVar2 = b0Var2.f20738a.k;
                bVar2.F(bVar2.E(), 1018, new M3.a(8));
                break;
        }
    }
}
