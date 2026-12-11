package p118ib;

import io.mimi.sdk.processing.model.Personalization;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f31144b;
    public final Personalization.PersonalizationPreset c;

    public c(boolean z10, double d10, Personalization.PersonalizationPreset personalizationPreset) {
        this.f31143a = z10;
        this.f31144b = d10;
        this.c = personalizationPreset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f31143a == cVar.f31143a && Double.compare(this.f31144b, cVar.f31144b) == 0 && h.b(this.c, cVar.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final int hashCode() {
        boolean z10 = this.f31143a;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int iHashCode = (Double.hashCode(this.f31144b) + (r3 * 31)) * 31;
        Personalization.PersonalizationPreset personalizationPreset = this.c;
        return iHashCode + (personalizationPreset == null ? 0 : personalizationPreset.hashCode());
    }

    public final String toString() {
        return "PersonalizationModuleState(isEnabled=" + this.f31143a + ", intensity=" + this.f31144b + ", preset=" + this.c + ')';
    }
}
