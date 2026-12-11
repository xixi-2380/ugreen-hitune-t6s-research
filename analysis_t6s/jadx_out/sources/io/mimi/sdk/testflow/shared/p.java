package io.mimi.sdk.testflow.shared;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32225b;

    public p(Object obj, Object obj2) {
        this.f32224a = obj;
        this.f32225b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.h.b(this.f32224a, pVar.f32224a) && kotlin.jvm.internal.h.b(this.f32225b, pVar.f32225b);
    }

    public final int hashCode() {
        Object obj = this.f32224a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f32225b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Transition(from=");
        sb2.append(this.f32224a);
        sb2.append(", to=");
        return androidx.compose.foundation.text.o.r(sb2, this.f32225b, ')');
    }
}
