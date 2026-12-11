package L8;

import Z5.n;
import android.app.Application;
import android.os.Handler;
import com.journeyapps.barcodescanner.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3205b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f3209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f3211i;
    public Object j;

    public a(Application application, n rxBleClient, K8.b processLifecycleObserver, K8.a bluetoothHelper, p095h3.c cVar) {
        kotlin.jvm.internal.h.g(application, "application");
        kotlin.jvm.internal.h.g(rxBleClient, "rxBleClient");
        kotlin.jvm.internal.h.g(processLifecycleObserver, "processLifecycleObserver");
        kotlin.jvm.internal.h.g(bluetoothHelper, "bluetoothHelper");
        this.f3205b = application;
        this.c = rxBleClient;
        this.f3206d = processLifecycleObserver;
        this.f3207e = bluetoothHelper;
        this.f3208f = cVar;
        this.j = "";
    }

    public a(P5.f fVar, l lVar, Handler handler) {
        this.f3204a = false;
        this.f3210h = new Object();
        this.f3211i = new P5.a(this, 3);
        this.j = new org.bouncycastle.jcajce.util.a(this, 26);
        G2.a.X();
        this.f3205b = fVar;
        this.f3207e = lVar;
        this.f3208f = handler;
    }
}
