package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends n implements yc.b, yc.c {
    @Override // yc.b
    public final e a(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        Member memberB = b();
        kotlin.jvm.internal.h.e(memberB, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberB).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return p195p6.a.p(declaredAnnotations, fqName);
        }
        return null;
    }

    public abstract Member b();

    public final kotlin.reflect.jvm.internal.impl.name.h c() {
        String name = b().getName();
        return name != null ? kotlin.reflect.jvm.internal.impl.name.h.e(name) : kotlin.reflect.jvm.internal.impl.name.j.f34456a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0121  */
    public final ArrayList d(Type[] typeArr, Annotation[][] annotationArr, boolean z10) throws IllegalAccessException, InvocationTargetException {
        Method method;
        ArrayList arrayList;
        w iVar;
        w uVar;
        String str;
        boolean z11;
        a aVar;
        ArrayList arrayList2 = new ArrayList(typeArr.length);
        b bVar = b.f34095a;
        Member member = b();
        kotlin.jvm.internal.h.g(member, "member");
        a aVar2 = b.f34096b;
        if (aVar2 == null) {
            synchronized (bVar) {
                aVar2 = b.f34096b;
                if (aVar2 == null) {
                    Class<?> cls = member.getClass();
                    try {
                        aVar = new a(cls.getMethod("getParameters", null), d.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
                    } catch (NoSuchMethodException unused) {
                        aVar = new a(null, null);
                    }
                    b.f34096b = aVar;
                    aVar2 = aVar;
                }
            }
        }
        Method method2 = aVar2.f34093a;
        if (method2 == null || (method = aVar2.f34094b) == null) {
            arrayList = null;
        } else {
            Object objInvoke = method2.invoke(member, null);
            kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) objInvoke;
            arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                Object objInvoke2 = method.invoke(obj, null);
                kotlin.jvm.internal.h.e(objInvoke2, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) objInvoke2);
            }
        }
        int size = arrayList != null ? arrayList.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            Type type = typeArr[i3];
            kotlin.jvm.internal.h.g(type, "type");
            boolean z12 = type instanceof Class;
            if (z12) {
                Class cls2 = (Class) type;
                if (cls2.isPrimitive()) {
                    uVar = new u(cls2);
                } else {
                    if (!(type instanceof GenericArrayType) || (z12 && ((Class) type).isArray())) {
                        iVar = new i(type);
                    } else {
                        iVar = type instanceof WildcardType ? new z((WildcardType) type) : new l(type);
                    }
                    uVar = iVar;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    iVar = new i(type);
                } else {
                    iVar = new i(type);
                }
                uVar = iVar;
            }
            if (arrayList != null) {
                str = (String) kotlin.collections.s.F0(i3 + size, arrayList);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i3 + '+' + size + " (name=" + c() + " type=" + uVar + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            if (z10) {
                z11 = true;
                if (i3 != typeArr.length - 1) {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            arrayList2.add(new y(uVar, annotationArr[i3], str, z11));
        }
        return arrayList2;
    }

    public final g0 e() {
        int modifiers = b().getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return d0.c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return a0.c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? p214qc.c.c : p214qc.b.c;
        }
        return p214qc.a.c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof r) && kotlin.jvm.internal.h.b(b(), ((r) obj).b());
    }

    @Override // yc.b
    public final Collection getAnnotations() {
        Member memberB = b();
        kotlin.jvm.internal.h.e(memberB, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberB).getDeclaredAnnotations();
        return declaredAnnotations != null ? p195p6.a.s(declaredAnnotations) : EmptyList.INSTANCE;
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
