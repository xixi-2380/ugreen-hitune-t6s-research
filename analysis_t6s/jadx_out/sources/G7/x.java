package G7;

import B4.RunnableC0163c;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends e {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f2304U;
    public float V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f2305W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f2306X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f2307Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f2308Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Handler f2309a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f2310b0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f2296M = Float.MIN_VALUE;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float f2297N = Float.MIN_VALUE;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f2298O = Float.MIN_VALUE;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public long f2299P = 500;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f2300Q = 200;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f2301R = 1;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f2302S = 1;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f2303T = 1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final RunnableC0163c f2311c0 = new RunnableC0163c(this, 7);

    public x() {
        this.f2189z = true;
    }

    @Override // G7.e
    public final void A() {
        super.A();
        this.f2296M = Float.MIN_VALUE;
        this.f2297N = Float.MIN_VALUE;
        this.f2298O = Float.MIN_VALUE;
        this.f2299P = 500L;
        this.f2300Q = 200L;
        this.f2301R = 1;
        this.f2302S = 1;
        this.f2189z = true;
    }

    public final void J() {
        Handler handler = this.f2309a0;
        if (handler == null) {
            this.f2309a0 = new Handler(Looper.getMainLooper());
        } else {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f2309a0;
        kotlin.jvm.internal.h.d(handler2);
        handler2.postDelayed(this.f2311c0, this.f2299P);
    }

    @Override // G7.e
    public final void a(boolean z10) {
        super.a(z10);
        k();
    }

    @Override // G7.e
    public final void t() {
        Handler handler = this.f2309a0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // G7.e
    public final void v(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        if (D(sourceEvent)) {
            int i3 = this.f2173f;
            int actionMasked = sourceEvent.getActionMasked();
            if (i3 == 0) {
                this.f2305W = CropImageView.DEFAULT_ASPECT_RATIO;
                this.f2306X = CropImageView.DEFAULT_ASPECT_RATIO;
                this.f2304U = kotlin.reflect.full.a.y(sourceEvent, true);
                this.V = kotlin.reflect.full.a.z(sourceEvent, true);
            }
            if (actionMasked == 5 || actionMasked == 6) {
                this.f2305W = (this.f2307Y - this.f2304U) + this.f2305W;
                this.f2306X = (this.f2308Z - this.V) + this.f2306X;
                this.f2307Y = kotlin.reflect.full.a.y(sourceEvent, true);
                float fZ = kotlin.reflect.full.a.z(sourceEvent, true);
                this.f2308Z = fZ;
                this.f2304U = this.f2307Y;
                this.V = fZ;
            } else {
                this.f2307Y = kotlin.reflect.full.a.y(sourceEvent, true);
                this.f2308Z = kotlin.reflect.full.a.z(sourceEvent, true);
            }
            if (this.f2303T < sourceEvent.getPointerCount()) {
                this.f2303T = sourceEvent.getPointerCount();
            }
            float f10 = (this.f2307Y - this.f2304U) + this.f2305W;
            if (this.f2296M == Float.MIN_VALUE || Math.abs(f10) <= this.f2296M) {
                float f11 = (this.f2308Z - this.V) + this.f2306X;
                if (this.f2297N == Float.MIN_VALUE || Math.abs(f11) <= this.f2297N) {
                    float f12 = (f10 * f10) + (f11 * f11);
                    float f13 = this.f2298O;
                    if (f13 == Float.MIN_VALUE || f12 <= f13 * f13) {
                        if (i3 == 0) {
                            if (actionMasked == 0 || actionMasked == 11) {
                                d();
                            }
                            J();
                            return;
                        }
                        if (i3 == 2) {
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked != 11) {
                                        if (actionMasked != 12) {
                                            return;
                                        }
                                    }
                                }
                                Handler handler = this.f2309a0;
                                if (handler == null) {
                                    this.f2309a0 = new Handler(Looper.getMainLooper());
                                } else {
                                    handler.removeCallbacksAndMessages(null);
                                }
                                int i10 = this.f2310b0 + 1;
                                this.f2310b0 = i10;
                                if (i10 == this.f2301R && this.f2303T >= this.f2302S) {
                                    a(false);
                                    return;
                                }
                                Handler handler2 = this.f2309a0;
                                kotlin.jvm.internal.h.d(handler2);
                                handler2.postDelayed(this.f2311c0, this.f2300Q);
                                return;
                            }
                            J();
                            return;
                        }
                        return;
                    }
                }
            }
            m();
        }
    }

    @Override // G7.e
    public final void y() {
        this.f2310b0 = 0;
        this.f2303T = 0;
        Handler handler = this.f2309a0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
