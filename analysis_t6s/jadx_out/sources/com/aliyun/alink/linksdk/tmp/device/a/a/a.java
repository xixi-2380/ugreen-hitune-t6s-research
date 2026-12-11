package com.aliyun.alink.linksdk.tmp.device.a.a;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.manager.discovery.DiscoveryMessage;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.api.DevFoundOutputParams;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.api.IDiscoveryFilter;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.connect.b.a.j;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.data.cloud.CloudLcaRequestParams;
import com.aliyun.alink.linksdk.tmp.data.cloud.EdgeGatewaysResponsePayload;
import com.aliyun.alink.linksdk.tmp.data.discovery.DiscoveryConfig;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr;
import com.aliyun.alink.linksdk.tmp.device.payload.discovery.DiscoveryRequestPayload;
import com.aliyun.alink.linksdk.tmp.device.request.other.GetDeviceNetTypesSupportedRequest;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.listener.IProcessListener;
import com.aliyun.alink.linksdk.tmp.service.DevService;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tmp.utils.WifiManagerUtil;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.iot.breeze.api.IBreeze;
import com.aliyun.linksdk.alcs.AlcsCmpSDK;
import com.google.gson.reflect.TypeToken;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.aliyun.alink.linksdk.tmp.device.a.d<a> implements INotifyHandler {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f15532y = "[Tmp]DiscoveryTask";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected b f15533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected RunnableC0067a f15534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Handler f15535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected long f15536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.tmp.connect.d f15537r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected IDiscoveryFilter f15538s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected Object f15539t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected Map<String, DeviceBasicData> f15540u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected List<c> f15541v;
    protected DiscoveryConfig w;
    protected volatile boolean x;

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tmp.device.a.a.a$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DiscoveryMessage f15542a;

        public AnonymousClass1(DiscoveryMessage discoveryMessage) {
            this.f15542a = discoveryMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            final int deviceNetType;
            final String dnByMac;
            String deviceSupportedNetTypesByPk = DeviceShadowMgr.getInstance().getDeviceSupportedNetTypesByPk(this.f15542a.productKey);
            if (TextUtils.isEmpty(deviceSupportedNetTypesByPk)) {
                DeviceShadowMgr.getInstance().updateDeviceNetTypesSupportedByPk(this.f15542a.productKey, true, new IProcessListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.a.a.1.1
                    @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
                    public void onFail(ErrorInfo errorInfo) {
                        TmpSdk.mHandler.post(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.a.a.a.1.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                a.this.a(anonymousClass1.f15542a, TmpEnum.DeviceNetType.NET_UNKNOWN.getValue(), (String) null);
                            }
                        });
                    }

                    @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
                    public void onSuccess(Object obj) {
                        final int deviceNetType2;
                        final String dnByMac2;
                        try {
                            deviceNetType2 = TmpEnum.DeviceNetType.formatDeviceNetType((List) ((GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse) JSON.parseObject(obj.toString(), GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse.class)).data);
                        } catch (Exception e10) {
                            androidx.media3.common.d.w(e10, new StringBuilder("  e:"), a.f15532y);
                            deviceNetType2 = 0;
                        }
                        if (TmpEnum.DeviceNetType.isWifiBtCombo(deviceNetType2)) {
                            dnByMac2 = AnonymousClass1.this.f15542a.modelType.equalsIgnoreCase("2") ? TmpStorage.getInstance().getDnByMac(AnonymousClass1.this.f15542a.deviceName) : TmpStorage.getInstance().getMacByDn(AnonymousClass1.this.f15542a.deviceName);
                        } else {
                            dnByMac2 = null;
                        }
                        TmpSdk.mHandler.post(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.a.a.a.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                a.this.a(anonymousClass1.f15542a, deviceNetType2, dnByMac2);
                            }
                        });
                    }
                });
                return;
            }
            try {
                deviceNetType = TmpEnum.DeviceNetType.formatDeviceNetType((List) ((GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse) JSON.parseObject(deviceSupportedNetTypesByPk, GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse.class)).data);
            } catch (Exception e10) {
                androidx.media3.common.d.w(e10, new StringBuilder("cached updateDeviceNetTypesSupported e:"), a.f15532y);
                deviceNetType = 0;
            }
            if (TmpEnum.DeviceNetType.isWifiBtCombo(deviceNetType)) {
                dnByMac = this.f15542a.modelType.equalsIgnoreCase("2") ? TmpStorage.getInstance().getDnByMac(this.f15542a.deviceName) : TmpStorage.getInstance().getMacByDn(this.f15542a.deviceName);
            } else {
                dnByMac = null;
            }
            TmpSdk.mHandler.post(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.a.a.a.1.2
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    a.this.a(anonymousClass1.f15542a, deviceNetType, dnByMac);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tmp.device.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class RunnableC0067a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected WeakReference<a> f15554a;

        public RunnableC0067a(a aVar) {
            this.f15554a = new WeakReference<>(aVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.f15554a.get();
            if (aVar != null) {
                aVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected WeakReference<a> f15555a;

        public b(a aVar) {
            this.f15555a = new WeakReference<>(aVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.f15555a.get();
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    public a(com.aliyun.alink.linksdk.tmp.connect.b bVar, IDevListener iDevListener) {
        super(null, iDevListener);
        this.f15589i = bVar;
        this.f15535p = new Handler(Looper.getMainLooper());
        this.f15533n = new b(this);
        this.f15534o = new RunnableC0067a(this);
        this.f15540u = new ConcurrentHashMap();
        this.f15541v = new CopyOnWriteArrayList();
        this.x = true;
    }

    public boolean c() {
        return this.x;
    }

    public void d() {
        ALog.d(f15532y, "startProbeDifferentDeivces");
        List<DeviceBasicData> allDeviceDataList = DeviceManager.getInstance().getAllDeviceDataList();
        if (allDeviceDataList == null || allDeviceDataList.isEmpty()) {
            ALog.d(f15532y, "startProbeDifferentDeivces allFoundDeviceList empty");
            return;
        }
        for (final DeviceBasicData deviceBasicData : allDeviceDataList) {
            if (!this.f15540u.containsKey(deviceBasicData.getDevId())) {
                c cVar = new c(this.f15588h, this.f15589i, deviceBasicData, new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.a.a.2
                    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
                    public void onFail(Object obj, ErrorInfo errorInfo) {
                        if (DevService.isDeviceWifiAndBleCombo(deviceBasicData.supportedNetType) && "2".equalsIgnoreCase(deviceBasicData.modelType)) {
                            DeviceBasicData deviceBasicData2 = DeviceManager.getInstance().getDeviceBasicData(TextHelper.combineStr(deviceBasicData.productKey, TmpStorage.getInstance().getDnByMac(deviceBasicData.mac)));
                            if (deviceBasicData2 != null) {
                                deviceBasicData2.localDiscoveryType &= ~TmpEnum.DeviceNetType.NET_BT.getValue();
                                ALog.d(a.f15532y, " combo ble offline device localDiscoveryType :" + deviceBasicData2.localDiscoveryType + deviceBasicData2);
                            }
                        }
                        DeviceManager.getInstance().removeDeviceBasicData(deviceBasicData.getDevId());
                        ALog.d(a.f15532y, "ProbeTask onFail basicData:" + deviceBasicData);
                        com.aliyun.alink.linksdk.tmp.device.d.a.a().a(deviceBasicData, TmpEnum.DiscoveryDeviceState.DISCOVERY_STATE_OFFLINE);
                    }

                    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
                    public void onSuccess(Object obj, OutputParams outputParams) {
                        ALog.d(a.f15532y, "ProbeTask onSuccess basicData:" + deviceBasicData);
                        com.aliyun.alink.linksdk.tmp.device.d.a.a().a(deviceBasicData, TmpEnum.DiscoveryDeviceState.DISCOVERY_STATE_ONLINE);
                    }
                });
                new com.aliyun.alink.linksdk.tmp.device.a.c().b(cVar).a();
                this.f15541v.add(cVar);
            }
        }
    }

    public void e() {
        ALog.d(f15532y, "stopProbeDifferentDeivces");
        this.f15535p.removeCallbacks(this.f15534o);
        List<c> list = this.f15541v;
        if (list == null || list.isEmpty()) {
            ALog.d(f15532y, "stopProbeDifferentDeivces mProbeTaskFlowList empty");
            return;
        }
        Iterator<c> it = this.f15541v.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f15541v.clear();
    }

    public void f() {
        Object obj = this.f15539t;
        if (obj == null || !(obj instanceof CloudLcaRequestParams)) {
            return;
        }
        CloudLcaRequestParams cloudLcaRequestParams = (CloudLcaRequestParams) obj;
        CloudUtils.getLcaDeviceList(cloudLcaRequestParams.groupId, cloudLcaRequestParams.gatewayIotId, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.a.a.3
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.e(a.f15532y, "queryCloudLcaDeviceList onFailure aRequest:" + aRequest + " aError:" + aError);
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                Object obj2;
                EdgeGatewaysResponsePayload.EdgeGatewaysData edgeGatewaysData;
                List<EdgeGatewaysResponsePayload.EdgeGatewaysData.EdgeGateway> list;
                ALog.d(a.f15532y, "queryCloudLcaDeviceList onResponse aRequest:" + aRequest + " aResponse:" + aResponse);
                if (aResponse == null || (obj2 = aResponse.data) == null) {
                    ALog.e(a.f15532y, "getLcaDeviceList onResponse null");
                    return;
                }
                EdgeGatewaysResponsePayload edgeGatewaysResponsePayload = (EdgeGatewaysResponsePayload) GsonUtils.fromJson(String.valueOf(obj2), new TypeToken<EdgeGatewaysResponsePayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.a.a.3.1
                }.getType());
                if (edgeGatewaysResponsePayload == null || (edgeGatewaysData = edgeGatewaysResponsePayload.data) == null || (list = edgeGatewaysData.edgeGateways) == null || list.isEmpty()) {
                    ALog.e(a.f15532y, "getLcaDeviceList payload null");
                    return;
                }
                boolean z10 = false;
                for (EdgeGatewaysResponsePayload.EdgeGatewaysData.EdgeGateway edgeGateway : edgeGatewaysResponsePayload.data.edgeGateways) {
                    List<EdgeGatewaysResponsePayload.EdgeGatewaysData.EdgeGateway.Model> list2 = edgeGateway.models;
                    if (list2 != null && !list2.isEmpty()) {
                        for (EdgeGatewaysResponsePayload.EdgeGatewaysData.EdgeGateway.Model model : edgeGateway.models) {
                            List<String> list3 = model.productKeys;
                            if (list3 != null && !list3.isEmpty()) {
                                for (String str : model.productKeys) {
                                    DeviceBasicData deviceBasicData = new DeviceBasicData(false);
                                    deviceBasicData.setProductKey(str);
                                    deviceBasicData.setDeviceName(model.deviceName);
                                    deviceBasicData.setModelType("4");
                                    if (a.this.f15538s != null) {
                                        ALog.w(a.f15532y, "mFilter true basicData:" + deviceBasicData.getDevId());
                                        if (a.this.f15538s.doFilter(deviceBasicData)) {
                                            z10 = true;
                                        }
                                    } else {
                                        z10 = true;
                                    }
                                    IDevListener iDevListener = ((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15586f;
                                    ALog.d(a.f15532y, "queryCloudLcaDeviceList outputParams callback:" + iDevListener + " isNeedNotify:" + z10 + " basicData：" + deviceBasicData);
                                    if (iDevListener != null && z10) {
                                        DevFoundOutputParams devFoundOutputParams = new DevFoundOutputParams();
                                        devFoundOutputParams.setProductKey(deviceBasicData.getProductKey());
                                        devFoundOutputParams.setDeviceName(deviceBasicData.getDeviceName());
                                        devFoundOutputParams.setModelType(deviceBasicData.getModelType());
                                        devFoundOutputParams.setStringValue(DevFoundOutputParams.PARAMS_GATEWAY_IOTID, edgeGateway.iotId);
                                        devFoundOutputParams.setStringValue(DevFoundOutputParams.PARAMS_GATEWAY_NAME, edgeGateway.name);
                                        devFoundOutputParams.setStringValue(DevFoundOutputParams.PARAMS_MODEL_NAME, model.modelName);
                                        iDevListener.onSuccess(((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15585e, devFoundOutputParams);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.tmp.event.INotifyHandler
    public void onMessage(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        a2(dVar, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a a(IDiscoveryFilter iDiscoveryFilter) {
        this.f15538s = iDiscoveryFilter;
        return (a) this.f15584d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a b(Object obj) {
        this.f15539t = obj;
        return (a) this.f15584d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a a(DiscoveryConfig discoveryConfig) {
        this.w = discoveryConfig;
        if (discoveryConfig != null) {
            this.f15539t = discoveryConfig.cloudLcaRequestParams;
        }
        return (a) this.f15584d;
    }

    public void b() {
        LogCat.d(f15532y, "onTimeOut");
        b(true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.aliyun.alink.linksdk.tmp.device.a.d
    public void b(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        this.f15535p.removeCallbacks(this.f15533n);
        this.f15589i.b();
        IDevListener iDevListener = this.f15586f;
        if (iDevListener == null) {
            LogCat.w(f15532y, "onFlowError empty error");
        } else {
            this.f15586f = null;
            iDevListener.onSuccess(this.f15585e, null);
        }
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        if (eVar == null || eVar.a() == null) {
            LogCat.e(f15532y, "addDevice error response null or unsuccess");
            return;
        }
        DiscoveryMessage discoveryMessage = (DiscoveryMessage) ((j) eVar).a().data;
        if (discoveryMessage == null) {
            ALog.e(f15532y, "onDeviceFound discoveryMessage or deviceInfo null");
        } else {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new AnonymousClass1(discoveryMessage));
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        d();
        this.x = false;
        super.a(dVar, eVar);
    }

    public void a(DiscoveryMessage discoveryMessage, int i3, String str) {
        boolean z10 = true;
        DeviceBasicData deviceBasicData = new DeviceBasicData(true);
        deviceBasicData.setProductKey(discoveryMessage.productKey);
        deviceBasicData.setDeviceName(discoveryMessage.deviceName);
        deviceBasicData.setModelType(discoveryMessage.modelType);
        deviceBasicData.setAddr(discoveryMessage.getIp());
        deviceBasicData.setPort(discoveryMessage.getPort());
        deviceBasicData.setSupportedNetType(i3);
        deviceBasicData.mac = discoveryMessage.mac;
        deviceBasicData.isPluginFound = true;
        deviceBasicData.extraData = discoveryMessage.extraData;
        if (!"1".equalsIgnoreCase(discoveryMessage.modelType) && "2".equalsIgnoreCase(discoveryMessage.modelType)) {
            deviceBasicData.localDiscoveryType = TmpEnum.DeviceNetType.NET_BT.getValue();
        } else {
            deviceBasicData.localDiscoveryType = TmpEnum.DeviceNetType.NET_WIFI.getValue();
        }
        this.f15540u.put(deviceBasicData.getDevId(), deviceBasicData);
        if (TmpEnum.DeviceNetType.isWifiBtCombo(i3) && !TextUtils.isEmpty(str)) {
            DeviceBasicData deviceBasicData2 = DeviceManager.getInstance().getDeviceBasicData(TextHelper.combineStr(discoveryMessage.productKey, str));
            if (deviceBasicData2 != null) {
                if (deviceBasicData.localDiscoveryType == TmpEnum.DeviceNetType.NET_WIFI.getValue() && (deviceBasicData2.localDiscoveryType | TmpEnum.DeviceNetType.NET_BT.getValue()) > 0) {
                    ALog.d(f15532y, "discovery combo wifi, try to close ble anotherComboDevData:" + deviceBasicData2 + " basicData:" + deviceBasicData + " TmpSdk.BREEZE:" + TmpSdk.BREEZE);
                    IBreeze iBreeze = TmpSdk.BREEZE;
                    if (iBreeze != null) {
                        iBreeze.close(deviceBasicData2.mac, (IBreeze.ConnectionCallback) null);
                    }
                }
                deviceBasicData2.localDiscoveryType |= deviceBasicData.localDiscoveryType;
                Map<String, Object> map = deviceBasicData2.extraData;
                if (map == null) {
                    deviceBasicData2.extraData = deviceBasicData.extraData;
                } else {
                    map.putAll(deviceBasicData.extraData);
                }
                deviceBasicData.localDiscoveryType = deviceBasicData2.localDiscoveryType;
            }
        }
        DeviceBasicData deviceBasicData3 = DeviceManager.getInstance().getDeviceBasicData(deviceBasicData.getDevId());
        if (deviceBasicData3 != null && !deviceBasicData3.isPluginFound) {
            deviceBasicData3.isPluginFound = true;
        }
        DeviceManager.getInstance().addDeviceBasicData(deviceBasicData);
        IDiscoveryFilter iDiscoveryFilter = this.f15538s;
        if (iDiscoveryFilter != null && !iDiscoveryFilter.doFilter(deviceBasicData)) {
            z10 = false;
        }
        com.aliyun.alink.linksdk.tmp.device.d.a.a().a(deviceBasicData, TmpEnum.DiscoveryDeviceState.DISCOVERY_STATE_ONLINE);
        IDevListener iDevListener = this.f15586f;
        ALog.d(f15532y, "onDeviceFound tmpHander:" + iDevListener + " isNeedNotify:" + z10 + " mFilter:" + this.f15538s + " basicData:" + deviceBasicData + " comboDeviceName:" + str + " nettype:" + i3);
        if (iDevListener == null || !z10) {
            return;
        }
        DevFoundOutputParams devFoundOutputParams = new DevFoundOutputParams();
        devFoundOutputParams.setProductKey(deviceBasicData.getProductKey());
        devFoundOutputParams.setDeviceName(deviceBasicData.getDeviceName());
        devFoundOutputParams.setModelType(deviceBasicData.getModelType());
        iDevListener.onSuccess(this.f15585e, devFoundOutputParams);
    }

    public boolean b(boolean z10) {
        ALog.d(f15532y, "stop isTimeout:" + z10);
        if (!z10) {
            e();
        }
        b(this.f15537r, (ErrorInfo) null);
        return true;
    }

    public void a(long j) {
        this.f15536q = j;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar, ErrorInfo errorInfo) {
        this.f15535p.removeCallbacks(this.f15533n);
        this.f15589i.b();
        IDevListener iDevListener = this.f15586f;
        if (iDevListener == null) {
            LogCat.e(f15532y, "onFlowComplete handler empty error");
        } else {
            this.f15586f = null;
            iDevListener.onSuccess(this.f15585e, null);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        this.x = false;
        super.b(dVar, errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        f();
        InetAddress broadcast = WifiManagerUtil.getBroadcast(WifiManagerUtil.getIpAddress(WifiManagerUtil.NetworkType.ETHERNET));
        if (broadcast != null) {
            AlcsCmpSDK.DISCOVERY_ADDR = broadcast.getHostAddress();
        }
        DiscoveryRequestPayload discoveryRequestPayload = new DiscoveryRequestPayload();
        discoveryRequestPayload.setMethod("core.service.dev");
        this.f15537r = com.aliyun.alink.linksdk.tmp.connect.a.c.d().a(this.f15585e).b(discoveryRequestPayload).a(broadcast != null ? broadcast.getHostAddress() : AlcsCmpSDK.DISCOVERY_ADDR).c();
        this.f15589i.a((int) this.f15536q, this.w, this);
        this.f15535p.postDelayed(this.f15533n, this.f15536q + 1000);
        this.f15535p.postDelayed(this.f15534o, this.f15536q);
        return true;
    }
}
