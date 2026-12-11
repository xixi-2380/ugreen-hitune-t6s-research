package D4;

import C4.G;
import com.google.android.exoplayer2.T;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.d0;
import com.realsil.sdk.dfu.DfuException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f904b;
    public final /* synthetic */ long c;

    public /* synthetic */ q(u uVar, Object obj, long j) {
        this.f903a = uVar;
        this.f904b = obj;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f903a.f915b;
        int i3 = G.f575a;
        d0 d0Var = b0Var.f20738a;
        M3.b bVar = d0Var.k;
        M3.c cVarE = bVar.E();
        Object obj = this.f904b;
        bVar.F(cVarE, DfuException.ERROR_WRITE_NOT_PERMIT, new k(cVarE, obj, this.c));
        if (d0Var.f20770s == obj) {
            Iterator it = d0Var.f20759f.iterator();
            while (it.hasNext()) {
                ((T) it.next()).getClass();
            }
        }
    }
}
