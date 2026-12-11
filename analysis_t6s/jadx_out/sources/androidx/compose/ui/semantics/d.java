package androidx.compose.ui.semantics;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lambda f12098b;

    /* JADX WARN: Multi-variable type inference failed */
    public d(String str, p051dc.a aVar) {
        this.f12097a = str;
        this.f12098b = (Lambda) aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.h.b(this.f12097a, dVar.f12097a) && this.f12098b.equals(dVar.f12098b);
    }

    public final int hashCode() {
        return this.f12098b.hashCode() + (this.f12097a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomAccessibilityAction(label=" + this.f12097a + ", action=" + this.f12098b + ')';
    }
}
