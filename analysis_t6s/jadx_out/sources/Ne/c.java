package Ne;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Arrays;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal f3852a = new ThreadLocal();

    public void a(Exception exc, Object... args) {
        h.g(args, "args");
        i(3, exc, "clearSyncDataTimes error", Arrays.copyOf(args, args.length));
    }

    public void b(String str, Object... args) {
        h.g(args, "args");
        i(3, null, str, Arrays.copyOf(args, args.length));
    }

    public void c(Throwable th, String str, Object... args) {
        h.g(args, "args");
        i(6, th, str, Arrays.copyOf(args, args.length));
    }

    public /* synthetic */ String d() {
        ThreadLocal threadLocal = this.f3852a;
        String str = (String) threadLocal.get();
        if (str != null) {
            threadLocal.remove();
        }
        return str;
    }

    public void e(String str, Object... args) {
        h.g(args, "args");
        i(4, null, str, Arrays.copyOf(args, args.length));
    }

    public void f(Throwable th) {
        i(4, th, null, new Object[0]);
    }

    public abstract void g(int i3, String str, String str2);

    public void h(int i3, String str, Object... args) {
        h.g(args, "args");
        i(i3, null, str, Arrays.copyOf(args, args.length));
    }

    public final void i(int i3, Throwable th, String str, Object... objArr) {
        String strD = d();
        if (str != null && str.length() != 0) {
            if (objArr.length != 0) {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
            if (th != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append((Object) str);
                sb2.append('\n');
                StringWriter stringWriter = new StringWriter(256);
                PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
                th.printStackTrace(printWriter);
                printWriter.flush();
                String string = stringWriter.toString();
                h.f(string, "sw.toString()");
                sb2.append(string);
                str = sb2.toString();
            }
        } else {
            if (th == null) {
                return;
            }
            StringWriter stringWriter2 = new StringWriter(256);
            PrintWriter printWriter2 = new PrintWriter((Writer) stringWriter2, false);
            th.printStackTrace(printWriter2);
            printWriter2.flush();
            str = stringWriter2.toString();
            h.f(str, "sw.toString()");
        }
        g(i3, strD, str);
    }

    public void j(String str, Object... args) {
        h.g(args, "args");
        i(2, null, str, Arrays.copyOf(args, args.length));
    }

    public void k(Throwable th, String str, Object... args) {
        h.g(args, "args");
        i(2, th, str, Arrays.copyOf(args, args.length));
    }

    public void l(String str, Object... args) {
        h.g(args, "args");
        i(5, null, str, Arrays.copyOf(args, args.length));
    }

    public void m(Throwable th) {
        i(5, th, null, new Object[0]);
    }

    public void n(Throwable th, String str, Object... args) {
        h.g(args, "args");
        i(5, th, str, Arrays.copyOf(args, args.length));
    }
}
