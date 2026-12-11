package p024bb;

import io.mimi.proto.v1.MimiProto;
import io.mimi.sdk.core.internal.processing.automatic.c;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiProto.Metadata f13927a;

    public a(MimiProto.Metadata metadata) {
        this.f13927a = metadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && h.b(this.f13927a, ((a) obj).f13927a);
    }

    public final int hashCode() {
        return this.f13927a.hashCode();
    }

    public final String toString() {
        return "MetadataProtobuf(protobufGeneratedMetadata=" + this.f13927a + ')';
    }
}
