package com.aliyun.alink.linksdk.tmp.device.a.d;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener;
import com.aliyun.alink.linksdk.tmp.config.DefaultClientConfig;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.data.auth.AccessInfo;
import com.aliyun.alink.linksdk.tmp.device.panel.data.AccessInfoPayload;
import com.aliyun.alink.linksdk.tmp.device.panel.data.ProductInfoPayload;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener;
import com.aliyun.alink.linksdk.tmp.device.request.auth.GetComboAccessInfoRequest;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.service.DevService;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f15592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected Runnable f15593o;

    public a(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener) {
        super(aVar, deviceBasicData, deviceConfig, iDevListener);
        this.f15592n = BluetoothConstant.CONNECT_TIMEOUT;
        this.f15593o = new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                ALog.e("[Tmp]CreateConnectTask", "CreateClientConnectTask time out");
                a aVar2 = a.this;
                aVar2.onFail(((com.aliyun.alink.linksdk.tmp.device.a.d) aVar2).f15585e, new ErrorInfo(408, "timeout"));
                com.aliyun.alink.linksdk.tmp.connect.a.a(a.this.f15603q);
            }
        };
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d.b, com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onFail(Object obj, ErrorInfo errorInfo) {
        TmpSdk.mHandler.removeCallbacks(this.f15593o);
        super.onFail(obj, errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d.b, com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onSuccess(Object obj, OutputParams outputParams) {
        TmpSdk.mHandler.removeCallbacks(this.f15593o);
        super.onSuccess(obj, outputParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        DeviceConfig deviceConfig = this.f15591m;
        DefaultClientConfig defaultClientConfig = (DefaultClientConfig) deviceConfig;
        if (!TextUtils.isEmpty(deviceConfig.getBasicData().getIotId()) && (TextUtils.isEmpty(((DefaultClientConfig) this.f15591m).getAccessKey()) || TextUtils.isEmpty(((DefaultClientConfig) this.f15591m).getAccessToken()))) {
            d();
        } else if (TextUtils.isEmpty(this.f15591m.getBasicData().getIotId()) || !TextUtils.isEmpty(defaultClientConfig.mDateFormat)) {
            c();
        } else {
            b();
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public synchronized boolean a() {
        try {
            TmpSdk.mHandler.postDelayed(this.f15593o, 40000L);
            ALog.d("[Tmp]CreateConnectTask", "action mDeviceBasicData:" + this.j + " mConfig:" + this.f15591m);
            if (DevService.isDeviceWifiAndBleCombo(this.j.getSupportedNetType())) {
                final AccessInfo comboAccessInfo = TmpStorage.getInstance().getComboAccessInfo(this.f15591m.getBasicData().getDevId());
                if (comboAccessInfo != null) {
                    e();
                }
                GateWayRequest getComboAccessInfoRequest = new GetComboAccessInfoRequest(this.f15591m.getBasicData().getProductKey(), this.f15591m.getBasicData().getDeviceName(), null);
                getComboAccessInfoRequest.sendRequest(getComboAccessInfoRequest, new IGateWayRequestListener<GetComboAccessInfoRequest, GetComboAccessInfoRequest.GetComboAccessInfoResponse>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.a.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(GetComboAccessInfoRequest getComboAccessInfoRequest2, GetComboAccessInfoRequest.GetComboAccessInfoResponse getComboAccessInfoResponse) {
                        T t3;
                        T t8;
                        if (getComboAccessInfoResponse != null && (t8 = getComboAccessInfoResponse.data) != 0 && ((GetComboAccessInfoRequest.GetComboAccessInfoData) t8).accessInfo != null) {
                            TmpStorage tmpStorage = TmpStorage.getInstance();
                            String devId = ((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m.getBasicData().getDevId();
                            T t10 = getComboAccessInfoResponse.data;
                            tmpStorage.saveComboAccessInfo(devId, ((GetComboAccessInfoRequest.GetComboAccessInfoData) t10).accessInfo.accessKey, ((GetComboAccessInfoRequest.GetComboAccessInfoData) t10).accessInfo.accessToken);
                        }
                        if (getComboAccessInfoResponse != null && (t3 = getComboAccessInfoResponse.data) != 0 && ((GetComboAccessInfoRequest.GetComboAccessInfoData) t3).syncAccessInfo != null) {
                            TmpStorage tmpStorage2 = TmpStorage.getInstance();
                            String devId2 = ((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m.getBasicData().getDevId();
                            T t11 = getComboAccessInfoResponse.data;
                            tmpStorage2.saveSyncAccessInfo(devId2, ((GetComboAccessInfoRequest.GetComboAccessInfoData) t11).syncAccessInfo.accessKey, ((GetComboAccessInfoRequest.GetComboAccessInfoData) t11).syncAccessInfo.accessToken, ((GetComboAccessInfoRequest.GetComboAccessInfoData) t11).syncAccessInfo.authCode);
                        }
                        if (comboAccessInfo == null) {
                            a.this.e();
                        }
                    }

                    @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onFail(GetComboAccessInfoRequest getComboAccessInfoRequest2, AError aError) {
                        ALog.e("[Tmp]CreateConnectTask", "GetComboAccessInfoRequest onFail:" + aError);
                        if (comboAccessInfo == null) {
                            a.this.e();
                        }
                    }
                });
            } else {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    public void b() {
        final DefaultClientConfig defaultClientConfig = (DefaultClientConfig) this.f15591m;
        if (!TextUtils.isEmpty(defaultClientConfig.mDateFormat)) {
            c();
            return;
        }
        ProductInfoPayload.ProductInfo productInfo = TmpStorage.getInstance().getProductInfo(this.f15591m.getBasicData().getIotId());
        if (productInfo == null || TextUtils.isEmpty(productInfo.dataFormat)) {
            TmpSdk.getCloudProxy().queryProductInfo(this.f15591m.getBasicData().getIotId(), new ICloudProxyListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.a.3
                @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
                public void onFailure(String str, AError aError) {
                    a.this.c();
                }

                @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
                public void onResponse(String str, Object obj) {
                    ProductInfoPayload.ProductInfo productInfo2;
                    if (obj == null) {
                        ALog.e("[Tmp]CreateConnectTask", "queryProductInfo aResponse error null");
                        a.this.c();
                        return;
                    }
                    ProductInfoPayload productInfoPayload = (ProductInfoPayload) GsonUtils.fromJson(obj.toString(), new TypeToken<ProductInfoPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.a.3.1
                    }.getType());
                    if (productInfoPayload == null || (productInfo2 = productInfoPayload.data) == null || TextUtils.isEmpty(productInfo2.dataFormat)) {
                        ALog.e("[Tmp]CreateConnectTask", "queryProductInfo payload error ");
                        a.this.c();
                        return;
                    }
                    defaultClientConfig.mDateFormat = productInfoPayload.data.dataFormat;
                    TmpStorage.getInstance().saveProductInfo(((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m.getBasicData().getIotId(), productInfoPayload.data);
                    ALog.d("[Tmp]CreateConnectTask", "queryProductInfo onResponse dataFormat:" + defaultClientConfig.mDateFormat + " payload:" + productInfoPayload);
                    a.this.c();
                }
            });
        } else {
            defaultClientConfig.mDateFormat = productInfo.dataFormat;
            c();
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d.b
    public void c() {
        DefaultClientConfig defaultClientConfig = (DefaultClientConfig) this.f15591m;
        DeviceManager.getInstance().addDevIotId(defaultClientConfig.getDevId(), defaultClientConfig.getBasicData().getIotId());
        super.c();
    }

    public void d() {
        AccessInfo accessInfo;
        ALog.d("[Tmp]CreateConnectTask", "queryAccessInfo start");
        if (TextUtils.isEmpty(this.f15591m.getBasicData().getDevId())) {
            TmpStorage.getInstance().getDeviceInfo(this.f15591m.getBasicData().getIotId());
            accessInfo = null;
        } else {
            accessInfo = TmpStorage.getInstance().getAccessInfo(this.f15591m.getBasicData().getDevId());
            a(this.f15591m.getBasicData().getProductKey(), this.f15591m.getBasicData().getDeviceName());
        }
        if (accessInfo == null) {
            TmpSdk.getCloudProxy().queryAccessInfo(this.f15591m.getBasicData().getIotId(), new ICloudProxyListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.a.4
                @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
                public void onFailure(String str, AError aError) {
                    ALog.e("[Tmp]CreateConnectTask", "queryAccessInfo onResponse  error:" + aError);
                    AccessInfo accessInfo2 = TmpStorage.getInstance().getAccessInfo(((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m.getBasicData().getDevId(), TmpStorage.FLAG_LOCAL);
                    if (accessInfo2 != null && !TextUtils.isEmpty(accessInfo2.mAccessKey) && !TextUtils.isEmpty(accessInfo2.mAccessToken)) {
                        DefaultClientConfig defaultClientConfig = (DefaultClientConfig) ((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m;
                        defaultClientConfig.setAccessKey(accessInfo2.mAccessKey);
                        defaultClientConfig.setAccessToken(accessInfo2.mAccessToken);
                    }
                    a.this.b();
                }

                @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
                public void onResponse(String str, Object obj) {
                    List<AccessInfoPayload.AlcsDeviceInfo> list;
                    AccessInfoPayload accessInfoPayload = (AccessInfoPayload) GsonUtils.fromJson(obj.toString(), new TypeToken<AccessInfoPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.a.4.1
                    }.getType());
                    ALog.d("[Tmp]CreateConnectTask", "queryAccessInfo onResponse payload:" + accessInfoPayload);
                    if (accessInfoPayload == null || (list = accessInfoPayload.data) == null || list.isEmpty()) {
                        ALog.e("[Tmp]CreateConnectTask", "queryAccessInfo onResponse payload null");
                        AccessInfo accessInfo2 = TmpStorage.getInstance().getAccessInfo(((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m.getBasicData().getDevId(), TmpStorage.FLAG_LOCAL);
                        if (accessInfo2 != null && !TextUtils.isEmpty(accessInfo2.mAccessKey) && !TextUtils.isEmpty(accessInfo2.mAccessToken)) {
                            DefaultClientConfig defaultClientConfig = (DefaultClientConfig) ((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m;
                            defaultClientConfig.setAccessKey(accessInfo2.mAccessKey);
                            defaultClientConfig.setAccessToken(accessInfo2.mAccessToken);
                        }
                    } else {
                        AccessInfoPayload.AlcsDeviceInfo alcsDeviceInfo = accessInfoPayload.data.get(0);
                        DefaultClientConfig defaultClientConfig2 = (DefaultClientConfig) ((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m;
                        defaultClientConfig2.setAccessKey(alcsDeviceInfo.accessKey);
                        defaultClientConfig2.setAccessToken(alcsDeviceInfo.accessToken);
                        a.this.a(alcsDeviceInfo.productKey, alcsDeviceInfo.deviceName);
                        TmpStorage.DeviceInfo deviceInfo = new TmpStorage.DeviceInfo(alcsDeviceInfo.productKey, alcsDeviceInfo.deviceName);
                        TmpStorage.getInstance().saveDeviceInfo(((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m.getBasicData().getIotId(), alcsDeviceInfo.productKey, alcsDeviceInfo.deviceName);
                        TmpStorage.getInstance().saveIotId(alcsDeviceInfo.productKey, alcsDeviceInfo.deviceName, ((com.aliyun.alink.linksdk.tmp.device.a.d) a.this).f15591m.getBasicData().getIotId());
                        TmpStorage.getInstance().saveAccessInfo(deviceInfo.getId(), alcsDeviceInfo.accessKey, alcsDeviceInfo.accessToken);
                    }
                    a.this.b();
                }
            });
            return;
        }
        DefaultClientConfig defaultClientConfig = (DefaultClientConfig) this.f15591m;
        defaultClientConfig.setAccessKey(accessInfo.mAccessKey);
        defaultClientConfig.setAccessToken(accessInfo.mAccessToken);
        b();
    }
}
