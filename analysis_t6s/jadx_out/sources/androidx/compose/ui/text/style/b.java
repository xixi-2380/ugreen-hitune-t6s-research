package androidx.compose.ui.text.style;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.U;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f12403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f12404b;

    public b(U u3, float f10) {
        this.f12403a = u3;
        this.f12404b = f10;
    }

    @Override // androidx.compose.ui.text.style.m
    public final float a() {
        return this.f12404b;
    }

    @Override // androidx.compose.ui.text.style.m
    public final long b() {
        int i3 = C0737u.f11264g;
        return C0737u.f11263f;
    }

    @Override // androidx.compose.ui.text.style.m
    public final AbstractC0734q d() {
        return this.f12403a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.h.b(this.f12403a, bVar.f12403a) && Float.compare(this.f12404b, bVar.f12404b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12404b) + (this.f12403a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BrushStyle(value=");
        sb2.append(this.f12403a);
        sb2.append(", alpha=");
        return d1.q(sb2, this.f12404b, ')');
    }
}
