package com.aliyun.alink.linksdk.cmp.manager.connect.auth.mqtt;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.aliyun.alink.h2.api.Constraint;
import com.aliyun.alink.linksdk.cmp.connect.apigw.ApiGatewayRequest;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.util.RandomStringUtil;
import com.aliyun.alink.linksdk.cmp.manager.connect.ConnectManager;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.ut.device.UTDevice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MobileAuthHttpRequest {
    private static final String TAG = "MobileAuthHttpRequest";
    private static String apiVersion = "1.0.0";
    private static String appkey = null;
    private static String authCode = "";
    private static String clientId = null;
    private static Context context = null;
    private static String deviceSn = null;
    private static final String path = "/app/aepauth/handle";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface IAuthHttpRequestCallback {
        void onFailed(String str);

        void onSuceess(MobileTripleValue mobileTripleValue);
    }

    private static String appendStrs(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = objArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = objArr[i3];
            stringBuffer.append(obj != null ? obj.toString() : "");
        }
        return stringBuffer.toString();
    }

    public static void request(Context context2, String str, String str2, final IAuthHttpRequestCallback iAuthHttpRequestCallback) {
        String utdid;
        ALog.d(TAG, "request()");
        context = context2;
        appkey = str;
        authCode = str2;
        if (deviceSn == null) {
            try {
                utdid = UTDevice.getUtdid(context2);
            } catch (Throwable th) {
                ALog.e(TAG, "request(), utdid e:" + th.toString());
                utdid = null;
            }
            if (d.D("request(), utdid = ", utdid, TAG, utdid)) {
                deviceSn = RandomStringUtil.getRandomString(32);
            } else {
                String strReplace = utdid.replace("/", "").replace(MqttTopic.SINGLE_LEVEL_WILDCARD, "").replace("=", "");
                StringBuilder sbW = o.w(strReplace);
                sbW.append(RandomStringUtil.getRandomString(32 - strReplace.length()));
                deviceSn = sbW.toString();
            }
        }
        d.C(new StringBuilder("request(), deviceSn = "), deviceSn, TAG);
        if (clientId == null) {
            clientId = RandomStringUtil.getRandomString(8);
        }
        HashMap map = new HashMap();
        String str3 = System.currentTimeMillis() + "";
        map.put("appKey", appkey);
        map.put("timestamp", str3);
        map.put(TmpConstant.KEY_CLIENT_ID, clientId);
        map.put("deviceSn", deviceSn);
        String strSign = sign(map);
        if (!d.D("signed str = ", strSign, TAG, strSign)) {
            map.put(TmpConstant.KEY_SIGN_VALUE, strSign);
        }
        map.remove("appKey");
        HashMap map2 = new HashMap();
        map2.put("authInfo", map);
        try {
            ConnectManager.getInstance().getApiGatewayConnect().send(ApiGatewayRequest.build(path, apiVersion, map2), new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.cmp.manager.connect.auth.mqtt.MobileAuthHttpRequest.1
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    ALog.e(MobileAuthHttpRequest.TAG, "onErrorResponse(), error = " + aError.getMsg());
                    iAuthHttpRequestCallback.onFailed(aError.getCode() + "," + aError.getMsg());
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    Object obj;
                    d.C(new StringBuilder("onResponse(),rsp = "), (aResponse == null || (obj = aResponse.data) == null) ? "" : (String) obj, MobileAuthHttpRequest.TAG);
                    try {
                        JSONObject object = JSON.parseObject((String) aResponse.data);
                        String string = object.getString("msg");
                        if (object.getIntValue(TmpConstant.PAYLOAD_CODE) != 200) {
                            iAuthHttpRequestCallback.onFailed(string);
                            return;
                        }
                        String string2 = object.getJSONObject("data").getString("deviceName");
                        String string3 = object.getJSONObject("data").getString(Constraint.PARAM_DEVICE_SECRET);
                        String string4 = object.getJSONObject("data").getString("productKey");
                        if (TextUtils.isEmpty(string4) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                            return;
                        }
                        iAuthHttpRequestCallback.onSuceess(new MobileTripleValue(string4, string2, string3));
                    } catch (Exception e10) {
                        d.w(e10, new StringBuilder("onResponse(), error = "), MobileAuthHttpRequest.TAG);
                        iAuthHttpRequestCallback.onFailed(e10.toString());
                    }
                }
            });
        } catch (Exception e10) {
            ALog.d(TAG, "request error, e = " + e10.toString());
            e10.printStackTrace();
            iAuthHttpRequestCallback.onFailed(e10.toString());
        }
    }

    private static String sign(Map<String, Object> map) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.add("appKey");
        arrayList.add(TmpConstant.KEY_CLIENT_ID);
        arrayList.add("deviceSn");
        arrayList.add("timestamp");
        String strAppendStrs = "";
        for (String str : arrayList) {
            strAppendStrs = appendStrs(strAppendStrs, str, map.get(str));
        }
        d.y("sign(), toSignStr = ", strAppendStrs, TAG);
        try {
            ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(context).getSecureSignatureComp();
            HashMap map2 = new HashMap();
            map2.put("INPUT", strAppendStrs);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.appKey = appkey;
            securityGuardParamContext.paramMap = map2;
            securityGuardParamContext.requestType = 3;
            try {
                return secureSignatureComp.signRequest(securityGuardParamContext, authCode);
            } catch (SecException e10) {
                d.C(new StringBuilder("sign(),signe req error,e"), e10.toString(), TAG);
                e10.printStackTrace();
                return null;
            }
        } catch (SecException e11) {
            d.C(new StringBuilder("sign(), create sg manager error, e"), e11.toString(), TAG);
            e11.printStackTrace();
            return null;
        }
    }
}
