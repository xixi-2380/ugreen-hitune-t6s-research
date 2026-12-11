package com.aliyun.alink.linksdk.tmp.service;

import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.api.IDiscoveryFilter;
import com.aliyun.alink.linksdk.tmp.data.cloud.CloudLcaRequestParams;
import com.aliyun.alink.linksdk.tmp.device.panel.data.BoneDisFilter;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tools.ALog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DevDiscoveryService {
    private static final String TAG = "[Tmp]DevDiscoveryService";

    public static void startDiscoveryWithFilter(JSONObject jSONObject, IDevListener iDevListener) {
        final BoneDisFilter boneDisFilter;
        ALog.d(TAG, "startDiscoveryWithFilter params:" + jSONObject + " listener:" + iDevListener);
        if (iDevListener == null) {
            ALog.e(TAG, "startDiscoveryWithFilter params listener null");
            return;
        }
        if (jSONObject == null) {
            boneDisFilter = null;
        } else {
            try {
                boneDisFilter = (BoneDisFilter) JSON.parseObject(String.valueOf(jSONObject), BoneDisFilter.class);
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("startDiscoveryWithFilter error:"), TAG);
                return;
            }
        }
        CloudLcaRequestParams cloudLcaRequestParams = new CloudLcaRequestParams();
        cloudLcaRequestParams.groupId = boneDisFilter.groupId;
        cloudLcaRequestParams.gatewayIotId = boneDisFilter.gatewayIotId;
        DeviceManager.getInstance().discoverDevices((Object) null, false, 5000L, (Object) cloudLcaRequestParams, new IDiscoveryFilter() { // from class: com.aliyun.alink.linksdk.tmp.service.DevDiscoveryService.1
            @Override // com.aliyun.alink.linksdk.tmp.api.IDiscoveryFilter
            public boolean doFilter(DeviceBasicData deviceBasicData) {
                BoneDisFilter boneDisFilter2 = boneDisFilter;
                if (boneDisFilter2 != null) {
                    return boneDisFilter2.doFilter(deviceBasicData);
                }
                ALog.d(DevDiscoveryService.TAG, "boneDisFilter null return true");
                return true;
            }
        }, iDevListener);
    }

    public static void stopDiscovery(JSONObject jSONObject, IDevListener iDevListener) {
        ALog.d(TAG, "stopDiscovery params:" + jSONObject + " listener:" + iDevListener);
        if (iDevListener == null) {
            ALog.e(TAG, "stopDiscovery params listener null");
        } else {
            DeviceManager.getInstance().stopDiscoverDevices();
        }
    }
}
