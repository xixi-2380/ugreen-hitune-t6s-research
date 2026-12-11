package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w implements yc.d {
    @Override // yc.b
    public e a(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Object next;
        kotlin.jvm.internal.h.g(fqName, "fqName");
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.jvm.internal.h.b(d.a(ve.a.C(ve.a.A(((e) next).f34104a))).a(), fqName)) {
                return (e) next;
            }
        }
        next = null;
        return (e) next;
    }

    public abstract Type b();

    public final boolean equals(Object obj) {
        return (obj instanceof w) && kotlin.jvm.internal.h.b(b(), ((w) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
