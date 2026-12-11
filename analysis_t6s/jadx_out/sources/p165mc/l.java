package p165mc;

import D0.c;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f35957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35958b;

    public l(k kVar, int i3) {
        this.f35957a = kVar;
        this.f35958b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return h.b(this.f35957a, lVar.f35957a) && this.f35958b == lVar.f35958b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35958b) + (this.f35957a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KindWithArity(kind=");
        sb2.append(this.f35957a);
        sb2.append(", arity=");
        return c.m(sb2, this.f35958b, ')');
    }
}
