package com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send;

import com.aliyun.alink.linksdk.channel.core.base.AError;
import com.aliyun.alink.linksdk.channel.core.base.ARequest;
import com.aliyun.alink.linksdk.channel.core.base.AResponse;
import com.aliyun.alink.linksdk.channel.core.base.ASend;
import com.aliyun.alink.linksdk.channel.core.base.IOnCallListener;
import com.aliyun.alink.linksdk.channel.core.base.ISendStatus;
import com.aliyun.alink.linksdk.channel.core.persistent.BadNetworkException;
import com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttPublishRequest;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttSubscribeRequest;
import com.aliyun.alink.linksdk.tools.ThreadTools;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import java.util.HashMap;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends ASend implements IMqttActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOnSubscribeListener f15339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, String> f15340b;

    public b(ARequest aRequest, IOnCallListener iOnCallListener) {
        super(aRequest, iOnCallListener);
        this.f15339a = null;
        this.f15340b = new HashMap<>();
        a(MqttSendStatus.waitingToSend);
    }

    public void a(MqttSendStatus mqttSendStatus) {
        this.status = mqttSendStatus;
    }

    public IOnSubscribeListener b() {
        return this.f15339a;
    }

    @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
    public void onFailure(IMqttToken iMqttToken, Throwable th) {
        String str;
        int i3;
        byte b10;
        byte b11;
        if (th != null) {
            str = th.getClass() + ", msg:" + th.getMessage();
        } else {
            str = "MqttNet send failed: unknown error";
        }
        a(MqttSendStatus.completed);
        ARequest aRequest = this.request;
        if (aRequest instanceof MqttSubscribeRequest) {
            if (th instanceof BadNetworkException) {
                b11 = 6;
                i3 = 4101;
            } else {
                b11 = 5;
                i3 = 4201;
            }
            IOnSubscribeListener iOnSubscribeListener = this.f15339a;
            if (iOnSubscribeListener != null) {
                if (iOnSubscribeListener.needUISafety()) {
                    ThreadTools.runOnUiThread(new d(this, b11, str));
                } else if (b11 == 6) {
                    AError aError = new AError();
                    aError.setCode(4101);
                    this.f15339a.onFailed(((MqttSubscribeRequest) this.request).topic, aError);
                } else {
                    AError aError2 = new AError();
                    aError2.setCode(4201);
                    aError2.setMsg(str);
                    this.f15339a.onFailed(((MqttSubscribeRequest) this.request).topic, aError2);
                }
            }
        } else if (aRequest instanceof MqttPublishRequest) {
            if (th instanceof BadNetworkException) {
                b10 = 3;
                i3 = 4101;
            } else {
                b10 = 2;
                i3 = 4201;
            }
            IOnCallListener iOnCallListener = this.listener;
            if (iOnCallListener != null) {
                if (iOnCallListener.needUISafety()) {
                    ThreadTools.runOnUiThread(new d(this, b10, str));
                } else if (b10 == 3) {
                    AError aError3 = new AError();
                    aError3.setCode(4101);
                    this.listener.onFailed(this.request, aError3);
                } else {
                    AError aError4 = new AError();
                    aError4.setCode(4201);
                    aError4.setMsg(str);
                    this.listener.onFailed(this.request, aError4);
                }
            }
        } else {
            i3 = 0;
        }
        a("endTime-send", String.valueOf(System.currentTimeMillis()));
        a(AUserTrack.UTKEY_ERROR_CODE, String.valueOf(i3));
        com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-send", this.f15340b);
    }

    @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
    public void onSuccess(IMqttToken iMqttToken) {
        ARequest aRequest = this.request;
        boolean z10 = true;
        if (!(aRequest instanceof MqttSubscribeRequest)) {
            if (aRequest instanceof MqttPublishRequest) {
                if (!((MqttPublishRequest) aRequest).isRPC) {
                    a(MqttSendStatus.completed);
                    IOnCallListener iOnCallListener = this.listener;
                    if (iOnCallListener != null) {
                        if (iOnCallListener.needUISafety()) {
                            ThreadTools.runOnUiThread(new d(this, (byte) 1, null));
                        } else {
                            this.listener.onSuccess(this.request, this.response);
                        }
                    }
                    a("endTime-send", String.valueOf(System.currentTimeMillis()));
                    com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-send", this.f15340b);
                    return;
                }
                ISendStatus iSendStatus = this.status;
                if (iSendStatus == MqttSendStatus.waitingToSubReply) {
                    a(MqttSendStatus.subReplyed);
                    a("endTime-send", String.valueOf(System.currentTimeMillis()));
                    com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-send", this.f15340b);
                    new c().asyncSend(this);
                    return;
                }
                if (iSendStatus == MqttSendStatus.waitingToPublish) {
                    a(MqttSendStatus.published);
                    a("endTime-send", String.valueOf(System.currentTimeMillis()));
                    com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-send", this.f15340b);
                    return;
                }
                return;
            }
            return;
        }
        a(MqttSendStatus.completed);
        try {
            if (iMqttToken.getGrantedQos()[0] == 128) {
                z10 = false;
            }
        } catch (Exception unused) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttSend", "onSuccess(),getGrantedQos");
        }
        IOnSubscribeListener iOnSubscribeListener = this.f15339a;
        if (iOnSubscribeListener == null) {
            a("endTime-send", String.valueOf(System.currentTimeMillis()));
            com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-send", this.f15340b);
            return;
        }
        if (iOnSubscribeListener.needUISafety()) {
            a("endTime-send", String.valueOf(System.currentTimeMillis()));
            if (z10) {
                ThreadTools.runOnUiThread(new d(this, (byte) 4, null));
            } else {
                a(AUserTrack.UTKEY_ERROR_CODE, String.valueOf(4201));
                ThreadTools.runOnUiThread(new d(this, (byte) 5, "subACK Failure"));
            }
            com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-send", this.f15340b);
            return;
        }
        if (z10) {
            this.f15339a.onSuccess(((MqttSubscribeRequest) this.request).topic);
            a("endTime-send", String.valueOf(System.currentTimeMillis()));
            com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-send", this.f15340b);
            return;
        }
        AError aError = new AError();
        aError.setCode(4103);
        aError.setMsg("subACK Failure");
        this.f15339a.onFailed(((MqttSubscribeRequest) this.request).topic, aError);
        a("endTime-send", String.valueOf(System.currentTimeMillis()));
        a(AUserTrack.UTKEY_ERROR_CODE, String.valueOf(4103));
        com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-send", this.f15340b);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.base.ASend
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public MqttSendStatus getStatus() {
        return (MqttSendStatus) this.status;
    }

    public void a(String str, String str2) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttSend", androidx.media3.common.d.i("addTrackData() called with: key = [", str, "], value = [", str2, "]"));
        HashMap<String, String> map = this.f15340b;
        if (map != null) {
            map.put(str, str2);
        }
    }

    public b(ARequest aRequest, IOnSubscribeListener iOnSubscribeListener) {
        super(aRequest, null);
        this.f15339a = null;
        this.f15340b = new HashMap<>();
        this.f15339a = iOnSubscribeListener;
        a(MqttSendStatus.waitingToSend);
    }

    public void a(String str, MqttMessage mqttMessage) {
        StringBuilder sbS = D0.c.s("rpcMessageArrived(), topic =", str, " msg =");
        sbS.append(mqttMessage.toString());
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttSend", sbS.toString());
        ARequest aRequest = this.request;
        if (aRequest instanceof MqttPublishRequest) {
            MqttPublishRequest mqttPublishRequest = (MqttPublishRequest) aRequest;
            if (mqttPublishRequest.isRPC) {
                ISendStatus iSendStatus = this.status;
                if ((iSendStatus == MqttSendStatus.published || iSendStatus == MqttSendStatus.waitingToPublish) && str.equals(mqttPublishRequest.replyTopic)) {
                    com.aliyun.alink.linksdk.channel.core.b.a.a("MqttSend", "messageArrived(), match!");
                    a(MqttSendStatus.completed);
                    if (this.response == null) {
                        this.response = new AResponse();
                    }
                    this.response.data = mqttMessage.toString();
                    IOnCallListener iOnCallListener = this.listener;
                    if (iOnCallListener != null) {
                        if (iOnCallListener.needUISafety()) {
                            ThreadTools.runOnUiThread(new d(this, (byte) 1, null));
                        } else {
                            this.listener.onSuccess(this.request, this.response);
                        }
                    }
                }
            }
        }
    }
}
