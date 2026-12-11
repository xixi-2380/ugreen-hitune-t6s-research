package com.aliyun.alink.linksdk.tmp.device.panel.linkselection;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.config.GroupConfig;
import com.aliyun.alink.linksdk.tmp.data.ut.ExtraData;
import com.aliyun.alink.linksdk.tmp.device.b;
import com.aliyun.alink.linksdk.tmp.device.d.a;
import com.aliyun.alink.linksdk.tmp.device.panel.data.InvokeServiceData;
import com.aliyun.alink.linksdk.tmp.device.panel.data.PanelMethodExtraData;
import com.aliyun.alink.linksdk.tmp.device.panel.data.group.GroupLocalStatePayload;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelGroupEventCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.LocalDeviceListChangeListenerWrapper;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.SetGroupPropCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.SkipGroupPropCallback;
import com.aliyun.alink.linksdk.tmp.device.payload.KeyValuePair;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.device.payload.service.DeviceItem;
import com.aliyun.alink.linksdk.tmp.device.request.localgroup.QueryLocalGroupDeviceRequest;
import com.aliyun.alink.linksdk.tmp.error.CommonError;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.ResponseUtils;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LocalGroup {
    private static final String TAG = "[Tmp]LocalGroup";
    protected String mGroupId;
    protected b mGroupImpl;
    protected LocalDeviceListChangeListenerWrapper mLocalDeviceChangeListener;
    protected Map<String, LocalChannelDevice> mLocalDeviceList;
    private IPanelGroupEventCallback mPanelEventCallback;

    public LocalGroup(String str) {
        this.mGroupId = str;
        GroupConfig groupConfig = new GroupConfig();
        groupConfig.groupId = str;
        this.mGroupImpl = new b(groupConfig);
        this.mLocalDeviceList = new ConcurrentHashMap();
    }

    public boolean createAllLocalDevice(QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData queryLocalGroupDeviceResData) {
        List<QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResDataInner> list;
        if (queryLocalGroupDeviceResData == null || (list = queryLocalGroupDeviceResData.items) == null || list.size() <= 0) {
            return false;
        }
        for (QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResDataInner queryLocalGroupDeviceResDataInner : queryLocalGroupDeviceResData.items) {
            if (!this.mLocalDeviceList.containsKey(queryLocalGroupDeviceResDataInner.iotId)) {
                this.mLocalDeviceList.put(queryLocalGroupDeviceResDataInner.iotId, new LocalChannelDevice(queryLocalGroupDeviceResDataInner.iotId, null));
            }
        }
        return true;
    }

    public void getLocalState(final IPanelCallback iPanelCallback) {
        if (iPanelCallback == null) {
            ALog.e(TAG, "getLocalState call empty");
            return;
        }
        ALog.d(TAG, "getLocalState boneCallback:" + iPanelCallback);
        new GroupLocalStatePayload().setCode(300);
        this.mGroupImpl.a(new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalGroup.5
            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onFail(Object obj, ErrorInfo errorInfo) {
                LocalGroup.this.getLocalState(iPanelCallback, new CommonError(errorInfo), null);
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onSuccess(Object obj, OutputParams outputParams) {
                LocalGroup localGroup = LocalGroup.this;
                localGroup.getLocalState(iPanelCallback, null, localGroup.mGroupImpl.a().localGroupDeviceData);
            }
        });
    }

    public void invokeGroupService(List<DeviceItem> list, String str, final IPanelCallback iPanelCallback, PanelMethodExtraData panelMethodExtraData) {
        ALog.d(TAG, "invokeGroupService bleItemList=" + list + " params:" + str + " callback:" + iPanelCallback + " extraData:" + panelMethodExtraData);
        InvokeServiceData invokeServiceData = (InvokeServiceData) GsonUtils.fromJson(str, new TypeToken<InvokeServiceData>() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalGroup.1
        }.getType());
        ArrayList arrayList = new ArrayList();
        Map<String, ValueWrapper> map = invokeServiceData.args;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, ValueWrapper> entry : invokeServiceData.args.entrySet()) {
                arrayList.add(new KeyValuePair(entry.getKey(), entry.getValue()));
            }
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.mGroupImpl.a(invokeServiceData.identifier, arrayList, new ExtraData(panelMethodExtraData), new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalGroup.2
            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onFail(Object obj, ErrorInfo errorInfo) {
                ALog.d(LocalGroup.TAG, "invokeService onFail:" + errorInfo);
                iPanelCallback.onComplete(false, new CommonError(errorInfo));
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onSuccess(Object obj, OutputParams outputParams) {
                ALog.d(LocalGroup.TAG, "invokeService onSuccess:" + outputParams);
                String json = GsonUtils.toJson(outputParams);
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!TextUtils.isEmpty(json)) {
                        jSONObject = (JSONObject) JSON.toJSON(json);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    iPanelCallback.onComplete(true, ResponseUtils.getSuccessRspJson(jSONObject));
                }
            }
        });
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = list.size();
        ALog.d(TAG, "need ble invoke service.");
        for (int i3 = 0; i3 < size; i3++) {
            DeviceItem deviceItem = list.get(i3);
            if (deviceItem != null && !TextUtils.isEmpty(deviceItem.iotId)) {
                for (Map.Entry<String, LocalChannelDevice> entry2 : this.mLocalDeviceList.entrySet()) {
                    if (deviceItem.iotId.equalsIgnoreCase(entry2.getKey())) {
                        entry2.getValue().invokeService(str, panelMethodExtraData, new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalGroup.3
                            @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                            public void onComplete(boolean z10, @Nullable Object obj) {
                                ALog.d(LocalGroup.TAG, "invokeService onComplete onSuccess:" + obj);
                                String json = GsonUtils.toJson(obj);
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    if (!TextUtils.isEmpty(json)) {
                                        jSONObject = (JSONObject) JSON.toJSON(json);
                                    }
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                                if (atomicBoolean.compareAndSet(false, true)) {
                                    iPanelCallback.onComplete(true, ResponseUtils.getSuccessRspJson(jSONObject));
                                }
                            }
                        }, true);
                    }
                }
            }
        }
    }

    public void isAllDeviceLocalOnlineAndConnected(final IPanelCallback iPanelCallback) {
        ALog.d(TAG, "isAllDeviceLocalOnlineAndConnected callback:" + iPanelCallback);
        if (iPanelCallback == null) {
            ALog.e(TAG, "isAllDeviceLocalOnlineAndConnected callback empty");
        } else {
            getLocalState(new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalGroup.6
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z10, @Nullable Object obj) {
                    ALog.d(LocalGroup.TAG, "isAllDeviceLocalOnlineAndConnected getLocalState isSuccess:" + z10 + " data:" + obj);
                    LocalGroup.this.createAllLocalDevice(LocalGroup.this.mGroupImpl.a().localGroupDeviceData);
                    iPanelCallback.onComplete(z10, String.valueOf(obj));
                }
            });
        }
    }

    public void setGroupProperties(List<DeviceItem> list, String str, IPanelCallback iPanelCallback, PanelMethodExtraData panelMethodExtraData) {
        String string;
        ALog.d(TAG, "setGroupProperties params:" + str + " extraData:" + panelMethodExtraData + " callback:" + iPanelCallback);
        if (iPanelCallback == null) {
            ALog.e(TAG, "setGroupProperties callback empty");
            return;
        }
        try {
            string = JSON.parseObject(str).getString(TmpConstant.DEVICE_IOTID);
        } catch (Exception e10) {
            ALog.w(TAG, "parseObject w:" + e10.toString());
            string = null;
        }
        SetGroupPropCallback setGroupPropCallback = new SetGroupPropCallback(iPanelCallback);
        SkipGroupPropCallback skipGroupPropCallback = new SkipGroupPropCallback(iPanelCallback);
        for (Map.Entry<String, LocalChannelDevice> entry : this.mLocalDeviceList.entrySet()) {
            if (list == null || list.isEmpty() || !list.contains(entry.getKey())) {
                ALog.d(TAG, "use alcs channel iotId=" + entry.getKey());
                if (TextUtils.isEmpty(string)) {
                    entry.getValue().setProperties(str, panelMethodExtraData, setGroupPropCallback, true);
                } else if (string == null || !string.equalsIgnoreCase(entry.getKey())) {
                    entry.getValue().setProperties(str, panelMethodExtraData, skipGroupPropCallback, true);
                } else {
                    entry.getValue().setProperties(str, panelMethodExtraData, setGroupPropCallback, true);
                }
            } else {
                d.C(new StringBuilder("already use cloud channel, iotId="), entry.getKey(), TAG);
            }
        }
    }

    public void subAllEvents(IPanelGroupEventCallback iPanelGroupEventCallback, IPanelCallback iPanelCallback, PanelMethodExtraData panelMethodExtraData) {
        this.mPanelEventCallback = iPanelGroupEventCallback;
        if (iPanelCallback != null) {
            iPanelCallback.onComplete(true, null);
        }
        this.mLocalDeviceChangeListener = new LocalDeviceListChangeListenerWrapper(this.mPanelEventCallback, this.mGroupId, this.mGroupImpl.a().localGroupDeviceData);
        if (this.mGroupImpl.a().localGroupDeviceData == null) {
            getLocalState(new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalGroup.4
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z10, Object obj) {
                    ALog.d(LocalGroup.TAG, "onComplete isSuccess:" + z10);
                }
            });
        }
        a.a().a(this.mLocalDeviceChangeListener);
    }

    public void unsubAllEvents(IPanelCallback iPanelCallback, PanelMethodExtraData panelMethodExtraData) {
        this.mPanelEventCallback = null;
        if (iPanelCallback != null) {
            iPanelCallback.onComplete(true, null);
        }
        this.mLocalDeviceChangeListener = null;
    }

    public void getLocalState(IPanelCallback iPanelCallback, AError aError, QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData queryLocalGroupDeviceResData) {
        if (iPanelCallback == null) {
            ALog.e(TAG, "getLocalState boneCallback empty");
            return;
        }
        GroupLocalStatePayload groupLocalStatePayload = new GroupLocalStatePayload();
        groupLocalStatePayload.setCode(300);
        if (queryLocalGroupDeviceResData != null && queryLocalGroupDeviceResData.items != null) {
            LocalDeviceListChangeListenerWrapper localDeviceListChangeListenerWrapper = this.mLocalDeviceChangeListener;
            if (localDeviceListChangeListenerWrapper != null) {
                localDeviceListChangeListenerWrapper.setLocalGroupData(queryLocalGroupDeviceResData);
            }
            groupLocalStatePayload.setCode(200);
            GroupLocalStatePayload.GroupLocalStateData groupLocalStateData = new GroupLocalStatePayload.GroupLocalStateData();
            int i3 = 0;
            for (QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResDataInner queryLocalGroupDeviceResDataInner : queryLocalGroupDeviceResData.items) {
                DeviceBasicData deviceBasicData = DeviceManager.getInstance().getDeviceBasicData(TextHelper.combineStr(queryLocalGroupDeviceResDataInner.productKey, queryLocalGroupDeviceResDataInner.deviceName));
                GroupLocalStatePayload.DeviceLocalStatus deviceLocalStatus = new GroupLocalStatePayload.DeviceLocalStatus();
                deviceLocalStatus.iotId = queryLocalGroupDeviceResDataInner.iotId;
                deviceLocalStatus.productKey = queryLocalGroupDeviceResDataInner.productKey;
                deviceLocalStatus.deviceName = queryLocalGroupDeviceResDataInner.deviceName;
                deviceLocalStatus.time = System.currentTimeMillis();
                if (deviceBasicData != null) {
                    i3++;
                    deviceLocalStatus.status = 1;
                    deviceLocalStatus.localOnLineSubStatus = deviceBasicData.localDiscoveryType;
                } else {
                    deviceLocalStatus.status = 3;
                }
                groupLocalStateData.deviceLocalStatus.add(deviceLocalStatus);
            }
            if (i3 >= queryLocalGroupDeviceResData.totalNum) {
                groupLocalStateData.groupLocalStatus = 0;
            } else if (i3 == 0) {
                groupLocalStateData.groupLocalStatus = 2;
            } else {
                groupLocalStateData.groupLocalStatus = 1;
            }
            ALog.d(TAG, "sendRequest onSuccess onlineCount:" + i3);
            groupLocalStatePayload.setData(groupLocalStateData);
            iPanelCallback.onComplete(true, JSON.toJSONString(groupLocalStatePayload));
            return;
        }
        if (aError != null) {
            groupLocalStatePayload.setMsg(aError.getMsg());
        }
        iPanelCallback.onComplete(false, JSON.toJSONString(groupLocalStatePayload));
    }
}
