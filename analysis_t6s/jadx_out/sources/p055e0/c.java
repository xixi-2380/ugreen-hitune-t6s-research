package p055e0;

import Ba.m;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f30147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f30148b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30149d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30150e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30151f = false;

    public c(Activity activity) {
        this.f30148b = activity;
        this.c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f30148b == activity) {
            this.f30148b = null;
            this.f30150e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f30150e || this.f30151f || this.f30149d) {
            return;
        }
        Object obj = this.f30147a;
        try {
            Object obj2 = d.c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.c) {
                d.f30157g.postAtFrontOfQueue(new m(d.f30153b.get(activity), 12, obj2, false));
                this.f30151f = true;
                this.f30147a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f30148b == activity) {
            this.f30149d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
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
