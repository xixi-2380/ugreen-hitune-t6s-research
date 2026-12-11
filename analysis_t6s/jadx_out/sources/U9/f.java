package U9;

import com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MimiRnFirmwareOperation f5251b;
    public final Map c;

    public f(String str, MimiRnFirmwareOperation operation, Map payload) {
        kotlin.jvm.internal.h.g(operation, "operation");
        kotlin.jvm.internal.h.g(payload, "payload");
        this.f5250a = str;
        this.f5251b = operation;
        this.c = payload;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f5250a, fVar.f5250a) && this.f5251b == fVar.f5251b && kotlin.jvm.internal.h.b(this.c, fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f5251b.hashCode() + (this.f5250a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "MimiRnFirmwareRequest(requestId=" + this.f5250a + ", operation=" + this.f5251b + ", payload=" + this.c + ")";
    }
}
