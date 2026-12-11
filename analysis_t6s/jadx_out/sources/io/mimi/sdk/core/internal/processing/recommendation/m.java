package io.mimi.sdk.core.internal.processing.recommendation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.th3rdwave.safeareacontext.g f31519a;

    public m(com.th3rdwave.safeareacontext.g gVar) {
        this.f31519a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && kotlin.jvm.internal.h.b(this.f31519a, ((m) obj).f31519a);
    }

    public final int hashCode() {
        return this.f31519a.hashCode();
    }

    public final String toString() {
        return "ActiveGroupChanged(status=" + this.f31519a + ')';
    }
}
