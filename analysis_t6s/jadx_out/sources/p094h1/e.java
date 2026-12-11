package p094h1;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ba.e f30762a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Ba.e eVar) {
        super("MsgPackageLooperThread");
        this.f30762a = eVar;
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        Looper.prepare();
        d dVar = new d(this, 0);
        Ba.e eVar = this.f30762a;
        eVar.f387h = dVar;
        eVar.f386g = new d(this, 1);
        Looper.loop();
    }
}
