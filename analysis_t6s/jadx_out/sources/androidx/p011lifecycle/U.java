package androidx.p011lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class U extends AbstractC0952j {
    final /* synthetic */ V this$0;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class a extends AbstractC0952j {
        final /* synthetic */ V this$0;

        public a(V v3) {
            this.this$0 = v3;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            h.g(activity, "activity");
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            h.g(activity, "activity");
            V v3 = this.this$0;
            int i3 = v3.f13170a + 1;
            v3.f13170a = i3;
            if (i3 == 1 && v3.f13172d) {
                v3.f13174f.f(Lifecycle$Event.ON_START);
                v3.f13172d = false;
            }
        }
    }

    public U(V v3) {
        this.this$0 = v3;
    }

    @Override // androidx.p011lifecycle.AbstractC0952j, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        h.g(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i3 = Z.f13183b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            h.e(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((Z) fragmentFindFragmentByTag).f13184a = this.this$0.f13176h;
        }
    }

    @Override // androidx.p011lifecycle.AbstractC0952j, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        h.g(activity, "activity");
        V v3 = this.this$0;
        int i3 = v3.f13171b - 1;
        v3.f13171b = i3;
        if (i3 == 0) {
            Handler handler = v3.f13173e;
            h.d(handler);
            handler.postDelayed(v3.f13175g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        h.g(activity, "activity");
        T.a(activity, new a(this.this$0));
    }

    @Override // androidx.p011lifecycle.AbstractC0952j, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        h.g(activity, "activity");
        V v3 = this.this$0;
        int i3 = v3.f13170a - 1;
        v3.f13170a = i3;
        if (i3 == 0 && v3.c) {
            v3.f13174f.f(Lifecycle$Event.ON_STOP);
            v3.f13172d = true;
        }
    }
}
