package com.aliyun.alink.linksdk.tmp.api;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.tmp.component.pkdnconvert.DefaultDevInfoTrans;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.data.cloud.CloudLcaRequestParams;
import com.aliyun.alink.linksdk.tmp.data.devdetail.DevDTO;
import com.aliyun.alink.linksdk.tmp.data.devdetail.DevDetailData;
import com.aliyun.alink.linksdk.tmp.data.discovery.DiscoveryConfig;
import com.aliyun.alink.linksdk.tmp.device.a.a.a;
import com.aliyun.alink.linksdk.tmp.device.a.a.d;
import com.aliyun.alink.linksdk.tmp.device.e.c;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.network.NetConnected;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceManager {
    private static final String TAG = "[Tmp]DeviceManager";
    private static Timer timer;
    private Map<String, DeviceBasicData> mDeviceBasicDataList;
    private a mDiscoveryTask;
    private a mInfiniteDiscoveryTask;
    private d mRecNotifyTask;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class InstanceHolder {
        protected static DeviceManager mInstance = new DeviceManager();

        private InstanceHolder() {
        }
    }

    public static DeviceManager getInstance() {
        return InstanceHolder.mInstance;
    }

    public void addDevIotId(String str, String str2) {
        DeviceBasicData deviceBasicData = this.mDeviceBasicDataList.get(str);
        if (deviceBasicData != null) {
            deviceBasicData.setIotId(str2);
        }
    }

    public DeviceBasicData addDeviceBasicData(DeviceBasicData deviceBasicData) {
        if (deviceBasicData == null) {
            ALog.e(TAG, "addDeviceBasicData basicData null");
            return null;
        }
        DeviceBasicData deviceBasicDataPut = this.mDeviceBasicDataList.put(deviceBasicData.getDevId(), deviceBasicData);
        ALog.d(TAG, "addDeviceBasicData basicData:" + deviceBasicData.getDevId() + " mDeviceBasicDataList:" + this.mDeviceBasicDataList);
        return deviceBasicDataPut;
    }

    public void clearAccessTokenCache() {
        TmpStorage.getInstance().clearAccessTokenCache();
    }

    public void clearBasicDataList() {
        ALog.d(TAG, "clearBasicDataList");
        this.mDeviceBasicDataList.clear();
        PluginMgr.getInstance().clearDiscoveryDevInfo();
    }

    public IDevice createDevice(DeviceConfig deviceConfig) {
        if (deviceConfig == null) {
            ALog.e(TAG, "createDevice config empty");
            return null;
        }
        if (DeviceConfig.DeviceType.CLIENT == deviceConfig.getDeviceType()) {
            ALog.d(TAG, "createDevice ClientWrapper");
            return new com.aliyun.alink.linksdk.tmp.device.e.a(deviceConfig);
        }
        if (DeviceConfig.DeviceType.SERVER != deviceConfig.getDeviceType()) {
            return null;
        }
        ALog.d(TAG, "createDevice ServerWrapper");
        return new c(deviceConfig);
    }

    public IProvision createProvision(DeviceConfig deviceConfig) {
        if (deviceConfig != null) {
            return new com.aliyun.alink.linksdk.tmp.device.c.c(deviceConfig);
        }
        ALog.e(TAG, "createProvision config empty");
        return null;
    }

    public void discoverDevices(Object obj, boolean z10, long j, DiscoveryConfig discoveryConfig, IDiscoveryFilter iDiscoveryFilter, IDevListener iDevListener) {
        a aVar = this.mDiscoveryTask;
        if (aVar != null) {
            aVar.b(false);
        }
        a aVar2 = this.mInfiniteDiscoveryTask;
        if (aVar2 != null) {
            aVar2.b(false);
        }
        if (z10) {
            getInstance().clearBasicDataList();
        }
        ALog.d(TAG, "discoverDevices tag:" + obj + " clearCache:" + z10 + " timeOutInMilSec:" + j + " filter:" + iDiscoveryFilter + " handler:" + iDevListener + " discoveryConfig:" + discoveryConfig);
        a aVar3 = new a(com.aliyun.alink.linksdk.tmp.connect.a.a(), iDevListener);
        this.mDiscoveryTask = aVar3;
        aVar3.a(discoveryConfig).a(obj).a(iDiscoveryFilter).a(false).a(j);
        new com.aliyun.alink.linksdk.tmp.device.a.c().b(this.mDiscoveryTask).a();
        NetConnected.startNetChangeListen();
    }

    public void discoverDevicesInfinite(final boolean z10, final long j, long j2, final DiscoveryConfig discoveryConfig, final IDiscoveryFilter iDiscoveryFilter, final IDevListener iDevListener) {
        long j3 = j + j2;
        if (j3 <= 0) {
            ALog.e(TAG, "discoverDevicesInfinite time <= 0");
            return;
        }
        stopDiscoverDevicesInfinite();
        Timer timer2 = new Timer();
        timer = timer2;
        timer2.schedule(new TimerTask() { // from class: com.aliyun.alink.linksdk.tmp.api.DeviceManager.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (DeviceManager.this.mDiscoveryTask != null && DeviceManager.this.mDiscoveryTask.c()) {
                    ALog.w(DeviceManager.TAG, "mDiscoveryTask running");
                    return;
                }
                if (DeviceManager.this.mInfiniteDiscoveryTask != null) {
                    DeviceManager.this.mInfiniteDiscoveryTask.b(true);
                }
                if (z10) {
                    DeviceManager.getInstance().clearBasicDataList();
                }
                StringBuilder sb2 = new StringBuilder("discoverDevicesInfinite clearCache:");
                sb2.append(z10);
                sb2.append(" timeOutInMilSec:");
                sb2.append(j);
                sb2.append(" filter:");
                sb2.append(iDiscoveryFilter);
                sb2.append(" handler:");
                sb2.append(iDevListener);
                sb2.append(" discoveryConfig:");
                sb2.append(discoveryConfig);
                sb2.append(" discoveryTask isRunning:");
                sb2.append(DeviceManager.this.mDiscoveryTask == null ? " empty" : Boolean.valueOf(DeviceManager.this.mDiscoveryTask.c()));
                ALog.d(DeviceManager.TAG, sb2.toString());
                DeviceManager.this.mInfiniteDiscoveryTask = new a(com.aliyun.alink.linksdk.tmp.connect.a.a(), iDevListener);
                DeviceManager.this.mInfiniteDiscoveryTask.a(discoveryConfig).a(iDiscoveryFilter).a(false).a(j);
                new com.aliyun.alink.linksdk.tmp.device.a.c().b(DeviceManager.this.mInfiniteDiscoveryTask).a();
                NetConnected.startNetChangeListen();
            }
        }, 0L, j3 + 1000);
    }

    public List<DeviceBasicData> getAllDeviceDataList() {
        ALog.d(TAG, "getAllDeviceDataList size:" + this.mDeviceBasicDataList.toString());
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<DeviceBasicData> it = this.mDeviceBasicDataList.values().iterator();
            while (it.hasNext()) {
                arrayList.add((DeviceBasicData) it.next().clone());
            }
            return arrayList;
        } catch (Exception e10) {
            e10.printStackTrace();
            return arrayList;
        }
    }

    public String getDevIotId(String str) {
        DeviceBasicData deviceBasicData = this.mDeviceBasicDataList.get(str);
        if (deviceBasicData != null) {
            return deviceBasicData.getIotId();
        }
        return null;
    }

    public DeviceBasicData getDeviceBasicData(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        DeviceBasicData deviceBasicData = this.mDeviceBasicDataList.get(str);
        StringBuilder sbS = D0.c.s("getDeviceBasicData id:", str, " mDeviceBasicDataList:");
        sbS.append(this.mDeviceBasicDataList.toString());
        ALog.d(TAG, sbS.toString());
        return deviceBasicData;
    }

    public JSONArray getLocalAuthedDeviceDataList() {
        List<DevDTO> list;
        ALog.d(TAG, "getLocalAuthedDeviceDataList");
        JSONArray jSONArray = new JSONArray();
        for (DeviceBasicData deviceBasicData : getAllDeviceDataList()) {
            String devDetailInfo = TmpStorage.getInstance().getDevDetailInfo(deviceBasicData.getDevId());
            ALog.d(TAG, "getLocalAuthedDeviceDataList id:" + deviceBasicData.getDevId() + " detailDataInfo:" + devDetailInfo);
            DevDetailData devDetailData = (DevDetailData) GsonUtils.fromJson(devDetailInfo, new TypeToken<DevDetailData>() { // from class: com.aliyun.alink.linksdk.tmp.api.DeviceManager.2
            }.getType());
            if (devDetailData != null && (list = devDetailData.data) != null && !list.isEmpty()) {
                DevDTO devDTO = devDetailData.data.get(0);
                devDTO.status = 1;
                try {
                    jSONArray.put(new JSONObject(GsonUtils.toJson(devDTO)));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        return jSONArray;
    }

    public boolean isDeviceDetailCache(String str) {
        String devDetailInfo = TmpStorage.getInstance().getDevDetailInfo(str);
        androidx.media3.common.d.z("isDeviceDetailCache id:", str, " detailData:", devDetailInfo, TAG);
        return !TextUtils.isEmpty(devDetailInfo);
    }

    @Deprecated
    public void removeDevice(String str) {
        removeDeviceBasicData(str);
    }

    public DeviceBasicData removeDeviceBasicData(String str) {
        StringBuilder sbS = D0.c.s("removeDeviceBasicData id:", str, " mDeviceBasicDataList:");
        sbS.append(this.mDeviceBasicDataList.toString());
        ALog.d(TAG, sbS.toString());
        return this.mDeviceBasicDataList.remove(str);
    }

    public boolean removeDeviceDetailInfo(String str, String str2) {
        return TmpStorage.getInstance().removeDevDetailInfo(TextHelper.combineStr(str, str2));
    }

    public boolean saveDeviceDetailInfo(String str, String str2) {
        return TmpStorage.getInstance().saveDevDetailInfo(str, str2);
    }

    public void startNotifyMonitor() {
        ALog.d(TAG, "startNotifyMonitor");
        this.mRecNotifyTask = new d(com.aliyun.alink.linksdk.tmp.connect.a.a(), null);
        new com.aliyun.alink.linksdk.tmp.device.a.c().b(this.mRecNotifyTask).a();
    }

    public void stopDiscoverDevices() {
        a aVar = this.mDiscoveryTask;
        if (aVar != null) {
            aVar.b(false);
            this.mDiscoveryTask = null;
        }
    }

    public void stopDiscoverDevicesInfinite() {
        ALog.d(TAG, "stopDiscoverDevicesInfinite");
        if (timer == null) {
            return;
        }
        a aVar = this.mInfiniteDiscoveryTask;
        if (aVar != null) {
            aVar.b(false);
        }
        timer.cancel();
        timer = null;
    }

    public void stopNotifyMonitor() {
        ALog.d(TAG, "stopNotifyMonitor");
        d dVar = this.mRecNotifyTask;
        if (dVar != null) {
            dVar.b();
        }
    }

    public void updateDeviceInfo(String str, String str2, String str3, String str4) {
        StringBuilder sbO = androidx.media3.common.d.o("updateDeviceInfo oldPk:", str, " oldDn:", str2, " produceKey:");
        sbO.append(str3);
        sbO.append(" deviceName:");
        sbO.append(str4);
        ALog.d(TAG, sbO.toString());
        String strCombineStr = TextHelper.combineStr(str, str2);
        DeviceBasicData deviceBasicData = getDeviceBasicData(strCombineStr);
        if (deviceBasicData == null) {
            ALog.e(TAG, "updateDeviceInfo basicData empty");
            return;
        }
        DeviceBasicData deviceBasicData2 = getDeviceBasicData(TextHelper.combineStr(str3, str4));
        if (deviceBasicData2 != null) {
            deviceBasicData2.localDiscoveryType |= deviceBasicData.localDiscoveryType;
            deviceBasicData2.mac = deviceBasicData.mac;
            addDeviceBasicData(deviceBasicData2);
        } else {
            DeviceBasicData deviceBasicData3 = new DeviceBasicData(deviceBasicData);
            deviceBasicData3.productKey = str3;
            deviceBasicData3.deviceName = str4;
            deviceBasicData3.isPluginFound = false;
            addDeviceBasicData(deviceBasicData3);
        }
        PluginMgr.getInstance().updateDiscoveryInfo(strCombineStr, str3, str4);
        DefaultDevInfoTrans.getInstance().updatePubDevInfo(strCombineStr, str3, str4, "com.aliyun.iot.breeze.lpbs");
        TmpStorage.getInstance().saveDnToMac(str4, str2);
        TmpStorage.getInstance().saveMacToDn(str2, str4);
    }

    private DeviceManager() {
        this.mDeviceBasicDataList = new ConcurrentHashMap();
    }

    public void discoverDevices(Object obj, boolean z10, long j, Object obj2, IDiscoveryFilter iDiscoveryFilter, IDevListener iDevListener) {
        DiscoveryConfig discoveryConfig = new DiscoveryConfig();
        if (obj2 != null && (obj2 instanceof CloudLcaRequestParams)) {
            discoveryConfig.cloudLcaRequestParams = (CloudLcaRequestParams) obj2;
        }
        discoverDevices(obj, z10, j, discoveryConfig, iDiscoveryFilter, iDevListener);
    }

    public void discoverDevices(Object obj, boolean z10, long j, IDiscoveryFilter iDiscoveryFilter, IDevListener iDevListener) {
        discoverDevices(obj, z10, j, (DiscoveryConfig) null, iDiscoveryFilter, iDevListener);
    }

    public void discoverDevices(Object obj, boolean z10, long j, IDevListener iDevListener) {
        discoverDevices(obj, z10, j, null, iDevListener);
    }

    public void discoverDevices(Object obj, long j, IDevListener iDevListener) {
        discoverDevices(obj, false, j, iDevListener);
    }
}
