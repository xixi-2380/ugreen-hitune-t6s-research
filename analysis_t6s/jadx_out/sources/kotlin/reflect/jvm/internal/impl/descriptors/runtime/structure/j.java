package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends n implements yc.b, yc.c, yc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f34110a;

    public j(Class klass) {
        kotlin.jvm.internal.h.g(klass, "klass");
        this.f34110a = klass;
    }

    @Override // yc.b
    public final e a(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.h.g(fqName, "fqName");
        Class cls = this.f34110a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return p195p6.a.p(declaredAnnotations, fqName);
    }

    public final List b() {
        Constructor<?>[] declaredConstructors = this.f34110a.getDeclaredConstructors();
        kotlin.jvm.internal.h.f(declaredConstructors, "getDeclaredConstructors(...)");
        return kotlin.sequences.m.d0(kotlin.sequences.m.a0(kotlin.sequences.m.U(kotlin.collections.p.b0(declaredConstructors), ReflectJavaClass$constructors$1.INSTANCE), ReflectJavaClass$constructors$2.INSTANCE));
    }

    public final List c() {
        Field[] declaredFields = this.f34110a.getDeclaredFields();
        kotlin.jvm.internal.h.f(declaredFields, "getDeclaredFields(...)");
        return kotlin.sequences.m.d0(kotlin.sequences.m.a0(kotlin.sequences.m.U(kotlin.collections.p.b0(declaredFields), ReflectJavaClass$fields$1.INSTANCE), ReflectJavaClass$fields$2.INSTANCE));
    }

    public final kotlin.reflect.jvm.internal.impl.name.c d() {
        return d.a(this.f34110a).a();
    }

    public final List e() {
        Method[] declaredMethods = this.f34110a.getDeclaredMethods();
        kotlin.jvm.internal.h.f(declaredMethods, "getDeclaredMethods(...)");
        return kotlin.sequences.m.d0(kotlin.sequences.m.a0(kotlin.sequences.m.T(kotlin.collections.p.b0(declaredMethods), new Gc.o(this, 3)), ReflectJavaClass$methods$2.INSTANCE));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return kotlin.jvm.internal.h.b(this.f34110a, ((j) obj).f34110a);
        }
        return false;
    }

    public final kotlin.reflect.jvm.internal.impl.name.h f() {
        Class cls = this.f34110a;
        if (!cls.isAnonymousClass()) {
            return kotlin.reflect.jvm.internal.impl.name.h.e(cls.getSimpleName());
        }
        String name = cls.getName();
        return kotlin.reflect.jvm.internal.impl.name.h.e(kotlin.text.q.f1(name, ".", name));
    }

    public final ArrayList g() {
        Class clazz = this.f34110a;
        kotlin.jvm.internal.h.g(clazz, "clazz");
        D1.e eVar = kotlin.reflect.full.a.f33917b;
        Object[] objArr = null;
        if (eVar == null) {
            try {
                eVar = new D1.e(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 25);
            } catch (NoSuchMethodException unused) {
                eVar = new D1.e(objArr, objArr, objArr, objArr, 25);
            }
            kotlin.reflect.full.a.f33917b = eVar;
        }
        Method method = (Method) eVar.f803e;
        objArr = method != null ? (Object[]) method.invoke(clazz, null) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new v(obj));
        }
        return arrayList;
    }

    @Override // yc.b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.f34110a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? EmptyList.INSTANCE : p195p6.a.s(declaredAnnotations);
    }

    @Override // yc.e
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f34110a.getTypeParameters();
        kotlin.jvm.internal.h.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new x(typeVariable));
        }
        return arrayList;
    }

    public final boolean h() throws IllegalAccessException, InvocationTargetException {
        Class clazz = this.f34110a;
        kotlin.jvm.internal.h.g(clazz, "clazz");
        D1.e eVar = kotlin.reflect.full.a.f33917b;
        Boolean bool = null;
        if (eVar == null) {
            try {
                eVar = new D1.e(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 25);
            } catch (NoSuchMethodException unused) {
                eVar = new D1.e(bool, bool, bool, bool, 25);
            }
            kotlin.reflect.full.a.f33917b = eVar;
        }
        Method method = (Method) eVar.f802d;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int hashCode() {
        return this.f34110a.hashCode();
    }

    public final boolean i() throws IllegalAccessException, InvocationTargetException {
        Class clazz = this.f34110a;
        kotlin.jvm.internal.h.g(clazz, "clazz");
        D1.e eVar = kotlin.reflect.full.a.f33917b;
        Boolean bool = null;
        if (eVar == null) {
            try {
                eVar = new D1.e(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 25);
            } catch (NoSuchMethodException unused) {
                eVar = new D1.e(bool, bool, bool, bool, 25);
            }
            kotlin.reflect.full.a.f33917b = eVar;
        }
        Method method = (Method) eVar.f801b;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String toString() {
        return j.class.getName() + ": " + this.f34110a;
    }
}
