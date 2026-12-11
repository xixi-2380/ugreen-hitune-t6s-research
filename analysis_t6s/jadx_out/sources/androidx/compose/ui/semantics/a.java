package androidx.compose.ui.semantics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.a f12091b;

    public a(String str, kotlin.a aVar) {
        this.f12090a = str;
        this.f12091b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f12090a, aVar.f12090a) && kotlin.jvm.internal.h.b(this.f12091b, aVar.f12091b);
    }

    public final int hashCode() {
        String str = this.f12090a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        kotlin.a aVar = this.f12091b;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f12090a + ", action=" + this.f12091b + ')';
    }
}
