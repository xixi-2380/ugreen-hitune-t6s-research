package kotlin.reflect.jvm.internal.impl.name;

import kotlin.text.q;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f34441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f34442b;
    public final boolean c;

    public b(c packageFqName, c cVar, boolean z10) {
        kotlin.jvm.internal.h.g(packageFqName, "packageFqName");
        this.f34441a = packageFqName;
        this.f34442b = cVar;
        this.c = z10;
        cVar.d();
    }

    public static final String c(c cVar) {
        String strB = cVar.b();
        return q.A0(strB, '/') ? D0.c.h('`', "`", strB) : strB;
    }

    public final c a() {
        c cVar = this.f34441a;
        boolean zD = cVar.d();
        c cVar2 = this.f34442b;
        if (zD) {
            return cVar2;
        }
        return new c(cVar.b() + '.' + cVar2.b());
    }

    public final String b() {
        c cVar = this.f34441a;
        boolean zD = cVar.d();
        c cVar2 = this.f34442b;
        if (zD) {
            return c(cVar2);
        }
        String str = x.r0('.', cVar.b(), '/') + "/" + c(cVar2);
        kotlin.jvm.internal.h.f(str, "toString(...)");
        return str;
    }

    public final b d(h name) {
        kotlin.jvm.internal.h.g(name, "name");
        return new b(this.f34441a, this.f34442b.c(name), this.c);
    }

    public final b e() {
        c cVarE = this.f34442b.e();
        if (cVarE.d()) {
            return null;
        }
        return new b(this.f34441a, cVarE, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.h.b(this.f34441a, bVar.f34441a) && kotlin.jvm.internal.h.b(this.f34442b, bVar.f34442b) && this.c == bVar.c;
    }

    public final h f() {
        h hVarF = this.f34442b.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        return hVarF;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.f34442b.hashCode() + (this.f34441a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        if (!this.f34441a.d()) {
            return b();
        }
        return "/" + b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(c packageFqName, h topLevelName) {
        this(packageFqName, c.j(topLevelName), false);
        kotlin.jvm.internal.h.g(packageFqName, "packageFqName");
        kotlin.jvm.internal.h.g(topLevelName, "topLevelName");
    }
}
