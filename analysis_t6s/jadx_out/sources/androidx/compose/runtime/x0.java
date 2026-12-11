package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0683j f10993a;

    public /* synthetic */ x0(InterfaceC0683j interfaceC0683j) {
        this.f10993a = interfaceC0683j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0) {
            return kotlin.jvm.internal.h.b(this.f10993a, ((x0) obj).f10993a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10993a.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.f10993a + ')';
    }
}
