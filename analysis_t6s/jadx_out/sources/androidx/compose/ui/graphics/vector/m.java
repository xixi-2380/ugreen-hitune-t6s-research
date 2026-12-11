package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11334a;

    public m(float f10) {
        this.f11334a = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Float.compare(this.f11334a, ((m) obj).f11334a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11334a);
    }

    public final String toString() {
        return d1.q(new StringBuilder("RelativeVerticalTo(dy="), this.f11334a, ')');
    }
}
