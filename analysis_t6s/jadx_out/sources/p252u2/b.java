package p252u2;

import D0.c;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f37782a = new b();

    public static void b(int i3, String str, String str2) {
        Log.println(i3, "unknown:" + str, str2);
    }

    public static void c(int i3, String str, String str2, Throwable th) {
        String strK = c.k("unknown:", str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append('\n');
        sb2.append(th == null ? "" : Log.getStackTraceString(th));
        Log.println(i3, strK, sb2.toString());
    }

    public final boolean a(int i3) {
        return 5 <= i3;
    }
}
