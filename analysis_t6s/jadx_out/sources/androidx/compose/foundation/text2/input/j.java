package androidx.compose.foundation.text2.input;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.text.A;
import androidx.compose.ui.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f9708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9709b;
    public final A c;

    public j(CharSequence charSequence, long j, A a2) {
        A a10;
        this.f9708a = charSequence;
        this.f9709b = x.d(charSequence.length(), j);
        if (a2 != null) {
            a10 = new A(x.d(charSequence.length(), a2.f12168a));
        } else {
            a10 = null;
        }
        this.c = a10;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i3) {
        return this.f9708a.charAt(i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (A.b(this.f9709b, jVar.f9709b) && kotlin.jvm.internal.h.b(this.c, jVar.c)) {
            return kotlin.text.x.l0(this.f9708a, jVar.f9708a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9708a.hashCode() * 31;
        int i3 = A.c;
        int iD = d1.d(iHashCode, 31, this.f9709b);
        A a2 = this.c;
        return iD + (a2 != null ? Long.hashCode(a2.f12168a) : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f9708a.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i3, int i10) {
        return this.f9708a.subSequence(i3, i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f9708a.toString();
    }
}
