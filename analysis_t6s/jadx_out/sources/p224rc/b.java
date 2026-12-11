package p224rc;

import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f37533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ac.b f37534b;

    public b(Class cls, Ac.b bVar) {
        this.f37533a = cls;
        this.f37534b = bVar;
    }

    public final String a() {
        return x.r0('.', this.f37533a.getName(), '/').concat(".class");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return h.b(this.f37533a, ((b) obj).f37533a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f37533a.hashCode();
    }

    public final String toString() {
        return b.class.getName() + ": " + this.f37533a;
    }
}
