package com.ugreen.iot.base;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.M;
import java.lang.ref.WeakReference;
import kotlin.collections.y;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f28346b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f28345a = i3;
        this.f28346b = obj;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f28345a) {
            case 0:
                d dVar = (d) this.f28346b;
                kotlin.jvm.internal.h.g(activity, "activity");
                if (activity instanceof f) {
                    dVar.f28347a.add(new WeakReference(activity));
                }
                if (activity instanceof M) {
                    dVar.f28348b.add(new WeakReference(activity));
                }
                break;
            default:
                kotlin.jvm.internal.h.g(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f28345a) {
            case 0:
                kotlin.jvm.internal.h.g(activity, "activity");
                d dVar = (d) this.f28346b;
                y.o0(new b(activity, 0), dVar.f28347a);
                y.o0(new b(activity, 1), dVar.f28348b);
                break;
            default:
                kotlin.jvm.internal.h.g(activity, "activity");
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f28345a) {
        }
        kotlin.jvm.internal.h.g(activity, "activity");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f28345a) {
        }
        kotlin.jvm.internal.h.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        switch (this.f28345a) {
            case 0:
                kotlin.jvm.internal.h.g(activity, "activity");
                kotlin.jvm.internal.h.g(outState, "outState");
                break;
            default:
                kotlin.jvm.internal.h.g(activity, "activity");
                kotlin.jvm.internal.h.g(outState, "outState");
                Function2 function2 = (Function2) this.f28346b;
                if (function2 != null) {
                    function2.invoke(activity, outState);
                }
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f28345a) {
        }
        kotlin.jvm.internal.h.g(activity, "activity");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f28345a) {
        }
        kotlin.jvm.internal.h.g(activity, "activity");
    }
}
