package androidx.compose.foundation.text.selection;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9433b;

    public S(long j, long j2) {
        this.f9432a = j;
        this.f9433b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return C0737u.c(this.f9432a, s10.f9432a) && C0737u.c(this.f9433b, s10.f9433b);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f9433b) + (Long.hashCode(this.f9432a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionColors(selectionHandleColor=");
        d1.B(sb2, ", selectionBackgroundColor=", this.f9432a);
        sb2.append((Object) C0737u.i(this.f9433b));
        sb2.append(')');
        return sb2.toString();
    }
}
