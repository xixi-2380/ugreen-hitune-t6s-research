package p283xb;

import android.graphics.Paint;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f38466a;

    public a(Paint paint) {
        this.f38466a = paint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && h.b(this.f38466a, ((a) obj).f38466a);
    }

    public final int hashCode() {
        return this.f38466a.hashCode();
    }

    public final String toString() {
        return "Style(axisLabelPaint=" + this.f38466a + ')';
    }
}
