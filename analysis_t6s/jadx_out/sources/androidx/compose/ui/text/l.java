package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.platform.c f12360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12361b;
    public final int c;

    public l(androidx.compose.ui.text.platform.c cVar, int i3, int i10) {
        this.f12360a = cVar;
        this.f12361b = i3;
        this.c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f12360a.equals(lVar.f12360a) && this.f12361b == lVar.f12361b && this.c == lVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + androidx.compose.foundation.text.o.c(this.f12361b, this.f12360a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb2.append(this.f12360a);
        sb2.append(", startIndex=");
        sb2.append(this.f12361b);
        sb2.append(", endIndex=");
        return D0.c.m(sb2, this.c, ')');
    }
}
