package com.quick.qt.analytics.autotrack;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.Spinner;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class k implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23786a = "QT.FGCB";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Object> f23787b = new v();

    private void f(Object obj) {
        try {
            UMRTLog.e(f23786a, "--->>> enter trackFragmentAppViewScreen.");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private boolean g(Object obj) {
        if (obj == null) {
            UMRTLog.d(f23786a, "fragment is null,return");
            return false;
        }
        if (!AutoTrackManager.getInstance().isTrackFragmentAppViewScreenEnabled()) {
            UMRTLog.d(f23786a, "TrackFragmentAppViewScreenEnabled is false,return");
            return false;
        }
        if ("Z1.q".equals(obj.getClass().getCanonicalName())) {
            UMRTLog.d(f23786a, "fragment is SupportRequestManagerFragment,return");
            return false;
        }
        if (!AutoTrackManager.getInstance().isFragmentAutoTrackAppViewScreen(obj.getClass())) {
            UMRTLog.d(f23786a, "fragment class ignored,return");
            return false;
        }
        if (this.f23787b.contains(obj)) {
            UMRTLog.d(f23786a, "pageFragment contains,return");
            return false;
        }
        if (j.a(obj)) {
            return true;
        }
        UMRTLog.d(f23786a, "fragment is not visible,return");
        return false;
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void a(Object obj) {
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void b(Object obj) {
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void c(Object obj) {
        try {
            if (g(obj)) {
                f(obj);
                this.f23787b.add(obj);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void d(Object obj) {
        if (obj != null) {
            this.f23787b.remove(obj);
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void a(Object obj, View view, Bundle bundle) {
        Window window;
        try {
            String name = obj.getClass().getName();
            view.setTag(R.id.qt_analytics_tag_view_fragment_name, name);
            if (view instanceof ViewGroup) {
                a(name, (ViewGroup) view);
            }
            Activity activityA = c.a(view.getContext(), view);
            if (activityA != null && (window = activityA.getWindow()) != null) {
                window.getDecorView().getRootView().setTag(R.id.qt_analytics_tag_view_fragment_name, "");
            }
            h.a(name, obj);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void b(Object obj, boolean z10) {
        try {
            if (obj == null) {
                UMRTLog.d(f23786a, "object is null");
                return;
            }
            if (!z10) {
                this.f23787b.remove(obj);
                UMRTLog.d(f23786a, "fragment isVisibleToUser is false,return");
            } else if (g(obj)) {
                f(obj);
                this.f23787b.add(obj);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void a(Object obj, boolean z10) {
        try {
            if (obj == null) {
                UMRTLog.d(f23786a, "fragment is null,return");
                return;
            }
            if (z10) {
                this.f23787b.remove(obj);
                UMRTLog.d(f23786a, "fragment hidden is true,return");
            } else if (g(obj)) {
                f(obj);
                this.f23787b.add(obj);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static void a(String str, ViewGroup viewGroup) {
        try {
            if (!TextUtils.isEmpty(str) && viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    childAt.setTag(R.id.qt_analytics_tag_view_fragment_name, str);
                    if ((childAt instanceof ViewGroup) && !(childAt instanceof ListView) && !(childAt instanceof GridView) && !(childAt instanceof Spinner) && !(childAt instanceof RadioGroup)) {
                        a(str, (ViewGroup) childAt);
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void e(Object obj) {
    }
}
