package androidx.compose.foundation.text.selection;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.Handle;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0525s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handle f9472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9473b;
    public final SelectionHandleAnchor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9474d;

    public C0525s(Handle handle, long j, SelectionHandleAnchor selectionHandleAnchor, boolean z10) {
        this.f9472a = handle;
        this.f9473b = j;
        this.c = selectionHandleAnchor;
        this.f9474d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0525s)) {
            return false;
        }
        C0525s c0525s = (C0525s) obj;
        return this.f9472a == c0525s.f9472a && F.c.b(this.f9473b, c0525s.f9473b) && this.c == c0525s.c && this.f9474d == c0525s.f9474d;
    }

    public final int hashCode() {
        int iHashCode = this.f9472a.hashCode() * 31;
        int i3 = F.c.f1552e;
        return Boolean.hashCode(this.f9474d) + ((this.c.hashCode() + d1.d(iHashCode, 31, this.f9473b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionHandleInfo(handle=");
        sb2.append(this.f9472a);
        sb2.append(", position=");
        sb2.append((Object) F.c.i(this.f9473b));
        sb2.append(", anchor=");
        sb2.append(this.c);
        sb2.append(", visible=");
        return d1.u(sb2, this.f9474d, ')');
    }
}
