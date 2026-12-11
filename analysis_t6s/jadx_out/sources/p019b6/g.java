package p019b6;

import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import e6.a;
import e6.b;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p192p2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f13893a = Pattern.compile("\\$\\d+$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f13894b = new ThreadLocal();
    public static a c = new a(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, false, true, new c());

    public static void a(String str, Object... objArr) {
        e(3, null, str, objArr);
    }

    public static void b(Throwable th, String str, Object... objArr) {
        e(6, th, str, objArr);
    }

    public static void c(String str, Object... objArr) {
        e(4, null, str, objArr);
    }

    public static boolean d(int i3) {
        return c.f30243a <= i3;
    }

    public static void e(int i3, Throwable th, String str, Object... objArr) {
        if (i3 < c.f30243a) {
            return;
        }
        if (objArr.length != 0) {
            str = String.format(str, objArr);
        }
        if (str == null || str.length() == 0) {
            if (th == null) {
                return;
            } else {
                str = Log.getStackTraceString(th);
            }
        } else if (th != null) {
            StringBuilder sbR = D0.c.r(str, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sbR.append(Log.getStackTraceString(th));
            str = sbR.toString();
        }
        ThreadLocal threadLocal = f13894b;
        String strK = (String) threadLocal.get();
        if (strK != null) {
            threadLocal.remove();
        } else {
            List listAsList = Arrays.asList(g.class.getName(), b.class.getName(), e6.c.class.getName());
            Throwable th2 = new Throwable();
            StackTraceElement[] stackTrace = th2.getStackTrace();
            int i10 = 0;
            while (i10 < stackTrace.length && listAsList.contains(stackTrace[i10].getClassName())) {
                i10++;
            }
            if (stackTrace.length <= i10) {
                throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?", th2);
            }
            String className = stackTrace[i10].getClassName();
            Matcher matcher = f13893a.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll("");
            }
            String strReplace = className.replace("Impl", "").replace("RxBle", "");
            int iIndexOf = strReplace.indexOf(36);
            strK = D0.c.k("RxBle#", iIndexOf <= 0 ? strReplace.substring(strReplace.lastIndexOf(46) + 1) : strReplace.substring(strReplace.lastIndexOf(46) + 1, iIndexOf));
        }
        if (str.length() < 4000) {
            c cVar = c.f30247f;
            Log.println(i3, strK, str);
            return;
        }
        for (String str2 : str.split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE)) {
            c cVar2 = c.f30247f;
            Log.println(i3, strK, str2);
        }
    }

    public static void f(String str, Object... objArr) {
        e(2, null, str, objArr);
    }

    public static void g(String str, Object... objArr) {
        e(5, null, str, objArr);
    }
}
