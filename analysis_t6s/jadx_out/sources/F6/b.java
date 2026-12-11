package F6;

import D0.c;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.facebook.imagepipeline.cache.m;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f1716a = "Realtek";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f1717b = false;
    public static int c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f1718d = new m(2);

    public static void a(int i3, String str, Object obj, boolean z10) {
        String[] strArr;
        String strM;
        if (z10 && obj != null) {
            Object[] objArr = {obj};
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace == null || stackTrace.length < 6) {
                strArr = null;
            } else {
                String className = stackTrace[5].getClassName();
                String[] strArrSplit = className.split("\\.");
                if (strArrSplit.length > 0) {
                    className = d1.p(strArrSplit[strArrSplit.length - 1], ".java", new StringBuilder());
                }
                if (className.contains("$")) {
                    className = d1.p(className.split("\\$")[0], ".java", new StringBuilder());
                }
                String methodName = stackTrace[5].getMethodName();
                int lineNumber = stackTrace[5].getLineNumber();
                if (lineNumber < 0) {
                    lineNumber = 0;
                }
                String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
                String str3 = TextUtils.isEmpty(str) ? f1716a : str;
                String string = objArr[0].toString();
                Locale locale = Locale.US;
                strArr = new String[]{str3, string, d1.p(str2, " ]", c.q("[ (", lineNumber, className, ":", ")#"))};
            }
            if (strArr == null || strArr.length < 3) {
                strM = (String) obj;
            } else {
                str = strArr[0];
                strM = o.m(strArr[2], strArr[1]);
            }
            c(i3, str, strM);
        }
    }

    public static void b(int i3, String str, String str2) {
        int iMax = Math.max(i3, c);
        if ((iMax & 6) == 6) {
            f1718d.log(6, str, str2);
            return;
        }
        if ((iMax & 5) == 5) {
            f1718d.log(5, str, str2);
            return;
        }
        if ((iMax & 4) == 4) {
            f1718d.log(4, str, str2);
            return;
        }
        if ((iMax & 3) == 3) {
            f1718d.log(3, str, str2);
        } else if ((iMax & 2) == 2) {
            f1718d.log(2, str, str2);
        } else if ((iMax & 1) == 1) {
            f1718d.log(1, str, str2);
        }
    }

    public static void c(int i3, String str, String str2) {
        if (str2.length() <= 1024) {
            b(i3, str, str2);
            return;
        }
        b(i3, str, str2.substring(0, 1024));
        if (str2.length() - 1024 > 1024) {
            c(i3, str, str2.substring(1024));
        } else {
            b(i3, str, str2.substring(1024));
        }
    }

    public static void d(String str) {
        a(2, f1716a, str, f1717b);
    }

    public static void e(String str, boolean z10) {
        a(2, f1716a, str, z10);
    }

    public static void f(String str) {
        a(5, f1716a, str, f1717b);
    }

    public static void g(String str, boolean z10) {
        a(5, f1716a, str, z10);
    }

    public static void h(String str) {
        a(3, f1716a, str, f1717b);
    }

    public static void i(String str) {
        a(1, f1716a, str, f1717b);
    }

    public static void j(String str, boolean z10) {
        a(1, f1716a, str, z10);
    }

    public static void k(String str) {
        a(4, f1716a, str, f1717b);
    }

    public static void l(String str, boolean z10) {
        a(4, f1716a, str, z10);
    }
}
