package com.quick.qt.analytics.exposure;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.quick.qt.analytics.pro.bf;
import com.quick.qt.commonsdk.statistics.common.MLog;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class f implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArraySet<a> f23878a = new CopyOnWriteArraySet<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a extends bf {
        void a(Intent intent);
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.f23878a.add(aVar);
        }
    }

    public void b(a aVar) {
        if (aVar != null) {
            this.f23878a.remove(aVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator<a> it = this.f23878a.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(activity, bundle);
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Iterator<a> it = this.f23878a.iterator();
        while (it.hasNext()) {
            try {
                it.next().f(activity);
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Iterator<a> it = this.f23878a.iterator();
        while (it.hasNext()) {
            try {
                it.next().d(activity);
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Iterator<a> it = this.f23878a.iterator();
        while (it.hasNext()) {
            try {
                it.next().c(activity);
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Iterator<a> it = this.f23878a.iterator();
        while (it.hasNext()) {
            try {
                it.next().b(activity, bundle);
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Iterator<a> it = this.f23878a.iterator();
        while (it.hasNext()) {
            try {
                it.next().b(activity);
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Iterator<a> it = this.f23878a.iterator();
        while (it.hasNext()) {
            try {
                it.next().e(activity);
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
    }
}
