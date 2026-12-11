package D9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.ugreen.iot.ui.fragment.datamanager.j;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.text.x;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f924a;

    public a(Context context, j jVar) {
        this.f924a = context != null ? context.getApplicationContext() : null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        int i3;
        String strValueOf;
        String str;
        Context context = this.f924a;
        h.g(chain, "chain");
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        String lowerCase = request.url().host().toLowerCase(Locale.ROOT);
        h.f(lowerCase, "toLowerCase(...)");
        if ((!q.z0(lowerCase, "amazonaws.com", false) || (!q.z0(lowerCase, ".s3.", false) && !x.v0(lowerCase, "s3.", false))) && !q.z0(lowerCase, "aliyun", false) && !q.z0(lowerCase, "aliyuncs", false) && !q.z0(lowerCase, "oss-", false)) {
            ConcurrentHashMap concurrentHashMap = com.ugreen.net.a.f29380d;
            if (concurrentHashMap != null) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (h.b(str3, "zh")) {
                        str3 = "zh-Hans";
                    } else if (h.b(str3, "in")) {
                        str3 = "id";
                    }
                    builderNewBuilder.addHeader(str2, str3);
                }
            }
            String MODEL = Build.MODEL;
            h.f(MODEL, "MODEL");
            builderNewBuilder.addHeader("x-ugreen-app-deviceType", MODEL);
            String BRAND = Build.BRAND;
            h.f(BRAND, "BRAND");
            builderNewBuilder.addHeader("x-ugreen-app-deviceBrand", BRAND);
            builderNewBuilder.addHeader("x-ugreen-app-system", AnalyticsConstants.SDK_TYPE);
            builderNewBuilder.addHeader("x-ugreen-app-name", "Ugreen Audio");
            builderNewBuilder.addHeader("x-ugreen-app-serialNo", "com.ugreen.iot.home");
            if (context != null) {
                try {
                    i3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i3 = -1;
                }
                strValueOf = String.valueOf(i3);
                if (strValueOf == null) {
                    strValueOf = "-1";
                }
            } else {
                strValueOf = "-1";
            }
            builderNewBuilder.addHeader("x-ugreen-app-versionCode", strValueOf);
            builderNewBuilder.addHeader("x-ugreen-app-systemVersion", com.ugreen.common.utils.b.b());
            String str4 = "";
            if (context != null) {
                try {
                    str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException unused2) {
                    str = "";
                }
                String str5 = str + "(" + com.ugreen.common.utils.b.a(context) + ")";
                if (str5 != null) {
                    str4 = str5;
                }
            }
            builderNewBuilder.addHeader("x-ugreen-app-version", str4);
        }
        return chain.proceed(builderNewBuilder.method(request.method(), request.body()).build());
    }
}
