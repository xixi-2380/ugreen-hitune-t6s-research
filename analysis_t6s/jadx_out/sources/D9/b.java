package D9;

import android.content.Context;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.m;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f925a;

    public b(Context context) {
        this.f925a = context.getApplicationContext();
    }

    public static String a(Pair... pairArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Pair pair : pairArr) {
            String str = (String) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 != null) {
                jSONObject.put(str, objComponent2);
            }
        }
        String string = jSONObject.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public final void b(Map map) {
        Object objM708constructorimpl;
        try {
            Context appContext = this.f925a;
            h.f(appContext, "appContext");
            R5.a.q(appContext, "api_request_exception", map);
            objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            boolean z10 = l.f27667a;
            AbstractC1141j.z("Report network error track failed: ", thM711exceptionOrNullimpl.getMessage(), "NetworkErrorTrack");
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws Exception {
        String str;
        h.g(chain, "chain");
        Request request = chain.request();
        try {
            Response responseProceed = chain.proceed(request);
            if (responseProceed.code() == 200) {
                return responseProceed;
            }
            Pair pair = new Pair("url", request.url().newBuilder().query(null).build().toString());
            Pair pair2 = new Pair("http_code", Integer.valueOf(responseProceed.code()));
            int iCode = responseProceed.code();
            if (300 <= iCode && iCode < 400) {
                str = "HttpRedirectionException";
            } else if (400 > iCode || iCode >= 500) {
                str = (500 > iCode || iCode >= 600) ? "HttpUnexpectedStatusException" : "HttpServerException";
            } else {
                str = "HttpClientException";
            }
            b(E.O(pair, new Pair("message", a(pair2, new Pair("exception_name", str)))));
            boolean z10 = l.f27667a;
            Log.e("NetworkErrorTrack", "Report network error code failed: " + responseProceed.code());
            return responseProceed;
        } catch (Exception e10) {
            b(E.O(new Pair("url", request.url().newBuilder().query(null).build().toString()), new Pair("message", a(new Pair("exception_name", e10.getClass().getSimpleName())))));
            boolean z11 = l.f27667a;
            Log.e("NetworkErrorTrack", "Report network error failed: ".concat(e10.getClass().getSimpleName()));
            throw e10;
        }
    }
}
