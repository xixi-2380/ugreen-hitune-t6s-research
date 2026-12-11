package com.aliyun.alink.linksdk.tmp.device.deviceshadow;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.connect.a;
import com.aliyun.alink.linksdk.tmp.connect.b.a.b;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.data.deviceshadow.UpdateParam;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.component.AliasNotifyData;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.component.PropertyAlias;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback;
import com.aliyun.alink.linksdk.tmp.device.payload.CommonResponsePayload;
import com.aliyun.alink.linksdk.tmp.device.payload.discovery.GetTslResponsePayload;
import com.aliyun.alink.linksdk.tmp.device.request.DeviceExtended.GetDeviceExtendRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener;
import com.aliyun.alink.linksdk.tmp.device.request.other.GetDeviceNetTypesSupportedRequest;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.listener.IProcessListener;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.iot.breeze.api.IBreeze;
import com.aliyun.iot.breeze.api.IBreezeDevice;
import com.facebook.react.modules.dialog.AlertFragment;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceShadowMgr implements IConnectNotifyListener, INotifyHandler {
    private static final String DEVICESHADOW_CACHE_FILE = "deviceShadow";
    private static final String DEVICESHADOW_DETAILINFO_PRE_KEY = "device_detailInfo_";
    private static final String DEVICESHADOW_PROPERTY_PRE_KEY = "device_property_";
    private static final String DEVICESHADOW_STATUS_PRE_KEY = "device_status_";
    private static final String DEVICESHADOW_SUPPORTED_NETTYPE_PRE_KEY = "device_supported_nettype_";
    private static final String DEVICESHADOW_TSL_PRE_KEY = "device_tsl_";
    private static final int DEVICESHADOW_VERSION = 1;
    private static final String DEVICESHADOW_WIFISTATUS_PRE_KEY = "device_wifistatus_";
    public static final String TAG = "[Tmp]DeviceShadowMgr";
    private DiskLruHelper mDiskLruCacheHelper;
    private MemoryLruHelper mMemoryLruHelper;
    private PropertyAlias mPropertyAlias;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class InstanceHolder {
        private static DeviceShadowMgr mInstance = new DeviceShadowMgr();

        private InstanceHolder() {
        }
    }

    public static String getCacheKey(String str, String str2) {
        return (str + str2).toLowerCase();
    }

    public static DeviceShadowMgr getInstance() {
        return InstanceHolder.mInstance;
    }

    public boolean comparePropertyValue(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            ALog.w(TAG, "comparePropertyValue newPropertyValue empty false");
            return false;
        }
        if (jSONObject2 == null) {
            ALog.w(TAG, "comparePropertyValue oldPropertyValue empty true");
            return true;
        }
        Object obj = jSONObject.get(TmpConstant.PROPERTY_VALUE);
        Long lValueOf = jSONObject.getLong("time");
        if (lValueOf == null) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
        }
        Object obj2 = jSONObject2.get(TmpConstant.PROPERTY_VALUE);
        Long l3 = jSONObject2.getLong("time");
        if (l3 == null) {
            l3 = 0L;
        }
        if (obj == null) {
            ALog.w(TAG, "comparePropertyValue newValue empty false");
            return false;
        }
        if (obj2 == null) {
            ALog.w(TAG, "comparePropertyValue oldValue empty true");
            return true;
        }
        boolean z10 = lValueOf.longValue() >= l3.longValue();
        ALog.i(TAG, "comparePropertyValue newValue:" + obj + " oldValue:" + obj2 + " newTime:" + lValueOf + " oldTime: " + l3 + " isNeedUpdate:" + z10);
        return z10;
    }

    public void deleteDeviceShadow(String str, IProcessListener iProcessListener) {
        ALog.d(TAG, "deleteDeviceShadow iotId:" + str + " processListener:" + iProcessListener);
        if (TextUtils.isEmpty(str)) {
            ALog.e(TAG, "deleteDeviceShadow empty error");
            return;
        }
        this.mDiskLruCacheHelper.deleteValue(getCacheKey(DEVICESHADOW_TSL_PRE_KEY, str));
        this.mDiskLruCacheHelper.deleteValue(getCacheKey(DEVICESHADOW_DETAILINFO_PRE_KEY, str));
        this.mMemoryLruHelper.deleteValue(getCacheKey(DEVICESHADOW_PROPERTY_PRE_KEY, str));
        this.mMemoryLruHelper.deleteValue(getCacheKey(DEVICESHADOW_STATUS_PRE_KEY, str));
        TmpStorage.DeviceInfo deviceInfo = TmpStorage.getInstance().getDeviceInfo(str);
        if (deviceInfo != null) {
            TmpStorage.getInstance().saveAccessInfo(null, null, deviceInfo.getId());
        }
        if (iProcessListener != null) {
            iProcessListener.onSuccess(null);
        }
    }

    public String getCachedProps(String str) {
        return this.mMemoryLruHelper.getString(getCacheKey(DEVICESHADOW_PROPERTY_PRE_KEY, str));
    }

    public void getDetailInfo(String str, IProcessListener iProcessListener) {
        boolean z10;
        if (iProcessListener == null) {
            ALog.e(TAG, "getDetailInfo processListener empty");
            return;
        }
        String cacheKey = getCacheKey(DEVICESHADOW_DETAILINFO_PRE_KEY, str);
        String string = this.mDiskLruCacheHelper.getString(cacheKey);
        ALog.d(TAG, "getDeviceDetailInfo iotId: " + str + " processListener:" + iProcessListener + " cacheKey:" + cacheKey + " isCallbacked:false deviceDetailInfo:" + string);
        if (TextUtils.isEmpty(string)) {
            z10 = false;
        } else {
            CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
            commonResponsePayload.setCode(200);
            try {
                commonResponsePayload.setData(JSON.parseObject(string));
                iProcessListener.onSuccess(JSON.toJSONString(commonResponsePayload));
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("getDetailInfo onSuccess error:"), TAG);
            }
            z10 = true;
        }
        updateDetailInfoByCloud(str, z10, iProcessListener);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.CharSequence, java.lang.String] */
    public void getDeviceExtend(String str, String str2, final IProcessListener iProcessListener) {
        final String cacheKey = getCacheKey(str2, str);
        ?? string = this.mDiskLruCacheHelper.getString(cacheKey);
        if (TextUtils.isEmpty(string)) {
            GateWayRequest getDeviceExtendRequest = new GetDeviceExtendRequest(str, str2);
            getDeviceExtendRequest.sendRequest(getDeviceExtendRequest, new IGateWayRequestListener<GetDeviceExtendRequest, GetDeviceExtendRequest.DeviceExtendGetResponse>() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.11
                @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                public void onFail(GetDeviceExtendRequest getDeviceExtendRequest2, AError aError) {
                    IProcessListener iProcessListener2 = iProcessListener;
                    if (iProcessListener2 != null) {
                        iProcessListener2.onFail(new ErrorInfo(aError));
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                public void onSuccess(GetDeviceExtendRequest getDeviceExtendRequest2, GetDeviceExtendRequest.DeviceExtendGetResponse deviceExtendGetResponse) {
                    DeviceShadowMgr.this.mDiskLruCacheHelper.saveValue(cacheKey, (String) deviceExtendGetResponse.data);
                    IProcessListener iProcessListener2 = iProcessListener;
                    if (iProcessListener2 != null) {
                        iProcessListener2.onSuccess(JSON.toJSONString(deviceExtendGetResponse));
                    }
                }
            });
            return;
        }
        GetDeviceExtendRequest.DeviceExtendGetResponse deviceExtendGetResponse = new GetDeviceExtendRequest.DeviceExtendGetResponse();
        deviceExtendGetResponse.data = string;
        deviceExtendGetResponse.code = 200;
        if (iProcessListener != null) {
            iProcessListener.onSuccess(JSON.toJSONString(deviceExtendGetResponse));
        }
    }

    public void getDeviceSupportedNetTypesByIotId(String str, IProcessListener iProcessListener) {
        boolean z10;
        String deviceSupportedNetTypesByIotId = getDeviceSupportedNetTypesByIotId(str);
        if (TextUtils.isEmpty(deviceSupportedNetTypesByIotId)) {
            z10 = false;
        } else {
            if (iProcessListener != null) {
                iProcessListener.onSuccess(deviceSupportedNetTypesByIotId);
            }
            z10 = true;
        }
        updateDeviceNetTypesSupportedByIotId(str, !z10, iProcessListener);
    }

    public void getDeviceSupportedNetTypesByPk(String str, IProcessListener iProcessListener) {
        boolean z10;
        String deviceSupportedNetTypesByPk = getDeviceSupportedNetTypesByPk(str);
        if (TextUtils.isEmpty(deviceSupportedNetTypesByPk)) {
            z10 = false;
        } else {
            if (iProcessListener != null) {
                iProcessListener.onSuccess(deviceSupportedNetTypesByPk);
            }
            z10 = true;
        }
        updateDeviceNetTypesSupportedByPk(str, !z10, iProcessListener);
    }

    public void getDeviceWifiStatus(String str, IProcessListener iProcessListener) {
        boolean z10;
        String deviceWifiStatus = getDeviceWifiStatus(str);
        if (TextUtils.isEmpty(deviceWifiStatus)) {
            z10 = false;
        } else {
            if (iProcessListener != null) {
                iProcessListener.onSuccess(deviceWifiStatus);
            }
            z10 = true;
        }
        updateDeviceWifiStatus(str, !z10, iProcessListener);
    }

    public void getProps(String str, DeviceShadowFetcher deviceShadowFetcher, IProcessListener iProcessListener) {
        getProps(str, false, deviceShadowFetcher, iProcessListener);
    }

    public void getStatus(final String str, final DeviceShadowFetcher deviceShadowFetcher, final IProcessListener iProcessListener) {
        boolean z10;
        if (iProcessListener == null) {
            ALog.e(TAG, "getStatus processListener empty");
            return;
        }
        String cacheKey = getCacheKey(DEVICESHADOW_STATUS_PRE_KEY, str);
        final String string = this.mMemoryLruHelper.getString(cacheKey);
        ALog.d(TAG, "getStatus iotId: " + str + " processListener:" + iProcessListener + " cacheKey:" + cacheKey + " isCallbacked:false status:" + string);
        if (TextUtils.isEmpty(string)) {
            z10 = false;
        } else {
            CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
            commonResponsePayload.setCode(200);
            try {
                commonResponsePayload.setData(JSON.parseObject(string));
                iProcessListener.onSuccess(JSON.toJSONString(commonResponsePayload));
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("getStatus onSuccess error:"), TAG);
            }
            z10 = true;
        }
        final boolean z11 = z10;
        if (deviceShadowFetcher != null) {
            deviceShadowFetcher.getStatus(new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.2
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z12, Object obj) {
                    ALog.d(DeviceShadowMgr.TAG, "getStatus onComplete isSuccess: " + z12 + " data:" + obj);
                    if (obj == null || !z12) {
                        if (z11) {
                            return;
                        }
                        iProcessListener.onFail(new ErrorInfo(300, "getStatus error error"));
                        return;
                    }
                    try {
                        DeviceShadowMgr.this.updateStatusCacheAndNotify(str, JSON.parseObject(String.valueOf(obj)).getJSONObject("data"), string, z11, new DeviceShadowNotifier(deviceShadowFetcher.getMultipleChannelDevice()));
                    } catch (Exception e11) {
                        d.w(e11, new StringBuilder("getStatus notify error:"), DeviceShadowMgr.TAG);
                    }
                    if (z11) {
                        return;
                    }
                    iProcessListener.onSuccess(obj);
                }
            });
        } else {
            if (z11) {
                return;
            }
            iProcessListener.onFail(new ErrorInfo(300, "getStatus device empty error"));
        }
    }

    public void getTsl(String str, IProcessListener iProcessListener) {
        if (iProcessListener == null) {
            ALog.e(TAG, "gettsl processListener empty");
            return;
        }
        String cacheKey = getCacheKey(DEVICESHADOW_TSL_PRE_KEY, str);
        String string = this.mDiskLruCacheHelper.getString(cacheKey);
        ALog.d(TAG, "gettsl iotId: " + str + " processListener:" + iProcessListener + " cacheKey:" + cacheKey + " isCallbacked:false tsl:" + string);
        boolean z10 = false;
        int length = 0;
        if (!TextUtils.isEmpty(string)) {
            CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
            commonResponsePayload.setCode(200);
            try {
                commonResponsePayload.setData(JSON.parseObject(string));
                String jSONString = JSON.toJSONString(commonResponsePayload);
                StringBuilder sb2 = new StringBuilder("getTsl response payload:");
                if (!TextUtils.isEmpty(jSONString)) {
                    length = jSONString.length();
                }
                sb2.append(length);
                ALog.d(TAG, sb2.toString());
                iProcessListener.onSuccess(jSONString);
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("getTsl onSuccess error:"), TAG);
            }
            z10 = true;
        }
        updateTslByCloud(str, z10, iProcessListener);
    }

    public boolean isPropertyCached(String str) {
        boolean z10 = !TextUtils.isEmpty(this.mMemoryLruHelper.getString(getCacheKey(DEVICESHADOW_PROPERTY_PRE_KEY, str)));
        ALog.d(TAG, "isPropertyCached iotId:" + str + " ret:" + z10);
        return z10;
    }

    @Override // com.aliyun.alink.linksdk.tmp.event.INotifyHandler
    public void onMessage(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        JSONObject jSONObject;
        ALog.d(TAG, "onMessage request:" + dVar + " response:" + eVar);
        try {
            JSONObject object = JSON.parseObject(eVar.e());
            String string = object.getString("method");
            if (TextUtils.isEmpty(string) || !string.contains(TmpConstant.METHOD_PROPERTY_POST) || (jSONObject = object.getJSONObject("params")) == null) {
                return;
            }
            updatePropertyCacheAndNotify(eVar.g(), jSONObject, this.mMemoryLruHelper.getString(getCacheKey(DEVICESHADOW_PROPERTY_PRE_KEY, eVar.g())), false, null);
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("onMessage error:"), TAG);
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onNotify(String str, String str2, AMessage aMessage) {
        IBreeze iBreeze;
        Object objRemove;
        StringBuilder sbO = d.o("onNotify connectedId:", str, " topic:", str2, " aMessage:");
        sbO.append(aMessage);
        ALog.d(TAG, sbO.toString());
        if (TextUtils.isEmpty(str2)) {
            ALog.e(TAG, "onNotify error topic:" + str2 + " connectedId:" + str);
            return;
        }
        try {
            Object obj = aMessage.data;
            JSONObject jSONObject = JSON.parseObject(obj instanceof byte[] ? new String((byte[]) obj, "UTF-8") : obj.toString()).getJSONObject("params");
            if (str2.contains(TmpConstant.MQTT_TOPIC_PROPERTIES)) {
                String string = jSONObject.getString(TmpConstant.DEVICE_IOTID);
                updatePropertyCacheAndNotify(string, jSONObject.getJSONObject(AlertFragment.ARG_ITEMS), this.mMemoryLruHelper.getString(getCacheKey(DEVICESHADOW_PROPERTY_PRE_KEY, string)), false, null);
                return;
            }
            if (str2.contains(TmpConstant.MQTT_TOPIC_STATUS)) {
                String string2 = jSONObject.getString(TmpConstant.DEVICE_IOTID);
                JSONObject jSONObject2 = jSONObject.getJSONObject("status");
                if (jSONObject2 != null && (objRemove = jSONObject2.remove(TmpConstant.PROPERTY_VALUE)) != null) {
                    jSONObject2.put("status", objRemove);
                }
                updateStatusCacheAndNotify(string2, jSONObject2, this.mMemoryLruHelper.getString(getCacheKey(DEVICESHADOW_STATUS_PRE_KEY, string2)), false, null);
                return;
            }
            if (str2.contains(TmpConstant.MQTT_TOPIC_NOTIFY)) {
                String string3 = jSONObject.getString("identifier");
                JSONObject jSONObject3 = jSONObject.getJSONObject(TmpConstant.PROPERTY_VALUE);
                String string4 = jSONObject3.getString(TmpConstant.DEVICE_IOTID);
                String string5 = jSONObject3.getString("operation");
                if (TextUtils.isEmpty(string5) || !string5.equalsIgnoreCase("Unbind")) {
                    if (TextUtils.isEmpty(string3) || !string3.equalsIgnoreCase("_LivingLink.propertyNameUpdate")) {
                        return;
                    }
                    try {
                        this.mPropertyAlias.changeTslWithAlias(string4, PropertyAlias.create(string4, JSON.parseArray(jSONObject3.getJSONArray("data").toString(), AliasNotifyData.class)));
                        return;
                    } catch (Exception e10) {
                        ALog.e(TAG, "update error:" + e10.toString());
                        return;
                    }
                }
                deleteDeviceShadow(string4, null);
                try {
                    String string6 = jSONObject3.getString("deviceName");
                    String string7 = jSONObject3.getString("productKey");
                    GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse = (GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse) JSON.parseObject(getDeviceSupportedNetTypesByIotId(string4), GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse.class);
                    if (getDeviceNetTypesSupportedResponse == null || !TmpEnum.DeviceNetType.isWifiBtCombo(TmpEnum.DeviceNetType.formatDeviceNetType((List) getDeviceNetTypesSupportedResponse.data))) {
                        return;
                    }
                    String macByDn = TmpStorage.getInstance().getMacByDn(string6);
                    ALog.d(TAG, "combo dev unbinded productKey:" + string7 + " deviceName:" + string6 + " mac:" + macByDn + " breeze close by mac BREEZE:" + TmpSdk.BREEZE);
                    StringBuilder sb2 = new StringBuilder(a.f15424b);
                    sb2.append(string7);
                    sb2.append(string6);
                    ConnectSDK.getInstance().destoryConnect(sb2.toString());
                    if (TextUtils.isEmpty(macByDn) || (iBreeze = TmpSdk.BREEZE) == null) {
                        return;
                    }
                    iBreeze.close(macByDn, new IBreeze.ConnectionCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.6
                        public void onConnectionStateChange(IBreezeDevice iBreezeDevice, int i3, int i10) {
                        }
                    });
                    return;
                } catch (Exception e11) {
                    ALog.w(TAG, "GetDeviceNetTypesSupportedResponse e:" + e11.toString());
                    return;
                }
                d.w(e, new StringBuilder("onNotify e:"), TAG);
            }
        } catch (Exception e12) {
            d.w(e12, new StringBuilder("onNotify e:"), TAG);
        }
    }

    public void refreshDeviceShadow(String str, UpdateParam updateParam, IProcessListener iProcessListener) {
        TmpEnum.DeviceShadowUpdateType deviceShadowUpdateType;
        boolean z10;
        ALog.d(TAG, "refreshDeviceShadow iotId:" + str + " updateParam:" + updateParam + " processListener:" + iProcessListener);
        if (TextUtils.isEmpty(str) || updateParam == null || (deviceShadowUpdateType = updateParam.updateType) == null) {
            ALog.e(TAG, "updateCahce empty error");
            return;
        }
        DeviceShadowRefreshListener deviceShadowRefreshListener = new DeviceShadowRefreshListener(iProcessListener, deviceShadowUpdateType.getValue());
        TmpEnum.DeviceShadowUpdateType deviceShadowUpdateType2 = updateParam.updateType;
        TmpEnum.DeviceShadowUpdateType deviceShadowUpdateType3 = TmpEnum.DeviceShadowUpdateType.UPDATE_OPTION_ALL;
        boolean z11 = true;
        if (deviceShadowUpdateType2 == deviceShadowUpdateType3 || (deviceShadowUpdateType2.getValue() & TmpEnum.DeviceShadowUpdateType.UPDATE_OPTION_PROPERTIES.getValue()) > 0) {
            updatePropertiesByCloud(str, deviceShadowRefreshListener);
            z10 = true;
        } else {
            z10 = false;
        }
        TmpEnum.DeviceShadowUpdateType deviceShadowUpdateType4 = updateParam.updateType;
        if (deviceShadowUpdateType4 == deviceShadowUpdateType3 || (deviceShadowUpdateType4.getValue() & TmpEnum.DeviceShadowUpdateType.UPDATE_OPTION_STATUS.getValue()) > 0) {
            updateStatusByCloud(str, deviceShadowRefreshListener);
            z10 = true;
        }
        TmpEnum.DeviceShadowUpdateType deviceShadowUpdateType5 = updateParam.updateType;
        if (deviceShadowUpdateType5 == deviceShadowUpdateType3 || (deviceShadowUpdateType5.getValue() & TmpEnum.DeviceShadowUpdateType.UPDATE_OPTION_DEVICE_DETAIL_INFO.getValue()) > 0) {
            updateDetailInfoByCloud(str, false, deviceShadowRefreshListener);
            z10 = true;
        }
        TmpEnum.DeviceShadowUpdateType deviceShadowUpdateType6 = updateParam.updateType;
        if (deviceShadowUpdateType6 == deviceShadowUpdateType3 || (deviceShadowUpdateType6.getValue() & TmpEnum.DeviceShadowUpdateType.UPDATE_OPTION_TSL.getValue()) > 0) {
            updateTslByCloud(str, false, deviceShadowRefreshListener);
            z10 = true;
        }
        TmpEnum.DeviceShadowUpdateType deviceShadowUpdateType7 = updateParam.updateType;
        if (deviceShadowUpdateType7 == deviceShadowUpdateType3 || (deviceShadowUpdateType7.getValue() & TmpEnum.DeviceShadowUpdateType.UPDATE_OPTION_DEVICE_WIFI_STATUS.getValue()) > 0) {
            updateDeviceWifiStatus(str, true, deviceShadowRefreshListener);
            z10 = true;
        }
        TmpEnum.DeviceShadowUpdateType deviceShadowUpdateType8 = updateParam.updateType;
        if (deviceShadowUpdateType8 == deviceShadowUpdateType3 || (deviceShadowUpdateType8.getValue() & TmpEnum.DeviceShadowUpdateType.UPDATE_OPTION_DEVICE_NET_TYPE.getValue()) > 0) {
            updateDeviceNetTypesSupportedByIotId(str, true, deviceShadowRefreshListener);
        } else {
            z11 = z10;
        }
        if (z11) {
            return;
        }
        ALog.e(TAG, "updateCahce updateType error:" + updateParam.updateType);
        if (iProcessListener != null) {
            iProcessListener.onFail(new ErrorInfo(300, "type error"));
        }
    }

    public void setDeviceWifiStatus(String str, TmpEnum.DeviceWifiStatus deviceWifiStatus) {
        if (deviceWifiStatus != null) {
            this.mDiskLruCacheHelper.saveValue(getCacheKey(DEVICESHADOW_WIFISTATUS_PRE_KEY, str), String.valueOf(deviceWifiStatus.getValue()));
        } else {
            ALog.e(TAG, "setDeviceWifiStatus deviceWifiStatus empty iotId:" + str);
        }
    }

    public void setPropertyAlias(String str, IPanelCallback iPanelCallback) {
        String string;
        String string2;
        String string3;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null) {
                string = object.getString(TmpConstant.DEVICE_IOTID);
                string3 = object.getString("name");
                string2 = object.getString("alias");
            } else {
                string = null;
                string2 = null;
                string3 = null;
            }
            this.mPropertyAlias.setPropertyAlias(string, string3, string2);
            if (iPanelCallback != null) {
                jSONObject.put(TmpConstant.PAYLOAD_CODE, (Object) 200);
                iPanelCallback.onComplete(true, jSONObject.toString());
            }
        } catch (Exception e10) {
            ALog.e(TAG, "setPropertyAlias error:" + e10.toString());
            jSONObject.put(TmpConstant.PAYLOAD_CODE, (Object) 300);
            if (iPanelCallback != null) {
                iPanelCallback.onComplete(true, jSONObject.toString());
            }
        }
    }

    public void setTsl(String str, String str2) {
        this.mDiskLruCacheHelper.saveValue(getCacheKey(DEVICESHADOW_TSL_PRE_KEY, str), str2);
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public boolean shouldHandle(String str, String str2) {
        return true;
    }

    public void updateDetailInfoByCloud(final String str, final boolean z10, final IProcessListener iProcessListener) {
        StringBuilder sbP = d.p("updateDetailInfoByCloud iotId:", str, " isCallbacked:", z10, " processListener:");
        sbP.append(iProcessListener);
        ALog.d(TAG, sbP.toString());
        if (TextUtils.isEmpty(str)) {
            ALog.e(TAG, "updateDetailInfoByCloud empty error");
        } else {
            CloudUtils.queryProductInfo(str, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.9
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    IProcessListener iProcessListener2;
                    ALog.d(DeviceShadowMgr.TAG, "updateDetailInfoByCloud onFailure iotId:" + str + " aError:" + aError);
                    if (z10 || (iProcessListener2 = iProcessListener) == null) {
                        return;
                    }
                    iProcessListener2.onFail(new ErrorInfo(aError));
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    IProcessListener iProcessListener2;
                    Object obj;
                    IProcessListener iProcessListener3;
                    IProcessListener iProcessListener4;
                    ALog.d(DeviceShadowMgr.TAG, "updateDetailInfoByCloud onResponse iotId:" + str + " onResponse:" + aResponse);
                    if (aResponse == null || (obj = aResponse.data) == null) {
                        if (z10 || (iProcessListener2 = iProcessListener) == null) {
                            return;
                        }
                        iProcessListener2.onFail(new ErrorInfo(300, "getDeviceDetailInfo aResponse error"));
                        return;
                    }
                    try {
                        CommonResponsePayload commonResponsePayload = (CommonResponsePayload) JSON.parseObject(String.valueOf(obj), CommonResponsePayload.class);
                        if (commonResponsePayload != null && commonResponsePayload.getData() != null) {
                            DeviceShadowMgr.this.mDiskLruCacheHelper.saveValue(DeviceShadowMgr.getCacheKey(DeviceShadowMgr.DEVICESHADOW_DETAILINFO_PRE_KEY, str), String.valueOf(commonResponsePayload.getData()));
                            if (z10 || (iProcessListener4 = iProcessListener) == null) {
                                return;
                            }
                            iProcessListener4.onSuccess(String.valueOf(aResponse.data));
                            return;
                        }
                        ALog.e(DeviceShadowMgr.TAG, "queryProductInfo payload error");
                        if (z10 || (iProcessListener3 = iProcessListener) == null) {
                            return;
                        }
                        iProcessListener3.onFail(new ErrorInfo(300, "getDeviceDetailInfo parseObject error"));
                    } catch (Exception e10) {
                        d.w(e10, new StringBuilder("parseObject error:"), DeviceShadowMgr.TAG);
                    }
                }
            });
        }
    }

    public void updateDeviceNetTypesSupportedByIotId(final String str, final boolean z10, final IProcessListener iProcessListener) {
        GateWayRequest getDeviceNetTypesSupportedRequest = new GetDeviceNetTypesSupportedRequest(null, str);
        getDeviceNetTypesSupportedRequest.sendRequest(getDeviceNetTypesSupportedRequest, new IGateWayRequestListener<GetDeviceNetTypesSupportedRequest, GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse>() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.4
            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onFail(GetDeviceNetTypesSupportedRequest getDeviceNetTypesSupportedRequest2, AError aError) {
                IProcessListener iProcessListener2;
                if (!z10 || (iProcessListener2 = iProcessListener) == null) {
                    return;
                }
                iProcessListener2.onFail(new ErrorInfo(aError));
            }

            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onSuccess(GetDeviceNetTypesSupportedRequest getDeviceNetTypesSupportedRequest2, GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse) {
                IProcessListener iProcessListener2;
                DeviceShadowMgr.this.mDiskLruCacheHelper.saveValue(DeviceShadowMgr.getCacheKey(DeviceShadowMgr.DEVICESHADOW_SUPPORTED_NETTYPE_PRE_KEY, str), JSON.toJSONString(getDeviceNetTypesSupportedResponse.data));
                if (!z10 || (iProcessListener2 = iProcessListener) == null) {
                    return;
                }
                iProcessListener2.onSuccess(JSON.toJSONString(getDeviceNetTypesSupportedResponse));
            }
        });
    }

    public void updateDeviceNetTypesSupportedByPk(final String str, final boolean z10, final IProcessListener iProcessListener) {
        GateWayRequest getDeviceNetTypesSupportedRequest = new GetDeviceNetTypesSupportedRequest(str, null);
        getDeviceNetTypesSupportedRequest.sendRequest(getDeviceNetTypesSupportedRequest, new IGateWayRequestListener<GetDeviceNetTypesSupportedRequest, GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse>() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.5
            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onFail(GetDeviceNetTypesSupportedRequest getDeviceNetTypesSupportedRequest2, AError aError) {
                IProcessListener iProcessListener2;
                if (!z10 || (iProcessListener2 = iProcessListener) == null) {
                    return;
                }
                iProcessListener2.onFail(new ErrorInfo(aError));
            }

            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onSuccess(GetDeviceNetTypesSupportedRequest getDeviceNetTypesSupportedRequest2, GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse) {
                IProcessListener iProcessListener2;
                DeviceShadowMgr.this.mDiskLruCacheHelper.saveValue(DeviceShadowMgr.getCacheKey(DeviceShadowMgr.DEVICESHADOW_SUPPORTED_NETTYPE_PRE_KEY, str), JSON.toJSONString(getDeviceNetTypesSupportedResponse.data));
                if (!z10 || (iProcessListener2 = iProcessListener) == null) {
                    return;
                }
                iProcessListener2.onSuccess(JSON.toJSONString(getDeviceNetTypesSupportedResponse));
            }
        });
    }

    public void updateDeviceWifiStatus(final String str, final boolean z10, final IProcessListener iProcessListener) {
        GateWayRequest getDeviceExtendRequest = new GetDeviceExtendRequest(str, TmpConstant.DATA_KEY_DEVICE_WIFI_STATUS);
        getDeviceExtendRequest.sendRequest(getDeviceExtendRequest, new IGateWayRequestListener<GetDeviceExtendRequest, GetDeviceExtendRequest.DeviceExtendGetResponse>() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.3
            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onFail(GetDeviceExtendRequest getDeviceExtendRequest2, AError aError) {
                IProcessListener iProcessListener2;
                if (!z10 || (iProcessListener2 = iProcessListener) == null) {
                    return;
                }
                iProcessListener2.onFail(new ErrorInfo(aError));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
            public void onSuccess(GetDeviceExtendRequest getDeviceExtendRequest2, GetDeviceExtendRequest.DeviceExtendGetResponse deviceExtendGetResponse) {
                IProcessListener iProcessListener2;
                DeviceShadowMgr.this.mDiskLruCacheHelper.saveValue(DeviceShadowMgr.getCacheKey(DeviceShadowMgr.DEVICESHADOW_WIFISTATUS_PRE_KEY, str), (String) deviceExtendGetResponse.data);
                if (!z10 || (iProcessListener2 = iProcessListener) == null) {
                    return;
                }
                iProcessListener2.onSuccess(JSON.toJSONString(deviceExtendGetResponse));
            }
        });
    }

    public void updatePropertiesByCloud(final String str, final IProcessListener iProcessListener) {
        ALog.d(TAG, "updatePropertiesByCloud iotId:" + str + " processListener:" + iProcessListener);
        CloudUtils.getProperties(str, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.7
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.d(DeviceShadowMgr.TAG, "updatePropertiesByCloud onFailure:" + aError);
                IProcessListener iProcessListener2 = iProcessListener;
                if (iProcessListener2 != null) {
                    iProcessListener2.onFail(new ErrorInfo(aError));
                }
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                Object obj;
                ALog.d(DeviceShadowMgr.TAG, "updatePropertiesByCloud onResponse:" + aResponse);
                if (aResponse == null || (obj = aResponse.data) == null) {
                    IProcessListener iProcessListener2 = iProcessListener;
                    if (iProcessListener2 != null) {
                        iProcessListener2.onFail(new ErrorInfo(300, "getProperties error error"));
                        return;
                    }
                    return;
                }
                try {
                    DeviceShadowMgr.this.updatePropertyCacheAndNotify(str, JSON.parseObject(String.valueOf(obj)).getJSONObject("data"), DeviceShadowMgr.this.mMemoryLruHelper.getString(DeviceShadowMgr.getCacheKey(DeviceShadowMgr.DEVICESHADOW_PROPERTY_PRE_KEY, str)), false, null);
                    IProcessListener iProcessListener3 = iProcessListener;
                    if (iProcessListener3 != null) {
                        iProcessListener3.onSuccess(aResponse.data);
                    }
                } catch (Exception e10) {
                    d.w(e10, new StringBuilder("getProperties onComplete updatePropertyCacheAndNotify error:"), DeviceShadowMgr.TAG);
                }
            }
        });
    }

    public void updatePropertyCacheAndNotify(String str, JSONObject jSONObject, String str2, boolean z10, DeviceShadowNotifier deviceShadowNotifier) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            ALog.e(TAG, "updatePropertyCacheAndNotify newData empty");
            return;
        }
        try {
            JSONObject jSONObject2 = str2 == null ? new JSONObject() : JSON.parseObject(str2);
            boolean z11 = false;
            for (String str3 : jSONObject.keySet()) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(str3);
                if (comparePropertyValue(jSONObject3, jSONObject2.getJSONObject(str3))) {
                    jSONObject2.put(str3, (Object) jSONObject3);
                    z11 = true;
                }
            }
            ALog.d(TAG, "updatePropertyCacheAndNotify iotId:" + str + " newData:" + jSONObject + " oldValue:" + str2 + " needNotify:" + z10 + " notifier:" + deviceShadowNotifier + " isDifference:" + z11);
            if (z11) {
                this.mMemoryLruHelper.saveValue(getCacheKey(DEVICESHADOW_PROPERTY_PRE_KEY, str), jSONObject2.toString());
                if (!z10 || deviceShadowNotifier == null) {
                    return;
                }
                deviceShadowNotifier.notifyPropertyChange(jSONObject);
            }
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("updatePropertyCacheAndNotify error:"), TAG);
        }
    }

    public void updateStatusByCloud(final String str, final IProcessListener iProcessListener) {
        ALog.d(TAG, "updateStatusByCloud iotId:" + str + " processListener:" + iProcessListener);
        if (TextUtils.isEmpty(str)) {
            ALog.e(TAG, "updateStatusByCloud empty error");
        } else {
            CloudUtils.getStatus(str, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.8
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    ALog.d(DeviceShadowMgr.TAG, "updateStatusByCloud onFailure aError: " + aError);
                    IProcessListener iProcessListener2 = iProcessListener;
                    if (iProcessListener2 != null) {
                        iProcessListener2.onFail(new ErrorInfo(300, "getStatus error error"));
                    }
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    Object obj;
                    ALog.d(DeviceShadowMgr.TAG, "updateStatusByCloud onComplete aRequest: " + aRequest + " aResponse:" + aResponse);
                    if (aResponse == null || (obj = aResponse.data) == null) {
                        IProcessListener iProcessListener2 = iProcessListener;
                        if (iProcessListener2 != null) {
                            iProcessListener2.onFail(new ErrorInfo(300, "getStatus response error"));
                            return;
                        }
                        return;
                    }
                    try {
                        DeviceShadowMgr.this.updateStatusCacheAndNotify(str, JSON.parseObject(String.valueOf(obj)).getJSONObject("data"), DeviceShadowMgr.this.mMemoryLruHelper.getString(DeviceShadowMgr.getCacheKey(DeviceShadowMgr.DEVICESHADOW_STATUS_PRE_KEY, str)), false, null);
                    } catch (Exception e10) {
                        d.w(e10, new StringBuilder("getStatus onResponse error:"), DeviceShadowMgr.TAG);
                    }
                    IProcessListener iProcessListener3 = iProcessListener;
                    if (iProcessListener3 != null) {
                        iProcessListener3.onSuccess(aResponse.data);
                    }
                }
            });
        }
    }

    public void updateStatusCacheAndNotify(String str, JSONObject jSONObject, String str2, boolean z10, DeviceShadowNotifier deviceShadowNotifier) {
        String strValueOf;
        if (jSONObject == null || jSONObject.isEmpty()) {
            ALog.e(TAG, "updateStatusCacheAndNotify newData empty");
            return;
        }
        boolean z11 = false;
        try {
            strValueOf = String.valueOf(jSONObject);
            try {
                if (TextUtils.isEmpty(str2) || !str2.equalsIgnoreCase(strValueOf)) {
                    z11 = true;
                }
            } catch (Exception e10) {
                e = e10;
                d.w(e, new StringBuilder("updateStatusCacheAndNotify error:"), TAG);
            }
        } catch (Exception e11) {
            e = e11;
            strValueOf = null;
        }
        ALog.d(TAG, "updateStatusCacheAndNotify iotId:" + str + " newValue:" + jSONObject + " oldValue:" + str2 + " isCallbacked:" + z10 + " notifier:" + deviceShadowNotifier + " isDifference:" + z11);
        if (z11) {
            this.mMemoryLruHelper.saveValue(getCacheKey(DEVICESHADOW_STATUS_PRE_KEY, str), String.valueOf(strValueOf));
            if (!z10 || deviceShadowNotifier == null) {
                return;
            }
            deviceShadowNotifier.notifyStatusChange(jSONObject);
        }
    }

    public void updateTslByCloud(final String str, final boolean z10, final IProcessListener iProcessListener) {
        StringBuilder sbP = d.p("updateTslByCloud iotId:", str, " isCallbacked:", z10, " processListener:");
        sbP.append(iProcessListener);
        ALog.d(TAG, sbP.toString());
        if (TextUtils.isEmpty(str)) {
            ALog.e(TAG, "updateTslByCloud empty error");
        } else {
            CloudUtils.getTsl(str, new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.10
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    IProcessListener iProcessListener2;
                    ALog.d(DeviceShadowMgr.TAG, "updateTslByCloud onFailure iotId:" + str + " aError:" + aError);
                    if (z10 || (iProcessListener2 = iProcessListener) == null) {
                        return;
                    }
                    iProcessListener2.onFail(new ErrorInfo(aError));
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    IProcessListener iProcessListener2;
                    Object obj;
                    final GetTslResponsePayload getTslResponsePayload;
                    IProcessListener iProcessListener3;
                    ALog.d(DeviceShadowMgr.TAG, "updateTslByCloud iotId:" + str + " onResponse:" + aResponse);
                    if (aResponse == null || (obj = aResponse.data) == null) {
                        if (z10 || (iProcessListener2 = iProcessListener) == null) {
                            return;
                        }
                        iProcessListener2.onFail(new ErrorInfo(300, "getTsl aResponse error"));
                        return;
                    }
                    try {
                        getTslResponsePayload = (GetTslResponsePayload) JSON.parseObject(String.valueOf(obj), GetTslResponsePayload.class);
                    } catch (Exception e10) {
                        d.w(e10, new StringBuilder("parseObject error:"), DeviceShadowMgr.TAG);
                        getTslResponsePayload = null;
                    }
                    if (getTslResponsePayload != null && getTslResponsePayload.data != null) {
                        DeviceShadowMgr.this.mPropertyAlias.refreshPropertyAlias(str, getTslResponsePayload, new IProcessListener() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.10.1
                            @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
                            public void onFail(ErrorInfo errorInfo) {
                                IProcessListener iProcessListener4;
                                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                DeviceShadowMgr.this.setTsl(str, String.valueOf(getTslResponsePayload.data));
                                AnonymousClass10 anonymousClass11 = AnonymousClass10.this;
                                if (z10 || (iProcessListener4 = iProcessListener) == null) {
                                    return;
                                }
                                iProcessListener4.onSuccess(JSON.toJSONString(getTslResponsePayload));
                            }

                            @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
                            public void onSuccess(Object obj2) {
                                IProcessListener iProcessListener4;
                                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                DeviceShadowMgr.this.setTsl(str, String.valueOf(getTslResponsePayload.data));
                                AnonymousClass10 anonymousClass11 = AnonymousClass10.this;
                                if (z10 || (iProcessListener4 = iProcessListener) == null) {
                                    return;
                                }
                                iProcessListener4.onSuccess(JSON.toJSONString(getTslResponsePayload));
                            }
                        });
                    } else {
                        if (z10 || (iProcessListener3 = iProcessListener) == null) {
                            return;
                        }
                        iProcessListener3.onFail(new ErrorInfo(300, "payload data parse error"));
                    }
                }
            });
        }
    }

    private DeviceShadowMgr() {
        this.mDiskLruCacheHelper = new DiskLruHelper(DEVICESHADOW_CACHE_FILE, 1);
        this.mMemoryLruHelper = new MemoryLruHelper();
        this.mPropertyAlias = new PropertyAlias(this.mDiskLruCacheHelper);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_PROPERTIES, this);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_STATUS, this);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_NOTIFY, this);
    }

    public void getProps(final String str, final boolean z10, final DeviceShadowFetcher deviceShadowFetcher, final IProcessListener iProcessListener) {
        boolean z11;
        if (iProcessListener == null) {
            ALog.e(TAG, "getProps processListener empty");
            return;
        }
        String cacheKey = getCacheKey(DEVICESHADOW_PROPERTY_PRE_KEY, str);
        final String string = this.mMemoryLruHelper.getString(cacheKey);
        ALog.d(TAG, "getProps iotId: " + str + " processListener:" + iProcessListener + " cacheKey:" + cacheKey + " isCallbacked:false propertiesStr:" + string);
        if (TextUtils.isEmpty(string)) {
            z11 = false;
        } else {
            CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
            commonResponsePayload.setCode(200);
            try {
                commonResponsePayload.setData(JSON.parseObject(string));
                iProcessListener.onSuccess(JSON.toJSONString(commonResponsePayload));
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("getProps onSuccess error:"), TAG);
            }
            z11 = true;
        }
        final boolean z12 = z11;
        if (deviceShadowFetcher != null) {
            deviceShadowFetcher.getProperties(new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr.1
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z13, Object obj) {
                    ALog.d(DeviceShadowMgr.TAG, "getProperties onComplete isSuccess: " + z13 + " data:" + obj);
                    if (obj == null || !z13) {
                        if (z12) {
                            return;
                        }
                        iProcessListener.onFail(new ErrorInfo(300, "getProperties error error"));
                        return;
                    }
                    try {
                        DeviceShadowMgr.this.updatePropertyCacheAndNotify(str, JSON.parseObject(String.valueOf(obj)).getJSONObject("data"), string, z10 ? true : z12, new DeviceShadowNotifier(deviceShadowFetcher.getMultipleChannelDevice()));
                    } catch (Exception e11) {
                        d.w(e11, new StringBuilder("getProperties onComplete updatePropertyCacheAndNotify error:"), DeviceShadowMgr.TAG);
                    }
                    if (z12) {
                        return;
                    }
                    iProcessListener.onSuccess(obj);
                }
            });
        } else {
            if (z12) {
                return;
            }
            iProcessListener.onFail(new ErrorInfo(300, "getProperties device empty error"));
        }
    }

    public String getDeviceSupportedNetTypesByIotId(String str) {
        String string = this.mDiskLruCacheHelper.getString(getCacheKey(DEVICESHADOW_SUPPORTED_NETTYPE_PRE_KEY, str));
        GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse = new GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse();
        getDeviceNetTypesSupportedResponse.code = 200;
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            getDeviceNetTypesSupportedResponse.setData((List) JSON.parseObject(string, List.class));
            String jSONString = JSON.toJSONString(getDeviceNetTypesSupportedResponse);
            StringBuilder sb2 = new StringBuilder("getDeviceSupportedNetTypesByIotId response payload:");
            sb2.append(TextUtils.isEmpty(jSONString) ? "" : jSONString);
            ALog.d(TAG, sb2.toString());
            return jSONString;
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("getDeviceSupportedNetTypesByIotId onSuccess error:"), TAG);
            return null;
        }
    }

    public String getDeviceSupportedNetTypesByPk(String str) {
        String string = this.mDiskLruCacheHelper.getString(getCacheKey(DEVICESHADOW_SUPPORTED_NETTYPE_PRE_KEY, str));
        GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse = new GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse();
        getDeviceNetTypesSupportedResponse.code = 200;
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            getDeviceNetTypesSupportedResponse.setData((List) JSON.parseObject(string, List.class));
            String jSONString = JSON.toJSONString(getDeviceNetTypesSupportedResponse);
            StringBuilder sb2 = new StringBuilder("getDeviceSupportedNetTypesByPk response payload:");
            sb2.append(TextUtils.isEmpty(jSONString) ? "" : jSONString);
            ALog.d(TAG, sb2.toString());
            return jSONString;
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("getDeviceWifiStatus onSuccess error:"), TAG);
            return null;
        }
    }

    public String getDeviceWifiStatus(String str) {
        String string = this.mDiskLruCacheHelper.getString(getCacheKey(DEVICESHADOW_WIFISTATUS_PRE_KEY, str));
        CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
        commonResponsePayload.setCode(200);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            commonResponsePayload.setData(string);
            String jSONString = JSON.toJSONString(commonResponsePayload);
            ALog.d(TAG, "getDeviceWifiStatus response payload:" + jSONString);
            return jSONString;
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("getDeviceWifiStatus onSuccess error:"), TAG);
            return null;
        }
    }

    public String getDetailInfo(String str) {
        String string = this.mDiskLruCacheHelper.getString(getCacheKey(DEVICESHADOW_DETAILINFO_PRE_KEY, str));
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
        commonResponsePayload.setCode(200);
        try {
            commonResponsePayload.setData(JSON.parseObject(string));
            return JSON.toJSONString(commonResponsePayload);
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("getDetailInfo onSuccess error:"), TAG);
            return null;
        }
    }

    public String getStatus(String str) {
        String cacheKey = getCacheKey(DEVICESHADOW_STATUS_PRE_KEY, str);
        String string = this.mMemoryLruHelper.getString(cacheKey);
        StringBuilder sbO = d.o("getStatus iotId: ", str, " cacheKey:", cacheKey, " isCallbacked:false status:");
        sbO.append(string);
        ALog.d(TAG, sbO.toString());
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
        commonResponsePayload.setCode(200);
        try {
            commonResponsePayload.setData(JSON.parseObject(string));
            return JSON.toJSONString(commonResponsePayload);
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("getStatus onSuccess error:"), TAG);
            return null;
        }
    }

    public String getProps(String str) {
        String cacheKey = getCacheKey(DEVICESHADOW_PROPERTY_PRE_KEY, str);
        String string = this.mMemoryLruHelper.getString(cacheKey);
        StringBuilder sbO = d.o("getProps iotId: ", str, " cacheKey:", cacheKey, " propertiesStr:");
        sbO.append(string);
        ALog.d(TAG, sbO.toString());
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
        commonResponsePayload.setCode(200);
        try {
            commonResponsePayload.setData(JSON.parseObject(string));
            return JSON.toJSONString(commonResponsePayload);
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("getProps onSuccess error:"), TAG);
            return null;
        }
    }

    public String getTsl(String str) {
        String string = this.mDiskLruCacheHelper.getString(getCacheKey(DEVICESHADOW_TSL_PRE_KEY, str));
        CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
        commonResponsePayload.setCode(200);
        try {
            commonResponsePayload.setData(JSON.parseObject(string));
            String jSONString = JSON.toJSONString(commonResponsePayload);
            StringBuilder sb2 = new StringBuilder("getTsl response payload:");
            sb2.append(TextUtils.isEmpty(jSONString) ? 0 : jSONString.length());
            ALog.d(TAG, sb2.toString());
            return jSONString;
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("getTsl onSuccess error:"), TAG);
            return null;
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onConnectStateChange(String str, ConnectState connectState) {
    }
}
