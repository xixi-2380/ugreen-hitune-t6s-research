package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.appcompat.widget.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0360x0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7989b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f7990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RunnableC0358w0 f7991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RunnableC0358w0 f7992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f7995i = new int[2];

    public AbstractViewOnTouchListenerC0360x0(View view) {
        this.f7990d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f7988a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f7989b = tapTimeout;
        this.c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        RunnableC0358w0 runnableC0358w0 = this.f7992f;
        View view = this.f7990d;
        if (runnableC0358w0 != null) {
            view.removeCallbacks(runnableC0358w0);
        }
        RunnableC0358w0 runnableC0358w1 = this.f7991e;
        if (runnableC0358w1 != null) {
            view.removeCallbacks(runnableC0358w1);
        }
    }

    public abstract p167n.z b();

    public abstract boolean c();

    public boolean d() {
        p167n.z zVarB = b();
        if (zVarB == null || !zVarB.isShowing()) {
            return true;
        }
        zVarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        C0354u0 c0354u0L;
        boolean z11 = this.f7993g;
        View view2 = this.f7990d;
        if (z11) {
            p167n.z zVarB = b();
            if (zVarB != null && zVarB.isShowing() && (c0354u0L = zVarB.l()) != null && c0354u0L.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f7995i;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                c0354u0L.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = c0354u0L.b(motionEventObtainNoHistory, this.f7994h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z12 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z12) {
                    z10 = true;
                } else if (d()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else if (d()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f7994h = motionEvent.getPointerId(0);
                    if (this.f7991e == null) {
                        this.f7991e = new RunnableC0358w0(this, 0);
                    }
                    view2.postDelayed(this.f7991e, this.f7989b);
                    if (this.f7992f == null) {
                        this.f7992f = new RunnableC0358w0(this, 1);
                    }
                    view2.postDelayed(this.f7992f, this.c);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f7994h);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y6 = motionEvent.getY(iFindPointerIndex);
                        float f10 = this.f7988a;
                        float f11 = -f10;
                        if (x < f11 || y6 < f11 || x >= (view2.getRight() - view2.getLeft()) + f10 || y6 >= (view2.getBottom() - view2.getTop()) + f10) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z10 = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z10 = false;
            } else {
                z10 = false;
            }
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f7993g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f7993g = false;
        this.f7994h = -1;
        RunnableC0358w0 runnableC0358w0 = this.f7991e;
        if (runnableC0358w0 != null) {
            this.f7990d.removeCallbacks(runnableC0358w0);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
