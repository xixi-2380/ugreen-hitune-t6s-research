package p129jc;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import ve.a;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f33592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f33593b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f33594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f33595e;

    public c(Class cls, Map map, Lazy lazy, Lazy lazy2, List list) {
        this.f33592a = cls;
        this.f33593b = map;
        this.c = lazy;
        this.f33594d = lazy2;
        this.f33595e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        boolean zB;
        boolean z10;
        String name = method.getName();
        Class cls = this.f33592a;
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(((Number) this.f33594d.getValue()).intValue());
                }
            } else if (name.equals("toString")) {
                return (String) this.c.getValue();
            }
        }
        boolean zB2 = h.b(name, "equals");
        Map map = this.f33593b;
        boolean z11 = false;
        if (!zB2 || objArr == null || objArr.length != 1) {
            if (map.containsKey(name)) {
                return map.get(name);
            }
            StringBuilder sb2 = new StringBuilder("Method is not supported: ");
            sb2.append(method);
            sb2.append(" (args: ");
            if (objArr == null) {
                objArr = new Object[0];
            }
            sb2.append(p.Q0(objArr));
            sb2.append(')');
            throw new KotlinReflectionInternalError(sb2.toString());
        }
        Object objK0 = p.K0(objArr);
        Annotation annotation = objK0 instanceof Annotation ? (Annotation) objK0 : null;
        if (h.b(annotation != null ? a.C(a.A(annotation)) : null, cls)) {
            List list = this.f33595e;
            if (list != null && list.isEmpty()) {
                z10 = true;
                break;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = true;
                    break;
                }
                Method method2 = (Method) it.next();
                Object obj2 = map.get(method2.getName());
                Object objInvoke = method2.invoke(objK0, null);
                if (obj2 instanceof boolean[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                    zB = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                } else if (obj2 instanceof char[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                    zB = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                } else if (obj2 instanceof byte[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                    zB = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                } else if (obj2 instanceof short[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                    zB = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                } else if (obj2 instanceof int[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                    zB = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                } else if (obj2 instanceof float[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                    zB = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                } else if (obj2 instanceof long[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                    zB = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                } else if (obj2 instanceof double[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                    zB = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                } else if (obj2 instanceof Object[]) {
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                    zB = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                } else {
                    zB = h.b(obj2, objInvoke);
                }
                if (!zB) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }
}
