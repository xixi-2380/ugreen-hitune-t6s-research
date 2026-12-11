package Cb;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.testflow.flowfactory.f f719b;

    public i(h hVar, io.mimi.sdk.testflow.flowfactory.f fVar) {
        this.f718a = hVar;
        this.f719b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.h.b(this.f718a, iVar.f718a) && kotlin.jvm.internal.h.b(this.f719b, iVar.f719b);
    }

    public final int hashCode() {
        h hVar = this.f718a;
        return this.f719b.hashCode() + ((hVar == null ? 0 : hVar.hashCode()) * 31);
    }

    public final String toString() {
        return "TestFlowState(testFlowStartConfiguration=" + this.f718a + ", mutableTestFlowData=" + this.f719b + ')';
    }
}
