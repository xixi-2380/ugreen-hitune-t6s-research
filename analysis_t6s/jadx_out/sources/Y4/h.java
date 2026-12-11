package Y4;

import Y0.C0276b;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h extends Drawable implements Animatable {
    public static final C0276b k = new C0276b("growFraction", 7, Float.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f6201b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f6202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f6203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f6204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6206h;
    public int j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f6207i = new Paint();
    public a c = new a();

    public h(Context context, p pVar) {
        this.f6200a = context;
        this.f6201b = pVar;
        setAlpha(255);
    }

    public final float b() {
        p pVar = this.f6201b;
        if (pVar.f6237e == 0 && pVar.f6238f == 0) {
            return 1.0f;
        }
        return this.f6206h;
    }

    public final boolean c(boolean z10, boolean z11, boolean z12) {
        a aVar = this.c;
        ContentResolver contentResolver = this.f6200a.getContentResolver();
        aVar.getClass();
        return d(z10, z11, z12 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public boolean d(boolean z10, boolean z11, boolean z12) {
        ObjectAnimator objectAnimator = this.f6202d;
        int i3 = 0;
        C0276b c0276b = k;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, c0276b, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            this.f6202d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f6202d.setInterpolator(G4.a.f2124b);
            ObjectAnimator objectAnimator2 = this.f6202d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f6202d = objectAnimator2;
            objectAnimator2.addListener(new g(this, i3));
        }
        int i10 = 1;
        if (this.f6203e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, c0276b, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO);
            this.f6203e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f6203e.setInterpolator(G4.a.f2124b);
            ObjectAnimator objectAnimator3 = this.f6203e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f6203e = objectAnimator3;
            objectAnimator3.addListener(new g(this, i10));
        }
        if (isVisible() || z10) {
            ObjectAnimator objectAnimator4 = z10 ? this.f6202d : this.f6203e;
            ObjectAnimator objectAnimator5 = z10 ? this.f6203e : this.f6202d;
            if (!z12) {
                if (objectAnimator5.isRunning()) {
                    boolean z13 = this.f6205g;
                    this.f6205g = true;
                    new ValueAnimator[]{objectAnimator5}[0].cancel();
                    this.f6205g = z13;
                }
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z14 = this.f6205g;
                    this.f6205g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f6205g = z14;
                }
                return super.setVisible(z10, false);
            }
            if (!objectAnimator4.isRunning()) {
                boolean z15 = !z10 || super.setVisible(z10, false);
                p pVar = this.f6201b;
                if (!z10 ? pVar.f6238f != 0 : pVar.f6237e != 0) {
                    boolean z16 = this.f6205g;
                    this.f6205g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f6205g = z16;
                    return z15;
                }
                if (z11 || !objectAnimator4.isPaused()) {
                    objectAnimator4.start();
                    return z15;
                }
                objectAnimator4.resume();
                return z15;
            }
        }
        return false;
    }

    public final void e(c cVar) {
        ArrayList arrayList = this.f6204f;
        if (arrayList == null || !arrayList.contains(cVar)) {
            return;
        }
        this.f6204f.remove(cVar);
        if (this.f6204f.isEmpty()) {
            this.f6204f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ObjectAnimator objectAnimator = this.f6202d;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return true;
        }
        ObjectAnimator objectAnimator2 = this.f6203e;
        return objectAnimator2 != null && objectAnimator2.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.j = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6207i.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        return c(z10, z11, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        d(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        d(false, true, false);
    }
}
