package androidx.compose.foundation.text.selection;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.text.style.ResolvedTextDirection;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0520m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ResolvedTextDirection f9459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9460b;
    public final long c;

    public C0520m(ResolvedTextDirection resolvedTextDirection, int i3, long j) {
        this.f9459a = resolvedTextDirection;
        this.f9460b = i3;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0520m)) {
            return false;
        }
        C0520m c0520m = (C0520m) obj;
        return this.f9459a == c0520m.f9459a && this.f9460b == c0520m.f9460b && this.c == c0520m.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + androidx.compose.foundation.text.o.c(this.f9460b, this.f9459a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnchorInfo(direction=");
        sb2.append(this.f9459a);
        sb2.append(", offset=");
        sb2.append(this.f9460b);
        sb2.append(", selectableId=");
        return d1.s(sb2, this.c, ')');
    }
}
