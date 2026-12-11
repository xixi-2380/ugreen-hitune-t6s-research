package Ee;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback;
import com.google.gson.Gson;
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
public final class o implements IAuthInfoGetCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f1535b;

    public o(p pVar, String str) {
        this.f1535b = pVar;
        this.f1534a = str;
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public final void onAuthInfoLoad(AuthInfoRes authInfoRes) {
        authInfoRes.getHost();
        p169n2.a.b("HttpRequestManager", "getFileAsr--targetUrl ==> https://ainf.tis.cn-beijing.volces.com/tis/ai/device/llm/stream");
        JSONObject jSONObject = new JSONObject();
        String string = "";
        try {
            jSONObject.put("text", this.f1534a);
            jSONObject.put("scene", "summary");
            string = jSONObject.toString();
            p169n2.a.b("HttpRequestManager", "requestbody--" + string);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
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
        p pVar = this.f1535b;
        RealEventSource realEventSource = pVar.f1542g;
        if (realEventSource != null) {
            realEventSource.cancel();
            pVar.f1542g = null;
        }
        RealEventSource realEventSource2 = new RealEventSource(requestBuild, new g(pVar));
        pVar.f1542g = realEventSource2;
        realEventSource2.connect(pVar.f1537a);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public final void onLoadFailed() {
    }
}
