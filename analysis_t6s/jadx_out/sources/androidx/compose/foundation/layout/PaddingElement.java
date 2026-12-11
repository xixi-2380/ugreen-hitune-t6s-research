package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/T;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PaddingElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8644b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8645d;

    public PaddingElement(float f10, float f11, float f12, float f13, Function1 function1) {
        this.f8643a = f10;
        this.f8644b = f11;
        this.c = f12;
        this.f8645d = f13;
        if ((f10 < CropImageView.DEFAULT_ASPECT_RATIO && !T.e.a(f10, Float.NaN)) || ((f11 < CropImageView.DEFAULT_ASPECT_RATIO && !T.e.a(f11, Float.NaN)) || ((f12 < CropImageView.DEFAULT_ASPECT_RATIO && !T.e.a(f12, Float.NaN)) || (f13 < CropImageView.DEFAULT_ASPECT_RATIO && !T.e.a(f13, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        T t3 = new T();
        t3.f8658n = this.f8643a;
        t3.f8659o = this.f8644b;
        t3.f8660p = this.c;
        t3.f8661q = this.f8645d;
        t3.f8662r = true;
        return t3;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        T t3 = (T) oVar;
        t3.f8658n = this.f8643a;
        t3.f8659o = this.f8644b;
        t3.f8660p = this.c;
        t3.f8661q = this.f8645d;
        t3.f8662r = true;
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && T.e.a(this.f8643a, paddingElement.f8643a) && T.e.a(this.f8644b, paddingElement.f8644b) && T.e.a(this.c, paddingElement.c) && T.e.a(this.f8645d, paddingElement.f8645d);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(true) + d1.b(d1.b(d1.b(Float.hashCode(this.f8643a) * 31, this.f8644b, 31), this.c, 31), this.f8645d, 31);
    }
}
