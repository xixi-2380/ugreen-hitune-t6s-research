package Xb;

import java.lang.reflect.Method;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f5768a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        h.d(methods);
        int length = methods.length;
        int i3 = 0;
        while (true) {
            method = null;
            if (i3 >= length) {
                break;
            }
            Method method2 = methods[i3];
            if (h.b(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                h.f(parameterTypes, "getParameterTypes(...)");
                if (h.b(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i3++;
        }
        f5768a = method;
        int length2 = methods.length;
        for (int i10 = 0; i10 < length2 && !h.b(methods[i10].getName(), "getSuppressed"); i10++) {
        }
    }
}
