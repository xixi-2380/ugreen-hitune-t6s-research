package com.quick.qt.analytics.exposure;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.quick.qt.analytics.autotrack.w;
import com.quick.qt.commonsdk.statistics.common.MLog;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, Boolean> f23877a = new HashMap<>();

    private boolean b(View view, Rect rect) {
        boolean zBooleanValue;
        if (view == null || view.getWindowVisibility() == 8) {
            MLog.i("Current visibility is View GONE");
            return false;
        }
        Boolean bool = this.f23877a.get(view.hashCode() + "");
        if (bool == null) {
            zBooleanValue = view.getLocalVisibleRect(rect);
            this.f23877a.put(view.hashCode() + "", Boolean.valueOf(zBooleanValue));
        } else {
            zBooleanValue = bool.booleanValue();
        }
        if (w.a(view.getClass())) {
            return true;
        }
        if (view.getAlpha() <= 0.01f) {
            MLog.i("Current view is show and alpha is " + view.getAlpha());
            return false;
        }
        if (view.getWidth() > 0 && view.getHeight() > 0 && zBooleanValue) {
            return (view.getAnimation() == null || !view.getAnimation().getFillAfter()) && view.getVisibility() == 0;
        }
        MLog.i("Current view is show width = " + view.getWidth() + ",height = " + view.getHeight());
        return false;
    }

    public void a() {
        this.f23877a.clear();
    }

    public boolean a(View view, Rect rect) {
        if (b(view, rect) && a(view)) {
            return view.isShown();
        }
        return false;
    }

    private boolean a(View view) {
        if (view == null) {
            return false;
        }
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            if (!b((View) parent, new Rect()) || (parent = parent.getParent()) == null) {
                return false;
            }
        }
        return true;
    }
}
