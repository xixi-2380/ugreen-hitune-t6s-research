package com.ugreen.rnmodule.communication;

import Ba.m;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f29429b;

    public /* synthetic */ e(Activity activity, int i3) {
        this.f29428a = i3;
        this.f29429b = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ?? r5;
        ?? r8;
        switch (this.f29428a) {
            case 0:
                this.f29429b.finish();
                break;
            case 1:
                this.f29429b.finish();
                break;
            default:
                Activity activity = this.f29429b;
                if (!activity.isFinishing()) {
                    Handler handler = p055e0.d.f30157g;
                    Method method = p055e0.d.f30156f;
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 < 28) {
                        p055e0.c cVar = 27;
                        if (((i3 != 26 && i3 != 27) || method != null) && (p055e0.d.f30155e != null || p055e0.d.f30154d != null)) {
                            try {
                                Object obj2 = p055e0.d.c.get(activity);
                                if (obj2 != null && (obj = p055e0.d.f30153b.get(activity)) != null) {
                                    Application application = activity.getApplication();
                                    cVar = new p055e0.c(activity);
                                    application.registerActivityLifecycleCallbacks(cVar);
                                    handler.post(new m(cVar, 10, obj2, false));
                                    application = (i3 == 26 || i3 == 27) ? 1 : 0;
                                    try {
                                        if (application != 0) {
                                            try {
                                                Boolean bool = Boolean.FALSE;
                                                method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                            } catch (Throwable th) {
                                                th = th;
                                                r8 = application;
                                                r5 = cVar;
                                                handler.post(new m(r8, 11, r5, false));
                                                throw th;
                                            }
                                        } else {
                                            activity.recreate();
                                        }
                                        handler.post(new m(application, 11, cVar, false));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r8 = application;
                                        r5 = cVar;
                                    }
                                    break;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        activity.recreate();
                    } else {
                        activity.recreate();
                    }
                }
                break;
        }
    }
}
