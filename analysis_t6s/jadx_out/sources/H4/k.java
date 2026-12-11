package H4;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends m {
    public j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f2434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f2439i;

    public final void A(CoordinatorLayout coordinatorLayout, View view, int i3) {
        z(coordinatorLayout, view, i3, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    @Override // p026c0.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y6;
        boolean z10;
        OverScroller overScroller;
        View view2;
        int iFindPointerIndex;
        if (this.f2438h < 0) {
            this.f2438h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f2435e) {
            int i3 = this.f2436f;
            if (i3 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i3)) != -1) {
                int y10 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y10 - this.f2437g) > this.f2438h) {
                    this.f2437g = y10;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f2436f = -1;
                    int x = (int) motionEvent.getX();
                    y6 = (int) motionEvent.getY();
                    WeakReference weakReference = ((AppBarLayout.BaseBehavior) this).f21006n;
                    if (weakReference == null) {
                    }
                    this.f2435e = z10;
                    if (z10) {
                        this.f2437g = y6;
                        this.f2436f = motionEvent.getPointerId(0);
                        if (this.f2439i == null) {
                            this.f2439i = VelocityTracker.obtain();
                        }
                        overScroller = this.f2434d;
                        if (overScroller != null) {
                            this.f2434d.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.f2439i;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.f2436f = -1;
                int x8 = (int) motionEvent.getX();
                y6 = (int) motionEvent.getY();
                WeakReference weakReference2 = ((AppBarLayout.BaseBehavior) this).f21006n;
                z10 = !(weakReference2 == null && ((view2 = (View) weakReference2.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.i(view, x8, y6);
                this.f2435e = z10;
                if (z10) {
                    this.f2437g = y6;
                    this.f2436f = motionEvent.getPointerId(0);
                    if (this.f2439i == null) {
                        this.f2439i = VelocityTracker.obtain();
                    }
                    overScroller = this.f2434d;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.f2434d.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.f2439i;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc A[ADDED_TO_REGION] */
    @Override // p026c0.b
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        int i3 = 0;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f2436f);
                if (iFindPointerIndex != -1) {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i10 = this.f2437g - y6;
                    this.f2437g = y6;
                    AppBarLayout appBarLayout = (AppBarLayout) view;
                    z(coordinatorLayout, view, y() - i10, appBarLayout.getTopInset() + (-appBarLayout.getDownNestedScrollRange()), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f2436f = motionEvent.getPointerId(i11);
                    this.f2437g = (int) (motionEvent.getY(i11) + 0.5f);
                }
            }
            z10 = false;
            velocityTracker2 = this.f2439i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f2435e || z10;
        }
        VelocityTracker velocityTracker3 = this.f2439i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f2439i.computeCurrentVelocity(1000);
            float yVelocity = this.f2439i.getYVelocity(this.f2436f);
            AppBarLayout appBarLayout2 = (AppBarLayout) view;
            int i12 = -appBarLayout2.getTotalScrollRange();
            Runnable runnable = this.c;
            if (runnable != null) {
                view.removeCallbacks(runnable);
                this.c = null;
            }
            if (this.f2434d == null) {
                this.f2434d = new OverScroller(view.getContext());
            }
            this.f2434d.fling(0, w(), 0, Math.round(yVelocity), 0, 0, i12, 0);
            if (this.f2434d.computeScrollOffset()) {
                j jVar = new j(i3, this, coordinatorLayout, view);
                this.c = jVar;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                view.postOnAnimation(jVar);
            } else {
                ((AppBarLayout.BaseBehavior) this).G(coordinatorLayout, appBarLayout2);
                if (appBarLayout2.f20992l) {
                    appBarLayout2.g(appBarLayout2.h(AppBarLayout.BaseBehavior.D(coordinatorLayout)));
                }
            }
            z10 = true;
        }
        this.f2435e = false;
        this.f2436f = -1;
        velocityTracker = this.f2439i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2439i = null;
        }
        velocityTracker2 = this.f2439i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f2435e) {
        }
        z10 = false;
        this.f2435e = false;
        this.f2436f = -1;
        velocityTracker = this.f2439i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2439i = null;
        }
        velocityTracker2 = this.f2439i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f2435e) {
        }
    }

    public abstract int y();

    public abstract int z(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11);
}
