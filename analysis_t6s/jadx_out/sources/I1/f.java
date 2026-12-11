package I1;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2576i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.airbnb.lottie.j f2577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2579n;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.f2561b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        b(h());
        i(true);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z10 = false;
        if (this.f2578m) {
            i(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        com.airbnb.lottie.j jVar = this.f2577l;
        if (jVar == null || !this.f2578m) {
            return;
        }
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        long j2 = this.f2573f;
        float fAbs = (j2 != 0 ? j - j2 : 0L) / ((1.0E9f / jVar.f14614n) / Math.abs(this.f2571d));
        float f10 = this.f2574g;
        if (h()) {
            fAbs = -fAbs;
        }
        float f11 = f10 + fAbs;
        float fG = g();
        float f12 = f();
        PointF pointF = h.f2581a;
        if (f11 >= fG && f11 <= f12) {
            z10 = true;
        }
        float f13 = this.f2574g;
        float fB = h.b(f11, g(), f());
        this.f2574g = fB;
        if (this.f2579n) {
            fB = (float) Math.floor(fB);
        }
        this.f2575h = fB;
        this.f2573f = j;
        if (z10) {
            if (!this.f2579n || this.f2574g != f13) {
                d();
            }
        } else if (getRepeatCount() == -1 || this.f2576i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f2572e = !this.f2572e;
                this.f2571d = -this.f2571d;
            } else {
                float f14 = h() ? f() : g();
                this.f2574g = f14;
                this.f2575h = f14;
            }
            this.f2573f = j;
            if (!this.f2579n || this.f2574g != f13) {
                d();
            }
            Iterator it = this.f2561b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
            }
            this.f2576i++;
        } else {
            float fG2 = this.f2571d < CropImageView.DEFAULT_ASPECT_RATIO ? g() : f();
            this.f2574g = fG2;
            this.f2575h = fG2;
            i(true);
            if (!this.f2579n || this.f2574g != f13) {
                d();
            }
            b(h());
        }
        if (this.f2577l != null) {
            float f15 = this.f2575h;
            if (f15 < this.j || f15 > this.k) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.j), Float.valueOf(this.k), Float.valueOf(this.f2575h)));
            }
        }
        AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
    }

    public final float e() {
        com.airbnb.lottie.j jVar = this.f2577l;
        if (jVar == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float f10 = this.f2575h;
        float f11 = jVar.f14612l;
        return (f10 - f11) / (jVar.f14613m - f11);
    }

    public final float f() {
        com.airbnb.lottie.j jVar = this.f2577l;
        if (jVar == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float f10 = this.k;
        return f10 == 2.14748365E9f ? jVar.f14613m : f10;
    }

    public final float g() {
        com.airbnb.lottie.j jVar = this.f2577l;
        if (jVar == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float f10 = this.j;
        return f10 == -2.14748365E9f ? jVar.f14612l : f10;
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fG;
        float f10;
        float fG2;
        if (this.f2577l == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (h()) {
            fG = f() - this.f2575h;
            f10 = f();
            fG2 = g();
        } else {
            fG = this.f2575h - g();
            f10 = f();
            fG2 = g();
        }
        return fG / (f10 - fG2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(e());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        com.airbnb.lottie.j jVar = this.f2577l;
        if (jVar == null) {
            return 0L;
        }
        return (long) jVar.b();
    }

    public final boolean h() {
        return this.f2571d < CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final void i(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f2578m = false;
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f2578m;
    }

    public final void j(float f10) {
        if (this.f2574g == f10) {
            return;
        }
        float fB = h.b(f10, g(), f());
        this.f2574g = fB;
        if (this.f2579n) {
            fB = (float) Math.floor(fB);
        }
        this.f2575h = fB;
        this.f2573f = 0L;
        d();
    }

    public final void k(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException("minFrame (" + f10 + ") must be <= maxFrame (" + f11 + ")");
        }
        com.airbnb.lottie.j jVar = this.f2577l;
        float f12 = jVar == null ? -3.4028235E38f : jVar.f14612l;
        float f13 = jVar == null ? Float.MAX_VALUE : jVar.f14613m;
        float fB = h.b(f10, f12, f13);
        float fB2 = h.b(f11, f12, f13);
        if (fB == this.j && fB2 == this.k) {
            return;
        }
        this.j = fB;
        this.k = fB2;
        j((int) h.b(this.f2575h, fB, fB2));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i3) {
        super.setRepeatMode(i3);
        if (i3 == 2 || !this.f2572e) {
            return;
        }
        this.f2572e = false;
        this.f2571d = -this.f2571d;
    }
}
