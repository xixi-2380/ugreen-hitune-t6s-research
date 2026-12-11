package kotlin;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f33868a;

    public static String a(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return kotlin.jvm.internal.h.i(this.f33868a & 255, ((h) obj).f33868a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f33868a == ((h) obj).f33868a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f33868a);
    }

    public final String toString() {
        return a(this.f33868a);
    }
}
