package coil.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f14476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f14477b;
    public coil.network.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14479e = true;

    public p(coil.i iVar) {
        this.f14476a = new WeakReference(iVar);
    }

    public final synchronized void a() {
        kotlin.m mVar;
        coil.network.e eVar;
        try {
            coil.i iVar = (coil.i) this.f14476a.get();
            if (iVar != null) {
                if (this.c == null) {
                    if (iVar.f14317h.f14471b) {
                        Context context = iVar.f14311a;
                        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                        if (connectivityManager == null || T4.c.a(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                            eVar = new p031c5.e();
                        } else {
                            try {
                                eVar = new com.ugreen.unisdk.h6magic.jl.operate.c(connectivityManager, this);
                            } catch (Exception unused) {
                                eVar = new p031c5.e();
                            }
                        }
                    } else {
                        eVar = new p031c5.e();
                    }
                    this.c = eVar;
                    this.f14479e = eVar.l();
                }
                mVar = kotlin.m.f33901a;
            } else {
                mVar = null;
            }
            if (mVar == null) {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f14478d) {
                return;
            }
            this.f14478d = true;
            Context context = this.f14477b;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            coil.network.e eVar = this.c;
            if (eVar != null) {
                eVar.shutdown();
            }
            this.f14476a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        try {
            if ((((coil.i) this.f14476a.get()) != null ? kotlin.m.f33901a : null) == null) {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int i3) {
        kotlin.m mVar;
        try {
            coil.i iVar = (coil.i) this.f14476a.get();
            if (iVar != null) {
                p191p1.d dVar = (p191p1.d) iVar.c.getValue();
                if (dVar != null) {
                    p191p1.e eVar = (p191p1.e) dVar;
                    eVar.f36960a.a(i3);
                    eVar.f36961b.a(i3);
                }
                mVar = kotlin.m.f33901a;
            } else {
                mVar = null;
            }
            if (mVar == null) {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
