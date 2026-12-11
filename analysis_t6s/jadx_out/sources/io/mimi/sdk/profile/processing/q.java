package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public static final q c = new q(new r(false, false, false), PresetType.RECOMMENDED);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PresetType f31897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f31898b;

    public q(r presetAvailability, PresetType presetSelection) {
        kotlin.jvm.internal.h.g(presetSelection, "presetSelection");
        kotlin.jvm.internal.h.g(presetAvailability, "presetAvailability");
        this.f31897a = presetSelection;
        this.f31898b = presetAvailability;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f31897a == qVar.f31897a && kotlin.jvm.internal.h.b(this.f31898b, qVar.f31898b);
    }

    public final int hashCode() {
        return this.f31898b.hashCode() + (this.f31897a.hashCode() * 31);
    }

    public final String toString() {
        return "FineTuningUiState(presetSelection=" + this.f31897a + ", presetAvailability=" + this.f31898b + ')';
    }
}
