package androidx.compose.material3;

/* JADX INFO: renamed from: androidx.compose.material3.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0644w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f10530b;
    public final String c;

    public C0644w0(String str, char c) {
        this.f10529a = str;
        this.f10530b = c;
        this.c = kotlin.text.x.s0(str, String.valueOf(c), "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0644w0)) {
            return false;
        }
        C0644w0 c0644w0 = (C0644w0) obj;
        return kotlin.jvm.internal.h.b(this.f10529a, c0644w0.f10529a) && this.f10530b == c0644w0.f10530b;
    }

    public final int hashCode() {
        return Character.hashCode(this.f10530b) + (this.f10529a.hashCode() * 31);
    }

    public final String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.f10529a + ", delimiter=" + this.f10530b + ')';
    }
}
