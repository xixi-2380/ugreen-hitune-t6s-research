package T5;

import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f4841b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s f4844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f4845g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4840a = new Object();
    public long c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4842d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4843e = -1;

    public g(h hVar) {
        this.f4845g = hVar;
        HandlerThread handlerThread = new HandlerThread("com.mixpanel.android.AnalyticsWorker", 10);
        handlerThread.start();
        this.f4841b = new f(this, handlerThread.getLooper());
    }

    public static void a(g gVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = gVar.c;
        long j2 = 1 + j;
        long j3 = gVar.f4843e;
        if (j3 > 0) {
            long j9 = ((gVar.f4842d * j) + (jCurrentTimeMillis - j3)) / j2;
            gVar.f4842d = j9;
            h.a(gVar.f4845g, "Average send frequency approximately " + (j9 / 1000) + " seconds.");
        }
        gVar.f4843e = jCurrentTimeMillis;
        gVar.c = j2;
    }

    public final void b(Message message) {
        synchronized (this.f4840a) {
            try {
                f fVar = this.f4841b;
                if (fVar == null) {
                    h.a(this.f4845g, "Dead mixpanel worker dropping a message: " + message.what);
                } else {
                    fVar.sendMessage(message);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
