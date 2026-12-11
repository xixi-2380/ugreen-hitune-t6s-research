package T5;

import B4.z;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Double f4887g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f4889b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f4891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f4892f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f4888a = new Handler(Looper.getMainLooper());
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4890d = true;

    public o(n nVar, j jVar) {
        this.f4891e = nVar;
        this.f4892f = jVar;
        if (f4887g == null) {
            f4887g = Double.valueOf(System.currentTimeMillis());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f4890d = true;
        z zVar = this.f4889b;
        Handler handler = this.f4888a;
        if (zVar != null) {
            handler.removeCallbacks(zVar);
        }
        z zVar2 = new z(this, 8);
        this.f4889b = zVar2;
        handler.postDelayed(zVar2, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        new WeakReference(activity);
        this.f4890d = false;
        boolean z10 = this.c;
        this.c = true;
        z zVar = this.f4889b;
        if (zVar != null) {
            this.f4888a.removeCallbacks(zVar);
        }
        if (z10) {
            return;
        }
        f4887g = Double.valueOf(System.currentTimeMillis());
        this.f4891e.j.b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
