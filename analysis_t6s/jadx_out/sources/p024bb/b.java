package p024bb;

import io.mimi.proto.v1.MimiProto;
import io.mimi.sdk.core.internal.processing.automatic.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiProto.State f13928a;

    public b(MimiProto.State protobufGeneratedState) {
        h.g(protobufGeneratedState, "protobufGeneratedState");
        this.f13928a = protobufGeneratedState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && h.b(this.f13928a, ((b) obj).f13928a);
    }

    public final int hashCode() {
        return this.f13928a.hashCode();
    }

    public final String toString() {
        return "ProcessorStateProtobuf(protobufGeneratedState=" + this.f13928a + ')';
    }
}
