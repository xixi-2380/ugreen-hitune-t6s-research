package androidx.p011lifecycle;

import android.app.Application;
import androidx.compose.foundation.text.o;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.reflect.full.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f13209a = t.b0(Application.class, b0.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f13210b = a.H(b0.class);

    public static final Constructor a(List signature, Class cls) {
        h.g(signature, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        h.f(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            h.f(parameterTypes, "constructor.parameterTypes");
            List listQ0 = p.Q0(parameterTypes);
            if (signature.equals(listQ0)) {
                return constructor;
            }
            if (signature.size() == listQ0.size() && listQ0.containsAll(signature)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + signature);
            }
        }
        return null;
    }

    public static final i0 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (i0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(o.k(cls, "Failed to access "), e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(o.n("A ", " cannot be instantiated.", cls), e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(o.k(cls, "An exception happened in constructor of "), e12.getCause());
        }
    }
}
