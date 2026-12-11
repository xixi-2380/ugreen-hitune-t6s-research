package Va;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5380b;
    public final c c;

    public e(c isEnabled, c intensity, c preset) {
        h.g(isEnabled, "isEnabled");
        h.g(intensity, "intensity");
        h.g(preset, "preset");
        this.f5379a = isEnabled;
        this.f5380b = intensity;
        this.c = preset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return h.b(this.f5379a, eVar.f5379a) && h.b(this.f5380b, eVar.f5380b) && h.b(this.c, eVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f5380b.hashCode() + (this.f5379a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SoundPersonalizationParametersConfiguration(isEnabled=" + this.f5379a + ", intensity=" + this.f5380b + ", preset=" + this.c + ')';
    }
}
