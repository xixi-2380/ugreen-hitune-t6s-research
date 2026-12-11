package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.animation.core.O;
import androidx.compose.foundation.gestures.InterfaceC0431l;
import androidx.compose.runtime.C0674e0;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC0431l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f9101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f9102b = AbstractC0374b.w(7, null);

    public h(o oVar) {
        this.f9101a = oVar;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC0431l
    public final InterfaceC0379g A() {
        return this.f9102b;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC0431l
    public final float g(float f10, float f11, float f12) {
        return (f10 >= f12 || f10 < CropImageView.DEFAULT_ASPECT_RATIO || (f11 <= f12 && f11 + f10 > f12) || Math.abs(((C0674e0) this.f9101a.f9129e.f3956d).k()) != CropImageView.DEFAULT_ASPECT_RATIO) ? f10 : CropImageView.DEFAULT_ASPECT_RATIO;
    }
}
