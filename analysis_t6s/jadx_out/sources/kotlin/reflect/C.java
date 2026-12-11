package kotlin.reflect;

import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.o0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C {
    public static final C c = new C(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KVariance f33907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f33908b;

    public C(KVariance kVariance, o0 o0Var) {
        String str;
        this.f33907a = kVariance;
        this.f33908b = o0Var;
        if ((kVariance == null) == (o0Var == null)) {
            return;
        }
        if (kVariance == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + kVariance + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        return this.f33907a == c10.f33907a && kotlin.jvm.internal.h.b(this.f33908b, c10.f33908b);
    }

    public final int hashCode() {
        KVariance kVariance = this.f33907a;
        int iHashCode = (kVariance == null ? 0 : kVariance.hashCode()) * 31;
        z zVar = this.f33908b;
        return iHashCode + (zVar != null ? zVar.hashCode() : 0);
    }

    public final String toString() {
        KVariance kVariance = this.f33907a;
        int i3 = kVariance == null ? -1 : B.f33906a[kVariance.ordinal()];
        if (i3 == -1) {
            return WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD;
        }
        z zVar = this.f33908b;
        if (i3 == 1) {
            return String.valueOf(zVar);
        }
        if (i3 == 2) {
            return "in " + zVar;
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + zVar;
    }
}
