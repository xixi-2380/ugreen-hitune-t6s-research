package p050db;

import io.mimi.proto.v1.MimiProto;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiProto.VoiceClarityFeature f30139a;

    public d(MimiProto.VoiceClarityFeature voiceClarityFeature) {
        this.f30139a = voiceClarityFeature;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && h.b(this.f30139a, ((d) obj).f30139a);
    }

    public final int hashCode() {
        return this.f30139a.hashCode();
    }

    public final String toString() {
        return "VoiceClarityFeatureStateProtobufImpl(voiceClarityFeature=" + this.f30139a + ')';
    }
}
