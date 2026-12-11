package com.quick.qt.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.quick.qt.commonsdk.framework.UMLogDataProtocol;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bg implements Application.ActivityLifecycleCallbacks, UMLogDataProtocol {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24133a = 37121;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f24134b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static bg f24135g = new bg();
    private int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24136d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f24138f = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<bf> f24137e = new ArrayList();

    private bg() {
    }

    public static bg a() {
        return f24135g;
    }

    public void b(bf bfVar) {
        if (bfVar != null) {
            synchronized (this.f24138f) {
                this.f24137e.remove(bfVar);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (f24134b == null) {
            f24134b = activity.getApplicationContext();
        }
        synchronized (this.f24138f) {
            for (int i3 = 0; i3 < this.f24137e.size(); i3++) {
                try {
                    this.f24137e.get(i3).a(activity, bundle);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        synchronized (this.f24138f) {
            for (int i3 = 0; i3 < this.f24137e.size(); i3++) {
                try {
                    this.f24137e.get(i3).f(activity);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        synchronized (this.f24138f) {
            for (int i3 = 0; i3 < this.f24137e.size(); i3++) {
                try {
                    this.f24137e.get(i3).d(activity);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        synchronized (this.f24138f) {
            for (int i3 = 0; i3 < this.f24137e.size(); i3++) {
                try {
                    this.f24137e.get(i3).c(activity);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        synchronized (this.f24138f) {
            for (int i3 = 0; i3 < this.f24137e.size(); i3++) {
                try {
                    this.f24137e.get(i3).b(activity, bundle);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        UMWorkDispatch.removeEvent(f24133a);
        this.c++;
        if (this.f24136d) {
            return;
        }
        synchronized (this.f24138f) {
            for (int i3 = 0; i3 < this.f24137e.size(); i3++) {
                try {
                    this.f24137e.get(i3).c();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f24136d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i3 = this.c - 1;
        this.c = i3;
        if (i3 == 0) {
            synchronized (this.f24138f) {
                for (int i10 = 0; i10 < this.f24137e.size(); i10++) {
                    try {
                        this.f24137e.get(i10).a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f24136d = false;
            }
            if (UMWorkDispatch.eventHasExist(f24133a)) {
                return;
            }
            UMWorkDispatch.sendEvent(f24134b, f24133a, this, null, 500L);
        }
    }

    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j) {
        return null;
    }

    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i3) {
        if (i3 != 37121) {
            return;
        }
        synchronized (this.f24138f) {
            for (int i10 = 0; i10 < this.f24137e.size(); i10++) {
                try {
                    bf bfVar = this.f24137e.get(i10);
                    if (bfVar != null) {
                        bfVar.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void a(bf bfVar) {
        if (bfVar != null) {
            synchronized (this.f24138f) {
                try {
                    if (!this.f24137e.contains(bfVar)) {
                        this.f24137e.add(bfVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean b() {
        return this.f24136d;
    }

    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
    }
}
