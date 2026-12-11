package kotlin.reflect.jvm.internal.impl.resolve.constants;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f34627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34628b;

    public f(kotlin.reflect.jvm.internal.impl.name.b bVar, int i3) {
        this.f34627a = bVar;
        this.f34628b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f34627a, fVar.f34627a) && this.f34628b == fVar.f34628b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f34628b) + (this.f34627a.hashCode() * 31);
    }

    public final String toString() {
        int i3;
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (true) {
            i3 = this.f34628b;
            if (i10 >= i3) {
                break;
            }
            sb2.append("kotlin/Array<");
            i10++;
        }
        sb2.append(this.f34627a);
        for (int i11 = 0; i11 < i3; i11++) {
            sb2.append(">");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }
}
