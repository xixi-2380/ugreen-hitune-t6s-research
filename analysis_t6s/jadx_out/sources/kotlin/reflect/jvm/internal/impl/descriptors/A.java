package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f34050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f34051b;

    public A(kotlin.reflect.jvm.internal.impl.name.b classId, List typeParametersCount) {
        kotlin.jvm.internal.h.g(classId, "classId");
        kotlin.jvm.internal.h.g(typeParametersCount, "typeParametersCount");
        this.f34050a = classId;
        this.f34051b = typeParametersCount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return kotlin.jvm.internal.h.b(this.f34050a, a2.f34050a) && kotlin.jvm.internal.h.b(this.f34051b, a2.f34051b);
    }

    public final int hashCode() {
        return this.f34051b.hashCode() + (this.f34050a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassRequest(classId=");
        sb2.append(this.f34050a);
        sb2.append(", typeParametersCount=");
        return D0.c.o(sb2, this.f34051b, ')');
    }
}
