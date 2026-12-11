package androidx.activity;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.baidu.location.LocationClientOption;

/* JADX INFO: renamed from: androidx.activity.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC0308k implements InterfaceExecutorC0307j, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7470a = SystemClock.uptimeMillis() + ((long) LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f7471b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.M f7472d;

    public ViewTreeObserverOnDrawListenerC0308k(androidx.fragment.app.M m2) {
        this.f7472d = m2;
    }

    public final void a(View view) {
        if (this.c) {
            return;
        }
        this.c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        kotlin.jvm.internal.h.g(runnable, "runnable");
        this.f7471b = runnable;
        View decorView = this.f7472d.getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        if (!this.c) {
            decorView.postOnAnimation(new RunnableC0310m(this, 2));
        } else if (kotlin.jvm.internal.h.b(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z10;
        androidx.fragment.app.M m2 = this.f7472d;
        Runnable runnable = this.f7471b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f7470a) {
                this.c = false;
                m2.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f7471b = null;
        w fullyDrawnReporter = m2.getFullyDrawnReporter();
        synchronized (fullyDrawnReporter.c) {
            z10 = fullyDrawnReporter.f7508f;
        }
        if (z10) {
            this.c = false;
            m2.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7472d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
