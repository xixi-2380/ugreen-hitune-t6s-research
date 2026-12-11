package K9;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3094a;

    public h(String str) {
        this.f3094a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.h.b(this.f3094a, ((h) obj).f3094a);
    }

    public final int hashCode() {
        return this.f3094a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("Ready(userFingerprint=", this.f3094a, ")");
    }
}
