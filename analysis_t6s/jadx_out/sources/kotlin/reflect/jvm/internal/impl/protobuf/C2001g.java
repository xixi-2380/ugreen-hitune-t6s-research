package kotlin.reflect.jvm.internal.impl.protobuf;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2001g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34524b;

    public C2001g(Object obj, int i3) {
        this.f34523a = obj;
        this.f34524b = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2001g)) {
            return false;
        }
        C2001g c2001g = (C2001g) obj;
        return this.f34523a == c2001g.f34523a && this.f34524b == c2001g.f34524b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f34523a) * 65535) + this.f34524b;
    }
}
