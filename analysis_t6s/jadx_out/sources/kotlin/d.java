package kotlin;

import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.lang.reflect.Method;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static void a(Throwable th, Throwable exception) {
        kotlin.jvm.internal.h.g(th, "<this>");
        kotlin.jvm.internal.h.g(exception, "exception");
        if (th != exception) {
            Integer num = Yb.a.f6375a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(exception);
                return;
            }
            Method method = Xb.a.f5768a;
            if (method != null) {
                method.invoke(th, exception);
            }
        }
    }

    public static Lazy b(p051dc.a initializer) {
        kotlin.jvm.internal.h.g(initializer, "initializer");
        DefaultConstructorMarker defaultConstructorMarker = null;
        return new SynchronizedLazyImpl(initializer, defaultConstructorMarker, 2, defaultConstructorMarker);
    }

    public static Lazy c(LazyThreadSafetyMode mode, p051dc.a initializer) {
        kotlin.jvm.internal.h.g(mode, "mode");
        kotlin.jvm.internal.h.g(initializer, "initializer");
        int i3 = c.f33825a[mode.ordinal()];
        int i10 = 2;
        if (i3 == 1) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new SynchronizedLazyImpl(initializer, defaultConstructorMarker, i10, defaultConstructorMarker);
        }
        if (i3 == 2) {
            return new SafePublicationLazyImpl(initializer);
        }
        if (i3 == 3) {
            return new UnsafeLazyImpl(initializer);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static String d(Throwable th) {
        kotlin.jvm.internal.h.g(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public static final Pair e(String str, Serializable serializable) {
        return new Pair(str, serializable);
    }

    public static final double f(long j) {
        return ((j >>> 11) * ((double) 2048)) + (j & 2047);
    }
}
