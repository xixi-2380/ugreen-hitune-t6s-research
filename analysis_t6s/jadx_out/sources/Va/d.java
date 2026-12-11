package Va;

import Q3.l;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f5377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5378b;

    public d(l mode, e parameterConfiguration) {
        h.g(mode, "mode");
        h.g(parameterConfiguration, "parameterConfiguration");
        this.f5377a = mode;
        this.f5378b = parameterConfiguration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return h.b(this.f5377a, dVar.f5377a) && h.b(this.f5378b, dVar.f5378b);
    }

    public final int hashCode() {
        return this.f5378b.hashCode() + (this.f5377a.hashCode() * 31);
    }

    public final String toString() {
        return "SoundPersonalizationFeatureConfiguration(mode=" + this.f5377a + ", parameterConfiguration=" + this.f5378b + ')';
    }
}
