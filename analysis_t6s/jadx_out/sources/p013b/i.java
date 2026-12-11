package p013b;

import A.n;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.bumptech.glide.c;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback;
import com.google.gson.Gson;
import com.startburst.sdk.core.network.NetworkConstants;
import com.startburst.sdk.resp.AuthInfoRes;
import io.netty.handler.codec.http.HttpHeaders;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements IAuthInfoGetCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f13764b;

    public i(o oVar, String str) {
        this.f13764b = oVar;
        this.f13763a = str;
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public final void onAuthInfoLoad(AuthInfoRes authInfoRes) {
        a.b("FileAsrManager", "getFileAsr--targetUrl ==> https://ainf.tis.cn-beijing.volces.com/tis/ai/audio/device/asr/byfile/query");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("taskId", this.f13763a);
            String string = jSONObject.toString();
            a.b("FileAsrManager", "requestbody--" + string);
            RequestBody requestBodyCreate = RequestBody.create(o.f13778m, string);
            Request.Builder builderUrl = new Request.Builder().url(NetworkConstants.ASR_BY_FILE_QUERY_URL);
            builderUrl.addHeader("appId", authInfoRes.getAppId()).addHeader("token", authInfoRes.getToken()).addHeader("productKey", authInfoRes.getProductKey()).addHeader("deviceName", authInfoRes.getDeviceName()).addHeader("timestamp", Oe.a.f3941h).addHeader(TmpConstant.KEY_SIGN_VALUE, authInfoRes.getBusinessSign()).addHeader("Content-Type", HttpHeaders.Values.APPLICATION_JSON).addHeader(TmpConstant.KEY_SIGN_METHOD, "hmacsha256");
            if (c.f19260a != null) {
                a.b("FileAsrManager", "addHeader ==> " + new Gson().toJson(c.f19260a));
                for (String str : c.f19260a.keySet()) {
                    String str2 = (String) c.f19260a.get(str);
                    builderUrl.addHeader(str, str2);
                    a.b("FileAsrManager", "addHeader ==> " + str + "==>" + str2);
                }
            }
            builderUrl.post(requestBodyCreate);
            Request requestBuild = builderUrl.build();
            o oVar = this.f13764b;
            oVar.f13780b.removeMessages(101);
            oVar.f13782e.newCall(requestBuild).enqueue(new n(oVar, 2, 10));
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public final void onLoadFailed() {
    }
}
