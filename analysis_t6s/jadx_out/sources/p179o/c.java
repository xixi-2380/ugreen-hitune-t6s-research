package p179o;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.ugreen.unisdk.h6magic.custom.ota.a;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f36203d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f36204e = Executors.newFixedThreadPool(4, new b());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Handler f36205f;

    public static Handler h0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return androidx.core.os.a.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
