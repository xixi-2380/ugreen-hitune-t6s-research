package sb;

import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PersonalizationVisualization f37695a;

    public a(PersonalizationVisualization personalizationVisualization) {
        this.f37695a = personalizationVisualization;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && h.b(this.f37695a, ((a) obj).f37695a);
    }

    public final int hashCode() {
        return this.f37695a.hashCode();
    }

    public final String toString() {
        return "MT(visualization=" + this.f37695a + ')';
    }
}
