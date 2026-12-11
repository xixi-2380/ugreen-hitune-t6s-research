package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34122a;

    public v(Object recordComponent) {
        kotlin.jvm.internal.h.g(recordComponent, "recordComponent");
        this.f34122a = recordComponent;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r
    public final Member b() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f34122a;
        kotlin.jvm.internal.h.g(recordComponent, "recordComponent");
        a aVar = p095h3.d.f30786d;
        Method method = null;
        if (aVar == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                aVar = new a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                aVar = new a(null, null);
            }
            p095h3.d.f30786d = aVar;
        }
        Method method2 = aVar.f34094b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, null);
            kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public final yc.d f() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f34122a;
        kotlin.jvm.internal.h.g(recordComponent, "recordComponent");
        a aVar = p095h3.d.f30786d;
        Class cls = null;
        if (aVar == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                aVar = new a(cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                aVar = new a(null, null);
            }
            p095h3.d.f30786d = aVar;
        }
        Method method = aVar.f34093a;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, null);
            kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new l(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
