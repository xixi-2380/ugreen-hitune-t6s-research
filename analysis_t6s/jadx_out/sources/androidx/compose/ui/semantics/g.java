package androidx.compose.ui.semantics;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f12100d = new g(CropImageView.DEFAULT_ASPECT_RATIO, new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO), 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f12101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p119ic.f f12102b;
    public final int c;

    public g(float f10, p119ic.f fVar, int i3) {
        this.f12101a = f10;
        this.f12102b = fVar;
        this.c = i3;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f12101a == gVar.f12101a && kotlin.jvm.internal.h.b(this.f12102b, gVar.f12102b) && this.c == gVar.c;
    }

    public final int hashCode() {
        return ((this.f12102b.hashCode() + (Float.hashCode(this.f12101a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProgressBarRangeInfo(current=");
        sb2.append(this.f12101a);
        sb2.append(", range=");
        sb2.append(this.f12102b);
        sb2.append(", steps=");
        return D0.c.m(sb2, this.c, ')');
    }
}
