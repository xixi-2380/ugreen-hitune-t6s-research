package V1;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.A;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimatedImageDrawable f5274a;

    public a(AnimatedImageDrawable animatedImageDrawable) {
        this.f5274a = animatedImageDrawable;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final int a() {
        return n.d(Bitmap.Config.ARGB_8888) * this.f5274a.getIntrinsicHeight() * this.f5274a.getIntrinsicWidth() * 2;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Class c() {
        return Drawable.class;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Object get() {
        return this.f5274a;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final void recycle() {
        this.f5274a.stop();
        this.f5274a.clearAnimationCallbacks();
    }
}
