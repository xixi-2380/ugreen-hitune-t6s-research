package Ee;

import android.content.Context;
import com.google.gson.Gson;
import com.startburst.sdk.resp.AuthInfoRes;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static h f1460q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p013b.b f1462b;
    public Ba.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ba.b f1463d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public OkHttpClient f1467h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f1469l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AuthInfoRes f1473p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1464e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1465f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1466g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WebSocket f1468i = null;
    public final Gson j = new Gson();
    public boolean k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1470m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1471n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f1472o = new Object();

    public final void a(String str) {
        synchronized (this.f1472o) {
            try {
                if (this.f1468i == null) {
                    J.c.c(this.f1461a, new A3.a(this, str, 8));
                } else {
                    p169n2.a.b("AsrWsRequestLeft", "ws--" + this.k);
                    if (this.k && !this.f1470m) {
                        p169n2.a.b("AsrWsRequestLeft", "send state--" + this.f1468i.send(str));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
