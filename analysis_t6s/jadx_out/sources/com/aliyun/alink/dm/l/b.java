package com.aliyun.alink.dm.l;

import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.aliyun.alink.dm.api.DMConfigParams;
import com.aliyun.alink.dm.api.DeviceInfo;
import com.aliyun.alink.dm.model.RequestModel;
import com.aliyun.alink.dm.model.ResponseModel;
import com.aliyun.alink.dm.o.d;
import com.aliyun.alink.dm.o.e;
import com.aliyun.alink.linksdk.alcs.api.utils.ErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPContext;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPRequest;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPResponse;
import com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPReqHandler;
import com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPResHandler;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f14866e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f14867a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AlcsCoAPRequest f14868b = null;
    private String c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f14869d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14870f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicBoolean f14871g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicBoolean f14872h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IAlcsCoAPReqHandler f14873i = new IAlcsCoAPReqHandler() { // from class: com.aliyun.alink.dm.l.b.2
        @Override // com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPReqHandler
        public void onReqComplete(AlcsCoAPContext alcsCoAPContext, int i3, AlcsCoAPResponse alcsCoAPResponse) {
            try {
                ResponseModel responseModel = (ResponseModel) JSON.parseObject(alcsCoAPResponse.getPayloadString(), new TypeReference<ResponseModel<String>>() { // from class: com.aliyun.alink.dm.l.b.2.1
                }.getType(), new Feature[0]);
                com.aliyun.alink.dm.k.a.a("TokenBizImpl", "onReqComplete receive ack payload=" + alcsCoAPResponse.getPayloadString());
                if (responseModel != null && ErrorCode.UNKNOWN_SUCCESS_CODE.equals(responseModel.code) && b.this.f14870f) {
                    com.aliyun.alink.dm.k.a.a("TokenBizImpl", "onReqComplete acked token=" + b.f14866e);
                    b.this.f14870f = false;
                    if (b.f14866e != null) {
                        b.f14866e.a(false);
                    }
                }
            } catch (Exception unused) {
            }
        }
    };
    private IAlcsCoAPResHandler j = new IAlcsCoAPResHandler() { // from class: com.aliyun.alink.dm.l.b.3
        @Override // com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPResHandler
        public void onRecRequest(AlcsCoAPContext alcsCoAPContext, final AlcsCoAPRequest alcsCoAPRequest) {
            String str;
            try {
                RequestModel requestModel = (RequestModel) JSON.parseObject(alcsCoAPRequest.getPayloadString(), new TypeReference<RequestModel<DeviceInfo>>() { // from class: com.aliyun.alink.dm.l.b.3.1
                }.getType(), new Feature[0]);
                if (requestModel != null && (str = requestModel.method) != null && "device.info.get".equals(str)) {
                    if (b.this.f14872h.get()) {
                        b.this.a(new IConnectSendListener() { // from class: com.aliyun.alink.dm.l.b.3.2
                            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                            public void onFailure(ARequest aRequest, AError aError) {
                                com.aliyun.alink.dm.k.a.c("TokenBizImpl", "onFailure aRequest==" + aRequest + ",aError=" + aError);
                            }

                            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                            public void onResponse(ARequest aRequest, AResponse aResponse) {
                                com.aliyun.alink.dm.k.a.a("TokenBizImpl", "onResponse tokenWrapper=" + b.f14866e);
                                if (b.this.a(b.f14866e)) {
                                    b.this.a(alcsCoAPRequest, b.f14866e);
                                    return;
                                }
                                com.aliyun.alink.dm.k.a.d("TokenBizImpl", "onResponse token invalid, return." + b.f14866e);
                            }
                        });
                        return;
                    } else {
                        com.aliyun.alink.dm.k.a.b("TokenBizImpl", "onRecRequest device resetting or deinited, return");
                        return;
                    }
                }
                com.aliyun.alink.dm.k.a.a("TokenBizImpl", "invalid message.");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    };

    public b() {
        f14866e = new c();
    }

    private String c() {
        StringBuilder sbW = o.w((com.aliyun.alink.dm.f.a.a() == null || com.aliyun.alink.dm.f.a.a().d() == null) ? "" : com.aliyun.alink.dm.f.a.a().d().deviceSecret);
        sbW.append(e.a(32));
        try {
            return e.a(sbW.toString().getBytes(), "SHA256");
        } catch (NoSuchAlgorithmException e10) {
            com.aliyun.alink.dm.k.a.a("TokenBizImpl", "sha256 random failed." + e10);
            return e.a(32);
        }
    }

    @Override // com.aliyun.alink.dm.l.a
    public void a(DMConfigParams dMConfigParams) {
        if (dMConfigParams == null || dMConfigParams.enableLocalCommunication) {
            com.aliyun.alink.dm.k.a.b("TokenBizImpl", "init enableNotify=true.");
            com.aliyun.alink.dm.coap.b.a().a(this.j);
            this.f14872h.set(true);
        } else {
            com.aliyun.alink.dm.coap.b.a().b(this.j);
            com.aliyun.alink.dm.k.a.b("TokenBizImpl", "init enableNotify=false.");
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.util.HashMap] */
    @Override // com.aliyun.alink.dm.l.a
    public void a(final IConnectSendListener iConnectSendListener) {
        com.aliyun.alink.dm.k.a.b("TokenBizImpl", "tokenPost() called");
        if (com.aliyun.alink.dm.f.a.a().d() == null) {
            return;
        }
        if (!this.f14872h.get()) {
            com.aliyun.alink.dm.k.a.a("TokenBizImpl", "tokenPost return, not allowed to response.");
            if (iConnectSendListener != null) {
                iConnectSendListener.onResponse(null, null);
                return;
            }
            return;
        }
        if (a(f14866e)) {
            com.aliyun.alink.dm.k.a.a("TokenBizImpl", "tokenPost return, already have a valid token.");
            if (iConnectSendListener != null) {
                iConnectSendListener.onResponse(null, null);
                return;
            }
            return;
        }
        final String strC = c();
        RequestModel requestModel = new RequestModel();
        requestModel.f14889id = String.valueOf(com.aliyun.alink.dm.o.c.a());
        requestModel.version = "1.0";
        requestModel.method = com.aliyun.alink.dm.d.a.f14847q;
        ?? map = new HashMap();
        map.put("token", strC);
        requestModel.params = map;
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.isRPC = false;
        mqttPublishRequest.topic = com.aliyun.alink.dm.d.a.f14846p.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, com.aliyun.alink.dm.f.a.a().d().productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, com.aliyun.alink.dm.f.a.a().d().deviceName);
        mqttPublishRequest.payloadObj = requestModel.toString();
        ConnectSDK.getInstance().send(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.dm.l.b.1
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                com.aliyun.alink.dm.k.a.a("TokenBizImpl", "onFailure() called with: aRequest = [" + aRequest + "], aError = [" + aError + "]");
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onFailure(aRequest, aError);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                StringBuilder sb2 = new StringBuilder("onResponse() called with: aRequest = [");
                sb2.append(aRequest);
                sb2.append("], aResponse = [");
                sb2.append(aResponse == null ? null : aResponse.data);
                sb2.append("]");
                com.aliyun.alink.dm.k.a.a("TokenBizImpl", sb2.toString());
                if (b.f14866e != null && b.this.a(b.f14866e) && b.this.f14870f) {
                    com.aliyun.alink.dm.k.a.c("TokenBizImpl", "onResponse tokenWrapper=" + b.f14866e);
                } else {
                    b.f14866e.a(System.currentTimeMillis());
                    b.f14866e.a(strC);
                    b.f14866e.a(true);
                }
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onResponse(aRequest, aResponse);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AlcsCoAPRequest alcsCoAPRequest, c cVar) {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        if (deviceInfoD == null || cVar == null) {
            return;
        }
        AlcsCoAPResponse alcsCoAPResponseCreateResponse = AlcsCoAPResponse.createResponse(alcsCoAPRequest, AlcsCoAPConstant.ResponseCode._UNKNOWN_SUCCESS_CODE);
        alcsCoAPResponseCreateResponse.setToken(alcsCoAPRequest.getToken());
        alcsCoAPResponseCreateResponse.setMID(alcsCoAPRequest.getMID());
        if (this.f14869d == null) {
            this.f14869d = d.a("wlan0", com.aliyun.alink.dm.f.a.a().c());
        }
        if (this.c == null) {
            this.c = d.a(com.aliyun.alink.dm.f.a.a().c());
        }
        String strReplace = com.aliyun.alink.dm.d.a.f14832E.replace(com.aliyun.alink.dm.d.a.f14851u, "123").replace(com.aliyun.alink.dm.d.a.f14828A, String.valueOf(45000 - (System.currentTimeMillis() - cVar.b()))).replace(com.aliyun.alink.dm.d.a.f14852v, deviceInfoD.productKey).replace(com.aliyun.alink.dm.d.a.w, deviceInfoD.deviceName);
        String str = com.aliyun.alink.dm.d.a.x;
        String str2 = this.f14869d;
        if (str2 == null) {
            str2 = "";
        }
        String strReplace2 = strReplace.replace(str, str2);
        String str3 = com.aliyun.alink.dm.d.a.f14853y;
        String str4 = this.c;
        alcsCoAPResponseCreateResponse.setPayload(strReplace2.replace(str3, str4 != null ? str4 : "").replace(com.aliyun.alink.dm.d.a.f14854z, cVar.a()));
        com.aliyun.alink.dm.k.a.b("TokenBizImpl", "ack token=" + alcsCoAPRequest.getTokenString() + ",msgId=" + alcsCoAPRequest.getMID());
        com.aliyun.alink.dm.coap.b.a().a(alcsCoAPResponseCreateResponse);
        cVar.a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(c cVar) {
        if (cVar == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = jCurrentTimeMillis - cVar.b();
        com.aliyun.alink.dm.k.a.a("TokenBizImpl", "isValidToken token=" + cVar + ",differ=" + jB + ",currentTime=" + jCurrentTimeMillis);
        return cVar.c() && cVar.b() > 0 && jB < 45000 && jB > -1;
    }

    public void a(boolean z10) {
        this.f14872h.set(z10);
    }

    public void a() {
        this.f14871g.set(true);
        c cVar = f14866e;
        if (cVar != null) {
            cVar.a(false);
        }
        this.f14870f = false;
        com.aliyun.alink.dm.coap.b.a().b(this.j);
        a(true);
    }
}
