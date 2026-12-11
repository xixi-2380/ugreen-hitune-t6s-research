package Ne;

import android.os.Build;
import android.util.Log;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class a extends c {
    public static final Pattern c = Pattern.compile("(\\$\\d+)+$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3851b = t.b0(d.class.getName(), b.class.getName(), c.class.getName(), a.class.getName());

    @Override // Ne.c
    public final String d() {
        String strD = super.d();
        if (strD != null) {
            return strD;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        h.f(stackTrace, "Throwable().stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (!this.f3851b.contains(stackTraceElement.getClassName())) {
                String className = stackTraceElement.getClassName();
                h.f(className, "element.className");
                String strE1 = q.e1('.', className, className);
                Matcher matcher = c.matcher(strE1);
                if (matcher.find()) {
                    strE1 = matcher.replaceAll("");
                    h.f(strE1, "m.replaceAll(\"\")");
                }
                if (strE1.length() <= 23 || Build.VERSION.SDK_INT >= 26) {
                    return strE1;
                }
                String strSubstring = strE1.substring(0, 23);
                h.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @Override // Ne.c
    public final void g(int i3, String str, String message) {
        int iMin;
        h.g(message, "message");
        if (message.length() < 4000) {
            if (i3 == 7) {
                Log.wtf(str, message);
                return;
            } else {
                Log.println(i3, str, message);
                return;
            }
        }
        int length = message.length();
        int i10 = 0;
        while (i10 < length) {
            int iK0 = q.K0(message, '\n', i10, 4);
            if (iK0 == -1) {
                iK0 = length;
            }
            while (true) {
                iMin = Math.min(iK0, i10 + 4000);
                String strSubstring = message.substring(i10, iMin);
                h.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (i3 == 7) {
                    Log.wtf(str, strSubstring);
                } else {
                    Log.println(i3, str, strSubstring);
                }
                if (iMin >= iK0) {
                    break;
                } else {
                    i10 = iMin;
                }
            }
            i10 = iMin + 1;
        }
    }
}
