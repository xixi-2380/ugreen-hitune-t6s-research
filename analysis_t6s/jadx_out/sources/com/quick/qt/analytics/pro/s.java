package com.quick.qt.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class s implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s f24485a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24486b = 3000;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24487d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f24488e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<t> f24489f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f24490g = new a();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!s.this.c || !s.this.f24487d) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
                return;
            }
            s.this.c = false;
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> went background.");
            for (int i3 = 0; i3 < s.this.f24489f.size(); i3++) {
                ((t) s.this.f24489f.get(i3)).m();
            }
        }
    }

    private s() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f24487d = true;
        a aVar = this.f24490g;
        if (aVar != null) {
            this.f24488e.removeCallbacks(aVar);
            this.f24488e.postDelayed(this.f24490g, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f24487d = false;
        this.c = true;
        a aVar = this.f24490g;
        if (aVar != null) {
            this.f24488e.removeCallbacks(aVar);
        }
    }

    public synchronized void b(t tVar) {
        if (tVar != null) {
            for (int i3 = 0; i3 < this.f24489f.size(); i3++) {
                try {
                    if (this.f24489f.get(i3) == tVar) {
                        this.f24489f.remove(i3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(f24485a);
        }
    }

    public static s a() {
        return f24485a;
    }

    public synchronized void a(t tVar) {
        if (tVar != null) {
            this.f24489f.add(tVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
