package com.baidu.mapapi.map;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissTouchListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17726b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f17728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DismissCallbacks f17729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17730g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f17731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f17732i;
    private boolean j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f17733l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private VelocityTracker f17734m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f17735n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17736o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f17737p;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface DismissCallbacks {
        boolean canDismiss(Object obj);

        void onDismiss(View view, Object obj);

        void onNotify();
    }

    public SwipeDismissTouchListener(View view, Object obj, DismissCallbacks dismissCallbacks) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.f17725a = viewConfiguration.getScaledTouchSlop();
        this.f17726b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f17727d = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.f17728e = view;
        view.getContext();
        this.f17733l = obj;
        this.f17729f = dismissCallbacks;
    }

    @Override // android.view.View.OnTouchListener
    @TargetApi(12)
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        motionEvent.offsetLocation(this.f17735n, CropImageView.DEFAULT_ASPECT_RATIO);
        if (this.f17730g < 2) {
            this.f17730g = this.f17728e.getWidth();
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = true;
        if (actionMasked == 0) {
            this.f17731h = motionEvent.getRawX();
            this.f17732i = motionEvent.getRawY();
            if (this.f17729f.canDismiss(this.f17733l)) {
                this.f17736o = false;
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f17734m = velocityTrackerObtain;
                velocityTrackerObtain.addMovement(motionEvent);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.f17734m;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX = motionEvent.getRawX() - this.f17731h;
                    float rawY = motionEvent.getRawY() - this.f17732i;
                    if (Math.abs(rawX) > this.f17725a && Math.abs(rawY) < Math.abs(rawX) / 2.0f) {
                        this.j = true;
                        this.k = rawX > CropImageView.DEFAULT_ASPECT_RATIO ? this.f17725a : -this.f17725a;
                        this.f17728e.getParent().requestDisallowInterceptTouchEvent(true);
                        if (!this.f17736o) {
                            this.f17736o = true;
                            this.f17729f.onNotify();
                        }
                        if (Math.abs(rawX) <= this.f17730g / 3) {
                            this.f17737p = false;
                        } else if (!this.f17737p) {
                            this.f17737p = true;
                            this.f17729f.onNotify();
                        }
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                        this.f17728e.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (this.j) {
                        this.f17735n = rawX;
                        this.f17728e.setTranslationX(rawX - this.k);
                        return true;
                    }
                }
            } else if (actionMasked == 3 && this.f17734m != null) {
                this.f17728e.animate().translationX(CropImageView.DEFAULT_ASPECT_RATIO).setDuration(this.f17727d).setListener(null);
                this.f17734m.recycle();
                this.f17734m = null;
                this.f17735n = CropImageView.DEFAULT_ASPECT_RATIO;
                this.f17731h = CropImageView.DEFAULT_ASPECT_RATIO;
                this.f17732i = CropImageView.DEFAULT_ASPECT_RATIO;
                this.j = false;
            }
        } else if (this.f17734m != null) {
            float rawX2 = motionEvent.getRawX() - this.f17731h;
            this.f17734m.addMovement(motionEvent);
            this.f17734m.computeCurrentVelocity(1000);
            float xVelocity = this.f17734m.getXVelocity();
            float fAbs = Math.abs(xVelocity);
            float fAbs2 = Math.abs(this.f17734m.getYVelocity());
            if (Math.abs(rawX2) > this.f17730g / 3 && this.j) {
                z10 = rawX2 > CropImageView.DEFAULT_ASPECT_RATIO;
            } else if (this.f17726b > fAbs || fAbs > this.c || fAbs2 >= fAbs || fAbs2 >= fAbs || !this.j) {
                z10 = false;
                z11 = false;
            } else {
                z11 = ((xVelocity > CropImageView.DEFAULT_ASPECT_RATIO ? 1 : (xVelocity == CropImageView.DEFAULT_ASPECT_RATIO ? 0 : -1)) < 0) == ((rawX2 > CropImageView.DEFAULT_ASPECT_RATIO ? 1 : (rawX2 == CropImageView.DEFAULT_ASPECT_RATIO ? 0 : -1)) < 0);
                z10 = this.f17734m.getXVelocity() > CropImageView.DEFAULT_ASPECT_RATIO;
            }
            if (z11) {
                this.f17728e.animate().translationX(z10 ? this.f17730g : -this.f17730g).setDuration(this.f17727d).setListener(new w(this));
            } else if (this.j) {
                this.f17728e.animate().translationX(CropImageView.DEFAULT_ASPECT_RATIO).setDuration(this.f17727d).setListener(null);
            }
            this.f17734m.recycle();
            this.f17734m = null;
            this.f17735n = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f17731h = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f17732i = CropImageView.DEFAULT_ASPECT_RATIO;
            this.j = false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    public void a() {
        ViewGroup.LayoutParams layoutParams = this.f17728e.getLayoutParams();
        int height = this.f17728e.getHeight();
        ValueAnimator duration = ValueAnimator.ofInt(height, 1).setDuration(this.f17727d);
        duration.addListener(new x(this, layoutParams, height));
        duration.addUpdateListener(new y(this, layoutParams));
        duration.start();
    }
}
