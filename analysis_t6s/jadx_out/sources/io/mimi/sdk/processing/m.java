package io.mimi.sdk.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Exception f31686b;

    public m(Object obj, Exception cause) {
        kotlin.jvm.internal.h.g(cause, "cause");
        this.f31685a = obj;
        this.f31686b = cause;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.h.b(this.f31685a, mVar.f31685a) && kotlin.jvm.internal.h.b(this.f31686b, mVar.f31686b);
    }

    public final int hashCode() {
        Object obj = this.f31685a;
        return this.f31686b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "Failed(newValue=" + this.f31685a + ", cause=" + this.f31686b + ')';
    }
}
