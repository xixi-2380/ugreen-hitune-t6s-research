package com.aliyun.alink.dm.ota;

import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.aliyun.alink.dm.api.DeviceInfo;
import com.aliyun.alink.dm.api.IOta;
import com.aliyun.alink.dm.api.OtaInfo;
import com.aliyun.alink.dm.api.ResultCallback;
import com.aliyun.alink.dm.model.ResponseModel;
import com.aliyun.alink.dm.o.c;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttSubscribeRequest;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSubscribeListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectUnscribeListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements IOta {
    private com.aliyun.alink.dm.c.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.aliyun.alink.dm.ota.a f14923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IConnectNotifyListener f14924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IConnectNotifyListener f14925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IOta.OtaListener f14926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IOta.OtaConfig f14927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14928i = 0;
    private Boolean j = Boolean.FALSE;
    private int k = 1440;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14929l = 60;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AtomicBoolean f14921a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f14922b = 15;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a implements IOta.OtaResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f14950b;
        private Map c;

        public a(int i3, Object obj) {
            this(i3, obj, null);
        }

        @Override // com.aliyun.alink.dm.api.IOta.OtaResult
        public Object getData() {
            return this.f14950b;
        }

        @Override // com.aliyun.alink.dm.api.IOta.OtaResult
        public int getErrorCode() {
            return this.f14949a;
        }

        @Override // com.aliyun.alink.dm.api.IOta.OtaResult
        public Map getExtData() {
            return this.c;
        }

        public a(int i3, Object obj, Map map) {
            this.f14949a = i3;
            this.f14950b = obj;
            this.c = map;
        }
    }

    public b() {
        a();
    }

    private String g() {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        return "/ota/device/upgrade/" + deviceInfoD.productKey + "/" + deviceInfoD.deviceName;
    }

    private String h() {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(deviceInfoD.productKey);
        sb2.append("/");
        return d1.p(deviceInfoD.deviceName, "/thing/ota/firmware/get_reply", sb2);
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void activeRetry() {
        com.aliyun.alink.dm.ota.a aVar = this.f14923d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public boolean e() {
        if (this.f14925f != null) {
            ALog.w("OtaImpl", "has subscribed.");
            return false;
        }
        final String strH = h();
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = strH;
        mqttSubscribeRequest.isSubscribe = true;
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectSubscribeListener() { // from class: com.aliyun.alink.dm.ota.b.8
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError) {
                ALog.w("OtaImpl", "subscribe onFailure topic:" + strH + ", error=" + com.aliyun.alink.dm.c.a.a().b(aError));
                b.this.f14926g.onOtaProgress(2, new a(1, ""));
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                d.C(new StringBuilder("subscribe success topic:"), strH, "OtaImpl");
                b.this.f14926g.onOtaProgress(2, new a(0, ""));
            }
        });
        this.f14925f = new IConnectNotifyListener() { // from class: com.aliyun.alink.dm.ota.b.9
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
            public void onConnectStateChange(String str, ConnectState connectState) {
                ALog.d("OtaImpl", "onConnectStateChange connectState:" + connectState);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
            public void onNotify(String str, String str2, AMessage aMessage) {
                StringBuilder sbO = d.o("onNotify success s:", str, " s1:", str2, " aMessage:");
                sbO.append(aMessage.data);
                sbO.append(" pulllist:");
                sbO.append(b.this.f14925f);
                ALog.i("OtaImpl", sbO.toString());
                Object obj = aMessage.data;
                if (obj == null || !(obj instanceof byte[])) {
                    b.this.f14926g.onOtaProgress(3, new a(1, ""));
                    return;
                }
                String str3 = new String((byte[]) obj);
                ALog.d("OtaImpl", "onNotify response:".concat(str3));
                try {
                    ResponseModel responseModel = (ResponseModel) JSON.parseObject(str3, new TypeReference<ResponseModel<OtaInfo>>() { // from class: com.aliyun.alink.dm.ota.b.9.1
                    }.getType(), new Feature[0]);
                    if (responseModel == null) {
                        b.this.f14926g.onOtaProgress(3, new a(1, ""));
                    } else if (true == b.this.f14926g.onOtaProgress(3, new a(0, responseModel.data))) {
                        b bVar = b.this;
                        bVar.a(bVar.f14927h.otaFile.getPath(), (OtaInfo) responseModel.data);
                    }
                } catch (Exception e10) {
                    b.this.f14926g.onOtaProgress(3, new a(1, e10));
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
            public boolean shouldHandle(String str, String str2) {
                d.z("shouldHandle s:", str, " s1:", str2, "OtaImpl");
                return strH.equalsIgnoreCase(str2);
            }
        };
        ConnectSDK.getInstance().registerNofityListener(ConnectSDK.getInstance().getPersistentConnectId(), this.f14925f);
        return true;
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void enableContinuousDownload(Boolean bool) {
        this.j = bool;
        com.aliyun.alink.dm.ota.a aVar = this.f14923d;
        if (aVar != null) {
            aVar.a(bool);
        }
    }

    public boolean f() {
        if (this.f14925f == null) {
            ALog.w("OtaImpl", "un match active OTA subscribe/unsubscribe");
            return false;
        }
        String strH = h();
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = strH;
        mqttSubscribeRequest.isSubscribe = false;
        ConnectSDK.getInstance().unsubscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectUnscribeListener() { // from class: com.aliyun.alink.dm.ota.b.10
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError) {
                ALog.w("OtaImpl", "unsubscribe onFailure error=" + com.aliyun.alink.dm.c.a.a().b(aError));
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                ALog.d("OtaImpl", "unsubscribe active OTA onSuccess");
            }
        });
        ConnectSDK.getInstance().unregisterNofityListener(this.f14925f);
        this.f14925f = null;
        return true;
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void reportModuleProgress(int i3, String str, String str2, ResultCallback<String> resultCallback) {
        a(i3, str, str2, resultCallback);
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void reportModuleVersion(String str, String str2, ResultCallback<String> resultCallback) {
        a(str, str2, (IOta.OtaListener) null, resultCallback);
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void reportProgress(int i3, String str, ResultCallback<String> resultCallback) {
        a(i3, (String) null, str, resultCallback);
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void reportVersion(String str, ResultCallback<String> resultCallback) {
        a(str, (String) null, (IOta.OtaListener) null, resultCallback);
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public int setHttpRecvTimeoutInS(int i3) {
        if (i3 < 0) {
            ALog.e("OtaImpl", "invalid http recv timeout");
            return -1;
        }
        this.f14928i = i3;
        com.aliyun.alink.dm.ota.a aVar = this.f14923d;
        if (aVar == null) {
            return 0;
        }
        aVar.a(i3 * 1000);
        return 0;
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public int setRetryParams(int i3, int i10) {
        if (i3 < 0 || i10 <= 0) {
            ALog.e("OtaImpl", "invalid retry interval or count");
            return -1;
        }
        this.k = i3;
        this.f14929l = i10;
        com.aliyun.alink.dm.ota.a aVar = this.f14923d;
        if (aVar == null) {
            return 0;
        }
        aVar.a(i3, i10);
        return 0;
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void subOtaTopics() {
        b();
        e();
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void tryGetOtaFirmware(String str) {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(deviceInfoD.productKey);
        sb2.append("/");
        String strP = d1.p(deviceInfoD.deviceName, "/thing/ota/firmware/get", sb2);
        HashMap map = new HashMap();
        map.put("id", Integer.valueOf(c.a()));
        map.put("version", "1.0");
        HashMap map2 = new HashMap();
        map2.put("module", str);
        map.put("params", map2);
        String string = new JSONObject(map).toString();
        ALog.d("OtaImpl", "active ota topic:" + strP);
        ALog.d("OtaImpl", "active ota data :" + string);
        this.c.a(strP, string, new IConnectSendListener() { // from class: com.aliyun.alink.dm.ota.b.2
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.w("OtaImpl", "request active ota onFailure");
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                ALog.d("OtaImpl", "request active ota success. aResponse:" + aResponse.data);
            }
        });
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void tryStartOta(IOta.OtaConfig otaConfig, IOta.OtaListener otaListener) {
        synchronized (this) {
            ALog.i("OtaImpl", "tryStartOta " + this);
            this.f14927h = otaConfig;
            this.f14926g = otaListener;
            a(otaConfig.deviceVersion, (String) null, otaListener, (ResultCallback<String>) null);
            b();
            e();
        }
    }

    @Override // com.aliyun.alink.dm.api.IOta
    public void tryStopOta() {
        File file;
        synchronized (this) {
            try {
                ALog.d("OtaImpl", "tryStopOta");
                c();
                f();
                d();
                IOta.OtaConfig otaConfig = this.f14927h;
                if (otaConfig != null && (file = otaConfig.otaFile) != null) {
                    file.delete();
                }
                this.f14927h = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        this.c = com.aliyun.alink.dm.c.a.a();
    }

    public boolean b() {
        if (this.f14924e != null) {
            ALog.w("OtaImpl", "has subscribed.");
            return false;
        }
        final String strG = g();
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = strG;
        mqttSubscribeRequest.isSubscribe = true;
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectSubscribeListener() { // from class: com.aliyun.alink.dm.ota.b.3
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError) {
                ALog.w("OtaImpl", "subscribe onFailure topic:" + strG + ", error=" + com.aliyun.alink.dm.c.a.a().b(aError));
                b.this.f14926g.onOtaProgress(2, new a(1, ""));
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                d.C(new StringBuilder("subscribe success topic:"), strG, "OtaImpl");
                b.this.f14926g.onOtaProgress(2, new a(0, ""));
            }
        });
        this.f14924e = new IConnectNotifyListener() { // from class: com.aliyun.alink.dm.ota.b.4
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
            public void onConnectStateChange(String str, ConnectState connectState) {
                ALog.d("OtaImpl", "onConnectStateChange connectState:" + connectState);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
            public void onNotify(String str, String str2, AMessage aMessage) {
                StringBuilder sbO = d.o("onNotify success s:", str, " s1:", str2, " aMessage:");
                sbO.append(aMessage.data);
                sbO.append(" pushlst:");
                sbO.append(b.this.f14924e);
                ALog.i("OtaImpl", sbO.toString());
                Object obj = aMessage.data;
                if (obj == null || !(obj instanceof byte[])) {
                    b.this.f14926g.onOtaProgress(3, new a(1, ""));
                    return;
                }
                String str3 = new String((byte[]) obj);
                ALog.d("OtaImpl", "onNotify response:".concat(str3));
                try {
                    ResponseModel responseModel = (ResponseModel) JSON.parseObject(str3, new TypeReference<ResponseModel<OtaInfo>>() { // from class: com.aliyun.alink.dm.ota.b.4.1
                    }.getType(), new Feature[0]);
                    if (responseModel == null) {
                        b.this.f14926g.onOtaProgress(3, new a(1, ""));
                    } else if (true == b.this.f14926g.onOtaProgress(3, new a(0, responseModel.data))) {
                        b bVar = b.this;
                        bVar.a(bVar.f14927h.otaFile.getPath(), (OtaInfo) responseModel.data);
                    }
                } catch (Exception e10) {
                    b.this.f14926g.onOtaProgress(3, new a(1, e10));
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
            public boolean shouldHandle(String str, String str2) {
                d.z("shouldHandle s:", str, " s1:", str2, "OtaImpl");
                return strG.equalsIgnoreCase(str2);
            }
        };
        ConnectSDK.getInstance().registerNofityListener(ConnectSDK.getInstance().getPersistentConnectId(), this.f14924e);
        return true;
    }

    public boolean c() {
        if (this.f14924e == null) {
            ALog.w("OtaImpl", "un match subscribe/unsubscribe");
            return false;
        }
        String strG = g();
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = strG;
        mqttSubscribeRequest.isSubscribe = false;
        ConnectSDK.getInstance().unsubscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectUnscribeListener() { // from class: com.aliyun.alink.dm.ota.b.5
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError) {
                ALog.w("OtaImpl", "unsubscribe onFailure error=" + com.aliyun.alink.dm.c.a.a().b(aError));
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                ALog.d("OtaImpl", "unsubscribe onSuccess");
            }
        });
        ConnectSDK.getInstance().unregisterNofityListener(this.f14924e);
        this.f14924e = null;
        return true;
    }

    public boolean d() {
        if (this.f14921a.get()) {
            return false;
        }
        this.f14921a.set(true);
        if (this.f14923d == null) {
            ALog.w("OtaImpl", "no download to stop.");
            this.f14921a.set(false);
            return false;
        }
        ALog.d("OtaImpl", "prepare to be cancelled:status" + this.f14923d.c());
        this.f14923d.d();
        ALog.d("OtaImpl", "cancelling set done: status:" + this.f14923d.c());
        int i3 = 0;
        while (this.f14923d.c() == DownloadStatus.DOWNLOADING) {
            try {
                Thread.sleep(1000L);
            } catch (Exception unused) {
            }
            ALog.d("OtaImpl", "wait to be cancelled");
            int i10 = i3 + 1;
            if (i3 > this.f14922b) {
                ALog.d("OtaImpl", "force quit download status");
                break;
            }
            i3 = i10;
        }
        ALog.d("OtaImpl", "cancelled, remove downloader");
        try {
            Thread.sleep(1000L);
        } catch (Exception unused2) {
        }
        this.f14923d = null;
        this.f14921a.set(false);
        return true;
    }

    private void a(String str, String str2, final IOta.OtaListener otaListener, final ResultCallback<String> resultCallback) {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        String str3 = "/ota/device/inform/" + deviceInfoD.productKey + "/" + deviceInfoD.deviceName;
        HashMap map = new HashMap();
        map.put("id", 1);
        HashMap map2 = new HashMap();
        map2.put("version", str);
        if (str2 != null && !str2.isEmpty()) {
            map2.put("module", str2);
        }
        map.put("params", map2);
        String string = new JSONObject(map).toString();
        ALog.d("OtaImpl", "reportVersion topic:" + str3);
        ALog.d("OtaImpl", "reportVersion data :" + string);
        this.c.a(str3, string, new IConnectSendListener() { // from class: com.aliyun.alink.dm.ota.b.1
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.w("OtaImpl", "reportVersion onFailure");
                ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onRusult(-1, com.aliyun.alink.dm.c.a.a().b(aError));
                }
                IOta.OtaListener otaListener2 = otaListener;
                if (otaListener2 != null) {
                    otaListener2.onOtaProgress(1, new a(1, com.aliyun.alink.dm.c.a.a().b(aError)));
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                ALog.d("OtaImpl", "reportVersion onResponse. aResponse:" + aResponse.data);
                ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onRusult(0, "");
                }
                IOta.OtaListener otaListener2 = otaListener;
                if (otaListener2 != null) {
                    otaListener2.onOtaProgress(1, new a(0, ""));
                }
            }
        });
    }

    public boolean a(String str, final OtaInfo otaInfo) {
        if (otaInfo.url != null && otaInfo.sign != null) {
            d.C(new StringBuilder("sign method: "), otaInfo.signMethod, "OtaImpl");
            if (this.f14923d != null) {
                ALog.w("OtaImpl", "a download is ongoing. ignore.");
                if (!this.j.booleanValue()) {
                    this.f14926g.onOtaProgress(4, new a(3, "a download is ongoing. ignore."));
                }
                return false;
            }
            com.aliyun.alink.dm.ota.a.C0055a c0055a = new com.aliyun.alink.dm.ota.a.C0055a();
            c0055a.f14919e = otaInfo.size;
            c0055a.f14918d = otaInfo.url;
            c0055a.f14916a = otaInfo.md5;
            c0055a.f14920f = str;
            c0055a.c = otaInfo.signMethod;
            c0055a.f14917b = otaInfo.sign;
            com.aliyun.alink.dm.ota.a aVar = new com.aliyun.alink.dm.ota.a(c0055a, new com.aliyun.alink.dm.ota.a.b() { // from class: com.aliyun.alink.dm.ota.b.6
                @Override // com.aliyun.alink.dm.ota.a.b
                public void a(int i3, int i10) {
                    b.this.f14926g.onOtaProgress(4, new a(0, Integer.valueOf((int) ((i3 / i10) * 100.0f)), otaInfo.extData));
                }

                @Override // com.aliyun.alink.dm.ota.a.b
                public void a(int i3, String str2) {
                    if (i3 != 0) {
                        ALog.w("OtaImpl", "onResult. code:" + i3 + " errorStr:" + str2);
                        b.this.f14926g.onOtaProgress(4, new a(3, str2));
                    }
                    b.this.d();
                }
            });
            this.f14923d = aVar;
            aVar.a(this.j);
            this.f14923d.a(this.k, this.f14929l);
            this.f14923d.a(this.f14928i * 1000);
            this.f14923d.b();
            return true;
        }
        this.f14926g.onOtaProgress(4, new a(3, "invalid ota info: url: " + otaInfo.url + ",sign:" + otaInfo.sign));
        return false;
    }

    private void a(int i3, String str, String str2, final ResultCallback<String> resultCallback) {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        String str3 = "/ota/device/progress/" + deviceInfoD.productKey + "/" + deviceInfoD.deviceName;
        HashMap map = new HashMap();
        map.put("id", 1);
        HashMap map2 = new HashMap();
        map2.put("step", i3 + "");
        map2.put(TmpConstant.SERVICE_DESC, str2);
        if (str != null && !str.isEmpty()) {
            map2.put("module", str);
        }
        map.put("params", map2);
        String string = new JSONObject(map).toString();
        ALog.d("OtaImpl", "reportProgress topic:" + str3);
        ALog.d("OtaImpl", "reportProgress data :" + string);
        this.c.a(str3, string, new IConnectSendListener() { // from class: com.aliyun.alink.dm.ota.b.7
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.w("OtaImpl", "reportProgress onFailure error=" + com.aliyun.alink.dm.c.a.a().b(aError));
                resultCallback.onRusult(-1, com.aliyun.alink.dm.c.a.a().b(aError));
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                StringBuilder sb2 = new StringBuilder("reportProgress onResponse. aResponse:");
                sb2.append(aResponse == null ? TmpConstant.GROUP_ROLE_UNKNOWN : aResponse.data);
                ALog.d("OtaImpl", sb2.toString());
                resultCallback.onRusult(0, "");
            }
        });
    }
}
