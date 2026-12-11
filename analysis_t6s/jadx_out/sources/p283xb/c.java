package p283xb;

import android.graphics.Paint;
import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f38470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f38471b;

    public c(Paint paint, float f10) {
        this.f38470a = paint;
        this.f38471b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return h.b(this.f38470a, cVar.f38470a) && Float.compare(this.f38471b, cVar.f38471b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f38471b) + (this.f38470a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Style(fieldLabelPaint=");
        sb2.append(this.f38470a);
        sb2.append(", labelSpacingPx=");
        return d1.q(sb2, this.f38471b, ')');
    }
}
