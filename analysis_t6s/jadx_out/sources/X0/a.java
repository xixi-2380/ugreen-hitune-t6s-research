package X0;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(int i3, String str) {
        Trace.beginAsyncSection(str, i3);
    }

    public static void b(int i3, String str) {
        Trace.endAsyncSection(str, i3);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }

    public static void d(int i3, String str) {
        Trace.setCounter(str, i3);
    }
}
