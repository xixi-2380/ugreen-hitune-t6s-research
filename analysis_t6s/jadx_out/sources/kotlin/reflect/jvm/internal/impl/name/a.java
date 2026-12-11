package kotlin.reflect.jvm.internal.impl.name;

import com.jieli.jl_rcsp.BuildConfig;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f34439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f34440b;

    static {
        c.j(j.f34460f);
    }

    public a(c packageName, h hVar) {
        kotlin.jvm.internal.h.g(packageName, "packageName");
        this.f34439a = packageName;
        this.f34440b = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f34439a, aVar.f34439a) && this.f34440b.equals(aVar.f34440b);
    }

    public final int hashCode() {
        return this.f34440b.hashCode() + ((this.f34439a.hashCode() + BuildConfig.VERSION_CODE) * 961);
    }

    public final String toString() {
        String str = x.r0('.', this.f34439a.b(), '/') + "/" + this.f34440b;
        kotlin.jvm.internal.h.f(str, "toString(...)");
        return str;
    }
}
