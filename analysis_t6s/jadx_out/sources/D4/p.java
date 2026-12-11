package D4;

import C4.G;
import com.google.android.exoplayer2.b0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f900a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f901b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f902d;

    public /* synthetic */ p(u uVar, int i3, long j) {
        this.f901b = uVar;
        this.f902d = i3;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f900a;
        u uVar = this.f901b;
        switch (i3) {
            case 0:
                b0 b0Var = uVar.f915b;
                int i10 = G.f575a;
                M3.b bVar = b0Var.f20738a.k;
                bVar.F(bVar.C((p146l4.q) bVar.c.f2555e), 1023, new E.b(5));
                break;
            default:
                b0 b0Var2 = uVar.f915b;
                int i11 = G.f575a;
                M3.b bVar2 = b0Var2.f20738a.k;
                bVar2.F(bVar2.C((p146l4.q) bVar2.c.f2555e), 1026, new M3.a(6));
                break;
        }
    }

    public /* synthetic */ p(u uVar, long j, int i3) {
        this.f901b = uVar;
        this.c = j;
        this.f902d = i3;
    }
}
