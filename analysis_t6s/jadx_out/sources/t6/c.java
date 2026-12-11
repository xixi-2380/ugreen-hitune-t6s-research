package t6;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p220r6.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static c f37741q;

    public static synchronized void o(Context context) {
        if (f37741q == null) {
            synchronized (c.class) {
                try {
                    if (f37741q == null) {
                        f37741q = new c(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
