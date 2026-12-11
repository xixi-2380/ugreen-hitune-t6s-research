package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public static final p c = new p(new r(false, false, false), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PresetType f31895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f31896b;

    public p(r availability, PresetType presetType) {
        kotlin.jvm.internal.h.g(availability, "availability");
        this.f31895a = presetType;
        this.f31896b = availability;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f31895a == pVar.f31895a && kotlin.jvm.internal.h.b(this.f31896b, pVar.f31896b);
    }

    public final int hashCode() {
        PresetType presetType = this.f31895a;
        return this.f31896b.hashCode() + ((presetType == null ? 0 : presetType.hashCode()) * 31);
    }

    public final String toString() {
        return "FineTuningSettings(selectedPresetType=" + this.f31895a + ", availability=" + this.f31896b + ')';
    }
}
