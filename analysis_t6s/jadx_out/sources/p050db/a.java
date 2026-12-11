package p050db;

import io.mimi.proto.v1.MimiProto;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiProto.Denoiser f30136a;

    public a(MimiProto.Denoiser denoiser) {
        this.f30136a = denoiser;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && h.b(this.f30136a, ((a) obj).f30136a);
    }

    public final int hashCode() {
        return this.f30136a.hashCode();
    }

    public final String toString() {
        return "DenoiserStateProtobufImpl(denoiserState=" + this.f30136a + ')';
    }
}
