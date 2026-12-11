package com.aliyun.alink.linksdk.tmp.device.panel.linkselection;

import D0.c;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalConst;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentConnectState;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentNet;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.api.IDevice;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener;
import com.aliyun.alink.linksdk.tmp.config.DefaultClientConfig;
import com.aliyun.alink.linksdk.tmp.data.auth.AccessInfo;
import com.aliyun.alink.linksdk.tmp.data.devdetail.DevDetailPayload;
import com.aliyun.alink.linksdk.tmp.data.ut.ExtraData;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr;
import com.aliyun.alink.linksdk.tmp.device.panel.data.AccessInfoPayload;
import com.aliyun.alink.linksdk.tmp.device.panel.data.GetPropPayload;
import com.aliyun.alink.linksdk.tmp.device.panel.data.InvokeServiceData;
import com.aliyun.alink.linksdk.tmp.device.panel.data.LocalConnectParams;
import com.aliyun.alink.linksdk.tmp.device.panel.data.PanelMethodExtraData;
import com.aliyun.alink.linksdk.tmp.device.panel.data.ProductInfoPayload;
import com.aliyun.alink.linksdk.tmp.device.panel.data.SetPropData;
import com.aliyun.alink.linksdk.tmp.device.panel.data.StatusPayload;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.AlcsEventListenerWrapper;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.AlcsMulChannelEventListenerWrapper;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelDeviceLocalInitListener;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelEventCallback;
import com.aliyun.alink.linksdk.tmp.device.payload.CommonResponsePayload;
import com.aliyun.alink.linksdk.tmp.device.payload.KeyValuePair;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.device.request.other.GetDeviceNetTypesSupportedRequest;
import com.aliyun.alink.linksdk.tmp.devicemodel.Property;
import com.aliyun.alink.linksdk.tmp.error.CommonError;
import com.aliyun.alink.linksdk.tmp.error.ParamsError;
import com.aliyun.alink.linksdk.tmp.error.UnknownError;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.service.DevService;
import com.aliyun.alink.linksdk.tmp.service.TmpUTPointEx;
import com.aliyun.alink.linksdk.tmp.service.UTPoint;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.ResponseUtils;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tmp.utils.UsageTrackUtils;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LocalChannelDevice {
    private static final String TAG = "[Tmp]LocalChannelDevice";
    private DeviceBasicData mBasicData;
    private IDevice mDevice;
    private String mIotId;
    public AlcsEventListenerWrapper mListenerWrapper;
    private CopyOnWriteArrayList<Runnable> mLocalTaskList = new CopyOnWriteArrayList<>();
    private AtomicBoolean mIsLocalIniting = new AtomicBoolean(false);
    private AtomicBoolean mIsInited = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AccessInfoListener implements IConnectSendListener, ICloudProxyListener {
        private IPanelCallback mCallback;
        private IPanelDeviceLocalInitListener mLocalInitListener;

        public AccessInfoListener(IPanelCallback iPanelCallback, IPanelDeviceLocalInitListener iPanelDeviceLocalInitListener) {
            this.mCallback = iPanelCallback;
            this.mLocalInitListener = iPanelDeviceLocalInitListener;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0076  */
        public void onComplete(AccessInfoPayload accessInfoPayload) {
            List<AccessInfoPayload.AlcsDeviceInfo> list;
            GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse;
            if (accessInfoPayload == null || (list = accessInfoPayload.data) == null || list.isEmpty()) {
                ALog.e(LocalChannelDevice.TAG, "queryAccessInfo payload error null callback:" + this.mCallback);
                LocalChannelDevice.this.initEndCallback(this.mCallback, false, new UnknownError());
                return;
            }
            final AccessInfoPayload.AlcsDeviceInfo alcsDeviceInfo = accessInfoPayload.data.get(0);
            ALog.d(LocalChannelDevice.TAG, "productKey:" + alcsDeviceInfo.productKey + " deviceName:" + alcsDeviceInfo.deviceName + " iotid:" + alcsDeviceInfo.iotId);
            AccessInfo accessInfo = new AccessInfo();
            accessInfo.mAccessKey = alcsDeviceInfo.accessKey;
            accessInfo.mAccessToken = alcsDeviceInfo.accessToken;
            ProductInfoPayload.ProductInfo productInfo = TmpStorage.getInstance().getProductInfo(LocalChannelDevice.this.mIotId);
            if (productInfo != null) {
                String deviceSupportedNetTypesByPk = DeviceShadowMgr.getInstance().getDeviceSupportedNetTypesByPk(productInfo.productKey);
                if (TextUtils.isEmpty(deviceSupportedNetTypesByPk)) {
                    getDeviceNetTypesSupportedResponse = null;
                } else {
                    getDeviceNetTypesSupportedResponse = (GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse) JSON.parseObject(deviceSupportedNetTypesByPk, GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse.class);
                }
            } else {
                getDeviceNetTypesSupportedResponse = null;
            }
            if ((productInfo != null && ("NET_BT".equalsIgnoreCase(productInfo.netType) || "NET_OTHER".equalsIgnoreCase(productInfo.netType))) || (getDeviceNetTypesSupportedResponse != null && DevService.isDeviceWifiAndBleCombo(TmpEnum.DeviceNetType.formatDeviceNetType((List) getDeviceNetTypesSupportedResponse.data)))) {
                CloudUtils.getDeviceExtendProperty(alcsDeviceInfo.iotId, TmpConstant.DATA_KEY_DEVICENAME, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.AccessInfoListener.1
                    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                    public void onFailure(ARequest aRequest, AError aError) {
                        StringBuilder sb2 = new StringBuilder("getDeviceExtendProperty onFailure error:");
                        sb2.append(aError == null ? "" : aError.toString());
                        ALog.w(LocalChannelDevice.TAG, sb2.toString());
                    }

                    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                    public void onResponse(ARequest aRequest, AResponse aResponse) {
                        Object obj;
                        if (aResponse == null || (obj = aResponse.data) == null) {
                            ALog.e(LocalChannelDevice.TAG, "getDeviceExtendProperty onResponse response or response.data empty");
                            return;
                        }
                        String string = obj.toString();
                        if (TextUtils.isEmpty(string)) {
                            ALog.e(LocalChannelDevice.TAG, "getDeviceExtendProperty data empty");
                            return;
                        }
                        try {
                            CommonResponsePayload commonResponsePayload = (CommonResponsePayload) JSON.parseObject(string, CommonResponsePayload.class);
                            if (commonResponsePayload == null || TextUtils.isEmpty((CharSequence) commonResponsePayload.getData())) {
                                return;
                            }
                            String str = (String) commonResponsePayload.getData();
                            DeviceManager deviceManager = DeviceManager.getInstance();
                            AccessInfoPayload.AlcsDeviceInfo alcsDeviceInfo2 = alcsDeviceInfo;
                            String str2 = alcsDeviceInfo2.productKey;
                            deviceManager.updateDeviceInfo(str2, str, str2, alcsDeviceInfo2.deviceName);
                        } catch (Exception e10) {
                            d.w(e10, new StringBuilder("getDeviceExtendProperty onResponse error:"), LocalChannelDevice.TAG);
                        }
                    }
                });
            }
            LocalChannelDevice.this.initDevice(new LocalConnectParams(), alcsDeviceInfo.productKey, alcsDeviceInfo.deviceName, alcsDeviceInfo.accessKey, alcsDeviceInfo.accessToken, this.mCallback, this.mLocalInitListener);
            TmpStorage.DeviceInfo deviceInfo = new TmpStorage.DeviceInfo(alcsDeviceInfo.productKey, alcsDeviceInfo.deviceName);
            TmpStorage.getInstance().saveDeviceInfo(LocalChannelDevice.this.mIotId, alcsDeviceInfo.productKey, alcsDeviceInfo.deviceName);
            TmpStorage.getInstance().saveIotId(alcsDeviceInfo.productKey, alcsDeviceInfo.deviceName, LocalChannelDevice.this.mIotId);
            TmpStorage.getInstance().saveAccessInfo(deviceInfo.getId(), alcsDeviceInfo.accessKey, alcsDeviceInfo.accessToken);
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
        public void onFailure(ARequest aRequest, AError aError) {
            LocalChannelDevice.this.initEndCallback(this.mCallback, false, new UnknownError());
        }

        @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
        public void onResponse(ARequest aRequest, AResponse aResponse) {
            if (aResponse == null || aResponse.data == null) {
                ALog.e(LocalChannelDevice.TAG, "queryAccessInfo aResponse error null callback:" + this.mCallback);
                LocalChannelDevice.this.initEndCallback(this.mCallback, false, new UnknownError());
                return;
            }
            ALog.d(LocalChannelDevice.TAG, "queryAccessInfo onResponse payload data:" + aResponse.data.toString().trim());
            onComplete((AccessInfoPayload) JSON.parseObject(aResponse.data.toString().trim(), new TypeReference<AccessInfoPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.AccessInfoListener.2
            }, new Feature[0]));
        }

        @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
        public void onFailure(String str, AError aError) {
            LocalChannelDevice.this.initEndCallback(this.mCallback, false, new UnknownError());
        }

        @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
        public void onResponse(String str, Object obj) {
            if (obj == null) {
                ALog.e(LocalChannelDevice.TAG, "queryAccessInfo aResponse error null callback:" + this.mCallback);
                LocalChannelDevice.this.initEndCallback(this.mCallback, false, new UnknownError());
                return;
            }
            ALog.d(LocalChannelDevice.TAG, "queryAccessInfo onResponse payload data:" + obj.toString().trim());
            onComplete((AccessInfoPayload) JSON.parseObject(obj.toString().trim(), new TypeReference<AccessInfoPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.AccessInfoListener.3
            }, new Feature[0]));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class NextTaskCallback implements IPanelCallback {
        private WeakReference<LocalChannelDevice> mLocalChannelDeviceRef;
        private IPanelCallback mPanelCallback;

        public NextTaskCallback(LocalChannelDevice localChannelDevice, IPanelCallback iPanelCallback) {
            this.mLocalChannelDeviceRef = new WeakReference<>(localChannelDevice);
            this.mPanelCallback = iPanelCallback;
        }

        @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
        public void onComplete(boolean z10, Object obj) {
            LocalChannelDevice localChannelDevice = this.mLocalChannelDeviceRef.get();
            IPanelCallback iPanelCallback = this.mPanelCallback;
            if (iPanelCallback != null) {
                iPanelCallback.onComplete(z10, obj);
            }
            if (localChannelDevice != null) {
                localChannelDevice.runNextTask();
            }
        }
    }

    public LocalChannelDevice(String str, TmpEnum.ChannelStrategy channelStrategy) {
        this.mIotId = str;
        TmpStorage.DeviceInfo deviceInfo = TmpStorage.getInstance().getDeviceInfo(this.mIotId);
        if (deviceInfo != null) {
            DeviceBasicData deviceBasicData = new DeviceBasicData(false);
            this.mBasicData = deviceBasicData;
            deviceBasicData.setIotId(this.mIotId);
            this.mBasicData.setProductKey(deviceInfo.mProductKey);
            this.mBasicData.setDeviceName(deviceInfo.mDeviceName);
            String macByDn = TmpStorage.getInstance().getMacByDn(deviceInfo.mDeviceName);
            if (!TextUtils.isEmpty(macByDn)) {
                DeviceManager deviceManager = DeviceManager.getInstance();
                String str2 = deviceInfo.mProductKey;
                deviceManager.updateDeviceInfo(str2, macByDn, str2, deviceInfo.mDeviceName);
            }
        }
        d.y("LocalChannelDevice iotId:", str, TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cacheDevDetail(String str, final String str2, final String str3) {
        TmpSdk.getCloudProxy().queryDeviceDetail(str, new ICloudProxyListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.15
            @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
            public void onFailure(String str4, AError aError) {
                ALog.e(LocalChannelDevice.TAG, "listBindingByDev onFailure aError:" + aError);
            }

            @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
            public void onResponse(String str4, Object obj) {
                DevDetailPayload devDetailPayload = (DevDetailPayload) GsonUtils.fromJson(obj.toString(), new TypeToken<DevDetailPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.15.1
                }.getType());
                if (devDetailPayload == null || devDetailPayload.data == null) {
                    ALog.e(LocalChannelDevice.TAG, "listBindingByDev onResponse payload data null");
                } else {
                    DeviceManager.getInstance().saveDeviceDetailInfo(TextHelper.combineStr(str2, str3), GsonUtils.toJson(devDetailPayload.data));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initDevice(LocalConnectParams localConnectParams, final String str, final String str2, String str3, String str4, final IPanelCallback iPanelCallback, final IPanelDeviceLocalInitListener iPanelDeviceLocalInitListener) {
        DeviceBasicData deviceBasicData = new DeviceBasicData(false);
        this.mBasicData = deviceBasicData;
        deviceBasicData.setIotId(this.mIotId);
        this.mBasicData.setProductKey(str);
        this.mBasicData.setDeviceName(str2);
        ProductInfoPayload.ProductInfo productInfo = TmpStorage.getInstance().getProductInfo(this.mIotId);
        if (productInfo != null && "ble-mesh".equalsIgnoreCase(productInfo.protocol) && "NET_BT".equalsIgnoreCase(productInfo.netType)) {
            this.mBasicData.setSupportedNetType(TmpEnum.DeviceNetType.NET_BLE_MESH.getValue());
        }
        TmpSdk.mHandler.post(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.13
            @Override // java.lang.Runnable
            public void run() {
                LocalChannelDevice localChannelDevice = LocalChannelDevice.this;
                localChannelDevice.cacheDevDetail(localChannelDevice.mIotId, str, str2);
            }
        });
        if (!isDeviceLocalFoud()) {
            ALog.e(TAG, "initDevice isDeviceLocalFoud not found return error");
            initEndCallback(iPanelCallback, false, new UnknownError());
            return;
        }
        UsageTrackUtils.reportUsage();
        this.mBasicData.setLocal(true);
        DeviceBasicData deviceBasicData2 = DeviceManager.getInstance().getDeviceBasicData(this.mBasicData.getDevId());
        if (deviceBasicData2 != null) {
            this.mBasicData.setPort(deviceBasicData2.getPort());
            this.mBasicData.setAddr(deviceBasicData2.getAddr());
        }
        ALog.d(TAG, "initLocalDevice mIsLocalIniting:" + isLocalIniting() + " callback:" + iPanelCallback);
        if (isLocalConnected()) {
            initEndCallback(iPanelCallback, true, null);
            return;
        }
        DefaultClientConfig defaultClientConfig = new DefaultClientConfig(this.mBasicData);
        defaultClientConfig.setAccessKey(str3);
        defaultClientConfig.setAccessToken(str4);
        defaultClientConfig.mConnectKeepType = localConnectParams.mConnectKeepType;
        IDevice iDeviceCreateDevice = DeviceManager.getInstance().createDevice(defaultClientConfig);
        this.mDevice = iDeviceCreateDevice;
        if (iDeviceCreateDevice == null) {
            ALog.e(TAG, "mDevice null");
            initEndCallback(iPanelCallback, true, null);
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        this.mDevice.init(null, new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.14
            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onFail(Object obj, ErrorInfo errorInfo) {
                ALog.e(LocalChannelDevice.TAG, "onFail errorInfo:" + errorInfo + " callback:" + iPanelCallback + " mDevice:" + LocalChannelDevice.this.mDevice);
                TmpEnum.DeviceState deviceState = TmpEnum.DeviceState.DISCONNECTED;
                if (LocalChannelDevice.this.mDevice != null) {
                    deviceState = LocalChannelDevice.this.mDevice.getDeviceState();
                }
                try {
                    jSONObject.put("type", LocalChannelDevice.this.getLocalConnectTypeFromConnectType());
                    jSONObject.put("localConnectionState", deviceState.getValue());
                } catch (JSONException e10) {
                    ALog.d(LocalChannelDevice.TAG, "onSuccess e2=" + e10);
                }
                LocalChannelDevice.this.localInitStateNotify(iPanelDeviceLocalInitListener, jSONObject);
                LocalChannelDevice.this.initEndCallback(iPanelCallback, false, new CommonError(errorInfo));
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onSuccess(Object obj, OutputParams outputParams) {
                ALog.d(LocalChannelDevice.TAG, "onSuccess returnValue:" + outputParams + " callback:" + iPanelCallback + " mDevice:" + LocalChannelDevice.this.mDevice);
                TmpEnum.DeviceState deviceState = TmpEnum.DeviceState.UNKNOW;
                if (LocalChannelDevice.this.mDevice == null) {
                    try {
                        jSONObject.put("type", LocalChannelDevice.this.getLocalConnectTypeFromConnectType());
                        jSONObject.put("localConnectionState", TmpEnum.DeviceState.DISCONNECTED.getValue());
                    } catch (JSONException e10) {
                        ALog.d(LocalChannelDevice.TAG, "onSuccess e=" + e10);
                    }
                    LocalChannelDevice.this.localInitStateNotify(iPanelDeviceLocalInitListener, jSONObject);
                    LocalChannelDevice.this.initEndCallback(iPanelCallback, false, new UnknownError());
                    return;
                }
                TmpEnum.DeviceState deviceState2 = LocalChannelDevice.this.mDevice.getDeviceState();
                try {
                    jSONObject.put("type", LocalChannelDevice.this.getLocalConnectTypeFromConnectType());
                    jSONObject.put("localConnectionState", deviceState2.getValue());
                } catch (JSONException e11) {
                    ALog.d(LocalChannelDevice.TAG, "onSuccess e2=" + e11);
                }
                LocalChannelDevice.this.localInitStateNotify(iPanelDeviceLocalInitListener, jSONObject);
                LocalChannelDevice.this.initEndCallback(iPanelCallback, true, new UnknownError());
            }
        });
        try {
            jSONObject.put("type", getLocalConnectTypeFromConnectType());
            jSONObject.put("localConnectionState", TmpEnum.DeviceState.CONNECTING.getValue());
        } catch (JSONException e10) {
            ALog.d(TAG, "onSuccess e2=" + e10);
        }
        localInitStateNotify(iPanelDeviceLocalInitListener, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initEndCallback(IPanelCallback iPanelCallback, boolean z10, Object obj) {
        setIsLocalIniting(false);
        if (iPanelCallback != null) {
            iPanelCallback.onComplete(z10, obj);
        }
        runNextTask();
    }

    private void initWithCloud(final IPanelCallback iPanelCallback, final IPanelDeviceLocalInitListener iPanelDeviceLocalInitListener) {
        ALog.d(TAG, "init  callback:" + iPanelCallback + " localInitListener:" + iPanelDeviceLocalInitListener);
        if (TmpSdk.getCloudProxy() == null) {
            initEndCallback(iPanelCallback, false, new UnknownError());
        } else {
            TmpSdk.getCloudProxy().queryProductInfo(this.mIotId, new ICloudProxyListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.2
                @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
                public void onFailure(String str, AError aError) {
                    AccessInfo accessInfo;
                    StringBuilder sbS = c.s("queryProductInfo onFailure id:", str, " error:");
                    sbS.append(aError == null ? TmpConstant.GROUP_ROLE_UNKNOWN : aError.toString());
                    ALog.e(LocalChannelDevice.TAG, sbS.toString());
                    TmpStorage.DeviceInfo deviceInfo = TmpStorage.getInstance().getDeviceInfo(LocalChannelDevice.this.mIotId);
                    if (deviceInfo != null) {
                        accessInfo = TmpStorage.getInstance().getAccessInfo(deviceInfo.getId());
                        String macByDn = TmpStorage.getInstance().getMacByDn(deviceInfo.mDeviceName);
                        if (!TextUtils.isEmpty(macByDn)) {
                            DeviceManager deviceManager = DeviceManager.getInstance();
                            String str2 = deviceInfo.mProductKey;
                            deviceManager.updateDeviceInfo(str2, macByDn, str2, deviceInfo.mDeviceName);
                        }
                    } else {
                        accessInfo = null;
                    }
                    if (accessInfo != null) {
                        LocalChannelDevice.this.initDevice(new LocalConnectParams(), deviceInfo.mProductKey, deviceInfo.mDeviceName, accessInfo.mAccessKey, accessInfo.mAccessToken, iPanelCallback, iPanelDeviceLocalInitListener);
                    } else {
                        ALog.d(LocalChannelDevice.TAG, "queryProductInfo onFailure callback false return");
                        LocalChannelDevice.this.initEndCallback(iPanelCallback, false, new UnknownError());
                    }
                }

                @Override // com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxyListener
                public void onResponse(String str, Object obj) {
                    ProductInfoPayload.ProductInfo productInfo;
                    if (obj == null) {
                        ALog.e(LocalChannelDevice.TAG, "queryProductInfo aResponse error null callback:" + iPanelCallback);
                        LocalChannelDevice.this.initEndCallback(iPanelCallback, false, new UnknownError());
                        return;
                    }
                    ProductInfoPayload productInfoPayload = (ProductInfoPayload) GsonUtils.fromJson(obj.toString(), new TypeToken<ProductInfoPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.2.1
                    }.getType());
                    if (productInfoPayload == null || (productInfo = productInfoPayload.data) == null || TextUtils.isEmpty(productInfo.dataFormat)) {
                        ALog.e(LocalChannelDevice.TAG, "queryProductInfo payload error :" + iPanelCallback);
                        LocalChannelDevice.this.initEndCallback(iPanelCallback, false, new UnknownError());
                        return;
                    }
                    TmpStorage.getInstance().saveProductInfo(LocalChannelDevice.this.mIotId, productInfoPayload.data);
                    ALog.d(LocalChannelDevice.TAG, "queryProductInfo onResponse dataFormat:" + productInfoPayload.data.dataFormat + " payload:" + productInfoPayload);
                    TmpSdk.getCloudProxy().queryAccessInfo(LocalChannelDevice.this.mIotId, LocalChannelDevice.this.new AccessInfoListener(iPanelCallback, iPanelDeviceLocalInitListener));
                }
            });
        }
    }

    private boolean isBleMeshDevice() {
        DeviceBasicData deviceBasicData = this.mBasicData;
        if (deviceBasicData != null) {
            return deviceBasicData.isBleMeshDevice();
        }
        return false;
    }

    private boolean isDeviceLocalFoud() {
        if (this.mBasicData == null) {
            ALog.e(TAG, "isDeviceLocalFoud mBasicData null");
            return false;
        }
        ALog.d(TAG, "isDeviceLocalFoud pk:" + this.mBasicData.getProductKey() + " dn:" + this.mBasicData.getDeviceName() + " Device:" + this.mDevice);
        if (this.mBasicData.isBleMeshDevice() || DeviceManager.getInstance().getDeviceBasicData(this.mBasicData.getDevId()) != null) {
            return true;
        }
        ALog.d(TAG, "isDeviceLocalFoud false");
        return false;
    }

    private boolean isLocalDisconnected() {
        IDevice iDevice = this.mDevice;
        return iDevice == null || TmpEnum.DeviceState.DISCONNECTED == iDevice.getDeviceState() || TmpEnum.DeviceState.UNKNOW == this.mDevice.getDeviceState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void localInitStateNotify(IPanelDeviceLocalInitListener iPanelDeviceLocalInitListener, JSONObject jSONObject) {
        ALog.d(TAG, "localInitStateNotify state:" + jSONObject + " IPanelDeviceLocalInitListener:" + iPanelDeviceLocalInitListener);
        if (iPanelDeviceLocalInitListener != null) {
            iPanelDeviceLocalInitListener.onDevStateChange(this.mIotId, jSONObject);
        }
    }

    public void addTask(Runnable runnable) {
        ALog.d(TAG, "addTask runnable:" + runnable);
        if (runnable == null) {
            return;
        }
        this.mLocalTaskList.add(runnable);
    }

    public TmpEnum.ConnectType getConnectType() {
        IDevice iDevice = this.mDevice;
        return iDevice == null ? TmpEnum.ConnectType.CONNECT_TYPE_UNKNOWN : iDevice.getConnectType();
    }

    public String getDeviceName() {
        DeviceBasicData deviceBasicData = this.mBasicData;
        if (deviceBasicData != null) {
            return deviceBasicData.getDeviceName();
        }
        return null;
    }

    public int getLocalConnectTypeFromConnectType() {
        int i3 = getConnectType().value;
        if (i3 == TmpEnum.ConnectType.CONNECT_TYPE_BLE.value) {
            return 2;
        }
        if (i3 == TmpEnum.ConnectType.CONNECT_TYPE_COAP.value) {
            return 1;
        }
        return i3 == TmpEnum.ConnectType.CONNECT_TYPE_TGMESH.value ? 5 : 0;
    }

    public void getLocalConnectionState(IPanelCallback iPanelCallback) {
        IDevice iDevice;
        TmpEnum.DeviceState deviceState = TmpEnum.DeviceState.DISCONNECTED;
        ALog.d(TAG, "getLocalConnectionState islocaliniting:" + isLocalIniting() + " isIniting:" + isInit());
        if (isDeviceLocalFoud() && (iDevice = this.mDevice) != null) {
            deviceState = iDevice.getDeviceState();
        } else if (isLocalIniting() && isDeviceLocalFoud()) {
            deviceState = TmpEnum.DeviceState.CONNECTING;
        } else if (isLocalConnected() && isDeviceLocalFoud()) {
            deviceState = TmpEnum.DeviceState.CONNECTED;
        } else {
            isDeviceLocalFoud();
        }
        JSONObject jSONObject = new JSONObject();
        int localConnectTypeFromConnectType = getLocalConnectTypeFromConnectType();
        try {
            jSONObject.put("type", localConnectTypeFromConnectType);
            jSONObject.put("localConnectionState", deviceState.getValue());
        } catch (JSONException e10) {
            ALog.w(TAG, "getLocalConnectionState exception=" + e10);
            e10.printStackTrace();
        }
        StringBuilder sbP = c.p(localConnectTypeFromConnectType, "getLocalConnectionState() type:", ", getConnectType=");
        sbP.append(getConnectType());
        sbP.append("deviceState:");
        sbP.append(deviceState);
        ALog.d(TAG, sbP.toString());
        iPanelCallback.onComplete(true, jSONObject);
    }

    public String getProductKey() {
        DeviceBasicData deviceBasicData = this.mBasicData;
        if (deviceBasicData != null) {
            return deviceBasicData.getProductKey();
        }
        return null;
    }

    public void getProperties(final IPanelCallback iPanelCallback, boolean z10) {
        Runnable runnable;
        ALog.d(TAG, "getProperties  callback:" + iPanelCallback + " bCache:" + z10);
        if (iPanelCallback == null) {
            ALog.e(TAG, "getProperties callback null");
            return;
        }
        if (isBleMeshDevice()) {
            iPanelCallback.onComplete(false, new UnknownError());
            ALog.e(TAG, "mesh does not support local get property");
            return;
        }
        if (this.mBasicData != null && !isDeviceLocalFoud()) {
            iPanelCallback.onComplete(false, new UnknownError());
            return;
        }
        if (isLocalConnected()) {
            getProperties(new NextTaskCallback(this, iPanelCallback));
            return;
        }
        if (z10) {
            runnable = new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.3
                @Override // java.lang.Runnable
                public void run() {
                    LocalChannelDevice localChannelDevice = LocalChannelDevice.this;
                    localChannelDevice.getProperties(new NextTaskCallback(localChannelDevice, iPanelCallback), false);
                }
            };
        } else {
            iPanelCallback.onComplete(false, new UnknownError());
            runnable = null;
        }
        startLocalConnectAndCacheTask(runnable, z10);
    }

    public void getStatus(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "simulateGetStatus callback:" + iPanelCallback);
        StatusPayload statusPayload = new StatusPayload();
        statusPayload.code = 200;
        statusPayload.f15694id = UUID.randomUUID().toString();
        statusPayload.data.time = System.currentTimeMillis();
        statusPayload.data.status = 1;
        iPanelCallback.onComplete(true, GsonUtils.toJson(statusPayload));
    }

    public void init(LocalConnectParams localConnectParams, final IPanelCallback iPanelCallback, final IPanelDeviceLocalInitListener iPanelDeviceLocalInitListener) {
        ALog.d(TAG, "init callback:" + iPanelCallback + " localInitListener:" + iPanelDeviceLocalInitListener + " connectParams:" + localConnectParams);
        this.mIsInited.set(true);
        if (isLocalIniting()) {
            initEndCallback(iPanelCallback, false, new UnknownError());
            return;
        }
        if (isLocalConnected()) {
            initEndCallback(iPanelCallback, true, new UnknownError());
            return;
        }
        setIsLocalIniting(true);
        ProductInfoPayload.ProductInfo productInfo = TmpStorage.getInstance().getProductInfo(this.mIotId);
        if (productInfo == null) {
            initWithCloud(iPanelCallback, iPanelDeviceLocalInitListener);
            return;
        }
        final TmpStorage.DeviceInfo deviceInfo = TmpStorage.getInstance().getDeviceInfo(this.mIotId);
        if (deviceInfo == null) {
            initWithCloud(iPanelCallback, iPanelDeviceLocalInitListener);
            return;
        }
        final AccessInfo accessInfo = TmpStorage.getInstance().getAccessInfo(deviceInfo.getId());
        if (accessInfo == null) {
            initWithCloud(iPanelCallback, iPanelDeviceLocalInitListener);
            return;
        }
        String deviceSupportedNetTypesByPk = DeviceShadowMgr.getInstance().getDeviceSupportedNetTypesByPk(deviceInfo.mProductKey);
        GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse = !TextUtils.isEmpty(deviceSupportedNetTypesByPk) ? (GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse) JSON.parseObject(deviceSupportedNetTypesByPk, GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse.class) : null;
        String macByDn = TmpStorage.getInstance().getMacByDn(deviceInfo.mDeviceName);
        if (!TextUtils.isEmpty(macByDn)) {
            DeviceManager deviceManager = DeviceManager.getInstance();
            String str = deviceInfo.mProductKey;
            deviceManager.updateDeviceInfo(str, macByDn, str, deviceInfo.mDeviceName);
        } else if (!isBleMeshDevice() && ("NET_BT".equalsIgnoreCase(productInfo.netType) || "NET_OTHER".equalsIgnoreCase(productInfo.netType) || (getDeviceNetTypesSupportedResponse != null && DevService.isDeviceWifiAndBleCombo(TmpEnum.DeviceNetType.formatDeviceNetType((List) getDeviceNetTypesSupportedResponse.data))))) {
            CloudUtils.getDeviceExtendProperty(this.mIotId, TmpConstant.DATA_KEY_DEVICENAME, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.1
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    StringBuilder sb2 = new StringBuilder("getDeviceExtendProperty onFailure error:");
                    sb2.append(aError == null ? "" : aError.toString());
                    ALog.w(LocalChannelDevice.TAG, sb2.toString());
                    LocalChannelDevice localChannelDevice = LocalChannelDevice.this;
                    LocalConnectParams localConnectParams2 = new LocalConnectParams();
                    TmpStorage.DeviceInfo deviceInfo2 = deviceInfo;
                    String str2 = deviceInfo2.mProductKey;
                    String str3 = deviceInfo2.mDeviceName;
                    AccessInfo accessInfo2 = accessInfo;
                    localChannelDevice.initDevice(localConnectParams2, str2, str3, accessInfo2.mAccessKey, accessInfo2.mAccessToken, iPanelCallback, iPanelDeviceLocalInitListener);
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    Object obj;
                    if (aResponse == null || (obj = aResponse.data) == null) {
                        ALog.e(LocalChannelDevice.TAG, "getDeviceExtendProperty onResponse response or response.data empty");
                    } else {
                        String string = obj.toString();
                        if (TextUtils.isEmpty(string)) {
                            ALog.e(LocalChannelDevice.TAG, "getDeviceExtendProperty data empty");
                        } else {
                            try {
                                CommonResponsePayload commonResponsePayload = (CommonResponsePayload) JSON.parseObject(string, CommonResponsePayload.class);
                                if (commonResponsePayload != null && !TextUtils.isEmpty((CharSequence) commonResponsePayload.getData())) {
                                    String str2 = (String) commonResponsePayload.getData();
                                    DeviceManager deviceManager2 = DeviceManager.getInstance();
                                    TmpStorage.DeviceInfo deviceInfo2 = deviceInfo;
                                    String str3 = deviceInfo2.mProductKey;
                                    deviceManager2.updateDeviceInfo(str3, str2, str3, deviceInfo2.mDeviceName);
                                }
                            } catch (Exception e10) {
                                d.w(e10, new StringBuilder("getDeviceExtendProperty onResponse error:"), LocalChannelDevice.TAG);
                            }
                        }
                    }
                    LocalChannelDevice localChannelDevice = LocalChannelDevice.this;
                    LocalConnectParams localConnectParams2 = new LocalConnectParams();
                    TmpStorage.DeviceInfo deviceInfo3 = deviceInfo;
                    String str4 = deviceInfo3.mProductKey;
                    String str5 = deviceInfo3.mDeviceName;
                    AccessInfo accessInfo2 = accessInfo;
                    localChannelDevice.initDevice(localConnectParams2, str4, str5, accessInfo2.mAccessKey, accessInfo2.mAccessToken, iPanelCallback, iPanelDeviceLocalInitListener);
                }
            });
            return;
        }
        initDevice(new LocalConnectParams(), deviceInfo.mProductKey, deviceInfo.mDeviceName, accessInfo.mAccessKey, accessInfo.mAccessToken, iPanelCallback, iPanelDeviceLocalInitListener);
    }

    public void invokeService(final String str, final PanelMethodExtraData panelMethodExtraData, final IPanelCallback iPanelCallback, boolean z10) {
        Runnable runnable;
        ALog.d(TAG, "invokeServiceLocal params:" + str + " callback:" + iPanelCallback + " bCache:" + z10);
        if (iPanelCallback == null) {
            ALog.e(TAG, "getProperties callback null");
            return;
        }
        if (isBleMeshDevice()) {
            iPanelCallback.onComplete(false, new UnknownError());
            ALog.e(TAG, "mesh does not support local invoke service");
        } else {
            if (isLocalConnected()) {
                invokeService(str, panelMethodExtraData, new NextTaskCallback(this, iPanelCallback));
                return;
            }
            if (z10) {
                runnable = new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.8
                    @Override // java.lang.Runnable
                    public void run() {
                        LocalChannelDevice localChannelDevice = LocalChannelDevice.this;
                        localChannelDevice.invokeService(str, panelMethodExtraData, new NextTaskCallback(localChannelDevice, iPanelCallback), false);
                    }
                };
            } else {
                iPanelCallback.onComplete(false, new ParamsError());
                runnable = null;
            }
            startLocalConnectAndCacheTask(runnable, z10);
        }
    }

    public boolean isInit() {
        ALog.d(TAG, "isInit iotId: mIotId :" + this.mIsInited.get());
        return this.mIsInited.get();
    }

    public boolean isLocalConnected() {
        IDevice iDevice = this.mDevice;
        boolean z10 = false;
        if (iDevice != null && TmpEnum.DeviceState.CONNECTED == iDevice.getDeviceState()) {
            z10 = true;
        }
        ALog.d(TAG, "isLocalConnected isLocalConnected:" + z10 + " mDevice:" + this.mDevice);
        return z10;
    }

    public boolean isLocalIniting() {
        IDevice iDevice;
        boolean z10 = this.mIsLocalIniting.get() || ((iDevice = this.mDevice) != null && iDevice.getDeviceState() == TmpEnum.DeviceState.CONNECTING);
        ALog.d(TAG, "isLocalIniting :" + z10);
        return z10;
    }

    public void runNextTask() {
        Runnable runnableRemove;
        ALog.d(TAG, "runNextTask mLocalTaskList:" + this.mLocalTaskList.size());
        CopyOnWriteArrayList<Runnable> copyOnWriteArrayList = this.mLocalTaskList;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty() || (runnableRemove = this.mLocalTaskList.remove(0)) == null) {
            return;
        }
        runnableRemove.run();
    }

    public void setIsLocalIniting(boolean z10) {
        ALog.d(TAG, "setIsLocalIniting :" + z10 + " mIsLocalIniting:" + this.mIsLocalIniting.get());
        this.mIsLocalIniting.compareAndSet(z10 ^ true, z10);
    }

    public void setProperties(final String str, final PanelMethodExtraData panelMethodExtraData, final IPanelCallback iPanelCallback, boolean z10) {
        Runnable runnable;
        ALog.d(TAG, "setProperties params:" + str + " callback:" + iPanelCallback + " bCache:" + z10);
        if (iPanelCallback == null) {
            ALog.e(TAG, "getProperties callback null");
            return;
        }
        if (isLocalConnected()) {
            setProperties(str, panelMethodExtraData, new NextTaskCallback(this, iPanelCallback));
            return;
        }
        if (z10) {
            runnable = new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.5
                @Override // java.lang.Runnable
                public void run() {
                    LocalChannelDevice localChannelDevice = LocalChannelDevice.this;
                    localChannelDevice.setProperties(str, panelMethodExtraData, new NextTaskCallback(localChannelDevice, iPanelCallback), false);
                }
            };
        } else {
            iPanelCallback.onComplete(false, new ParamsError());
            runnable = null;
        }
        startLocalConnectAndCacheTask(runnable, z10);
    }

    public void startLocalConnect(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "startLocalConnect callback:" + iPanelCallback);
        if (iPanelCallback == null) {
            ALog.e(TAG, "startLocalConnect callback null");
            return;
        }
        if (isLocalConnected() || isLocalIniting()) {
            iPanelCallback.onComplete(true, null);
            return;
        }
        LocalConnectParams localConnectParams = new LocalConnectParams();
        localConnectParams.mConnectKeepType = AlcsPalConst.CONNECT_KEEP_TYPE_PERSISTENCE;
        init(localConnectParams, iPanelCallback, null);
    }

    public void startLocalConnectAndCacheTask(Runnable runnable, boolean z10) {
        addTask(runnable);
        if (isLocalConnected()) {
            runNextTask();
            return;
        }
        if (isLocalIniting()) {
            if (PersistentNet.getInstance().getConnectState() == PersistentConnectState.CONNECTED) {
                runNextTask();
            }
        } else if (z10) {
            init(new LocalConnectParams(), new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.16
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z11, Object obj) {
                    LocalChannelDevice.this.runNextTask();
                }
            }, null);
        } else {
            runNextTask();
        }
    }

    public void stopLocalConnect(final IPanelCallback iPanelCallback) {
        if (iPanelCallback == null) {
            ALog.e(TAG, "stopLocalConnect callback null");
            return;
        }
        if (!isDeviceLocalFoud()) {
            iPanelCallback.onComplete(true, null);
            return;
        }
        if (!isLocalDisconnected() && !isLocalIniting()) {
            iPanelCallback.onComplete(true, null);
            return;
        }
        addTask(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.12
            @Override // java.lang.Runnable
            public void run() {
                if (LocalChannelDevice.this.mDevice != null) {
                    LocalChannelDevice.this.mDevice.unInit();
                    LocalChannelDevice.this.mDevice = null;
                }
                iPanelCallback.onComplete(true, null);
            }
        });
        if (isLocalConnected()) {
            runNextTask();
        }
    }

    public void subAllEvents(final IPanelEventCallback iPanelEventCallback, final IPanelCallback iPanelCallback, boolean z10) {
        Runnable runnable;
        ALog.d(TAG, "subAllEvents listener:" + iPanelEventCallback + " callback:" + iPanelCallback + " bCache:" + z10 + " device:" + this.mDevice);
        if (iPanelEventCallback == null) {
            ALog.e(TAG, "getProperties listener null");
            return;
        }
        if (this.mBasicData != null && !isDeviceLocalFoud()) {
            if (iPanelCallback != null) {
                iPanelCallback.onComplete(false, new ParamsError());
            }
        } else {
            if (isLocalConnected()) {
                subAllEvents(iPanelEventCallback, new NextTaskCallback(this, iPanelCallback));
                return;
            }
            if (z10) {
                runnable = new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.11
                    @Override // java.lang.Runnable
                    public void run() {
                        LocalChannelDevice localChannelDevice = LocalChannelDevice.this;
                        localChannelDevice.subAllEvents(iPanelEventCallback, new NextTaskCallback(localChannelDevice, iPanelCallback), false);
                    }
                };
            } else {
                if (iPanelCallback != null) {
                    iPanelCallback.onComplete(false, new ParamsError());
                }
                runnable = null;
            }
            startLocalConnectAndCacheTask(runnable, z10);
        }
    }

    public void uninit() {
        ALog.d(TAG, "uninit mDevice:" + this.mDevice);
        IDevice iDevice = this.mDevice;
        if (iDevice != null) {
            AlcsEventListenerWrapper alcsEventListenerWrapper = this.mListenerWrapper;
            if (alcsEventListenerWrapper != null) {
                iDevice.removeDeviceStateChangeListener(alcsEventListenerWrapper);
                this.mListenerWrapper = null;
            }
            this.mDevice.unInit();
            this.mDevice = null;
        }
        this.mIsLocalIniting.set(false);
        this.mIsInited.set(false);
    }

    private void setProperties(String str, PanelMethodExtraData panelMethodExtraData, final IPanelCallback iPanelCallback) {
        Map<String, ValueWrapper> map;
        ALog.d(TAG, "setPropertiesinner params:" + str + " callback:" + iPanelCallback + " mDevice:" + this.mDevice);
        if (iPanelCallback == null) {
            ALog.e(TAG, "setProperties callback null");
            return;
        }
        if (this.mDevice == null) {
            iPanelCallback.onComplete(false, new ParamsError());
            ALog.e(TAG, "setProperties mDevice null");
            return;
        }
        final UTPoint uTPointCreateUTPoint = UTPoint.createUTPoint(panelMethodExtraData, "/thing/properties/set");
        if (uTPointCreateUTPoint != null) {
            uTPointCreateUTPoint.trackStart();
        }
        final TmpUTPointEx tmpUTPointEx = new TmpUTPointEx(this.mIotId, uTPointCreateUTPoint == null ? "" : uTPointCreateUTPoint.getPerformanceId(), "alcs");
        tmpUTPointEx.trackStart();
        SetPropData setPropData = (SetPropData) GsonUtils.fromJson(str, new TypeToken<SetPropData>() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.6
        }.getType());
        ArrayList arrayList = new ArrayList();
        if (setPropData != null && (map = setPropData.items) != null) {
            for (Map.Entry<String, ValueWrapper> entry : map.entrySet()) {
                arrayList.add(new KeyValuePair(entry.getKey(), entry.getValue()));
            }
        }
        this.mDevice.setPropertyValue(new ExtraData(panelMethodExtraData), arrayList, (Object) null, new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.7
            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onFail(Object obj, ErrorInfo errorInfo) {
                ALog.d(LocalChannelDevice.TAG, "setProperties onFail:" + errorInfo);
                UTPoint uTPoint = uTPointCreateUTPoint;
                if (uTPoint != null) {
                    uTPoint.trackEnd();
                }
                tmpUTPointEx.trackEnd(errorInfo == null ? -1 : errorInfo.getErrorCode());
                iPanelCallback.onComplete(false, new CommonError(errorInfo));
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onSuccess(Object obj, OutputParams outputParams) {
                ALog.d(LocalChannelDevice.TAG, "setProperties onSuccess:" + outputParams);
                UTPoint uTPoint = uTPointCreateUTPoint;
                if (uTPoint != null) {
                    uTPoint.trackEnd();
                }
                tmpUTPointEx.trackEnd(0);
                iPanelCallback.onComplete(true, ResponseUtils.getSuccessRspJson(new JSONObject()));
            }
        });
    }

    private void subAllEvents(IPanelEventCallback iPanelEventCallback, IPanelCallback iPanelCallback) {
        ALog.d(TAG, "private subAllEvents listener:" + iPanelEventCallback + " callback:" + iPanelCallback + " mDevice:" + this.mDevice);
        if (iPanelEventCallback == null) {
            ALog.e(TAG, "subAllEvents callback null");
            return;
        }
        IDevice iDevice = this.mDevice;
        if (iDevice == null) {
            if (iPanelCallback != null) {
                iPanelCallback.onComplete(false, new ParamsError());
                return;
            }
            return;
        }
        AlcsEventListenerWrapper alcsEventListenerWrapper = this.mListenerWrapper;
        if (alcsEventListenerWrapper != null) {
            iDevice.removeDeviceStateChangeListener(alcsEventListenerWrapper);
        }
        AlcsMulChannelEventListenerWrapper alcsMulChannelEventListenerWrapper = new AlcsMulChannelEventListenerWrapper(this, this.mBasicData, iPanelCallback, iPanelEventCallback);
        this.mListenerWrapper = alcsMulChannelEventListenerWrapper;
        this.mDevice.addDeviceStateChangeListener(alcsMulChannelEventListenerWrapper);
        this.mDevice.subAllEvents(null, this.mListenerWrapper);
    }

    private void invokeService(String str, PanelMethodExtraData panelMethodExtraData, final IPanelCallback iPanelCallback) {
        ALog.d(TAG, "invokeServiceLocal params:" + str + " callback:" + iPanelCallback + " mDevice:" + this.mDevice);
        if (iPanelCallback == null) {
            ALog.e(TAG, "setProperties callback null");
            return;
        }
        if (this.mDevice == null) {
            iPanelCallback.onComplete(false, new ParamsError());
            ALog.e(TAG, "setProperties mDevice null");
            return;
        }
        if (isBleMeshDevice()) {
            iPanelCallback.onComplete(false, new UnknownError());
            ALog.e(TAG, "mesh does not support local invoke service");
            return;
        }
        InvokeServiceData invokeServiceData = (InvokeServiceData) GsonUtils.fromJson(str, new TypeToken<InvokeServiceData>() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.9
        }.getType());
        ArrayList arrayList = new ArrayList();
        Map<String, ValueWrapper> map = invokeServiceData.args;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, ValueWrapper> entry : invokeServiceData.args.entrySet()) {
                arrayList.add(new KeyValuePair(entry.getKey(), entry.getValue()));
            }
        }
        this.mDevice.invokeService(invokeServiceData.identifier, arrayList, new ExtraData(panelMethodExtraData), (Object) null, new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.10
            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onFail(Object obj, ErrorInfo errorInfo) {
                ALog.d(LocalChannelDevice.TAG, "invokeService onFail:" + errorInfo);
                iPanelCallback.onComplete(false, new CommonError(errorInfo));
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onSuccess(Object obj, OutputParams outputParams) {
                ALog.d(LocalChannelDevice.TAG, "invokeService onSuccess:" + outputParams);
                String json = GsonUtils.toJson(outputParams);
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!TextUtils.isEmpty(json)) {
                        jSONObject = new JSONObject(json);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                iPanelCallback.onComplete(true, ResponseUtils.getSuccessRspJson(jSONObject));
            }
        });
    }

    private void getProperties(final IPanelCallback iPanelCallback) {
        ALog.d(TAG, "getProperties  callback:" + iPanelCallback + " mDevice:" + this.mDevice);
        if (iPanelCallback == null) {
            ALog.e(TAG, "getProperties callback null");
            return;
        }
        if (this.mDevice == null) {
            iPanelCallback.onComplete(false, new UnknownError());
            ALog.e(TAG, "getProperties mDevice null");
            return;
        }
        if (isBleMeshDevice()) {
            iPanelCallback.onComplete(false, new UnknownError());
            ALog.e(TAG, "mesh does not support local get property");
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<Property> properties = this.mDevice.getProperties();
        if (properties != null && !properties.isEmpty()) {
            for (Property property : properties) {
                if (property != null) {
                    arrayList.add(property.getIdentifier());
                }
            }
        }
        this.mDevice.getPropertyValue(arrayList, null, new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice.4
            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onFail(Object obj, ErrorInfo errorInfo) {
                iPanelCallback.onComplete(false, new CommonError(errorInfo));
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onSuccess(Object obj, OutputParams outputParams) {
                JSONObject jSONObject = null;
                if (LocalChannelDevice.this.mDevice == null) {
                    onFail(obj, null);
                    return;
                }
                Map<String, ValueWrapper> allPropertyValue = LocalChannelDevice.this.mDevice.getAllPropertyValue();
                if (allPropertyValue != null && !allPropertyValue.isEmpty()) {
                    GetPropPayload getPropPayload = new GetPropPayload();
                    for (Map.Entry<String, ValueWrapper> entry : allPropertyValue.entrySet()) {
                        ALog.d(LocalChannelDevice.TAG, "key:" + entry.getKey() + " value:" + entry.getValue());
                        getPropPayload.data.put(entry.getKey(), new GetPropPayload.PropItem(0L, entry.getValue()));
                    }
                    ALog.d(LocalChannelDevice.TAG, "getProperties curTime:0 data::" + getPropPayload);
                    try {
                        jSONObject = new JSONObject(GsonUtils.toJson(getPropPayload.data));
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                if (jSONObject != null) {
                    iPanelCallback.onComplete(true, ResponseUtils.getSuccessRspJson(jSONObject));
                } else {
                    ALog.d(LocalChannelDevice.TAG, "getPropertyValue onSuccess object null");
                    iPanelCallback.onComplete(false, new ParamsError());
                }
            }
        });
    }
}
