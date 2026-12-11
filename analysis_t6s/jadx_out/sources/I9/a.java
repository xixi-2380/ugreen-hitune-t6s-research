package I9;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f2762a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Toast f2763b;

    public static void a(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (!h.b(Looper.myLooper(), Looper.getMainLooper())) {
            f2762a.post(new A0.a(11, context, str));
            return;
        }
        Toast toast = f2763b;
        if (toast != null) {
            toast.cancel();
        }
        f2763b = null;
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), str, 0);
        f2763b = toastMakeText;
        if (toastMakeText != null) {
            toastMakeText.show();
        }
    }
}
