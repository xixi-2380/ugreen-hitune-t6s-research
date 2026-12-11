package E5;

import C4.G;
import D4.u;
import com.google.android.exoplayer2.b0;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1301b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(long j, int i3, Object obj) {
        this.f1300a = i3;
        this.c = obj;
        this.f1301b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f1300a;
        Object obj = this.c;
        switch (i3) {
            case 0:
                FatFileSystem.a((OnFatFsOpResultListener) obj, this.f1301b);
                break;
            default:
                b0 b0Var = ((u) obj).f915b;
                int i10 = G.f575a;
                M3.b bVar = b0Var.f20738a.k;
                bVar.F(bVar.E(), 1011, new E.b(8));
                break;
        }
    }
}
