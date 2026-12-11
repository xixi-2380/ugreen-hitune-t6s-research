package io.mimi.sdk.core.internal.processing.recommendation.detection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31488a;

    public m(String idKey) {
        kotlin.jvm.internal.h.g(idKey, "idKey");
        this.f31488a = idKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && kotlin.jvm.internal.h.b(this.f31488a, ((m) obj).f31488a);
    }

    public final int hashCode() {
        return this.f31488a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("HasTestResults(idKey="), this.f31488a, ')');
    }
}
