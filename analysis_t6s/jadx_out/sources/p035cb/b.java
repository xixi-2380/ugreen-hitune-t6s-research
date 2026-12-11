package p035cb;

import io.mimi.proto.v1.MimiProto;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiProto.Personalization f14192a;

    public b(MimiProto.Personalization personalization) {
        this.f14192a = personalization;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && h.b(this.f14192a, ((b) obj).f14192a);
    }

    public final int hashCode() {
        return this.f14192a.hashCode();
    }

    public final String toString() {
        return "PersonalizationStateProtobufImpl(personalizationState=" + this.f14192a + ')';
    }
}
