package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dc.f f34741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProtoBuf$Class f34742b;
    public final Dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M f34743d;

    public g(Dc.f nameResolver, ProtoBuf$Class classProto, Dc.a metadataVersion, M sourceElement) {
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(classProto, "classProto");
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.h.g(sourceElement, "sourceElement");
        this.f34741a = nameResolver;
        this.f34742b = classProto;
        this.c = metadataVersion;
        this.f34743d = sourceElement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.h.b(this.f34741a, gVar.f34741a) && kotlin.jvm.internal.h.b(this.f34742b, gVar.f34742b) && kotlin.jvm.internal.h.b(this.c, gVar.c) && kotlin.jvm.internal.h.b(this.f34743d, gVar.f34743d);
    }

    public final int hashCode() {
        return this.f34743d.hashCode() + ((this.c.hashCode() + ((this.f34742b.hashCode() + (this.f34741a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.f34741a + ", classProto=" + this.f34742b + ", metadataVersion=" + this.c + ", sourceElement=" + this.f34743d + ')';
    }
}
