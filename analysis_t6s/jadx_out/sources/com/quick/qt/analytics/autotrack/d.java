package com.quick.qt.analytics.autotrack;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23769a = "QT.AppStateManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f23770b;
    private WeakReference<Activity> c = new WeakReference<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23771d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23772e = null;

    private d() {
    }

    public static d a() {
        if (f23770b == null) {
            synchronized (d.class) {
                try {
                    if (f23770b == null) {
                        f23770b = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f23770b;
    }

    public Activity b() {
        return this.c.get();
    }

    public String c() {
        return this.f23772e;
    }

    public int d() {
        WeakReference<Activity> weakReference;
        Activity activity;
        Window window;
        if (this.f23771d == -1 && (weakReference = this.c) != null && weakReference.get() != null && (activity = this.c.get()) != null && (window = activity.getWindow()) != null && window.isActive()) {
            this.f23771d = window.getDecorView().hashCode();
        }
        return this.f23771d;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        a(activity);
        if (activity.isChild()) {
            return;
        }
        this.f23771d = -1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        t.a().c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity.isChild()) {
            return;
        }
        this.f23771d = -1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        a(activity);
        View decorView = null;
        try {
            Window window = activity.getWindow();
            if (window != null) {
                decorView = window.getDecorView();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (activity.isChild() || decorView == null) {
            return;
        }
        this.f23771d = decorView.hashCode();
    }

    private void b(View view) {
        try {
            if (view.getTag(R.id.qt_analytics_tag_view_tree_observer_listeners) == null) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(t.a());
                view.getViewTreeObserver().addOnScrollChangedListener(t.a());
                view.getViewTreeObserver().addOnGlobalFocusChangeListener(t.a());
                view.setTag(R.id.qt_analytics_tag_view_tree_observer_listeners, Boolean.TRUE);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void a(Activity activity) {
        this.c = new WeakReference<>(activity);
    }

    public void a(Object obj, String str) {
        try {
            Method method = obj.getClass().getMethod("getParentFragment", null);
            if (method != null) {
                if (method.invoke(obj, null) == null) {
                    this.f23772e = str;
                    UMRTLog.i(f23769a, "setFragmentScreenName | " + str + " is not nested fragment and set");
                    return;
                }
                UMRTLog.i(f23769a, "setFragmentScreenName | " + str + " is nested fragment and ignored");
            }
        } catch (Exception unused) {
        }
    }

    private void a(View view) {
        try {
            if (view.getTag(R.id.qt_analytics_tag_view_tree_observer_listeners) != null) {
                t tVarA = t.a();
                view.getViewTreeObserver().removeOnGlobalLayoutListener(tVarA);
                view.getViewTreeObserver().removeOnGlobalFocusChangeListener(tVarA);
                view.getViewTreeObserver().removeOnScrollChangedListener(tVarA);
                view.setTag(R.id.qt_analytics_tag_view_tree_observer_listeners, null);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
