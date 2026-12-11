package com.aliyun.alink.linksdk.channel.gateway.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.linksdk.alcs.api.utils.ErrorCode;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentConnectState;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentNet;
import com.aliyun.alink.linksdk.channel.core.persistent.event.IOnPushListener;
import com.aliyun.alink.linksdk.channel.core.persistent.event.PersistentEventDispatcher;
import com.aliyun.alink.linksdk.channel.gateway.api.GatewayChannel;
import com.aliyun.alink.linksdk.channel.gateway.api.GatewayConnectConfig;
import com.aliyun.alink.linksdk.channel.gateway.api.GatewayConnectState;
import com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel;
import com.aliyun.alink.linksdk.channel.gateway.api.IGatewayConnectListener;
import com.aliyun.alink.linksdk.channel.gateway.api.IGatewayDownstreamListener;
import com.aliyun.alink.linksdk.channel.gateway.api.IGatewayRequestListener;
import com.aliyun.alink.linksdk.channel.gateway.api.IGatewaySubscribeListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ErrorResponse;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceChannel;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceConnectListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceRemoveListener;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.SubDeviceInfo;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.SubDeviceLoginState;
import com.aliyun.alink.linksdk.channel.mobile.api.MobileChannel;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttSubscribeRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnectConfig;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.manager.connect.ConnectManager;
import com.aliyun.alink.linksdk.cmp.manager.connect.IRegisterConnectListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IGatewayChannel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f15349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IGatewayConnectListener f15350f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PersistentConnectConfig f15352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, SubDeviceInfo> f15353i;
    private Map<String, ISubDeviceConnectListener> j;
    private Map<String, ISubDeviceChannel> k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GatewayConnectState f15351g = GatewayConnectState.DISCONNECTED;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f15354l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AtomicBoolean f15355m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f15356n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f15357o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f15358p = "427";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f15359q = "520";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f15360r = "521";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f15361s = "522";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f15362t = "6401";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f15346a = "thing/sub/register";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f15347b = "thing.sub.register";
    String c = "thing/sub/unregister";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f15348d = "thing.sub.unregister";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f15363u = "thing/list/found";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f15364v = "thing.list.found";
    private final String w = "thing/topo/get";
    private final String x = "thing.topo.get";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f15365y = "thing/topo/add";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f15366z = "thing.topo.add";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final String f15343A = "thing/topo/delete";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final String f15344B = "thing.topo.delete";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private IConnectNotifyListener f15345C = new IConnectNotifyListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.a.5
        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public void onConnectStateChange(String str, ConnectState connectState) {
            if (ConnectSDK.getInstance().getPersistentConnectId().equals(str)) {
                a.this.f15351g = GatewayConnectState.toGatewayConnectState(connectState);
                if (connectState == ConnectState.CONNECTED) {
                    a.this.f15356n = true;
                    a.this.b();
                }
                if (a.this.f15350f != null) {
                    a.this.f15350f.onConnectStateChange(a.this.f15351g);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public void onNotify(String str, String str2, AMessage aMessage) {
            if (aMessage == null || a.this.f15352h == null || TextUtils.isEmpty(a.this.f15357o) || !a.this.f15357o.equals(str2)) {
                return;
            }
            try {
                Object obj = aMessage.data;
                if (obj instanceof byte[]) {
                    String str3 = new String((byte[]) obj, "UTF-8");
                    ErrorResponse errorResponse = (ErrorResponse) JSON.parseObject(str3, new TypeReference<ErrorResponse<SubDeviceInfo>>() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.a.5.1
                    }.getType(), new Feature[0]);
                    String str4 = errorResponse.code;
                    ALog.w("GatewayChannelImpl", "device error received. ".concat(str3));
                    SubDeviceInfo subDeviceInfo = (SubDeviceInfo) errorResponse.data;
                    if (subDeviceInfo != null && subDeviceInfo.checkValid()) {
                        if (subDeviceInfo.productKey.equals(a.this.f15352h.productKey) && subDeviceInfo.deviceName.equals(a.this.f15352h.deviceName)) {
                            ALog.w("GatewayChannelImpl", "gateway device error.");
                            return;
                        }
                        if (a.this.f15361s.equals(str4)) {
                            ALog.i("GatewayChannelImpl", "device was forbidden. deviceInfo=" + subDeviceInfo);
                            return;
                        }
                        if (!a.this.f15360r.equals(str4) && !a.this.f15362t.equals(str4)) {
                            if (a.this.f15358p.equals(str4)) {
                                ALog.w("GatewayChannelImpl", "device login by other device. device need login again. devInfo=".concat(str3));
                                a.this.k.remove(subDeviceInfo.getDeviceId());
                                return;
                            } else {
                                if (a.this.f15359q.equals(str4)) {
                                    ALog.w("GatewayChannelImpl", "device session error. devInfo=".concat(str3));
                                    a.this.k.remove(subDeviceInfo.getDeviceId());
                                    return;
                                }
                                return;
                            }
                        }
                        ALog.i("GatewayChannelImpl", "remove device topo relation! deviceInfo=" + subDeviceInfo);
                        a.this.k.remove(subDeviceInfo.getDeviceId());
                        a.this.j.remove(subDeviceInfo.getDeviceId());
                        a.this.f15353i.remove(subDeviceInfo.getDeviceId());
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
        public boolean shouldHandle(String str, String str2) {
            return (a.this.f15352h == null || TextUtils.isEmpty(a.this.f15357o) || !a.this.f15357o.equals(str2)) ? false : true;
        }
    };

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.channel.gateway.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class C0063a implements IConnectSendListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IGatewayRequestListener f15378b;

        public C0063a(IGatewayRequestListener iGatewayRequestListener) {
            this.f15378b = iGatewayRequestListener;
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
        public void onFailure(ARequest aRequest, AError aError) {
            this.f15378b.onFailure(aError);
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
        public void onResponse(ARequest aRequest, AResponse aResponse) {
            Object obj;
            Object obj2;
            androidx.media3.common.d.C(new StringBuilder("GatewayOnCallListener, onSuccess, rsp = "), (aResponse == null || (obj2 = aResponse.data) == null) ? TmpConstant.GROUP_ROLE_UNKNOWN : obj2.toString(), "GatewayChannelImpl");
            this.f15378b.onSuccess((aResponse == null || (obj = aResponse.data) == null) ? null : obj.toString());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b implements IOnPushListener {
        private b() {
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.event.IOnPushListener
        public void onCommand(String str, byte[] bArr) {
            if (TextUtils.isEmpty(str) || str.contains(a.this.f15352h.deviceName)) {
                return;
            }
            for (String str2 : a.this.j.keySet()) {
                if (!TextUtils.isEmpty(str2) && str2.contains(GatewayChannel.DID_SEPARATOR)) {
                    try {
                        String str3 = str2.split(GatewayChannel.DID_SEPARATOR)[0];
                        String str4 = str2.split(GatewayChannel.DID_SEPARATOR)[1];
                        if (str.contains(str3) && str.contains(str4)) {
                            ISubDeviceConnectListener iSubDeviceConnectListener = (ISubDeviceConnectListener) a.this.j.get(str2);
                            AMessage aMessage = new AMessage();
                            aMessage.data = bArr;
                            iSubDeviceConnectListener.onDataPush(str, aMessage);
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }

        @Override // com.aliyun.alink.linksdk.channel.core.persistent.event.IOnPushListener
        public boolean shouldHandle(String str) {
            return true;
        }
    }

    public a() {
        this.f15353i = null;
        this.j = null;
        this.k = null;
        this.f15353i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.k = new ConcurrentHashMap();
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void addSubDevice(SubDeviceInfo subDeviceInfo, ISubDeviceConnectListener iSubDeviceConnectListener) {
        ALog.d("GatewayChannelImpl", "addSubDevice()");
        if (subDeviceInfo == null || !subDeviceInfo.checkValid()) {
            ALog.d("GatewayChannelImpl", "addSubDevice(), params error");
            return;
        }
        if (this.f15351g == GatewayConnectState.CONNECTED) {
            this.j.put(subDeviceInfo.getDeviceId(), iSubDeviceConnectListener);
            a(subDeviceInfo, iSubDeviceConnectListener);
        } else if (iSubDeviceConnectListener != null) {
            AError aError = new AError();
            aError.setCode(4101);
            aError.setMsg("addSubDevice device not connected");
            iSubDeviceConnectListener.onConnectResult(false, null, aError);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void asyncSendRequest(String str, String str2, Map<String, Object> map, Object obj, IGatewayRequestListener iGatewayRequestListener) {
        ALog.d("GatewayChannelImpl", "asyncSendRequest()");
        if (TextUtils.isEmpty(str)) {
            ALog.e("GatewayChannelImpl", "asyncSendRequest(), params error");
            return;
        }
        if (this.f15351g == GatewayConnectState.CONNECTED) {
            ConnectSDK.getInstance().send(new com.aliyun.alink.linksdk.channel.gateway.a.b(true, this.f15352h, str, str2, map, obj), new C0063a(iGatewayRequestListener));
        } else if (iGatewayRequestListener != null) {
            AError aError = new AError();
            aError.setCode(4101);
            aError.setMsg("device not connected");
            iGatewayRequestListener.onFailure(aError);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void ayncSendPublishRequest(String str, String str2, Map<String, Object> map, Object obj, IGatewayRequestListener iGatewayRequestListener) {
        ALog.d("GatewayChannelImpl", "ayncSendPublishRequest()");
        if (TextUtils.isEmpty(str)) {
            ALog.e("GatewayChannelImpl", "ayncSendPublishRequest(), params error");
            return;
        }
        if (this.f15351g == GatewayConnectState.CONNECTED) {
            ConnectSDK.getInstance().send(new com.aliyun.alink.linksdk.channel.gateway.a.b(false, this.f15352h, str, str2, map, obj), new C0063a(iGatewayRequestListener));
        } else if (iGatewayRequestListener != null) {
            AError aError = new AError();
            aError.setCode(4101);
            aError.setMsg("device not connected");
            iGatewayRequestListener.onFailure(aError);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void destroyConnect() {
        try {
            this.f15356n = false;
            this.f15351g = GatewayConnectState.DISCONNECTED;
            Map<String, ISubDeviceChannel> map = this.k;
            if (map != null) {
                map.clear();
            }
            Map<String, ISubDeviceConnectListener> map2 = this.j;
            if (map2 != null) {
                map2.clear();
            }
            Map<String, SubDeviceInfo> map3 = this.f15353i;
            if (map3 != null) {
                map3.clear();
            }
            ConnectManager.getInstance().unregisterConnect(ConnectSDK.getInstance().getPersistentConnectId());
        } catch (Exception e10) {
            ALog.w("GatewayChannelImpl", "destroyConnect exception=" + e10);
        }
        try {
            ConnectSDK.getInstance().unregisterNofityListener(this.f15345C);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void deviceListUpload(List<SubDeviceInfo> list, IConnectSendListener iConnectSendListener) {
        ALog.d("GatewayChannelImpl", "deviceListUpload()");
        if (list != null && list.size() >= 1) {
            ConnectSDK.getInstance().send(new com.aliyun.alink.linksdk.channel.gateway.a.b(true, this.f15352h, "thing/list/found", "thing.list.found", null, list), iConnectSendListener);
        } else if (iConnectSendListener != null) {
            AError aError = new AError();
            aError.setCode(1101400);
            aError.setMsg("deviceListUpload infoList empty");
            iConnectSendListener.onFailure(null, aError);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public GatewayConnectState getGatewayConnectState() {
        return this.f15351g;
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public ISubDeviceChannel getSubDeviceChannel(String str) {
        Map<String, ISubDeviceChannel> map = this.k;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.k.get(str);
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void getSubDevices(IConnectSendListener iConnectSendListener) {
        a(iConnectSendListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void registerDownstreamListener(boolean z10, IGatewayDownstreamListener iGatewayDownstreamListener) {
        PersistentEventDispatcher.getInstance().registerOnPushListener(iGatewayDownstreamListener, z10);
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void removeSubDevice(SubDeviceInfo subDeviceInfo, ISubDeviceRemoveListener iSubDeviceRemoveListener) {
        ALog.d("GatewayChannelImpl", "removeSubDevice()");
        if (subDeviceInfo == null || !subDeviceInfo.checkValid()) {
            ALog.d("GatewayChannelImpl", "removeSubDevice(), params error");
            return;
        }
        if (this.f15351g == GatewayConnectState.CONNECTED) {
            a(subDeviceInfo, iSubDeviceRemoveListener);
        } else if (iSubDeviceRemoveListener != null) {
            AError aError = new AError();
            aError.setCode(4101);
            aError.setMsg("removeSubDevice device not connected");
            iSubDeviceRemoveListener.onFailed(aError);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void startConnect(Context context, PersistentConnectConfig persistentConnectConfig, IGatewayConnectListener iGatewayConnectListener) {
        GatewayConnectState gatewayConnectState;
        ALog.d("GatewayChannelImpl", "startConnect()");
        if (context == null || !a(persistentConnectConfig)) {
            ALog.e("GatewayChannelImpl", "startConnect(), param error, config is empty");
            return;
        }
        if (this.f15356n || (gatewayConnectState = this.f15351g) == GatewayConnectState.CONNECTING || gatewayConnectState == GatewayConnectState.CONNECTED) {
            ALog.d("GatewayChannelImpl", "startConnect(), channel is connecting or connected");
            return;
        }
        this.f15349e = context;
        this.f15350f = iGatewayConnectListener;
        this.f15352h = persistentConnectConfig;
        this.f15357o = "/ext/error/" + this.f15352h.productKey + "/" + this.f15352h.deviceName;
        a(context, persistentConnectConfig);
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void startConnectReuseMobileChannel(Context context, IGatewayConnectListener iGatewayConnectListener) {
        String str;
        String str2;
        ALog.d("GatewayChannelImpl", "startConnectReuseMobileChannel()");
        String clientId = MobileChannel.getInstance().getClientId();
        if (TextUtils.isEmpty(clientId)) {
            str = "";
            str2 = str;
        } else {
            str2 = clientId.split("&")[1];
            str = clientId.split("&")[0];
        }
        GatewayConnectConfig gatewayConnectConfig = new GatewayConnectConfig(str2, str, "");
        if (a(gatewayConnectConfig)) {
            startConnect(context, gatewayConnectConfig, iGatewayConnectListener);
            return;
        }
        ALog.d("GatewayChannelImpl", "startConnectReuseMobileChannel(), get mobile client id error,mark sure MobileConnect connected firstly");
        if (iGatewayConnectListener != null) {
            iGatewayConnectListener.onConnectStateChange(GatewayConnectState.CONNECTFAIL);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void subDevicUnregister(List<SubDeviceInfo> list, IConnectSendListener iConnectSendListener) {
        ALog.d("GatewayChannelImpl", "subDevicUnregister() called， interface deprecated!");
        if (iConnectSendListener != null) {
            AError aError = new AError();
            aError.setCode(DMErrorCode.ERROR_CALL_DEPRECATED_INTERFACE);
            aError.setMsg("interface deprecated!");
            iConnectSendListener.onFailure(null, aError);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void subDeviceRegister(List<SubDeviceInfo> list, IConnectSendListener iConnectSendListener) {
        ALog.d("GatewayChannelImpl", "subDeviceRegister()");
        if (list == null || list.size() < 1) {
            if (iConnectSendListener != null) {
                AError aError = new AError();
                aError.setCode(1101400);
                aError.setMsg("subDeviceRegister infoList empty");
                iConnectSendListener.onFailure(null, aError);
                return;
            }
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < list.size(); i3++) {
            SubDeviceInfo subDeviceInfo = list.get(i3);
            if (subDeviceInfo != null && !TextUtils.isEmpty(subDeviceInfo.productKey) && !TextUtils.isEmpty(subDeviceInfo.deviceName)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("deviceName", (Object) subDeviceInfo.deviceName);
                jSONObject.put("productKey", (Object) subDeviceInfo.productKey);
                jSONArray.add(jSONObject);
            }
        }
        ConnectSDK.getInstance().send(new com.aliyun.alink.linksdk.channel.gateway.a.b(true, this.f15352h, this.f15346a, this.f15347b, null, jSONArray), iConnectSendListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void subscribe(String str, IGatewaySubscribeListener iGatewaySubscribeListener) {
        PersistentConnectConfig persistentConnectConfig;
        if (androidx.media3.common.d.D("subscribe(), topic = ", str, "GatewayChannelImpl", str)) {
            ALog.e("GatewayChannelImpl", "subscribe(), topic is empty!");
            return;
        }
        if (this.f15351g != GatewayConnectState.CONNECTED) {
            if (iGatewaySubscribeListener != null) {
                AError aError = new AError();
                aError.setCode(4101);
                aError.setMsg("subscribe device not connected");
                iGatewaySubscribeListener.onFailure(aError);
                return;
            }
            return;
        }
        if (!str.startsWith("/sys/") && !str.startsWith("/ota/") && (persistentConnectConfig = this.f15352h) != null && a(persistentConnectConfig)) {
            StringBuilder sb2 = new StringBuilder("/sys/");
            sb2.append(this.f15352h.productKey);
            sb2.append("/");
            str = o.u(sb2, this.f15352h.deviceName, "/", str).replace("//", "/");
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, iGatewaySubscribeListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void unRegisterDownstreamListener(IGatewayDownstreamListener iGatewayDownstreamListener) {
        PersistentEventDispatcher.getInstance().unregisterOnPushListener(iGatewayDownstreamListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void unSubscribe(String str, IGatewaySubscribeListener iGatewaySubscribeListener) {
        ALog.d("GatewayChannelImpl", "unSubscribe()");
        if (TextUtils.isEmpty(str)) {
            ALog.e("GatewayChannelImpl", "unSubscribe(), topic is empty!");
            return;
        }
        if (this.f15351g != GatewayConnectState.CONNECTED) {
            if (iGatewaySubscribeListener != null) {
                AError aError = new AError();
                aError.setCode(4101);
                aError.setMsg("subscribe device not connected");
                iGatewaySubscribeListener.onFailure(aError);
                return;
            }
            return;
        }
        if (!str.startsWith("/sys/") && !str.startsWith("/ota/") && a(this.f15352h)) {
            StringBuilder sb2 = new StringBuilder("/sys/");
            sb2.append(this.f15352h.productKey);
            sb2.append("/");
            str = o.u(sb2, this.f15352h.deviceName, "/", str).replace("//", "/");
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, iGatewaySubscribeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ALog.d("GatewayChannelImpl", "autoLogin() called");
        if (this.f15355m.get()) {
            for (Map.Entry<String, ISubDeviceChannel> entry : this.k.entrySet()) {
                if (entry != null) {
                    ISubDeviceChannel value = entry.getValue();
                    if (value.getSubDeviceInfo() != null && value.getSubDeviceInfo().checkValid()) {
                        if (ConnectState.CONNECTED != ConnectSDK.getInstance().getConnectState(ConnectSDK.getInstance().getPersistentConnectId())) {
                            return;
                        }
                        if (value.getSubDeviceInfo().loginState == SubDeviceLoginState.ONLINE) {
                            ALog.d("GatewayChannelImpl", "autoLogin onLine & enabled. entry=" + entry);
                            value.online(new ISubDeviceActionListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.a.6
                                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                                public void onFailed(AError aError) {
                                    String str;
                                    StringBuilder sb2 = new StringBuilder("autoLogin aError=");
                                    if (aError == null) {
                                        str = "";
                                    } else {
                                        str = aError.getCode() + aError.getMsg();
                                    }
                                    androidx.media3.common.d.C(sb2, str, "GatewayChannelImpl");
                                }

                                @Override // com.aliyun.alink.linksdk.channel.gateway.api.subdevice.ISubDeviceActionListener
                                public void onSuccess() {
                                    ALog.d("GatewayChannelImpl", "autoLogin onSuccess");
                                }
                            });
                        } else {
                            ALog.w("GatewayChannelImpl", "autoLogin offline or disabled. entry=" + entry);
                        }
                    }
                }
            }
        }
    }

    public void a(boolean z10) {
        this.f15355m.set(z10);
    }

    private boolean a(PersistentConnectConfig persistentConnectConfig) {
        return (persistentConnectConfig == null || TextUtils.isEmpty(persistentConnectConfig.productKey) || TextUtils.isEmpty(persistentConnectConfig.deviceName)) ? false : true;
    }

    private void a(Context context, PersistentConnectConfig persistentConnectConfig) {
        GatewayConnectState gatewayConnectState;
        GatewayConnectState gatewayConnectState2;
        GatewayConnectState gatewayConnectState3;
        ALog.d("GatewayChannelImpl", "connect()");
        if (!this.f15356n && (gatewayConnectState = this.f15351g) != (gatewayConnectState2 = GatewayConnectState.CONNECTING) && gatewayConnectState != (gatewayConnectState3 = GatewayConnectState.CONNECTED)) {
            ConnectSDK.getInstance().registerNofityListener(ConnectSDK.getInstance().getPersistentConnectId(), this.f15345C);
            if (PersistentNet.getInstance().getConnectState() == PersistentConnectState.CONNECTED) {
                ALog.d("GatewayChannelImpl", "connect(), Persistent already Connected!");
                this.f15351g = gatewayConnectState3;
                this.f15356n = true;
                IGatewayConnectListener iGatewayConnectListener = this.f15350f;
                if (iGatewayConnectListener != null) {
                    iGatewayConnectListener.onConnectStateChange(gatewayConnectState3);
                }
                a();
                return;
            }
            ALog.d("GatewayChannelImpl", "connect(), connecting...");
            this.f15351g = gatewayConnectState2;
            IGatewayConnectListener iGatewayConnectListener2 = this.f15350f;
            if (iGatewayConnectListener2 != null) {
                iGatewayConnectListener2.onConnectStateChange(gatewayConnectState2);
            }
            ConnectSDK.getInstance().registerPersistentConnect(context, persistentConnectConfig, new IRegisterConnectListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.a.1
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
                public void onFailure(AError aError) {
                    a.this.f15351g = GatewayConnectState.CONNECTFAIL;
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
                public void onSuccess() {
                    a.this.f15351g = GatewayConnectState.CONNECTED;
                    a.this.f15356n = true;
                    a.this.a();
                }
            });
            return;
        }
        ALog.d("GatewayChannelImpl", "connect(), channel is connecting or connected now");
    }

    @Override // com.aliyun.alink.linksdk.channel.gateway.api.IGatewayChannel
    public void subDeviceRegister(ARequest aRequest, IConnectSendListener iConnectSendListener) {
        ALog.i("GatewayChannelImpl", "subDeviceRegister() called with: requestData = [" + aRequest + "], listener = [" + iConnectSendListener + "]");
        if (!(aRequest instanceof MqttPublishRequest) || iConnectSendListener == null) {
            if (iConnectSendListener != null) {
                AError aError = new AError();
                aError.setCode(DMErrorCode.ERROR_CALL_INTERFACE_PARAMS_ERROR);
                aError.setMsg("subDeviceRegister listener is null or requestData not instance of MqttPublishRequest.");
                iConnectSendListener.onFailure(null, aError);
                return;
            }
            return;
        }
        MqttPublishRequest mqttPublishRequest = (MqttPublishRequest) aRequest;
        if (mqttPublishRequest.payloadObj == null) {
            AError aError2 = new AError();
            aError2.setCode(DMErrorCode.ERROR_CALL_INTERFACE_PARAMS_ERROR);
            aError2.setMsg("subDeviceRegister request payload is null.");
            iConnectSendListener.onFailure(null, aError2);
            return;
        }
        if (TextUtils.isEmpty(mqttPublishRequest.topic)) {
            StringBuilder sb2 = new StringBuilder("/sys/");
            sb2.append(this.f15352h.productKey);
            sb2.append("/");
            mqttPublishRequest.topic = d1.p(this.f15352h.deviceName, GatewayChannel.TOPIC_PRESET_SUBDEV_REGITER, sb2);
            mqttPublishRequest.isRPC = true;
        }
        try {
            ConnectSDK.getInstance().send(aRequest, iConnectSendListener);
        } catch (Exception e10) {
            AError aError3 = new AError();
            aError3.setCode(4201);
            aError3.setMsg("subDeviceRegister send exception=" + e10);
            iConnectSendListener.onFailure(aRequest, aError3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        a((IConnectSendListener) null);
        if (this.f15354l == null) {
            this.f15354l = new b();
            PersistentEventDispatcher.getInstance().registerOnPushListener(this.f15354l, true);
        }
    }

    private void a(final IConnectSendListener iConnectSendListener) {
        ALog.d("GatewayChannelImpl", "topoGetReq()");
        ConnectSDK.getInstance().send(new com.aliyun.alink.linksdk.channel.gateway.a.b(true, this.f15352h, "thing/topo/get", "thing.topo.get", null, null), new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.a.2
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.d("GatewayChannelImpl", "topoGetReq(), onFailed");
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onFailure(aRequest, aError);
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                Object obj;
                JSONArray jSONArray;
                StringBuilder sb2 = new StringBuilder("topoGetReq(), onSuceess, rsp = ");
                if (aResponse == null || (obj = aResponse.data) == null) {
                    obj = "";
                }
                sb2.append(obj);
                ALog.d("GatewayChannelImpl", sb2.toString());
                try {
                    JSONObject object = JSON.parseObject((String) aResponse.data);
                    if (200 == object.getIntValue(TmpConstant.PAYLOAD_CODE) && (jSONArray = object.getJSONArray("data")) != null && jSONArray.size() != 0) {
                        for (int i3 = 0; i3 < jSONArray.size(); i3++) {
                            SubDeviceInfo subDeviceInfo = (SubDeviceInfo) jSONArray.getObject(i3, SubDeviceInfo.class);
                            a.this.f15353i.put(subDeviceInfo.getDeviceId(), subDeviceInfo);
                        }
                    }
                } catch (Exception e10) {
                    ALog.d("GatewayChannelImpl", "topoGetReq(), onSuccess(), parse error, e" + e10.toString());
                    e10.printStackTrace();
                }
                IConnectSendListener iConnectSendListener2 = iConnectSendListener;
                if (iConnectSendListener2 != null) {
                    iConnectSendListener2.onResponse(aRequest, aResponse);
                }
            }
        });
    }

    private void a(final SubDeviceInfo subDeviceInfo, final ISubDeviceConnectListener iSubDeviceConnectListener) {
        String clientId;
        ALog.d("GatewayChannelImpl", "topoAdd()");
        if (subDeviceInfo == null || !subDeviceInfo.checkValid() || iSubDeviceConnectListener == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TmpConstant.KEY_SIGN_VALUE, (Object) iSubDeviceConnectListener.getSignValue());
        jSONObject.put(TmpConstant.KEY_SIGN_METHOD, (Object) iSubDeviceConnectListener.getSignMethod());
        Map<String, Object> signExtraData = iSubDeviceConnectListener.getSignExtraData();
        if (signExtraData != null && !signExtraData.isEmpty()) {
            ALog.d("GatewayChannelImpl", "topoAdd(), get extra data " + signExtraData);
            jSONObject.putAll(signExtraData);
        }
        jSONObject.put("deviceName", (Object) subDeviceInfo.deviceName);
        jSONObject.put("productKey", (Object) subDeviceInfo.productKey);
        if (TextUtils.isEmpty(iSubDeviceConnectListener.getClientId())) {
            clientId = subDeviceInfo.deviceName + "&" + subDeviceInfo.productKey;
        } else {
            clientId = iSubDeviceConnectListener.getClientId();
        }
        jSONObject.put(TmpConstant.KEY_CLIENT_ID, (Object) clientId);
        jSONArray.add(jSONObject);
        ConnectSDK.getInstance().send(new com.aliyun.alink.linksdk.channel.gateway.a.b(true, this.f15352h, "thing/topo/add", "thing.topo.add", null, jSONArray), new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.a.3
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.d("GatewayChannelImpl", "topoAdd(), onFailed");
                iSubDeviceConnectListener.onConnectResult(false, null, aError);
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                Object obj;
                ISubDeviceChannel cVar;
                StringBuilder sb2 = new StringBuilder("topoAdd(), onSuceess, rsp = ");
                if (aResponse == null || (obj = aResponse.data) == null) {
                    obj = "";
                }
                sb2.append(obj);
                ALog.d("GatewayChannelImpl", sb2.toString());
                try {
                    int intValue = JSON.parseObject((String) aResponse.data).getIntValue(TmpConstant.PAYLOAD_CODE);
                    if (intValue == 200) {
                        a.this.f15353i.put(subDeviceInfo.getDeviceId(), subDeviceInfo);
                        if (a.this.k.containsKey(subDeviceInfo.getDeviceId())) {
                            cVar = (ISubDeviceChannel) a.this.k.get(subDeviceInfo.getDeviceId());
                        } else {
                            cVar = new c(a.this.f15352h, subDeviceInfo, iSubDeviceConnectListener);
                            a.this.k.put(subDeviceInfo.getDeviceId(), cVar);
                        }
                        iSubDeviceConnectListener.onConnectResult(true, cVar, null);
                        return;
                    }
                    AError aError = new AError();
                    aError.setCode(intValue);
                    aError.setMsg("topo add failed, server error code =" + intValue);
                    iSubDeviceConnectListener.onConnectResult(false, null, aError);
                } catch (Exception e10) {
                    ALog.d("GatewayChannelImpl", "topoAdd(), onSuccess(), parse error, e" + e10.toString());
                    e10.printStackTrace();
                    AError aError2 = new AError();
                    aError2.setCode(4103);
                    aError2.setMsg("reqSuccess, parse error, e" + e10.toString());
                    iSubDeviceConnectListener.onConnectResult(false, null, aError2);
                }
            }
        });
    }

    private void a(SubDeviceInfo subDeviceInfo, final ISubDeviceRemoveListener iSubDeviceRemoveListener) {
        ALog.d("GatewayChannelImpl", "topoDelete()");
        if (subDeviceInfo == null || !subDeviceInfo.checkValid()) {
            return;
        }
        this.f15353i.remove(subDeviceInfo.getDeviceId());
        this.j.remove(subDeviceInfo.getDeviceId());
        this.k.remove(subDeviceInfo.getDeviceId());
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("deviceName", (Object) subDeviceInfo.deviceName);
        jSONObject.put("productKey", (Object) subDeviceInfo.productKey);
        jSONArray.add(jSONObject);
        ConnectSDK.getInstance().send(new com.aliyun.alink.linksdk.channel.gateway.a.b(true, this.f15352h, "thing/topo/delete", "thing.topo.delete", null, jSONArray), new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.channel.gateway.a.a.4
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.d("GatewayChannelImpl", "topoDelete(), onFailed");
                iSubDeviceRemoveListener.onFailed(aError);
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                Object obj;
                StringBuilder sb2 = new StringBuilder("topoDelete(), onSuceess, rsp = ");
                if (aResponse == null || (obj = aResponse.data) == null) {
                    obj = "";
                }
                sb2.append(obj);
                ALog.d("GatewayChannelImpl", sb2.toString());
                try {
                    String string = JSON.parseObject((String) aResponse.data).getString(TmpConstant.PAYLOAD_CODE);
                    if (ErrorCode.UNKNOWN_SUCCESS_CODE.equals(string)) {
                        ISubDeviceRemoveListener iSubDeviceRemoveListener2 = iSubDeviceRemoveListener;
                        if (iSubDeviceRemoveListener2 != null) {
                            iSubDeviceRemoveListener2.onSuceess();
                            return;
                        }
                        return;
                    }
                    AError aError = new AError();
                    if (!TextUtils.isEmpty(string)) {
                        aError.setCode(Integer.getInteger(string).intValue());
                    }
                    aError.setMsg("code =" + string);
                    iSubDeviceRemoveListener.onFailed(aError);
                } catch (Exception e10) {
                    ALog.d("GatewayChannelImpl", "topoDelete(), onSuccess(), parse error, e" + e10.toString());
                    e10.printStackTrace();
                    AError aError2 = new AError();
                    aError2.setMsg("reqSuccess, parse error, e" + e10.toString());
                    iSubDeviceRemoveListener.onFailed(aError2);
                }
            }
        });
    }
}
