package androidx.compose.material3;

/* JADX INFO: renamed from: androidx.compose.material3.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0568g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.internal.a f10229b;

    public C0568g1(V2 v3, androidx.compose.runtime.internal.a aVar) {
        this.f10228a = v3;
        this.f10229b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0568g1)) {
            return false;
        }
        C0568g1 c0568g1 = (C0568g1) obj;
        return kotlin.jvm.internal.h.b(this.f10228a, c0568g1.f10228a) && this.f10229b.equals(c0568g1.f10229b);
    }

    public final int hashCode() {
        Object obj = this.f10228a;
        return this.f10229b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f10228a + ", transition=" + this.f10229b + ')';
    }
}
