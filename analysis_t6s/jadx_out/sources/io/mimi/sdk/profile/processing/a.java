package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f31878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PresetType f31879b;

    public a(r availability, PresetType selection) {
        kotlin.jvm.internal.h.g(availability, "availability");
        kotlin.jvm.internal.h.g(selection, "selection");
        this.f31878a = availability;
        this.f31879b = selection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f31878a, aVar.f31878a) && this.f31879b == aVar.f31879b;
    }

    public final int hashCode() {
        return this.f31879b.hashCode() + (this.f31878a.hashCode() * 31);
    }

    public final String toString() {
        return "FineTuningPresetSettingsChanged(availability=" + this.f31878a + ", selection=" + this.f31879b + ')';
    }
}
