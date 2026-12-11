package androidx.p011lifecycle;

import android.app.Activity;
import android.app.Application;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class T {
    public static final void a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
        h.g(activity, "activity");
        h.g(callback, "callback");
        activity.registerActivityLifecycleCallbacks(callback);
    }
}
