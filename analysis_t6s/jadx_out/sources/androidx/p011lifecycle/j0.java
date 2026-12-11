package androidx.p011lifecycle;

import C0.f;
import android.app.Application;
import androidx.compose.foundation.text.o;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.h;
import p183o6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends l0 {
    public static j0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f13212d = new a(11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f13213b;

    public j0(Application application) {
        this.f13213b = application;
    }

    @Override // androidx.p011lifecycle.l0, androidx.p011lifecycle.k0
    public final i0 b(Class cls) {
        Application application = this.f13213b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.p011lifecycle.l0, androidx.p011lifecycle.k0
    public final i0 c(Class cls, f fVar) {
        if (this.f13213b != null) {
            return b(cls);
        }
        Application application = (Application) fVar.f522a.get(f13212d);
        if (application != null) {
            return d(cls, application);
        }
        if (AbstractC0943a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return p289y3.a.v(cls);
    }

    public final i0 d(Class cls, Application application) {
        if (!AbstractC0943a.class.isAssignableFrom(cls)) {
            return p289y3.a.v(cls);
        }
        try {
            i0 i0Var = (i0) cls.getConstructor(Application.class).newInstance(application);
            h.f(i0Var, "{\n                try {\n…          }\n            }");
            return i0Var;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(o.k(cls, "Cannot create an instance of "), e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(o.k(cls, "Cannot create an instance of "), e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException(o.k(cls, "Cannot create an instance of "), e12);
        } catch (InvocationTargetException e13) {
            throw new RuntimeException(o.k(cls, "Cannot create an instance of "), e13);
        }
    }
}
