package p042d1;

import android.content.pm.PackageInfo;
import android.net.Uri;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f29996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f29997b;

    static {
        Uri.parse(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD);
        Uri.parse("");
        f29996a = true;
        f29997b = new WeakHashMap();
    }

    public static PackageInfo a() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }
}
