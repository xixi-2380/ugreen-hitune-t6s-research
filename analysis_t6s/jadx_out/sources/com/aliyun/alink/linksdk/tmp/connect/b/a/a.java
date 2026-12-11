package com.aliyun.alink.linksdk.tmp.connect.b.a;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.cmp.api.CommonResource;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.alcs.AlcsServerConnectOption;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResource;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectDiscovery;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectResourceRegister;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.data.discovery.DiscoveryConfig;
import com.aliyun.alink.linksdk.tmp.device.payload.CommonRequestPayload;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.listener.IDevStateChangeListener;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.aliyun.alink.linksdk.tmp.connect.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final String f15447d = "[Tmp]CmpConnect";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f15448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Map<String, AResource> f15449f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f15450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f15451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected PalDeviceInfo f15452i;

    public a(String str, String str2, String str3) {
        this.f15448e = str;
        ConnectSDK.getInstance().registerNofityListener(this.f15448e, b.a());
        this.f15452i = new PalDeviceInfo(str2, str3);
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.b, com.aliyun.alink.linksdk.tmp.connect.IConnect
    public TmpEnum.ConnectType a() {
        int connectType = PluginMgr.getInstance().getConnectType(this.f15452i);
        if (connectType == 1) {
            return TmpEnum.ConnectType.CONNECT_TYPE_COAP;
        }
        if (connectType == 4) {
            return TmpEnum.ConnectType.CONNECT_TYPE_BLE;
        }
        return connectType == 5 ? TmpEnum.ConnectType.CONNECT_TYPE_TGMESH : super.a();
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean b(com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.c cVar) {
        ALog.d(f15447d, "unsubscribe request:" + dVar);
        ConnectSDK.getInstance().unsubscribe(this.f15448e, (ARequest) dVar.c(), new l(dVar, new com.aliyun.alink.linksdk.tmp.connect.f(cVar, dVar)));
        a(dVar);
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean c(com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.c cVar) {
        try {
            ConnectSDK.getInstance().getConnectDiscovery(this.f15448e).discoveryCertainDevice((ARequest) dVar.c(), new c(cVar, dVar));
            return true;
        } catch (Throwable th) {
            ALog.w(f15447d, "reDiscoveryDevice t:" + th.toString());
            return true;
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public TmpEnum.DeviceState d() {
        ConnectState connectState = ConnectSDK.getInstance().getConnectState(this.f15448e);
        ALog.d(f15447d, "getConnectState mConnectId:" + this.f15448e + " connectState:" + connectState);
        return TmpEnum.DeviceState.createConnectState(connectState);
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean e() {
        ConnectSDK.getInstance().destoryConnect(this.f15448e);
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean f() {
        androidx.media3.common.d.C(new StringBuilder("unInit mConnectId:"), this.f15448e, f15447d);
        this.f15449f.clear();
        ConnectSDK.getInstance().unregisterConnect(this.f15448e);
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean c() {
        try {
            ConnectSDK.getInstance().getConnectDiscovery(this.f15448e).stopNotifyMonitor();
            return true;
        } catch (Throwable th) {
            ALog.w(f15447d, "stopNotifyMonitor error:" + th.toString());
            return true;
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean b() {
        IConnectDiscovery connectDiscovery = ConnectSDK.getInstance().getConnectDiscovery(this.f15448e);
        if (connectDiscovery == null) {
            return true;
        }
        connectDiscovery.stopDiscovery();
        return true;
    }

    public a(String str, String str2) {
        this.f15450g = str;
        this.f15451h = str2;
        if (TextUtils.isEmpty(str2)) {
            this.f15448e = str;
            ConnectSDK.getInstance().registerNofityListener(this.f15448e, b.a());
        } else if (TextUtils.isEmpty(str)) {
            this.f15448e = str2;
            ConnectSDK.getInstance().registerNofityListener(this.f15448e, b.a());
        } else {
            ConnectSDK.getInstance().registerNofityListener(this.f15451h, b.a());
            ConnectSDK.getInstance().registerNofityListener(this.f15450g, b.a());
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public String a(TmpEnum.ConnectType connectType) {
        if (TmpEnum.ConnectType.CONNECT_TYPE_COAP == connectType) {
            return this.f15451h;
        }
        if (TmpEnum.ConnectType.CONNECT_TYPE_MQTT == connectType) {
            return this.f15450g;
        }
        return this.f15448e;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean b(IDevStateChangeListener iDevStateChangeListener) {
        b.a().b(this.f15448e, iDevStateChangeListener);
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.c cVar) {
        ConnectSDK.getInstance().send(this.f15448e, (ARequest) dVar.c(), new e(dVar, cVar));
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(com.aliyun.alink.linksdk.tmp.connect.d dVar, com.aliyun.alink.linksdk.tmp.connect.c cVar, INotifyHandler iNotifyHandler) {
        ALog.d(f15447d, "subscribe request:" + dVar);
        a(dVar, new h(this.f15448e, dVar, iNotifyHandler));
        ConnectSDK.getInstance().subscribe(this.f15448e, (ARequest) dVar.c(), new k(dVar, new com.aliyun.alink.linksdk.tmp.connect.f(cVar, dVar)));
        return true;
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.d dVar, h hVar) {
        ALog.d(f15447d, "registerNofityListener request:" + dVar);
        if (hVar != null && dVar != null && !TextUtils.isEmpty(dVar.d())) {
            b.a().a(hashCode(), this.f15448e, dVar.d(), hVar);
            return true;
        }
        ALog.w(f15447d, "registerNofityListener null");
        return false;
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.d dVar) {
        ALog.d(f15447d, "unregisterNofityListener request:" + dVar);
        if (dVar != null && !TextUtils.isEmpty(dVar.d())) {
            b.a().a(hashCode(), this.f15448e, dVar.d());
            return true;
        }
        ALog.w(f15447d, "unregisterNofityListener null");
        return false;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(String str, String str2, String str3, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        CommonResource commonResource = new CommonResource();
        commonResource.topic = str3;
        CommonRequestPayload commonRequestPayload = new CommonRequestPayload(null, null);
        commonRequestPayload.setMethod(str2);
        commonRequestPayload.setVersion("1.0");
        commonRequestPayload.setParams(outputParams);
        String json = GsonUtils.toJson(commonRequestPayload);
        if (!TextUtils.isEmpty(json)) {
            commonResource.payload = json.getBytes();
        }
        ConnectSDK.getInstance().publishResource(commonResource, new com.aliyun.alink.linksdk.tmp.resource.f(commonRequestPayload.getId(), iPublishResourceListener));
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(String str, String str2, byte[] bArr, IPublishResourceListener iPublishResourceListener) {
        CommonResource commonResource = new CommonResource();
        commonResource.topic = str2;
        commonResource.payload = bArr;
        ConnectSDK.getInstance().publishResource(commonResource, new com.aliyun.alink.linksdk.tmp.resource.f(str, iPublishResourceListener));
        return true;
    }

    public boolean a(String str, String str2, boolean z10, com.aliyun.alink.linksdk.tmp.resource.b bVar) {
        ALog.d(f15447d, "regTopic identifier:" + str + " topic:" + str2);
        CommonResource commonResource = new CommonResource();
        commonResource.topic = str2;
        commonResource.isNeedAuth = z10;
        this.f15449f.put(str, commonResource);
        ConnectSDK.getInstance().registerResource(commonResource, new com.aliyun.alink.linksdk.tmp.resource.g(str, bVar));
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(String str, String str2, String str3, boolean z10, com.aliyun.alink.linksdk.tmp.resource.b bVar) {
        if (TextUtils.isEmpty(str)) {
            return a(str2, str3, z10, bVar);
        }
        StringBuilder sbO = androidx.media3.common.d.o("regTopic connectId:", str, " identifier:", str2, " topic:");
        sbO.append(str3);
        ALog.d(f15447d, sbO.toString());
        IConnectResourceRegister connectResourceRegister = ConnectSDK.getInstance().getConnectResourceRegister(str);
        if (connectResourceRegister == null) {
            androidx.media3.common.d.C(new StringBuilder("regTopic faile getConnectResourceRegister null mConnectId:"), this.f15448e, f15447d);
            return false;
        }
        CommonResource commonResource = new CommonResource();
        commonResource.topic = str3;
        commonResource.isNeedAuth = z10;
        this.f15449f.put(str2, commonResource);
        connectResourceRegister.registerResource(commonResource, new com.aliyun.alink.linksdk.tmp.resource.g(str2, bVar));
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(String str, String str2) {
        IConnectResourceRegister connectResourceRegister = ConnectSDK.getInstance().getConnectResourceRegister(this.f15448e);
        AResource aResourceRemove = this.f15449f.remove(str);
        if (connectResourceRegister == null) {
            return true;
        }
        connectResourceRegister.unregisterResource(aResourceRemove, null);
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(int i3, DiscoveryConfig discoveryConfig, INotifyHandler iNotifyHandler) {
        try {
            IConnectDiscovery connectDiscovery = ConnectSDK.getInstance().getConnectDiscovery(this.f15448e);
            if (connectDiscovery == null) {
                return true;
            }
            connectDiscovery.startDiscovery(i3, discoveryConfig != null ? discoveryConfig.translateToALCSDiscoveryConfig() : null, new f(iNotifyHandler));
            return true;
        } catch (Throwable th) {
            ALog.w(f15447d, "startDiscovery t:" + th.toString());
            return true;
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(INotifyHandler iNotifyHandler) {
        try {
            ConnectSDK.getInstance().getConnectDiscovery(this.f15448e).startNotifyMonitor(new f(iNotifyHandler));
            return true;
        } catch (Throwable th) {
            ALog.w(f15447d, "startNotifyMonitor t:" + th.toString());
            return true;
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.b, com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(String str, int i3, Object obj) {
        ALog.d(f15447d, "setOption option:" + i3 + " value:" + obj);
        if (obj != null) {
            if (TextUtils.isEmpty(str)) {
                str = this.f15451h;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    return super.a(str, i3, obj);
                }
                if (obj instanceof String) {
                    AlcsServerConnectOption alcsServerConnectOption = new AlcsServerConnectOption();
                    alcsServerConnectOption.setBlackClients((String) obj);
                    ConnectSDK.getInstance().updateConnectOption(this.f15448e, alcsServerConnectOption);
                    return false;
                }
            } else if (obj instanceof String) {
                AlcsServerConnectOption alcsServerConnectOption2 = new AlcsServerConnectOption();
                alcsServerConnectOption2.setPrefix((String) obj);
                ConnectSDK.getInstance().updateConnectOption(this.f15448e, alcsServerConnectOption2);
            }
        }
        return false;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(IDevStateChangeListener iDevStateChangeListener) {
        b.a().a(this.f15448e, iDevStateChangeListener);
        return true;
    }
}
