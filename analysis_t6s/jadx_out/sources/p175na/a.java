package p175na;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f36124b;

    public /* synthetic */ a(b bVar, int i3) {
        this.f36123a = i3;
        this.f36124b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f36123a;
        b bVar = this.f36124b;
        switch (i3) {
            case 0:
                boolean z10 = l.f27667a;
                Log.e("UGStandardOtaManager", "[Standard OTA] 超时");
                bVar.i();
                bVar.b(false);
                break;
            case 1:
                bVar.f36125a.getClass();
                break;
            default:
                bVar.b(true);
                break;
        }
    }
}
