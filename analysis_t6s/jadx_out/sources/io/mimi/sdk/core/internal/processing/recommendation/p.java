package io.mimi.sdk.core.internal.processing.recommendation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p078fc.b f31522a;

    public p(p078fc.b bVar) {
        this.f31522a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && kotlin.jvm.internal.h.b(this.f31522a, ((p) obj).f31522a);
    }

    public final int hashCode() {
        return this.f31522a.hashCode();
    }

    public final String toString() {
        return "UserYearOfBirthChanged(status=" + this.f31522a + ')';
    }
}
