package androidx.compose.ui.text;

/* JADX INFO: renamed from: androidx.compose.ui.text.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0847c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12229b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12230d;

    public C0847c(int i3, int i10, String str, Object obj) {
        this.f12228a = obj;
        this.f12229b = i3;
        this.c = i10;
        this.f12230d = str;
    }

    public final C0849e a(int i3) {
        int i10 = this.c;
        if (i10 != Integer.MIN_VALUE) {
            i3 = i10;
        }
        if (i3 != Integer.MIN_VALUE) {
            return new C0849e(this.f12229b, i3, this.f12230d, this.f12228a);
        }
        throw new IllegalStateException("Item.end should be set first");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0847c)) {
            return false;
        }
        C0847c c0847c = (C0847c) obj;
        return kotlin.jvm.internal.h.b(this.f12228a, c0847c.f12228a) && this.f12229b == c0847c.f12229b && this.c == c0847c.c && kotlin.jvm.internal.h.b(this.f12230d, c0847c.f12230d);
    }

    public final int hashCode() {
        Object obj = this.f12228a;
        return this.f12230d.hashCode() + androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f12229b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MutableRange(item=");
        sb2.append(this.f12228a);
        sb2.append(", start=");
        sb2.append(this.f12229b);
        sb2.append(", end=");
        sb2.append(this.c);
        sb2.append(", tag=");
        return androidx.compose.foundation.text.o.t(sb2, this.f12230d, ')');
    }

    public /* synthetic */ C0847c(Object obj, int i3, int i10) {
        this(i3, i10, "", obj);
    }
}
