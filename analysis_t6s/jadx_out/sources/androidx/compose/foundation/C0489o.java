package androidx.compose.foundation;

import androidx.compose.ui.graphics.C0721d;
import androidx.compose.ui.graphics.C0723f;
import androidx.compose.ui.graphics.C0726i;

/* JADX INFO: renamed from: androidx.compose.foundation.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0489o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0723f f9074a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0721d f9075b = null;
    public G.b c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0726i f9076d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0489o)) {
            return false;
        }
        C0489o c0489o = (C0489o) obj;
        return kotlin.jvm.internal.h.b(this.f9074a, c0489o.f9074a) && kotlin.jvm.internal.h.b(this.f9075b, c0489o.f9075b) && kotlin.jvm.internal.h.b(this.c, c0489o.c) && kotlin.jvm.internal.h.b(this.f9076d, c0489o.f9076d);
    }

    public final int hashCode() {
        C0723f c0723f = this.f9074a;
        int iHashCode = (c0723f == null ? 0 : c0723f.hashCode()) * 31;
        C0721d c0721d = this.f9075b;
        int iHashCode2 = (iHashCode + (c0721d == null ? 0 : c0721d.hashCode())) * 31;
        G.b bVar = this.c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        C0726i c0726i = this.f9076d;
        return iHashCode3 + (c0726i != null ? c0726i.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f9074a + ", canvas=" + this.f9075b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.f9076d + ')';
    }
}
