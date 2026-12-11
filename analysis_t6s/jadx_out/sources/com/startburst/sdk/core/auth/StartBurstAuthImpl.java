package com.startburst.sdk.core.auth;

import Oe.b;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.Gson;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.startburst.sdk.common.okhttp.callback.Callback;
import com.startburst.sdk.core.auth.callback.IDeviceRegisterCallback;
import com.startburst.sdk.core.auth.callback.TokenReceivedCallback;
import com.startburst.sdk.core.auth.model.DeviceRegisterRespBean;
import com.startburst.sdk.core.auth.model.GetTokenResponseBean;
import com.startburst.sdk.core.network.NetworkConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.Response;
import org.json.JSONObject;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class StartBurstAuthImpl {
    private static final String TAG = "StartBurstAuthImpl";
    public Map<String, GetTokenResponseBean> tokenResponseBeanMap;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SingletonHelper {
        private static final StartBurstAuthImpl INSTANCE = new StartBurstAuthImpl();

        private SingletonHelper() {
        }
    }

    private StartBurstAuthImpl() {
        this.tokenResponseBeanMap = new HashMap();
    }

    public static StartBurstAuthImpl getInstance() {
        return SingletonHelper.INSTANCE;
    }

    public void getTokenInfo(String str, String str2, String str3, String str4, long j, final TokenReceivedCallback tokenReceivedCallback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", b.f3952n);
            jSONObject.put("productKey", str);
            jSONObject.put("deviceName", str2);
            jSONObject.put("timestamp", j);
            jSONObject.put(TmpConstant.KEY_SIGN_METHOD, str4);
            jSONObject.put(TmpConstant.KEY_SIGN_VALUE, str3);
            OkHttpUtils.postString().url(NetworkConstants.TIS_GET_TOKEN_URL).mediaType(MediaType.parse("application/json; charset=utf-8")).content(jSONObject.toString()).build().execute(new Callback() { // from class: com.startburst.sdk.core.auth.StartBurstAuthImpl.2
                @Override // com.startburst.sdk.common.okhttp.callback.Callback
                public void onError(Call call, Exception exc, int i3) {
                    tokenReceivedCallback.onTokenReceivedFailed(1001, exc.getMessage());
                    a.b(StartBurstAuthImpl.TAG, "error  " + call.toString() + exc.getMessage());
                }

                @Override // com.startburst.sdk.common.okhttp.callback.Callback
                public Object parseNetworkResponse(Response response, int i3) throws IOException {
                    TokenReceivedCallback tokenReceivedCallback2;
                    int code;
                    String msg;
                    String strString = response.body().string();
                    GetTokenResponseBean getTokenResponseBean = (GetTokenResponseBean) new Gson().fromJson(strString, GetTokenResponseBean.class);
                    a.b(StartBurstAuthImpl.TAG, "Response: " + strString);
                    if (!response.getIsSuccessful()) {
                        tokenReceivedCallback2 = tokenReceivedCallback;
                        if (tokenReceivedCallback2 == null) {
                            return null;
                        }
                        code = 1002;
                        msg = "request fail";
                    } else {
                        if (!TextUtils.isEmpty(getTokenResponseBean.getToken())) {
                            TokenReceivedCallback tokenReceivedCallback3 = tokenReceivedCallback;
                            if (tokenReceivedCallback3 == null) {
                                return null;
                            }
                            tokenReceivedCallback3.onTokenReceived(getTokenResponseBean);
                            return null;
                        }
                        tokenReceivedCallback2 = tokenReceivedCallback;
                        if (tokenReceivedCallback2 == null) {
                            return null;
                        }
                        code = getTokenResponseBean.getCode();
                        msg = getTokenResponseBean.getMsg();
                    }
                    tokenReceivedCallback2.onTokenReceivedFailed(code, msg);
                    return null;
                }

                @Override // com.startburst.sdk.common.okhttp.callback.Callback
                public void onResponse(Object obj, int i3) {
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void registDevice(String str, String str2, String str3, String str4, String str5, final IDeviceRegisterCallback iDeviceRegisterCallback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("productKey", str);
            jSONObject.put("deviceName", str2);
            jSONObject.put("random", str3);
            jSONObject.put(TmpConstant.KEY_SIGN_METHOD, str5);
            jSONObject.put(TmpConstant.KEY_SIGN_VALUE, str4);
            OkHttpUtils.postString().url(NetworkConstants.TIS_DEVICE_REGISTER_URL).mediaType(MediaType.parse("application/json; charset=utf-8")).content(jSONObject.toString()).build().execute(new Callback() { // from class: com.startburst.sdk.core.auth.StartBurstAuthImpl.1
                @Override // com.startburst.sdk.common.okhttp.callback.Callback
                public void onError(Call call, Exception exc, int i3) {
                    IDeviceRegisterCallback iDeviceRegisterCallback2 = iDeviceRegisterCallback;
                    if (iDeviceRegisterCallback2 != null) {
                        iDeviceRegisterCallback2.onDeviceRegisterFailed(exc.getMessage());
                    }
                    a.b(StartBurstAuthImpl.TAG, "error  " + call.toString() + exc.getMessage());
                }

                @Override // com.startburst.sdk.common.okhttp.callback.Callback
                public Object parseNetworkResponse(Response response, int i3) {
                    if (!response.getIsSuccessful()) {
                        a.b(StartBurstAuthImpl.TAG, "Request failed with status code: " + response.code());
                        return null;
                    }
                    try {
                        String strString = response.body().string();
                        a.b(StartBurstAuthImpl.TAG, "Response: " + strString);
                        DeviceRegisterRespBean deviceRegisterRespBean = (DeviceRegisterRespBean) new Gson().fromJson(strString, DeviceRegisterRespBean.class);
                        if (iDeviceRegisterCallback != null) {
                            if (TextUtils.isEmpty(deviceRegisterRespBean.getDeviceSecret())) {
                                iDeviceRegisterCallback.onDeviceRegisterFailed("deviceSecret is null");
                            } else {
                                iDeviceRegisterCallback.onDeviceRegisterSuccess(deviceRegisterRespBean);
                            }
                        }
                        return null;
                    } catch (Exception e10) {
                        IDeviceRegisterCallback iDeviceRegisterCallback2 = iDeviceRegisterCallback;
                        if (iDeviceRegisterCallback2 == null) {
                            return null;
                        }
                        iDeviceRegisterCallback2.onDeviceRegisterFailed(e10.getMessage());
                        return null;
                    }
                }

                @Override // com.startburst.sdk.common.okhttp.callback.Callback
                public void onResponse(Object obj, int i3) {
                }
            });
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
