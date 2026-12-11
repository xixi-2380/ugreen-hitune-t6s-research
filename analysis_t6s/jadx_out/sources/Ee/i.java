package Ee;

import android.content.Context;
import com.google.gson.Gson;
import com.startburst.sdk.resp.AuthInfoRes;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static i f1474q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p013b.c f1476b;
    public Ba.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ba.b f1477d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public OkHttpClient f1481h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f1483l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AuthInfoRes f1487p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1478e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1479f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1480g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WebSocket f1482i = null;
    public final Gson j = new Gson();
    public boolean k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1484m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1485n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f1486o = new Object();

    public final void a(String str) {
        synchronized (this.f1486o) {
            try {
                if (this.f1482i == null) {
                    J.c.c(this.f1475a, new A3.a(this, str, 9));
                } else {
                    p169n2.a.b("AsrWsRequestRight", "ws--" + this.k);
                    if (this.k && !this.f1484m) {
                        p169n2.a.b("AsrWsRequestRight", "send state--" + this.f1482i.send(str));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
