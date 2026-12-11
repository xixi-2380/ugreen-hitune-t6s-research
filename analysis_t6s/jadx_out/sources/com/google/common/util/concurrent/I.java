package com.google.common.util.concurrent;

import com.bumptech.glide.load.resource.bitmap.C1041c;
import com.google.common.collect.AbstractC1253n3;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC1253n3 f22074a = AbstractC1253n3.natural().onResultOf(new C1041c(12)).compound(AbstractC1253n3.natural().onResultOf(new C1041c(13))).reverse().onResultOf(new C1041c(14));

    public static void a(Class cls, Exception exc) {
        Object objNewInstance;
        for (Constructor constructor : f22074a.sortedCopy(Arrays.asList(cls.getConstructors()))) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Object[] objArr = new Object[parameterTypes.length];
            int i3 = 0;
            while (true) {
                objNewInstance = null;
                if (i3 < parameterTypes.length) {
                    Class<?> cls2 = parameterTypes[i3];
                    if (cls2.equals(String.class)) {
                        objArr[i3] = exc.toString();
                    } else if (!cls2.equals(Throwable.class)) {
                        break;
                    } else {
                        objArr[i3] = exc;
                    }
                    i3++;
                } else {
                    try {
                        objNewInstance = constructor.newInstance(objArr);
                        break;
                    } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            Exception exc2 = (Exception) objNewInstance;
            if (exc2 != null) {
                if (exc2.getCause() == null) {
                    exc2.initCause(exc);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException(androidx.compose.foundation.text.o.n("No appropriate constructor for exception of type ", " in response to chained exception", cls), exc);
    }
}
