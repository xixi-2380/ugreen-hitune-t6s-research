package p035cb;

import io.mimi.proto.v1.MimiProto;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiProto.PersonalizationMetadata f14191a;

    public a(MimiProto.PersonalizationMetadata personalizationMetadata) {
        h.g(personalizationMetadata, "personalizationMetadata");
        this.f14191a = personalizationMetadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && h.b(this.f14191a, ((a) obj).f14191a);
    }

    public final int hashCode() {
        return this.f14191a.hashCode();
    }

    public final String toString() {
        return "PersonalizationMetadataProtobufImpl(personalizationMetadata=" + this.f14191a + ')';
    }
}
