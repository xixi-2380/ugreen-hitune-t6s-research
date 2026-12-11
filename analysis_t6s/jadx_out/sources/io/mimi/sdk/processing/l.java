package io.mimi.sdk.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31684a;

    public l(Object obj) {
        this.f31684a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && kotlin.jvm.internal.h.b(this.f31684a, ((l) obj).f31684a);
    }

    public final int hashCode() {
        Object obj = this.f31684a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.r(new StringBuilder("Applying(newValue="), this.f31684a, ')');
    }
}
