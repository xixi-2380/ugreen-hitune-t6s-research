package com.baidu.platform.comapi.pano;

import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.quick.qt.analytics.pro.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AsyncHttpClient f19026a = new AsyncHttpClient();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.pano.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface InterfaceC0110a<T> {
        void a(HttpClient.HttpStateError httpStateError);

        void a(T t3);
    }

    public void a(String str, InterfaceC0110a<c> interfaceC0110a) {
        Uri.Builder builder = new Uri.Builder();
        if (HttpClient.isHttpsEnable) {
            builder.scheme("https");
        } else {
            builder.scheme("http");
        }
        builder.encodedAuthority("api.map.baidu.com");
        builder.path("/sdkproxy/lbs_androidsdk/pano/v1/");
        a(builder, "qt", "poi");
        a(builder, "uid", str);
        a(builder, "action", "0");
        String authToken = HttpClient.getAuthToken();
        if (authToken == null) {
            interfaceC0110a.a(new c(PanoStateError.PANO_NO_TOKEN));
            return;
        }
        a(builder, "token", authToken);
        this.f19026a.get(a(builder), new b(this, interfaceC0110a));
    }

    private void a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    private String a(Uri.Builder builder) {
        StringBuilder sbW = o.w(builder.build().toString());
        sbW.append(HttpClient.getPhoneInfo());
        Uri.Builder builderBuildUpon = Uri.parse(sbW.toString()).buildUpon();
        builderBuildUpon.appendQueryParameter(TmpConstant.KEY_SIGN_VALUE, AppMD5.getSignMD5String(builderBuildUpon.build().getEncodedQuery()));
        return builderBuildUpon.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c a(String str) {
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject == null) {
                    return new c(PanoStateError.PANO_NOT_FOUND);
                }
                if (jSONObjectOptJSONObject.optInt(j.ai) == 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
                    if (jSONArrayOptJSONArray == null) {
                        return new c(PanoStateError.PANO_NOT_FOUND);
                    }
                    c cVar = null;
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3).optJSONObject("poiinfo");
                        if (jSONObjectOptJSONObject2 != null) {
                            cVar = new c(PanoStateError.PANO_NO_ERROR);
                            cVar.a(jSONObjectOptJSONObject2.optString("PID"));
                            cVar.a(jSONObjectOptJSONObject2.optInt("hasstreet"));
                        }
                    }
                    return cVar;
                }
                return new c(PanoStateError.PANO_UID_ERROR);
            } catch (JSONException e10) {
                e10.printStackTrace();
                return new c(PanoStateError.PANO_NOT_FOUND);
            }
        }
        return new c(PanoStateError.PANO_NOT_FOUND);
    }
}
