package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f12167b = x.b(0, 0);
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12168a;

    public static final boolean a(long j, long j2) {
        return f(j) <= f(j2) && e(j2) <= e(j);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static final boolean c(long j) {
        return ((int) (j >> 32)) == ((int) (j & 4294967295L));
    }

    public static final int d(long j) {
        return e(j) - f(j);
    }

    public static final int e(long j) {
        int i3 = (int) (j >> 32);
        int i10 = (int) (j & 4294967295L);
        return i3 > i10 ? i3 : i10;
    }

    public static final int f(long j) {
        int i3 = (int) (j >> 32);
        int i10 = (int) (j & 4294967295L);
        return i3 > i10 ? i10 : i3;
    }

    public static final boolean g(long j) {
        return ((int) (j >> 32)) > ((int) (j & 4294967295L));
    }

    public static String h(long j) {
        StringBuilder sb2 = new StringBuilder("TextRange(");
        sb2.append((int) (j >> 32));
        sb2.append(", ");
        return D0.c.m(sb2, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof A) {
            return this.f12168a == ((A) obj).f12168a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12168a);
    }

    public final String toString() {
        return h(this.f12168a);
    }
}
