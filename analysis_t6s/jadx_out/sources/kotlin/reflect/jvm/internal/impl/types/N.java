package kotlin.reflect.jvm.internal.impl.types;

import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class N implements Pc.e {
    public abstract Variance a();

    public abstract AbstractC2037w b();

    public abstract boolean c();

    public abstract N d(kotlin.reflect.jvm.internal.impl.types.checker.g gVar);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n6 = (N) obj;
        return c() == n6.c() && a() == n6.a() && b().equals(n6.b());
    }

    public final int hashCode() {
        int iHashCode = a().hashCode();
        if (U.l(b())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (c() ? 17 : b().hashCode());
    }

    public final String toString() {
        if (c()) {
            return WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD;
        }
        if (a() == Variance.INVARIANT) {
            return b().toString();
        }
        return a() + " " + b();
    }
}
