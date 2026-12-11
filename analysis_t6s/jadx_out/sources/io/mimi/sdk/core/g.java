package io.mimi.sdk.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f31341a;

    public g(h hVar, int i3) {
        this.f31341a = (i3 & 2) != 0 ? i.f31343a : hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f31341a.equals(((g) obj).f31341a);
    }

    public final int hashCode() {
        return this.f31341a.hashCode() + 31;
    }

    public final String toString() {
        return "MimiProfilePersonalizationConfiguration(showSampleSoundPlayerInProfile=true, uiControlDebounceBehavior=" + this.f31341a + ')';
    }
}
