package com.baidu.platform.comapi.map.b;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18871b;
    private VelocityTracker c;

    public f() {
        if (com.baidu.platform.comapi.b.d() == null) {
            this.f18871b = ViewConfiguration.getMinimumFlingVelocity();
            this.f18870a = ViewConfiguration.getMaximumFlingVelocity();
            return;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(com.baidu.platform.comapi.b.d());
        if (viewConfiguration == null) {
            this.f18871b = ViewConfiguration.getMinimumFlingVelocity();
            this.f18870a = ViewConfiguration.getMaximumFlingVelocity();
        } else {
            this.f18871b = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f18870a = viewConfiguration.getScaledMaximumFlingVelocity();
        }
    }

    public void a() {
        this.c = VelocityTracker.obtain();
    }

    public void b() {
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.c = null;
        }
    }

    public Pair<a.d, a.d> c() {
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker == null) {
            return new Pair<>(new a.d(0.0d, 0.0d), new a.d(0.0d, 0.0d));
        }
        velocityTracker.computeCurrentVelocity(1000, this.f18870a);
        return new Pair<>(new a.d(this.c.getXVelocity(0), this.c.getYVelocity(0)), new a.d(this.c.getXVelocity(1), this.c.getYVelocity(1)));
    }

    public void a(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker == null) {
            this.c = VelocityTracker.obtain();
        } else {
            velocityTracker.addMovement(motionEvent);
        }
    }
}
