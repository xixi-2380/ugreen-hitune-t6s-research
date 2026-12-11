package androidx.compose.ui.text;

/* JADX INFO: renamed from: androidx.compose.ui.text.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0849e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12235b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12236d;

    public C0849e(int i3, int i10, String str, Object obj) {
        this.f12234a = obj;
        this.f12235b = i3;
        this.c = i10;
        this.f12236d = str;
        if (i3 > i10) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0849e)) {
            return false;
        }
        C0849e c0849e = (C0849e) obj;
        return kotlin.jvm.internal.h.b(this.f12234a, c0849e.f12234a) && this.f12235b == c0849e.f12235b && this.c == c0849e.c && kotlin.jvm.internal.h.b(this.f12236d, c0849e.f12236d);
    }

    public final int hashCode() {
        Object obj = this.f12234a;
        return this.f12236d.hashCode() + androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f12235b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Range(item=");
        sb2.append(this.f12234a);
        sb2.append(", start=");
        sb2.append(this.f12235b);
        sb2.append(", end=");
        sb2.append(this.c);
        sb2.append(", tag=");
        return androidx.compose.foundation.text.o.t(sb2, this.f12236d, ')');
    }

    public C0849e(Object obj, int i3, int i10) {
        this(i3, i10, "", obj);
    }
}
