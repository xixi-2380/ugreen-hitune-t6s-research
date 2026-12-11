package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.appcompat.widget.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0358w0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractViewOnTouchListenerC0360x0 f7983b;

    public /* synthetic */ RunnableC0358w0(AbstractViewOnTouchListenerC0360x0 abstractViewOnTouchListenerC0360x0, int i3) {
        this.f7982a = i3;
        this.f7983b = abstractViewOnTouchListenerC0360x0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7982a) {
            case 0:
                ViewParent parent = this.f7983b.f7990d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                AbstractViewOnTouchListenerC0360x0 abstractViewOnTouchListenerC0360x0 = this.f7983b;
                abstractViewOnTouchListenerC0360x0.a();
                View view = abstractViewOnTouchListenerC0360x0.f7990d;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC0360x0.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    abstractViewOnTouchListenerC0360x0.f7993g = true;
                    break;
                }
                break;
        }
    }
}
