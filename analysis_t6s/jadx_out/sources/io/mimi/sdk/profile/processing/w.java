package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f31930b;

    public w(q fineTuningState) {
        kotlin.jvm.internal.h.g(fineTuningState, "fineTuningState");
        this.f31930b = fineTuningState;
    }

    @Override // io.mimi.sdk.profile.processing.x
    public final q a() {
        return this.f31930b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && kotlin.jvm.internal.h.b(this.f31930b, ((w) obj).f31930b);
    }

    public final int hashCode() {
        return this.f31930b.hashCode();
    }

    public final String toString() {
        return "ProcessingSessionUnavailable(fineTuningState=" + this.f31930b + ')';
    }
}
