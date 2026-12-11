package io.mimi.sdk.core.internal.processing.recommendation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f31523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f31524b;

    public s(Class cls, Class cls2) {
        this.f31523a = cls;
        this.f31524b = cls2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.h.b(this.f31523a, sVar.f31523a) && kotlin.jvm.internal.h.b(this.f31524b, sVar.f31524b);
    }

    public final int hashCode() {
        return this.f31524b.hashCode() + (this.f31523a.hashCode() * 31);
    }

    public final String toString() {
        return "TransitionKey(stateClass=" + this.f31523a + ", triggerClass=" + this.f31524b + ')';
    }
}
