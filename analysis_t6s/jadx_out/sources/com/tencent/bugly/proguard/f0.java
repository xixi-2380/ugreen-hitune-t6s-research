package com.tencent.bugly.proguard;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.react.modules.appstate.AppStateModule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        String name = activity.getClass().getName();
        if (C1424s.f26752l == null || C1424s.f26752l.getName().equals(name)) {
            al.c(">>> %s onCreated <<<", name);
            aa aaVarB = aa.b();
            if (aaVarB != null) {
                aaVarB.f26377L.add(C1424s.a(name, "onCreated"));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        String name = activity.getClass().getName();
        if (C1424s.f26752l == null || C1424s.f26752l.getName().equals(name)) {
            al.c(">>> %s onDestroyed <<<", name);
            aa aaVarB = aa.b();
            if (aaVarB != null) {
                aaVarB.f26377L.add(C1424s.a(name, "onDestroyed"));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        String name = activity.getClass().getName();
        if (C1424s.f26752l == null || C1424s.f26752l.getName().equals(name)) {
            al.c(">>> %s onPaused <<<", name);
            aa aaVarB = aa.b();
            if (aaVarB == null) {
                return;
            }
            aaVarB.f26377L.add(C1424s.a(name, "onPaused"));
            long jCurrentTimeMillis = System.currentTimeMillis();
            aaVarB.f26366A = jCurrentTimeMillis;
            aaVarB.f26367B = jCurrentTimeMillis - aaVarB.f26413z;
            long unused = C1424s.f26750h = jCurrentTimeMillis;
            if (aaVarB.f26367B < 0) {
                aaVarB.f26367B = 0L;
            }
            aaVarB.f26412y = AppStateModule.APP_STATE_BACKGROUND;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        String name = activity.getClass().getName();
        if (C1424s.f26752l == null || C1424s.f26752l.getName().equals(name)) {
            al.c(">>> %s onResumed <<<", name);
            aa aaVarB = aa.b();
            if (aaVarB == null) {
                return;
            }
            aaVarB.f26377L.add(C1424s.a(name, "onResumed"));
            aaVarB.f26412y = name;
            long jCurrentTimeMillis = System.currentTimeMillis();
            aaVarB.f26413z = jCurrentTimeMillis;
            aaVarB.f26368C = jCurrentTimeMillis - C1424s.f26751i;
            long j = aaVarB.f26413z - C1424s.f26750h;
            if (j > (C1424s.f26748f > 0 ? C1424s.f26748f : C1424s.f26747e)) {
                aaVarB.c();
                C1424s.g();
                al.a("[session] launch app one times (app in background %d seconds and over %d seconds)", Long.valueOf(j / 1000), Long.valueOf(C1424s.f26747e / 1000));
                if (C1424s.f26749g % C1424s.c == 0) {
                    C1424s.f26745b.a(4, C1424s.f26753m);
                    return;
                }
                C1424s.f26745b.a(4, false);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - C1424s.j > C1424s.f26746d) {
                    long unused = C1424s.j = jCurrentTimeMillis2;
                    al.a("add a timer to upload hot start user info", new Object[0]);
                    if (C1424s.f26753m) {
                        ak.a().a(new J4.c(C1424s.f26745b, 1, null, true), C1424s.f26746d);
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        al.c(">>> %s onStart <<<", activity.getClass().getName());
        aa.b().a(activity.hashCode(), true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        al.c(">>> %s onStop <<<", activity.getClass().getName());
        aa.b().a(activity.hashCode(), false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
