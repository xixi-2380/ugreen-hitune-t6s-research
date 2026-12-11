package p159m6;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.facebook.react.bridge.ReactApplicationContext;
import com.reactnativecommunity.netinfo.NetInfoModule;
import p107i.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f35872b;
    public final NetInfoModule c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f35874e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f35871a = new a(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f35873d = new G(this, 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35875f = false;

    public b(ReactApplicationContext reactApplicationContext, NetInfoModule netInfoModule) {
        this.f35872b = reactApplicationContext;
        this.c = netInfoModule;
    }

    public static boolean a() {
        if (!Build.MANUFACTURER.equals("Amazon")) {
            return false;
        }
        String str = Build.MODEL;
        return str.startsWith("AF") || str.startsWith("KF");
    }
}
