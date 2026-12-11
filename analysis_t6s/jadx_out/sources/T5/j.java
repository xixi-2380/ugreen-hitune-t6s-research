package T5;

import android.os.Bundle;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import com.baidu.location.LocationClientOption;
import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f4851r = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4853b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4858h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4859i;
    public final String j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4860l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4861m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4862n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4863o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f4864p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SSLSocketFactory f4865q;

    public j(Bundle bundle) {
        long jFloatValue;
        SSLSocketFactory socketFactory = null;
        try {
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
            sSLContext.init(null, null, null);
            socketFactory = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e10) {
            if (com.th3rdwave.safeareacontext.g.T(4)) {
                Log.i("MixpanelAPI.Conf", "System has no SSL support. Built-in events editor will not be available", e10);
            }
        }
        this.f4865q = socketFactory;
        boolean z10 = bundle.getBoolean("com.mixpanel.android.MPConfig.EnableDebugLogging", false);
        f4851r = z10;
        if (z10) {
            com.th3rdwave.safeareacontext.g.f26801h = 2;
        }
        if (bundle.containsKey("com.mixpanel.android.MPConfig.DebugFlushInterval")) {
            com.th3rdwave.safeareacontext.g.d0("MixpanelAPI.Conf", "We do not support com.mixpanel.android.MPConfig.DebugFlushInterval anymore. There will only be one flush interval. Please, update your AndroidManifest.xml.");
        }
        this.f4852a = bundle.getInt("com.mixpanel.android.MPConfig.BulkUploadLimit", 40);
        this.f4853b = bundle.getInt("com.mixpanel.android.MPConfig.FlushInterval", AlcsConstUtils.HEARTBEAT_DEFAULT_TIME);
        this.f4860l = bundle.getInt("com.mixpanel.android.MPConfig.FlushBatchSize", 50);
        this.c = bundle.getBoolean("com.mixpanel.android.MPConfig.FlushOnBackground", true);
        this.f4855e = bundle.getInt("com.mixpanel.android.MPConfig.MinimumDatabaseLimit", 20971520);
        this.f4856f = bundle.getInt("com.mixpanel.android.MPConfig.MaximumDatabaseLimit", Integer.MAX_VALUE);
        bundle.getString("com.mixpanel.android.MPConfig.ResourcePackageName");
        this.f4857g = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableAppOpenEvent", true);
        this.f4858h = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableExceptionHandler", false);
        this.f4861m = bundle.getInt("com.mixpanel.android.MPConfig.MinimumSessionDuration", LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
        this.f4862n = bundle.getInt("com.mixpanel.android.MPConfig.SessionTimeoutDuration", Integer.MAX_VALUE);
        this.f4863o = bundle.getBoolean("com.mixpanel.android.MPConfig.UseIpAddressForGeolocation", true);
        this.f4864p = bundle.getBoolean("com.mixpanel.android.MPConfig.RemoveLegacyResidualFiles", false);
        Object obj = bundle.get("com.mixpanel.android.MPConfig.DataExpiration");
        if (obj != null) {
            try {
                if (obj instanceof Integer) {
                    jFloatValue = ((Integer) obj).intValue();
                } else {
                    if (!(obj instanceof Float)) {
                        throw new NumberFormatException(obj.toString() + " is not a number.");
                    }
                    jFloatValue = (long) ((Float) obj).floatValue();
                }
            } catch (Exception e11) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Conf", "Error parsing com.mixpanel.android.MPConfig.DataExpiration meta-data value", e11);
                jFloatValue = 432000000;
            }
        } else {
            jFloatValue = 432000000;
        }
        this.f4854d = jFloatValue;
        boolean zContainsKey = bundle.containsKey("com.mixpanel.android.MPConfig.UseIpAddressForGeolocation");
        String string = bundle.getString("com.mixpanel.android.MPConfig.EventsEndpoint");
        if (string != null) {
            this.f4859i = zContainsKey ? a(string, this.f4863o) : string;
        } else {
            this.f4859i = a("https://api.mixpanel.com/track/", this.f4863o);
        }
        String string2 = bundle.getString("com.mixpanel.android.MPConfig.PeopleEndpoint");
        if (string2 != null) {
            this.j = zContainsKey ? a(string2, this.f4863o) : string2;
        } else {
            this.j = a("https://api.mixpanel.com/engage/", this.f4863o);
        }
        String string3 = bundle.getString("com.mixpanel.android.MPConfig.GroupsEndpoint");
        if (string3 != null) {
            this.k = zContainsKey ? a(string3, this.f4863o) : string3;
        } else {
            this.k = a("https://api.mixpanel.com/groups/", this.f4863o);
        }
        com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Conf", toString());
    }

    public static String a(String str, boolean z10) {
        if (!str.contains("?ip=")) {
            StringBuilder sbR = D0.c.r(str, "?ip=");
            sbR.append(z10 ? "1" : "0");
            return sbR.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str.substring(0, str.indexOf("?ip=")));
        sb2.append("?ip=");
        sb2.append(z10 ? "1" : "0");
        return sb2.toString();
    }

    public final synchronized SSLSocketFactory b() {
        return this.f4865q;
    }

    public final String toString() {
        return "Mixpanel (7.5.2) configured with:\n    TrackAutomaticEvents: true\n    BulkUploadLimit " + this.f4852a + "\n    FlushInterval " + this.f4853b + "\n    FlushInterval " + this.f4860l + "\n    DataExpiration " + this.f4854d + "\n    MinimumDatabaseLimit " + this.f4855e + "\n    MaximumDatabaseLimit " + this.f4856f + "\n    DisableAppOpenEvent " + this.f4857g + "\n    EnableDebugLogging " + f4851r + "\n    EventsEndpoint " + this.f4859i + "\n    PeopleEndpoint " + this.j + "\n    MinimumSessionDuration: " + this.f4861m + "\n    SessionTimeoutDuration: " + this.f4862n + "\n    DisableExceptionHandler: " + this.f4858h + "\n    FlushOnBackground: " + this.c;
    }
}
