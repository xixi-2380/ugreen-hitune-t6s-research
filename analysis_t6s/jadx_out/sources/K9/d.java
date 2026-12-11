package K9;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3089a;

    public d(String presetId) {
        kotlin.jvm.internal.h.g(presetId, "presetId");
        this.f3089a = presetId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.h.b(this.f3089a, ((d) obj).f3089a);
    }

    public final int hashCode() {
        return this.f3089a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("ApplyingPreset(presetId=", this.f3089a, ")");
    }
}
