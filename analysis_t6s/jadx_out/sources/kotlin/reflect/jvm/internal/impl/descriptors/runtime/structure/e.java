package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Annotation f34104a;

    public e(Annotation annotation) {
        kotlin.jvm.internal.h.g(annotation, "annotation");
        this.f34104a = annotation;
    }

    public final ArrayList b() throws IllegalAccessException, InvocationTargetException {
        f kVar;
        Annotation annotation = this.f34104a;
        Method[] declaredMethods = ve.a.C(ve.a.A(annotation)).getDeclaredMethods();
        kotlin.jvm.internal.h.f(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, null);
            kotlin.jvm.internal.h.f(objInvoke, "invoke(...)");
            kotlin.reflect.jvm.internal.impl.name.h hVarE = kotlin.reflect.jvm.internal.impl.name.h.e(method.getName());
            Class<?> cls = objInvoke.getClass();
            List list = d.f34101a;
            if (Enum.class.isAssignableFrom(cls)) {
                kVar = new o(hVarE, (Enum) objInvoke);
            } else if (objInvoke instanceof Annotation) {
                kVar = new g(hVarE, (Annotation) objInvoke);
            } else if (objInvoke instanceof Object[]) {
                kVar = new h(hVarE, (Object[]) objInvoke);
            } else {
                kVar = objInvoke instanceof Class ? new k(hVarE, (Class) objInvoke) : new q(hVarE, objInvoke);
            }
            arrayList.add(kVar);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f34104a == ((e) obj).f34104a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f34104a);
    }

    public final String toString() {
        return e.class.getName() + ": " + this.f34104a;
    }
}
