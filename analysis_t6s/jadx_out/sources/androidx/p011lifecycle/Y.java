package androidx.p011lifecycle;

import android.app.Activity;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public static void a(Activity activity) {
        h.g(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new Z.a());
    }
}
