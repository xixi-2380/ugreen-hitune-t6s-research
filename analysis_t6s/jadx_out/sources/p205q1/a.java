package p205q1;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f37355b;

    public a(ImageView imageView) {
        this.f37355b = imageView;
    }

    public final void b() {
        Object drawable = this.f37355b.getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.f37354a) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public final void e(Drawable drawable) {
        ImageView imageView = this.f37355b;
        Object drawable2 = imageView.getDrawable();
        Animatable animatable = drawable2 instanceof Animatable ? (Animatable) drawable2 : null;
        if (animatable != null) {
            animatable.stop();
        }
        imageView.setImageDrawable(drawable);
        b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return h.b(this.f37355b, ((a) obj).f37355b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f37355b.hashCode();
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onStart(C c) {
        this.f37354a = true;
        b();
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onStop(C c) {
        this.f37354a = false;
        b();
    }
}
