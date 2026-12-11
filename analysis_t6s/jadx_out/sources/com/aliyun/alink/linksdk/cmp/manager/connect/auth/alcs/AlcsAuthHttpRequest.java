package com.aliyun.alink.linksdk.cmp.manager.connect.auth.alcs;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.cmp.connect.apigw.ApiGatewayRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.core.base.AConnect;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.CmpError;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.manager.connect.ConnectManager;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsAuthHttpRequest {
    private static final String PATH_CLIENT = "/alcs/device/accessInfo/get";
    private static final String TAG = "AlcsAuthHttpRequest";
    private static final String TOPIC_SERVER = "/thing/lan/prefix/get";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface IAlcsAuthCallback {
        void onFailed(AError aError);

        void onSuccess(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clientFailCallback(String str, IAlcsAuthCallback iAlcsAuthCallback) {
        CmpError cmpErrorALCS_REQUEST_CLIENT_AUTH_FAIL = CmpError.ALCS_REQUEST_CLIENT_AUTH_FAIL();
        cmpErrorALCS_REQUEST_CLIENT_AUTH_FAIL.setSubMsg(str);
        iAlcsAuthCallback.onFailed(cmpErrorALCS_REQUEST_CLIENT_AUTH_FAIL);
    }

    public static void requestClientInfo(String str, final IAlcsAuthCallback iAlcsAuthCallback) {
        ALog.d(TAG, "requestClientInfo");
        if (iAlcsAuthCallback == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            iAlcsAuthCallback.onFailed(CmpError.PARAMS_ERROR());
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            AConnect apiGatewayConnect = ConnectManager.getInstance().getApiGatewayConnect();
            ApiGatewayRequest apiGatewayRequestBuild = ApiGatewayRequest.build(PATH_CLIENT, "1.0.0", null);
            apiGatewayRequestBuild.addParams("iotIdList", arrayList);
            apiGatewayConnect.send(apiGatewayRequestBuild, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.cmp.manager.connect.auth.alcs.AlcsAuthHttpRequest.1
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    ALog.e(AlcsAuthHttpRequest.TAG, "requestClientInfo,onErrorResponse(), error = " + aError.getMsg());
                    AlcsAuthHttpRequest.clientFailCallback(aError.getMsg(), iAlcsAuthCallback);
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    Object obj;
                    d.C(new StringBuilder("requestClientInfo, onResponse(),rsp = "), (aResponse == null || (obj = aResponse.data) == null) ? "" : (String) obj, AlcsAuthHttpRequest.TAG);
                    try {
                        JSONObject object = JSON.parseObject((String) aResponse.data);
                        String string = object.getString("msg");
                        if (object.getIntValue(TmpConstant.PAYLOAD_CODE) != 200) {
                            AlcsAuthHttpRequest.clientFailCallback(string, iAlcsAuthCallback);
                            return;
                        }
                        AlcsClientAuthValue alcsClientAuthValue = (AlcsClientAuthValue) object.getJSONObject("data").getJSONArray("alcsDeviceDTOList").getObject(0, AlcsClientAuthValue.class);
                        if (alcsClientAuthValue == null || !alcsClientAuthValue.checkValid()) {
                            return;
                        }
                        iAlcsAuthCallback.onSuccess(alcsClientAuthValue);
                    } catch (Exception e10) {
                        ALog.e(AlcsAuthHttpRequest.TAG, "requestClientInfo,onResponse(), error = " + e10.toString());
                        AlcsAuthHttpRequest.clientFailCallback(e10.toString(), iAlcsAuthCallback);
                    }
                }
            });
        } catch (Exception e10) {
            ALog.d(TAG, "requestClientInfo, request error, e = " + e10.toString());
            e10.printStackTrace();
            clientFailCallback(e10.toString(), iAlcsAuthCallback);
        }
    }

    public static void requestServerInfo(final IAlcsAuthCallback iAlcsAuthCallback) {
        ALog.d(TAG, "requestServerInfo");
        if (iAlcsAuthCallback == null) {
            ALog.e(TAG, "requestServerInfo callback null");
            return;
        }
        try {
            AConnect persistentConnect = ConnectManager.getInstance().getPersistentConnect();
            if (persistentConnect == null) {
                serverFailCallback("connect not found", iAlcsAuthCallback);
                return;
            }
            MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
            mqttPublishRequest.isRPC = true;
            mqttPublishRequest.topic = TOPIC_SERVER;
            persistentConnect.send(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.cmp.manager.connect.auth.alcs.AlcsAuthHttpRequest.2
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    ALog.e(AlcsAuthHttpRequest.TAG, "requestServerInfo,onErrorResponse(), error = " + aError.getMsg());
                    AlcsAuthHttpRequest.serverFailCallback(aError.getMsg(), iAlcsAuthCallback);
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    Object obj;
                    d.C(new StringBuilder("requestServerInfo, onResponse(),rsp = "), (aResponse == null || (obj = aResponse.data) == null) ? "" : (String) obj, AlcsAuthHttpRequest.TAG);
                    try {
                        JSONObject object = JSON.parseObject((String) aResponse.data);
                        String string = object.getString("msg");
                        if (object.getIntValue(TmpConstant.PAYLOAD_CODE) != 200) {
                            AlcsAuthHttpRequest.serverFailCallback(string, iAlcsAuthCallback);
                            return;
                        }
                        AlcsServerAuthValue alcsServerAuthValue = (AlcsServerAuthValue) object.getObject("data", AlcsServerAuthValue.class);
                        if (alcsServerAuthValue == null || !alcsServerAuthValue.checkValid()) {
                            return;
                        }
                        iAlcsAuthCallback.onSuccess(alcsServerAuthValue);
                    } catch (Exception e10) {
                        ALog.e(AlcsAuthHttpRequest.TAG, "requestServerInfo,onResponse(), error = " + e10.toString());
                        AlcsAuthHttpRequest.serverFailCallback(e10.toString(), iAlcsAuthCallback);
                    }
                }
            });
        } catch (Exception e10) {
            ALog.d(TAG, "requestServerInfo, request error, e = " + e10.toString());
            e10.printStackTrace();
            serverFailCallback(e10.toString(), iAlcsAuthCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void serverFailCallback(String str, IAlcsAuthCallback iAlcsAuthCallback) {
        CmpError cmpErrorALCS_REQUEST_SERVER_AUTH_FAIL = CmpError.ALCS_REQUEST_SERVER_AUTH_FAIL();
        cmpErrorALCS_REQUEST_SERVER_AUTH_FAIL.setSubMsg(str);
        iAlcsAuthCallback.onFailed(cmpErrorALCS_REQUEST_SERVER_AUTH_FAIL);
    }
}
