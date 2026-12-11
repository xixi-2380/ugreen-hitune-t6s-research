package io.mimi.sdk.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f31681b;

    public j(Object obj, n nVar) {
        this.f31680a = obj;
        this.f31681b = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.h.b(this.f31680a, jVar.f31680a) && kotlin.jvm.internal.h.b(this.f31681b, jVar.f31681b);
    }

    public final int hashCode() {
        Object obj = this.f31680a;
        return this.f31681b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "ProcessingParameterState(value=" + this.f31680a + ", updateState=" + this.f31681b + ')';
    }
}
