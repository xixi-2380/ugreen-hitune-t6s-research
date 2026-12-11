package com.aliyun.alink.dm.c;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.dm.api.IShadowRRPC;
import com.aliyun.alink.dm.shadow.ShadowResponse;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttSubscribeRequest;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcHandle;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSubscribeListener;
import com.aliyun.alink.linksdk.tools.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0052a f14801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f14802b;

    /* JADX INFO: renamed from: com.aliyun.alink.dm.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class C0052a implements IConnectNotifyListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MqttPublishRequest f14812b;
        private IConnectSendListener c;

        private C0052a() {
            this.f14812b = null;
        }

        public void a(MqttPublishRequest mqttPublishRequest, IConnectSendListener iConnectSendListener) {
            this.f14812b = mqttPublishRequest;
            this.c = iConnectSendListener;
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public void onConnectStateChange(String str, ConnectState connectState) {
            com.aliyun.alink.dm.k.a.a("DMConnectManager", "onConnectStateChange() called with: connectId = [" + str + "], connectState = [" + connectState + "]");
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public void onNotify(String str, String str2, AMessage aMessage) {
            StringBuilder sbO = d.o("onNotify() rpc called with: connectId = [", str, "], topic = [", str2, "], aMessage = [");
            sbO.append(aMessage);
            sbO.append("]");
            com.aliyun.alink.dm.k.a.a("DMConnectManager", sbO.toString());
            AResponse aResponse = new AResponse();
            if (aMessage != null) {
                aResponse.data = aMessage.data;
            }
            if (this.c == null) {
                return;
            }
            try {
                ShadowResponse shadowResponse = (ShadowResponse) JSON.parseObject(new String((byte[]) aMessage.data, "UTF-8"), new TypeReference<ShadowResponse<String>>() { // from class: com.aliyun.alink.dm.c.a.a.1
                }.getType(), new Feature[0]);
                if (shadowResponse == null || !com.aliyun.alink.dm.d.a.f14830C.equals(shadowResponse.method)) {
                    com.aliyun.alink.dm.k.a.a("DMConnectManager", "onNotify rpc not reply, return.");
                } else {
                    this.c.onResponse(this.f14812b, aResponse);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                com.aliyun.alink.dm.k.a.c("DMConnectManager", "onNotify rpc parse data error.");
            }
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public boolean shouldHandle(String str, String str2) {
            com.aliyun.alink.dm.k.a.a("DMConnectManager", d.i("shouldHandle() rpc called with: connectId = [", str, "], topic = [", str2, "]"));
            return this.f14812b != null && !TextUtils.isEmpty(str2) && str2.equals(this.f14812b.replyTopic) && ConnectSDK.getInstance().getPersistentConnectId().equals(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b implements IConnectNotifyListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IShadowRRPC f14815b;
        private MqttSubscribeRequest c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f14816d;

        private b() {
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public void onConnectStateChange(String str, ConnectState connectState) {
            com.aliyun.alink.dm.k.a.a("DMConnectManager", "onConnectStateChange() called with: connectId = [" + str + "], connectState = [" + connectState + "]");
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public void onNotify(String str, String str2, AMessage aMessage) {
            StringBuilder sbO = d.o("onNotify() rrpc called with: connectId = [", str, "], topic = [", str2, "], aMessage = [");
            sbO.append(aMessage);
            sbO.append("]");
            com.aliyun.alink.dm.k.a.a("DMConnectManager", sbO.toString());
            AResponse aResponse = new AResponse();
            if (aMessage != null) {
                aResponse.data = aMessage.data;
            }
            try {
                ShadowResponse shadowResponse = (ShadowResponse) JSON.parseObject(new String((byte[]) aMessage.data, "UTF-8"), new TypeReference<ShadowResponse<String>>() { // from class: com.aliyun.alink.dm.c.a.b.1
                }.getType(), new Feature[0]);
                if (shadowResponse == null || !com.aliyun.alink.dm.d.a.f14829B.equals(shadowResponse.method)) {
                    com.aliyun.alink.dm.k.a.a("DMConnectManager", "rrpc not control, return.");
                    return;
                }
                IShadowRRPC iShadowRRPC = this.f14815b;
                if (iShadowRRPC == null) {
                    return;
                }
                iShadowRRPC.onReceived(this.c, aResponse, new IConnectRrpcHandle() { // from class: com.aliyun.alink.dm.c.a.b.2
                    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcHandle
                    public void onRrpcResponse(String str3, AResponse aResponse2) {
                        Object obj;
                        com.aliyun.alink.dm.k.a.a("DMConnectManager", "onRrpcResponse() rrpc called with: replyTopic = [" + str3 + "], aResponse = [" + aResponse2 + "]");
                        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
                        if (TextUtils.isEmpty(str3)) {
                            mqttPublishRequest.topic = b.this.f14816d;
                        } else {
                            mqttPublishRequest.topic = str3;
                        }
                        if (aResponse2 != null && (obj = aResponse2.data) != null) {
                            mqttPublishRequest.payloadObj = obj.toString();
                        }
                        ConnectSDK.getInstance().send(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.dm.c.a.b.2.1
                            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                            public void onFailure(ARequest aRequest, AError aError) {
                                com.aliyun.alink.dm.k.a.a("DMConnectManager", "onFailure() called with: aRequest = [" + aRequest + "], aError = [" + aError + "]");
                                b.this.f14815b.onResponseFailed(aRequest, aError);
                            }

                            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                            public void onResponse(ARequest aRequest, AResponse aResponse3) {
                                com.aliyun.alink.dm.k.a.a("DMConnectManager", "onResponse() called with: aRequest = [" + aRequest + "], aResponse = [" + aResponse3 + "]");
                                b.this.f14815b.onResponseSuccess(aRequest);
                            }
                        });
                    }
                });
            } catch (Exception e10) {
                e10.printStackTrace();
                com.aliyun.alink.dm.k.a.c("DMConnectManager", "onNotify parse data error.");
            }
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public boolean shouldHandle(String str, String str2) {
            com.aliyun.alink.dm.k.a.a("DMConnectManager", d.i("shouldHandle() rrpc called with: connectId = [", str, "], topic = [", str2, "]"));
            return (this.c == null || this.f14815b == null || TextUtils.isEmpty(str2) || !str2.equals(this.f14816d) || !ConnectSDK.getInstance().getPersistentConnectId().equals(str)) ? false : true;
        }

        public void a(IShadowRRPC iShadowRRPC, MqttSubscribeRequest mqttSubscribeRequest, String str) {
            this.f14815b = iShadowRRPC;
            this.c = mqttSubscribeRequest;
            this.f14816d = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f14820a = new a();
    }

    public String b(AError aError) {
        if (aError == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer("{code=");
        stringBuffer.append(aError.getCode());
        stringBuffer.append(",subCode=");
        stringBuffer.append(aError.getSubCode());
        stringBuffer.append(",msg=");
        stringBuffer.append(aError.getMsg());
        stringBuffer.append(",subMsg=");
        stringBuffer.append(aError.getSubMsg());
        stringBuffer.append(",subDomain=");
        stringBuffer.append(aError.getSubDomain());
        stringBuffer.append(",originResponseObj=");
        stringBuffer.append(aError.getOriginResponseObject());
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    private a() {
        this.f14801a = new C0052a();
        this.f14802b = new b();
    }

    public static a a() {
        return c.f14820a;
    }

    public void a(String str, String str2, IConnectSendListener iConnectSendListener) {
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.topic = str;
        mqttPublishRequest.payloadObj = str2;
        ConnectSDK.getInstance().send(mqttPublishRequest, iConnectSendListener);
    }

    public void a(ARequest aRequest, final IConnectSendListener iConnectSendListener) {
        ConnectSDK.getInstance().send(aRequest, new IConnectSendListener() { // from class: com.aliyun.alink.dm.c.a.1
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest2, AError aError) {
                com.aliyun.alink.dm.k.a.a("DMConnectManager", "onFailure() called with: aRequest = [" + aRequest2 + "], aError = [" + a.this.a(aError) + "]");
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onFailure(aRequest2, aError);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest2, AResponse aResponse) {
                com.aliyun.alink.dm.k.a.a("DMConnectManager", "onResponse() called with: aRequest = [" + aRequest2 + "], aResponse = [" + a.this.a(aResponse) + "]");
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onResponse(aRequest2, aResponse);
                }
            }
        });
    }

    public String a(AError aError) {
        if (aError == null) {
            return null;
        }
        return "code=" + aError.getCode() + ", subcode=" + aError.getSubCode() + ",msg=" + aError.getMsg() + ",subMsg=" + aError.getSubMsg() + ",error=" + aError;
    }

    public String a(AResponse aResponse) {
        if (aResponse == null) {
            return null;
        }
        return "response.data=" + aResponse.data + ", response=" + aResponse;
    }

    public void a(String str, String str2, String str3, final IConnectSendListener iConnectSendListener) {
        StringBuilder sbO = d.o("publishShadowRPC() called with: topic = [", str, "], replyTopic = [", str2, "], data = [");
        sbO.append(str3);
        sbO.append("], listener = [");
        sbO.append(iConnectSendListener);
        sbO.append("]");
        com.aliyun.alink.dm.k.a.a("DMConnectManager", sbO.toString());
        final MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.topic = str;
        mqttPublishRequest.isRPC = false;
        mqttPublishRequest.payloadObj = str3;
        final MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str2;
        mqttPublishRequest.replyTopic = str2;
        this.f14801a.a(mqttPublishRequest, iConnectSendListener);
        ConnectSDK.getInstance().registerNofityListener(ConnectSDK.getInstance().getPersistentConnectId(), this.f14801a);
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectSubscribeListener() { // from class: com.aliyun.alink.dm.c.a.2
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError) {
                com.aliyun.alink.dm.k.a.a("DMConnectManager", "onFailure() called with: aError = [" + aError + "]");
                ConnectSDK.getInstance().unregisterNofityListener(a.this.f14801a);
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onFailure(mqttSubscribeRequest, com.aliyun.alink.dm.h.a.a(aError));
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                com.aliyun.alink.dm.k.a.a("DMConnectManager", "onSuccess() called");
                try {
                    ConnectSDK.getInstance().send(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.dm.c.a.2.1
                        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                        public void onFailure(ARequest aRequest, AError aError) {
                            com.aliyun.alink.dm.k.a.c("DMConnectManager", "onFailure() called with: aRequest = [" + aRequest + "], aError = [" + aError + "]");
                            IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                            if (iConnectSendListener2 != null) {
                                iConnectSendListener2.onFailure(aRequest, com.aliyun.alink.dm.h.a.a(aError));
                            }
                        }

                        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                        public void onResponse(ARequest aRequest, AResponse aResponse) {
                            com.aliyun.alink.dm.k.a.a("DMConnectManager", "onResponse() called with: aRequest = [" + aRequest + "], aResponse = [" + aResponse + "]");
                        }
                    });
                } catch (Exception e10) {
                    e10.printStackTrace();
                    ConnectSDK.getInstance().unregisterNofityListener(a.this.f14801a);
                    if (iConnectSendListener != null) {
                        AError aError = new AError();
                        aError.setCode(DMErrorCode.ERROR_SHADOW_UPDATE_FAILED);
                        aError.setMsg("ShadowSend exception " + e10);
                        iConnectSendListener.onFailure(null, com.aliyun.alink.dm.h.a.a(aError));
                    }
                }
            }
        });
    }

    public void a(String str, String str2, final IShadowRRPC iShadowRRPC) {
        StringBuilder sbO = d.o("subscribeShadowRRPC() called with: topic = [", str, "], replyTopic = [", str2, "], listener = [");
        sbO.append(iShadowRRPC);
        sbO.append("]");
        com.aliyun.alink.dm.k.a.a("DMConnectManager", sbO.toString());
        final MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        if (iShadowRRPC == null) {
            return;
        }
        this.f14802b.a(iShadowRRPC, mqttSubscribeRequest, str);
        ConnectSDK.getInstance().registerNofityListener(ConnectSDK.getInstance().getPersistentConnectId(), this.f14802b);
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectSubscribeListener() { // from class: com.aliyun.alink.dm.c.a.3
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError) {
                IShadowRRPC iShadowRRPC2 = iShadowRRPC;
                if (iShadowRRPC2 != null) {
                    iShadowRRPC2.onSubscribeFailed(mqttSubscribeRequest, com.aliyun.alink.dm.h.a.a(aError));
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                IShadowRRPC iShadowRRPC2 = iShadowRRPC;
                if (iShadowRRPC2 != null) {
                    iShadowRRPC2.onSubscribeSuccess(mqttSubscribeRequest);
                }
            }
        });
    }
}
