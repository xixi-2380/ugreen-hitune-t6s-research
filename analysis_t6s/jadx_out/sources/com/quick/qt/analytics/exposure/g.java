package com.quick.qt.analytics.exposure;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import com.quick.qt.analytics.autotrack.u;
import com.quick.qt.analytics.autotrack.w;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.statistics.common.MLog;
import java.lang.ref.WeakReference;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class g implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23879a = "QTExposedTransform";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.quick.qt.analytics.exposure.a f23880b;
    private final h.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakReference<Activity> f23881d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23883f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f23882e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile int f23884g = -1;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        void a();
    }

    public g(final h.a aVar) {
        this.c = aVar;
        this.f23880b = new com.quick.qt.analytics.exposure.a(new a() { // from class: com.quick.qt.analytics.exposure.g.1
            @Override // com.quick.qt.analytics.exposure.g.a
            public void a() {
                Activity activity;
                if (g.this.f23881d == null || (activity = (Activity) g.this.f23881d.get()) == null || !g.this.h(activity)) {
                    return;
                }
                g.this.f23883f = false;
                aVar.a(activity);
            }
        });
    }

    private View[] d() {
        try {
            w.a();
            View[] viewArrB = w.b();
            if (viewArrB.length > 0) {
                this.f23884g = viewArrB.length;
                return viewArrB;
            }
            this.f23884g = 0;
            return viewArrB;
        } catch (Exception e10) {
            MLog.e(e10);
            return null;
        }
    }

    private void g(Activity activity) {
        MLog.i("viewsAddTreeObserver:" + this.f23882e);
        if (this.f23882e || this.c.d(activity) <= 0) {
            return;
        }
        d();
        View[] viewArrB = w.b();
        View decorView = activity.getWindow().getDecorView();
        if (viewArrB == null || viewArrB.length <= 0) {
            a(activity.getWindow().getDecorView());
        } else {
            boolean z10 = true;
            for (View view : viewArrB) {
                if (decorView == view) {
                    z10 = false;
                }
                a(view);
            }
            if (z10) {
                a(decorView);
            }
        }
        this.f23882e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(Activity activity) {
        try {
            Collection<d> collectionE = this.c.e(activity);
            if (collectionE != null && !collectionE.isEmpty()) {
                boolean z10 = false;
                for (d dVar : collectionE) {
                    try {
                        View viewE = dVar.e();
                        int[] iArr = new int[2];
                        viewE.getLocationOnScreen(iArr);
                        String str = (String) viewE.getTag(R.id.qt_analytics_tag_view_exp_key);
                        String str2 = iArr[0] + "," + iArr[1] + "," + u.c(viewE);
                        if (!str2.equals(str) || this.f23883f) {
                            UMRTLog.i(f23879a, str + ", newSize = " + str2 + ",view = " + viewE);
                            try {
                                dVar.e(true);
                                z10 = true;
                            } catch (Exception e10) {
                                e = e10;
                                z10 = true;
                                MLog.e(e);
                            }
                        }
                        viewE.setTag(R.id.qt_analytics_tag_view_exp_key, str2);
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                return z10;
            }
            return false;
        } catch (Exception e12) {
            MLog.e(e12);
            return true;
        }
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a(Activity activity, Bundle bundle) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c(Activity activity) {
        this.f23881d = new WeakReference<>(activity);
        this.f23883f = true;
        UMRTLog.i(f23879a, "onActivityResumed:" + activity);
        synchronized (this) {
            g(activity);
            this.c.b(activity);
        }
    }

    @Override // com.quick.qt.analytics.exposure.f.a
    public void a(Intent intent) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity, Bundle bundle) {
    }

    private void b(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.removeGlobalOnLayoutListener(this.f23880b);
        viewTreeObserver.removeOnWindowFocusChangeListener(this.f23880b);
        viewTreeObserver.removeOnScrollChangedListener(this.f23880b);
        viewTreeObserver.removeOnGlobalFocusChangeListener(this.f23880b);
    }

    public synchronized void a(Activity activity) {
        int i3 = this.f23884g;
        View[] viewArrD = d();
        MLog.i("originWindowCount:" + i3 + ",windowCount:" + this.f23884g);
        if (i3 != this.f23884g) {
            a(activity, viewArrD);
            c(activity);
        } else {
            if (!this.f23882e) {
                c(activity);
            }
        }
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void d(Activity activity) {
        UMRTLog.i(f23879a, "onActivityPaused");
        synchronized (this) {
            a(activity, (View[]) null);
            this.c.c(activity);
        }
    }

    private void a(Activity activity, View[] viewArr) {
        MLog.i("viewsRemoveTreeObserver:" + this.f23882e);
        if (this.f23882e) {
            this.f23882e = false;
            if (viewArr == null) {
                viewArr = w.b();
            }
            if (viewArr != null && viewArr.length > 0) {
                for (View view : viewArr) {
                    b(view);
                }
                return;
            }
            b(activity.getWindow().getDecorView());
        }
    }

    private void a(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(this.f23880b);
        viewTreeObserver.addOnWindowFocusChangeListener(this.f23880b);
        viewTreeObserver.addOnScrollChangedListener(this.f23880b);
        viewTreeObserver.addOnGlobalFocusChangeListener(this.f23880b);
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void e(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void f(Activity activity) {
    }
}
