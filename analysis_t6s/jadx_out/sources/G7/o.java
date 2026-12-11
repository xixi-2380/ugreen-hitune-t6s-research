package G7;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollView;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.swiperefresh.ReactSwipeRefreshLayout;
import com.facebook.react.views.text.ReactTextView;
import com.facebook.react.views.textinput.ReactEditText;
import com.facebook.react.views.view.ReactViewGroup;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends e {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final k f2223P = new k(0);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f2224M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f2225N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public m f2226O;

    @Override // G7.e
    public final void A() {
        super.A();
        this.f2224M = false;
        this.f2225N = false;
        this.f2189z = true;
    }

    @Override // G7.e
    public final boolean E(e eVar) {
        return !this.f2225N;
    }

    @Override // G7.e
    public final boolean F(e handler) {
        kotlin.jvm.internal.h.g(handler, "handler");
        Boolean boolF = this.f2226O.f(handler);
        if (boolF != null) {
            return boolF.booleanValue();
        }
        if (super.F(handler)) {
            return true;
        }
        if ((handler instanceof o) && handler.f2173f == 4 && ((o) handler).f2225N) {
            return false;
        }
        boolean z10 = this.f2225N;
        int i3 = handler.f2173f;
        int i10 = this.f2173f;
        if ((i10 == 4 && i3 == 4 && !z10) || i10 != 4 || z10) {
            return false;
        }
        return !this.f2226O.a() || handler.f2171d > 0;
    }

    @Override // G7.e
    public final void t() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
        motionEventObtain.setAction(3);
        this.f2226O.e(this.f2172e, motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // G7.e
    public final void u() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
        motionEventObtain.setAction(3);
        this.f2226O.e(this.f2172e, motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // G7.e
    public final void v(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        View view = this.f2172e;
        kotlin.jvm.internal.h.d(view);
        Context context = view.getContext();
        kotlin.jvm.internal.h.f(context, "getContext(...)");
        Object systemService = context.getSystemService("accessibility");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        boolean zIsTouchExplorationEnabled = ((AccessibilityManager) systemService).isTouchExplorationEnabled();
        if ((view instanceof H7.b) && zIsTouchExplorationEnabled) {
            return;
        }
        if (motionEvent.getActionMasked() == 1) {
            if (this.f2173f != 0 || this.f2226O.b(motionEvent)) {
                this.f2226O.e(view, motionEvent);
                int i3 = this.f2173f;
                if ((i3 == 0 || i3 == 2) && this.f2226O.d(view)) {
                    a(false);
                }
                if (this.f2173f == 0) {
                    e();
                } else {
                    k();
                }
            } else {
                e();
            }
            this.f2226O.h(motionEvent);
            return;
        }
        int i10 = this.f2173f;
        if (i10 != 0 && i10 != 2) {
            if (i10 == 4) {
                this.f2226O.e(view, motionEvent);
                return;
            }
            return;
        }
        if (this.f2224M) {
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
            }
            this.f2226O.e(view, motionEvent);
            a(false);
            return;
        }
        if ((view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(motionEvent)) {
            this.f2226O.e(view, motionEvent);
            a(false);
        } else if (this.f2226O.c()) {
            this.f2226O.g(motionEvent);
        } else {
            if (this.f2173f == 2 || !this.f2226O.b(motionEvent)) {
                return;
            }
            d();
        }
    }

    @Override // G7.e
    public final void x() {
        KeyEvent.Callback callback = this.f2172e;
        if (callback instanceof m) {
            this.f2226O = (m) callback;
            return;
        }
        if (callback instanceof ReactEditText) {
            this.f2226O = new l(this, (ReactEditText) callback);
            return;
        }
        if (callback instanceof ReactSwipeRefreshLayout) {
            this.f2226O = new n(this, (ReactSwipeRefreshLayout) callback);
            return;
        }
        if (callback instanceof ReactScrollView) {
            this.f2226O = new k(2);
            return;
        }
        if (callback instanceof ReactHorizontalScrollView) {
            this.f2226O = new k(2);
        } else if (callback instanceof ReactTextView) {
            this.f2226O = new k(3);
        } else if (callback instanceof ReactViewGroup) {
            this.f2226O = new k(1);
        }
    }

    @Override // G7.e
    public final void y() {
        this.f2226O = f2223P;
    }
}
