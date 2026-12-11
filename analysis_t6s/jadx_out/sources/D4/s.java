package D4;

import C4.G;
import com.google.android.exoplayer2.b0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f908b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f910e;

    public /* synthetic */ s(Object obj, String str, long j, long j2, int i3) {
        this.f907a = i3;
        this.f910e = obj;
        this.f908b = str;
        this.c = j;
        this.f909d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f907a;
        u uVar = (u) this.f910e;
        switch (i3) {
            case 0:
                b0 b0Var = uVar.f915b;
                int i10 = G.f575a;
                M3.b bVar = b0Var.f20738a.k;
                bVar.F(bVar.E(), 1021, new E.b(27));
                break;
            default:
                b0 b0Var2 = uVar.f915b;
                int i11 = G.f575a;
                M3.b bVar2 = b0Var2.f20738a.k;
                bVar2.F(bVar2.E(), 1009, new E.b(26));
                break;
        }
    }
}
