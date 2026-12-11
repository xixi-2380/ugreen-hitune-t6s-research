package Y4;

import Y0.C0276b;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.Interpolator;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends S1.c {
    public static final int[] k = {533, 567, 850, 750};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f6226l = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0276b f6227m = new C0276b("animationFraction", 9, Float.class);
    public ObjectAnimator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f6228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator[] f6229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f6230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6233i;
    public c j;

    public o(Context context, p pVar) {
        super(2);
        this.f6231g = 0;
        this.j = null;
        this.f6230f = pVar;
        this.f6229e = new Interpolator[]{Z0.a.a(R.anim.linear_indeterminate_line1_head_interpolator, context), Z0.a.a(R.anim.linear_indeterminate_line1_tail_interpolator, context), Z0.a.a(R.anim.linear_indeterminate_line2_head_interpolator, context), Z0.a.a(R.anim.linear_indeterminate_line2_tail_interpolator, context)};
    }

    @Override // S1.c
    public final void c() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // S1.c
    public final void o() {
        x();
    }

    @Override // S1.c
    public final void s(c cVar) {
        this.j = cVar;
    }

    @Override // S1.c
    public final void t() {
        ObjectAnimator objectAnimator = this.f6228d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        c();
        if (((k) this.f4633a).isVisible()) {
            this.f6228d.setFloatValues(this.f6233i, 1.0f);
            this.f6228d.setDuration((long) ((1.0f - this.f6233i) * 1800.0f));
            this.f6228d.start();
        }
    }

    @Override // S1.c
    public final void v() {
        ObjectAnimator objectAnimator = this.c;
        C0276b c0276b = f6227m;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, c0276b, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            this.c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.c.setInterpolator(null);
            this.c.setRepeatCount(-1);
            this.c.addListener(new n(this, 0));
        }
        if (this.f6228d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, c0276b, 1.0f);
            this.f6228d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f6228d.setInterpolator(null);
            this.f6228d.addListener(new n(this, 1));
        }
        x();
        this.c.start();
    }

    @Override // S1.c
    public final void w() {
        this.j = null;
    }

    public final void x() {
        this.f6231g = 0;
        Iterator it = ((ArrayList) this.f4634b).iterator();
        while (it.hasNext()) {
            ((i) it.next()).c = this.f6230f.c[0];
        }
    }
}
