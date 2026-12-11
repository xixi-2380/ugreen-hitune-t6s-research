package com.aliyun.alink.linksdk.channel.gateway.a;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.SubDeviceInfo;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.SubDeviceLoginState;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttRrpcRegisterRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttSubscribeRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnectConfig;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcHandle;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSubscribeListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectUnscribeListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements ISubDeviceChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PersistentConnectConfig f15384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SubDeviceInfo f15385b;
    private ISubDeviceConnectListener c;

    public c(PersistentConnectConfig persistentConnectConfig, SubDeviceInfo subDeviceInfo, ISubDeviceConnectListener iSubDeviceConnectListener) {
        this.f15384a = persistentConnectConfig;
        this.f15385b = subDeviceInfo;
        this.c = iSubDeviceConnectListener;
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel
    public SubDeviceInfo getSubDeviceInfo() {
        return this.f15385b;
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel
    public void offline(final ISubDeviceActionListener iSubDeviceActionListener) {
        SubDeviceInfo subDeviceInfo;
        PersistentConnectConfig persistentConnectConfig = this.f15384a;
        if (persistentConnectConfig == null || !a(persistentConnectConfig) || (subDeviceInfo = this.f15385b) == null || !subDeviceInfo.checkValid()) {
            return;
        }
        if (a() != ConnectState.CONNECTED) {
            if (iSubDeviceActionListener != null) {
                this.f15385b.loginState = SubDeviceLoginState.OFFLINE;
                AError aError = new AError();
                aError.setCode(4101);
                iSubDeviceActionListener.onFailed(aError);
                return;
            }
            return;
        }
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.isRPC = true;
        StringBuilder sb2 = new StringBuilder("/ext/session/");
        sb2.append(this.f15384a.productKey);
        sb2.append("/");
        mqttPublishRequest.topic = d1.p(this.f15384a.deviceName, "/combine/logout", sb2);
        mqttPublishRequest.replyTopic = d1.p(mqttPublishRequest.topic, TmpConstant.URI_TOPIC_REPLY_POST, new StringBuilder());
        String str = d.f15400a.incrementAndGet() + "";
        mqttPublishRequest.msgId = str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productKey", (Object) this.f15385b.productKey);
        jSONObject.put("deviceName", (Object) this.f15385b.deviceName);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", (Object) str);
        jSONObject2.put("params", (Object) jSONObject);
        mqttPublishRequest.payloadObj = jSONObject2.toString();
        ConnectSDK.getInstance().send(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.c.2
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError2) {
                String str2;
                StringBuilder sb3 = new StringBuilder("offline(), onFailure(), aError, e");
                if (aError2 == null) {
                    str2 = null;
                } else {
                    str2 = "[" + aError2.getCode() + ":" + aError2.getMsg() + "]";
                }
                sb3.append(str2);
                ALog.e("SubDeviceChannelImpl", sb3.toString());
                ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                if (iSubDeviceActionListener2 != null) {
                    iSubDeviceActionListener2.onFailed(aError2);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                Object obj;
                StringBuilder sb3 = new StringBuilder("offline(), onSuceess, rsp = ");
                if (aResponse == null || (obj = aResponse.data) == null) {
                    obj = "";
                }
                sb3.append(obj);
                ALog.d("SubDeviceChannelImpl", sb3.toString());
                try {
                    int intValue = JSON.parseObject((String) aResponse.data).getIntValue(TmpConstant.PAYLOAD_CODE);
                    if (200 == intValue) {
                        c.this.f15385b.loginState = SubDeviceLoginState.OFFLINE;
                        ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                        if (iSubDeviceActionListener2 != null) {
                            iSubDeviceActionListener2.onSuccess();
                            return;
                        }
                        return;
                    }
                    AError aError2 = new AError();
                    aError2.setCode(intValue);
                    aError2.setMsg("code =" + intValue);
                    ISubDeviceActionListener iSubDeviceActionListener3 = iSubDeviceActionListener;
                    if (iSubDeviceActionListener3 != null) {
                        iSubDeviceActionListener3.onFailed(aError2);
                    }
                } catch (Exception e10) {
                    ALog.e("SubDeviceChannelImpl", "offline(), onSuccess(), parse error, e" + e10.toString());
                    e10.printStackTrace();
                    c.this.f15385b.loginState = SubDeviceLoginState.OFFLINE;
                    AError aError3 = new AError();
                    aError3.setMsg("reqSuccess, parse error, e" + e10.toString());
                    ISubDeviceActionListener iSubDeviceActionListener4 = iSubDeviceActionListener;
                    if (iSubDeviceActionListener4 != null) {
                        iSubDeviceActionListener4.onFailed(aError3);
                    }
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel
    public void online(final ISubDeviceActionListener iSubDeviceActionListener) {
        SubDeviceInfo subDeviceInfo;
        String clientId;
        PersistentConnectConfig persistentConnectConfig = this.f15384a;
        if (persistentConnectConfig == null || !a(persistentConnectConfig) || (subDeviceInfo = this.f15385b) == null || !subDeviceInfo.checkValid()) {
            return;
        }
        if (a() != ConnectState.CONNECTED) {
            if (iSubDeviceActionListener != null) {
                AError aError = new AError();
                aError.setCode(4101);
                iSubDeviceActionListener.onFailed(aError);
                return;
            }
            return;
        }
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.isRPC = true;
        StringBuilder sb2 = new StringBuilder("/ext/session/");
        sb2.append(this.f15384a.productKey);
        sb2.append("/");
        mqttPublishRequest.topic = d1.p(this.f15384a.deviceName, "/combine/login", sb2);
        mqttPublishRequest.replyTopic = d1.p(mqttPublishRequest.topic, TmpConstant.URI_TOPIC_REPLY_POST, new StringBuilder());
        String str = d.f15400a.incrementAndGet() + "";
        mqttPublishRequest.msgId = str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productKey", (Object) this.f15385b.productKey);
        jSONObject.put("deviceName", (Object) this.f15385b.deviceName);
        jSONObject.put(TmpConstant.KEY_SIGN_METHOD, (Object) this.c.getSignMethod());
        if (TextUtils.isEmpty(this.c.getClientId())) {
            clientId = this.f15385b.deviceName + "&" + this.f15385b.productKey;
        } else {
            clientId = this.c.getClientId();
        }
        jSONObject.put(TmpConstant.KEY_CLIENT_ID, (Object) clientId);
        jSONObject.put(TmpConstant.KEY_SIGN_VALUE, (Object) this.c.getSignValue());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", (Object) str);
        jSONObject2.put("params", (Object) jSONObject);
        mqttPublishRequest.payloadObj = jSONObject2.toJSONString();
        ConnectSDK.getInstance().send(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.c.1
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError2) {
                String str2;
                StringBuilder sb3 = new StringBuilder("online(), onFailure(), aError, e");
                if (aError2 == null) {
                    str2 = null;
                } else {
                    str2 = "[" + aError2.getCode() + ":" + aError2.getMsg() + "]";
                }
                sb3.append(str2);
                ALog.e("SubDeviceChannelImpl", sb3.toString());
                c.this.f15385b.loginState = SubDeviceLoginState.OFFLINE;
                ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                if (iSubDeviceActionListener2 != null) {
                    iSubDeviceActionListener2.onFailed(aError2);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                Object obj;
                StringBuilder sb3 = new StringBuilder("online(), onSuceess, rsp = ");
                if (aResponse == null || (obj = aResponse.data) == null) {
                    obj = "";
                }
                sb3.append(obj);
                ALog.d("SubDeviceChannelImpl", sb3.toString());
                try {
                    int intValue = JSON.parseObject((String) aResponse.data).getIntValue(TmpConstant.PAYLOAD_CODE);
                    if (200 == intValue) {
                        c.this.f15385b.loginState = SubDeviceLoginState.ONLINE;
                        ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                        if (iSubDeviceActionListener2 != null) {
                            iSubDeviceActionListener2.onSuccess();
                            return;
                        }
                        return;
                    }
                    c.this.f15385b.loginState = SubDeviceLoginState.OFFLINE;
                    AError aError2 = new AError();
                    aError2.setCode(intValue);
                    aError2.setMsg("code =" + intValue);
                    ISubDeviceActionListener iSubDeviceActionListener3 = iSubDeviceActionListener;
                    if (iSubDeviceActionListener3 != null) {
                        iSubDeviceActionListener3.onFailed(aError2);
                    }
                } catch (Exception e10) {
                    ALog.e("SubDeviceChannelImpl", "online(), onSuccess(), parse error, e" + e10.toString());
                    e10.printStackTrace();
                    c.this.f15385b.loginState = SubDeviceLoginState.OFFLINE;
                    AError aError3 = new AError();
                    aError3.setMsg("reqSuccess, parse error, e" + e10.toString());
                    ISubDeviceActionListener iSubDeviceActionListener4 = iSubDeviceActionListener;
                    if (iSubDeviceActionListener4 != null) {
                        iSubDeviceActionListener4.onFailed(aError3);
                    }
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel
    public void setDeleteListener(final IConnectRrpcListener iConnectRrpcListener) {
        SubDeviceInfo subDeviceInfo;
        PersistentConnectConfig persistentConnectConfig = this.f15384a;
        if (persistentConnectConfig == null || !a(persistentConnectConfig) || (subDeviceInfo = this.f15385b) == null || !subDeviceInfo.checkValid()) {
            return;
        }
        if (a() != ConnectState.CONNECTED) {
            if (iConnectRrpcListener != null) {
                AError aError = new AError();
                aError.setCode(4101);
                iConnectRrpcListener.onSubscribeFailed(null, aError);
                return;
            }
            return;
        }
        if (this.f15385b.loginState == SubDeviceLoginState.OFFLINE) {
            AError aError2 = new AError();
            aError2.setCode(1101002);
            aError2.setMsg("SubDevice offline.");
            iConnectRrpcListener.onSubscribeFailed(null, aError2);
            return;
        }
        MqttRrpcRegisterRequest mqttRrpcRegisterRequest = new MqttRrpcRegisterRequest();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(this.f15385b.productKey);
        sb2.append("/");
        mqttRrpcRegisterRequest.topic = d1.p(this.f15385b.deviceName, "/thing/delete", sb2);
        mqttRrpcRegisterRequest.replyTopic = d1.p(mqttRrpcRegisterRequest.topic, TmpConstant.URI_TOPIC_REPLY_POST, new StringBuilder());
        ConnectSDK.getInstance().subscribeRrpc(ConnectSDK.getInstance().getPersistentConnectId(), mqttRrpcRegisterRequest, new IConnectRrpcListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.c.4
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onReceived(ARequest aRequest, IConnectRrpcHandle iConnectRrpcHandle) {
                ALog.d("SubDeviceChannelImpl", "setDeleteListener onReceived() called with: aRequest = [" + aRequest + "], iConnectRrpcHandle = [" + iConnectRrpcHandle + "]");
                c.this.f15385b.loginState = SubDeviceLoginState.OFFLINE;
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onReceived(aRequest, iConnectRrpcHandle);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onResponseFailed(ARequest aRequest, AError aError3) {
                String str;
                StringBuilder sb3 = new StringBuilder("setDeleteListeneronResponseFailed() called with: aRequest = [");
                sb3.append(aRequest);
                sb3.append("], aError = [");
                if (aError3 == null) {
                    str = null;
                } else {
                    str = aError3.getCode() + aError3.getMsg();
                }
                sb3.append(str);
                sb3.append("]");
                ALog.d("SubDeviceChannelImpl", sb3.toString());
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onSubscribeFailed(aRequest, aError3);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onResponseSuccess(ARequest aRequest) {
                ALog.d("SubDeviceChannelImpl", "setDeleteListener onResponseSuccess() called with: aRequest = [" + aRequest + "]");
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onResponseSuccess(aRequest);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onSubscribeFailed(ARequest aRequest, AError aError3) {
                ALog.d("SubDeviceChannelImpl", "setDeleteListener onSubscribeFailed() called with: aRequest = [" + aRequest + "], aError = [" + aError3 + "]");
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onSubscribeFailed(aRequest, aError3);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onSubscribeSuccess(ARequest aRequest) {
                ALog.d("SubDeviceChannelImpl", "setDeleteListener onSubscribeSuccess() called with: aRequest = [" + aRequest + "]");
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onSubscribeSuccess(aRequest);
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel
    public void setDisableListener(final IConnectRrpcListener iConnectRrpcListener) {
        SubDeviceInfo subDeviceInfo;
        PersistentConnectConfig persistentConnectConfig = this.f15384a;
        if (persistentConnectConfig == null || !a(persistentConnectConfig) || (subDeviceInfo = this.f15385b) == null || !subDeviceInfo.checkValid()) {
            return;
        }
        if (a() != ConnectState.CONNECTED) {
            if (iConnectRrpcListener != null) {
                AError aError = new AError();
                aError.setCode(4101);
                iConnectRrpcListener.onSubscribeFailed(null, aError);
                return;
            }
            return;
        }
        if (this.f15385b.loginState == SubDeviceLoginState.OFFLINE) {
            AError aError2 = new AError();
            aError2.setCode(1101000);
            aError2.setMsg("SubDevice offline.");
            iConnectRrpcListener.onSubscribeFailed(null, aError2);
            return;
        }
        MqttRrpcRegisterRequest mqttRrpcRegisterRequest = new MqttRrpcRegisterRequest();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(this.f15385b.productKey);
        sb2.append("/");
        mqttRrpcRegisterRequest.topic = d1.p(this.f15385b.deviceName, "/thing/disable", sb2);
        mqttRrpcRegisterRequest.replyTopic = d1.p(mqttRrpcRegisterRequest.topic, TmpConstant.URI_TOPIC_REPLY_POST, new StringBuilder());
        ConnectSDK.getInstance().subscribeRrpc(ConnectSDK.getInstance().getPersistentConnectId(), mqttRrpcRegisterRequest, new IConnectRrpcListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.c.3
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onReceived(ARequest aRequest, IConnectRrpcHandle iConnectRrpcHandle) {
                ALog.d("SubDeviceChannelImpl", "setDisableListener onReceived() called with: aRequest = [" + aRequest + "], iConnectRrpcHandle = [" + iConnectRrpcHandle + "]");
                c.this.f15385b.loginState = SubDeviceLoginState.OFFLINE;
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onReceived(aRequest, iConnectRrpcHandle);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onResponseFailed(ARequest aRequest, AError aError3) {
                String str;
                StringBuilder sb3 = new StringBuilder("setDisableListener onResponseFailed() called with: aRequest = [");
                sb3.append(aRequest);
                sb3.append("], aError = [");
                if (aError3 == null) {
                    str = null;
                } else {
                    str = aError3.getCode() + aError3.getMsg();
                }
                sb3.append(str);
                sb3.append("]");
                ALog.d("SubDeviceChannelImpl", sb3.toString());
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onSubscribeFailed(aRequest, aError3);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onResponseSuccess(ARequest aRequest) {
                ALog.d("SubDeviceChannelImpl", "setDisableListener onResponseSuccess() called with: aRequest = [" + aRequest + "]");
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onResponseSuccess(aRequest);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onSubscribeFailed(ARequest aRequest, AError aError3) {
                ALog.d("SubDeviceChannelImpl", "setDisableListener onSubscribeFailed() called with: aRequest = [" + aRequest + "], aError = [" + aError3 + "]");
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onSubscribeFailed(aRequest, aError3);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
            public void onSubscribeSuccess(ARequest aRequest) {
                ALog.d("SubDeviceChannelImpl", "setDisableListener onSubscribeSuccess() called with: aRequest = [" + aRequest + "]");
                IConnectRrpcListener iConnectRrpcListener2 = iConnectRrpcListener;
                if (iConnectRrpcListener2 != null) {
                    iConnectRrpcListener2.onSubscribeSuccess(aRequest);
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel
    public void subscribe(String str, final ISubDeviceActionListener iSubDeviceActionListener) {
        SubDeviceInfo subDeviceInfo;
        SubDeviceInfo subDeviceInfo2;
        PersistentConnectConfig persistentConnectConfig = this.f15384a;
        if (persistentConnectConfig == null || !a(persistentConnectConfig) || (subDeviceInfo = this.f15385b) == null || !subDeviceInfo.checkValid() || TextUtils.isEmpty(str)) {
            return;
        }
        if (a() != ConnectState.CONNECTED) {
            if (iSubDeviceActionListener != null) {
                AError aError = new AError();
                aError.setCode(4101);
                iSubDeviceActionListener.onFailed(aError);
                return;
            }
            return;
        }
        if (this.f15385b.loginState == SubDeviceLoginState.OFFLINE) {
            AError aError2 = new AError();
            aError2.setCode(1101006);
            aError2.setMsg("SubDevice offline.");
            iSubDeviceActionListener.onFailed(aError2);
            return;
        }
        if (!str.startsWith("/sys/") && !str.startsWith("/ota/") && (subDeviceInfo2 = this.f15385b) != null && subDeviceInfo2.checkValid()) {
            StringBuilder sb2 = new StringBuilder("/sys/");
            sb2.append(this.f15385b.productKey);
            sb2.append("/");
            str = o.u(sb2, this.f15385b.deviceName, "/", str).replace("//", "/");
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectSubscribeListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.c.6
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError3) {
                ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                if (iSubDeviceActionListener2 != null) {
                    iSubDeviceActionListener2.onFailed(aError3);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                if (iSubDeviceActionListener2 != null) {
                    iSubDeviceActionListener2.onSuccess();
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel
    public void unSubscribe(String str, final ISubDeviceActionListener iSubDeviceActionListener) {
        SubDeviceInfo subDeviceInfo;
        SubDeviceInfo subDeviceInfo2;
        PersistentConnectConfig persistentConnectConfig = this.f15384a;
        if (persistentConnectConfig == null || !a(persistentConnectConfig) || (subDeviceInfo = this.f15385b) == null || !subDeviceInfo.checkValid() || TextUtils.isEmpty(str)) {
            return;
        }
        if (a() != ConnectState.CONNECTED) {
            if (iSubDeviceActionListener != null) {
                AError aError = new AError();
                aError.setCode(4101);
                iSubDeviceActionListener.onFailed(aError);
                return;
            }
            return;
        }
        if (this.f15385b.loginState == SubDeviceLoginState.OFFLINE) {
            AError aError2 = new AError();
            aError2.setCode(1101008);
            aError2.setMsg("SubDevice offline.");
            iSubDeviceActionListener.onFailed(aError2);
            return;
        }
        if (!str.startsWith("/sys/") && !str.startsWith("/ota/") && (subDeviceInfo2 = this.f15385b) != null && subDeviceInfo2.checkValid()) {
            StringBuilder sb2 = new StringBuilder("/sys/");
            sb2.append(this.f15385b.productKey);
            sb2.append("/");
            str = o.u(sb2, this.f15385b.deviceName, "/", str).replace("//", "/");
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        ConnectSDK.getInstance().unsubscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectUnscribeListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.c.7
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError3) {
                ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                if (iSubDeviceActionListener2 != null) {
                    iSubDeviceActionListener2.onFailed(aError3);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                if (iSubDeviceActionListener2 != null) {
                    iSubDeviceActionListener2.onSuccess();
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel
    public void uploadData(String str, String str2, final ISubDeviceActionListener iSubDeviceActionListener) {
        SubDeviceInfo subDeviceInfo;
        PersistentConnectConfig persistentConnectConfig = this.f15384a;
        if (persistentConnectConfig == null || !a(persistentConnectConfig) || (subDeviceInfo = this.f15385b) == null || !subDeviceInfo.checkValid()) {
            return;
        }
        if (a() != ConnectState.CONNECTED) {
            if (iSubDeviceActionListener != null) {
                AError aError = new AError();
                aError.setCode(4101);
                iSubDeviceActionListener.onFailed(aError);
                return;
            }
            return;
        }
        if (this.f15385b.loginState == SubDeviceLoginState.OFFLINE) {
            AError aError2 = new AError();
            aError2.setCode(1101004);
            aError2.setMsg("SubDevice offline.");
            iSubDeviceActionListener.onFailed(aError2);
            return;
        }
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.isRPC = false;
        mqttPublishRequest.topic = str;
        mqttPublishRequest.payloadObj = str2;
        ConnectSDK.getInstance().send(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.c.5
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError3) {
                ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                if (iSubDeviceActionListener2 != null) {
                    iSubDeviceActionListener2.onFailed(aError3);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                ALog.d("SubDeviceChannelImpl", "uploadData(), onSuceess");
                ISubDeviceActionListener iSubDeviceActionListener2 = iSubDeviceActionListener;
                if (iSubDeviceActionListener2 != null) {
                    iSubDeviceActionListener2.onSuccess();
                }
            }
        });
    }

    private ConnectState a() {
        return ConnectSDK.getInstance().getConnectState(ConnectSDK.getInstance().getPersistentConnectId());
    }

    private boolean a(PersistentConnectConfig persistentConnectConfig) {
        return (persistentConnectConfig == null || TextUtils.isEmpty(persistentConnectConfig.productKey) || TextUtils.isEmpty(persistentConnectConfig.deviceName)) ? false : true;
    }
}
