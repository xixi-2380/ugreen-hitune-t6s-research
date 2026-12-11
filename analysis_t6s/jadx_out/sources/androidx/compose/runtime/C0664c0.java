package androidx.compose.runtime;

/* JADX INFO: renamed from: androidx.compose.runtime.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0664c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10685a;

    public C0664c0(String str) {
        this.f10685a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0664c0) && kotlin.jvm.internal.h.b(this.f10685a, ((C0664c0) obj).f10685a);
    }

    public final int hashCode() {
        return this.f10685a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("OpaqueKey(key="), this.f10685a, ')');
    }
}
