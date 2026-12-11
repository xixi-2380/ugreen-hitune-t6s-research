package Ee;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.az;
import com.startburst.sdk.core.network.NetworkConstants;
import com.startburst.sdk.resp.AuthInfoRes;
import io.netty.handler.codec.http.HttpHeaders;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.internal.sse.RealEventSource;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements IAuthInfoGetCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f1456b;

    public e(p pVar, String str) {
        this.f1456b = pVar;
        this.f1455a = str;
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public final void onAuthInfoLoad(AuthInfoRes authInfoRes) {
        p pVar = this.f1456b;
        p169n2.a.b("HttpRequestManager", "getFileAsr--targetUrl ==> https://ainf.tis.cn-beijing.volces.com/tis/ai/device/llm/stream");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("text", this.f1455a);
            jSONObject.put("scene", "translate");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(az.f24034N, pVar.f1540e.getLanguage());
            jSONObject2.put("targetLanguage", pVar.f1541f.getLanguage());
            jSONObject.put("translateParam", jSONObject2);
            String string = jSONObject.toString();
            p169n2.a.b("HttpRequestManager", "requestbody--" + string);
            RequestBody requestBodyCreate = RequestBody.create(p.j, string);
            Request.Builder builderUrl = new Request.Builder().url(NetworkConstants.LLM_STREAM_URL);
            builderUrl.addHeader("appId", authInfoRes.getAppId()).addHeader("token", authInfoRes.getToken()).addHeader("productKey", authInfoRes.getProductKey()).addHeader("deviceName", authInfoRes.getDeviceName()).addHeader("timestamp", Oe.a.f3941h).addHeader(TmpConstant.KEY_SIGN_VALUE, authInfoRes.getBusinessSign()).addHeader("Content-Type", HttpHeaders.Values.APPLICATION_JSON).addHeader(TmpConstant.KEY_SIGN_METHOD, "hmacsha256");
            if (com.bumptech.glide.c.f19260a != null) {
                p169n2.a.b("HttpRequestManager", "addHeader ==> " + new Gson().toJson(com.bumptech.glide.c.f19260a));
                for (String str : com.bumptech.glide.c.f19260a.keySet()) {
                    String str2 = (String) com.bumptech.glide.c.f19260a.get(str);
                    builderUrl.addHeader(str, str2);
                    p169n2.a.b("HttpRequestManager", "addHeader ==> " + str + "==>" + str2);
                }
            }
            builderUrl.post(requestBodyCreate);
            Request requestBuild = builderUrl.build();
            RealEventSource realEventSource = pVar.f1542g;
            if (realEventSource != null) {
                realEventSource.cancel();
                pVar.f1542g = null;
            }
            RealEventSource realEventSource2 = new RealEventSource(requestBuild, new g(pVar));
            pVar.f1542g = realEventSource2;
            realEventSource2.connect(pVar.f1537a);
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public final void onLoadFailed() {
    }
}
