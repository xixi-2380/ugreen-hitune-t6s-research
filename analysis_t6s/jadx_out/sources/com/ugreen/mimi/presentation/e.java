package com.ugreen.mimi.presentation;

import android.app.Activity;
import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.ugreen.iot.R;
import com.ugreen.mimi.api.f;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f29348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f29349b = new WeakHashMap();
    public final WeakHashMap c = new WeakHashMap();

    public e(Application application) {
        this.f29348a = application;
    }

    public final void a(final TestFlowActivity testFlowActivity) {
        final Toolbar toolbar = (Toolbar) testFlowActivity.findViewById(R.id.toolbar);
        if (toolbar == null) {
            return;
        }
        WeakHashMap weakHashMap = this.c;
        if (weakHashMap.containsKey(toolbar)) {
            b(testFlowActivity, toolbar);
            return;
        }
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.ugreen.mimi.presentation.d
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                this.f29346a.b(testFlowActivity, toolbar);
            }
        };
        weakHashMap.put(toolbar, onLayoutChangeListener);
        toolbar.addOnLayoutChangeListener(onLayoutChangeListener);
        b(testFlowActivity, toolbar);
    }

    public final void b(TestFlowActivity testFlowActivity, Toolbar toolbar) {
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon == null) {
            return;
        }
        CharSequence title = toolbar.getTitle();
        boolean zB = h.b(title != null ? title.toString() : null, testFlowActivity.getString(R.string.mimi_flow_setup_title));
        WeakHashMap weakHashMap = this.f29349b;
        if (h.b(weakHashMap.get(toolbar), Boolean.valueOf(zB))) {
            return;
        }
        int i3 = zB ? R.color.ugreen_mimi_primary_action_background : R.color.ugreen_mimi_primary_tint;
        Drawable drawableMutate = navigationIcon.mutate();
        h.f(drawableMutate, "wrap(...)");
        drawableMutate.setTint(testFlowActivity.getColor(i3));
        toolbar.setNavigationIcon(drawableMutate);
        weakHashMap.put(toolbar, Boolean.valueOf(zB));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m mVar;
        h.g(activity, "activity");
        if (activity instanceof TestFlowActivity) {
            try {
                p051dc.a aVar = f.c;
                if (aVar != null) {
                    aVar.invoke();
                    mVar = m.f33901a;
                } else {
                    mVar = null;
                }
                Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                Result.m708constructorimpl(kotlin.f.a(th));
            }
            ((TestFlowActivity) activity).getWindow().getDecorView().post(new com.jieli.jl_bt_ota.impl.e(9, this, activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Toolbar toolbar;
        h.g(activity, "activity");
        if ((activity instanceof TestFlowActivity) && (toolbar = (Toolbar) ((TestFlowActivity) activity).findViewById(R.id.toolbar)) != null) {
            View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.c.remove(toolbar);
            if (onLayoutChangeListener != null) {
                toolbar.removeOnLayoutChangeListener(onLayoutChangeListener);
            }
            this.f29349b.remove(toolbar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        h.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        h.g(activity, "activity");
        if (activity instanceof TestFlowActivity) {
            a((TestFlowActivity) activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        h.g(activity, "activity");
        h.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        h.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        h.g(activity, "activity");
    }
}
