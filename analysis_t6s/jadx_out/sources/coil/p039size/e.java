package coil.p039size;

import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f14448a;

    public e(ImageView imageView) {
        this.f14448a = imageView;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return h.b(this.f14448a, ((e) obj).f14448a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f14448a.hashCode() * 31);
    }
}
