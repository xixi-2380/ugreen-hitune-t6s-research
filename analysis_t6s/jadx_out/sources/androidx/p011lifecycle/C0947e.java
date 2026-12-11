package androidx.p011lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0947e {
    public static final C0947e c = new C0947e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f13198a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13199b = new HashMap();

    public static void b(HashMap map, C0946d c0946d, Lifecycle$Event lifecycle$Event, Class cls) {
        Lifecycle$Event lifecycle$Event2 = (Lifecycle$Event) map.get(c0946d);
        if (lifecycle$Event2 == null || lifecycle$Event == lifecycle$Event2) {
            if (lifecycle$Event2 == null) {
                map.put(c0946d, lifecycle$Event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0946d.f13196b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + lifecycle$Event2 + ", new value " + lifecycle$Event);
    }

    public final C0945c a(Class cls, Method[] methodArr) {
        int i3;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f13198a;
        if (superclass != null) {
            C0945c c0945cA = (C0945c) map2.get(superclass);
            if (c0945cA == null) {
                c0945cA = a(superclass, null);
            }
            map.putAll(c0945cA.f13192b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0945c c0945cA2 = (C0945c) map2.get(cls2);
            if (c0945cA2 == null) {
                c0945cA2 = a(cls2, null);
            }
            for (Map.Entry entry : c0945cA2.f13192b.entrySet()) {
                b(map, (C0946d) entry.getKey(), (Lifecycle$Event) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e10) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
            }
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            P p3 = (P) method.getAnnotation(P.class);
            if (p3 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i3 = 0;
                } else {
                    if (!C.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i3 = 1;
                }
                Lifecycle$Event lifecycle$EventValue = p3.value();
                if (parameterTypes.length > 1) {
                    if (!Lifecycle$Event.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (lifecycle$EventValue != Lifecycle$Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i3 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C0946d(method, i3), lifecycle$EventValue, cls);
                z10 = true;
            }
        }
        C0945c c0945c = new C0945c(map);
        map2.put(cls, c0945c);
        this.f13199b.put(cls, Boolean.valueOf(z10));
        return c0945c;
    }
}
