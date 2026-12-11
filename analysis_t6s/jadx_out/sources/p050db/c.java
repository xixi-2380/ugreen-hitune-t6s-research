package p050db;

import io.mimi.proto.v1.MimiProto;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiProto.OwnVoiceActivityDetector f30138a;

    public c(MimiProto.OwnVoiceActivityDetector ownVoiceActivityDetector) {
        this.f30138a = ownVoiceActivityDetector;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && h.b(this.f30138a, ((c) obj).f30138a);
    }

    public final int hashCode() {
        return this.f30138a.hashCode();
    }

    public final String toString() {
        return "OvadStateProtobufImpl(ovadState=" + this.f30138a + ')';
    }
}
