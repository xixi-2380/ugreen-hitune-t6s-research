package p050db;

import io.mimi.proto.v1.MimiProto;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiProto.OutputGain f30137a;

    public b(MimiProto.OutputGain outputGain) {
        this.f30137a = outputGain;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && h.b(this.f30137a, ((b) obj).f30137a);
    }

    public final int hashCode() {
        return this.f30137a.hashCode();
    }

    public final String toString() {
        return "OutputGainStateProtobufImpl(outputGainState=" + this.f30137a + ')';
    }
}
