package kotlin.reflect.jvm.internal.impl.load.java;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.h f34138b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34140e;

    public B(String classInternalName, kotlin.reflect.jvm.internal.impl.name.h hVar, String str, String str2) {
        kotlin.jvm.internal.h.g(classInternalName, "classInternalName");
        this.f34137a = classInternalName;
        this.f34138b = hVar;
        this.c = str;
        this.f34139d = str2;
        String jvmDescriptor = hVar + '(' + str + ')' + str2;
        kotlin.jvm.internal.h.g(jvmDescriptor, "jvmDescriptor");
        this.f34140e = classInternalName + '.' + jvmDescriptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return kotlin.jvm.internal.h.b(this.f34137a, b10.f34137a) && kotlin.jvm.internal.h.b(this.f34138b, b10.f34138b) && kotlin.jvm.internal.h.b(this.c, b10.c) && kotlin.jvm.internal.h.b(this.f34139d, b10.f34139d);
    }

    public final int hashCode() {
        return this.f34139d.hashCode() + androidx.compose.foundation.text.o.d((this.f34138b.hashCode() + (this.f34137a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NameAndSignature(classInternalName=");
        sb2.append(this.f34137a);
        sb2.append(", name=");
        sb2.append(this.f34138b);
        sb2.append(", parameters=");
        sb2.append(this.c);
        sb2.append(", returnType=");
        return androidx.compose.foundation.text.o.t(sb2, this.f34139d, ')');
    }
}
