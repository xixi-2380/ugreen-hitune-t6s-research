package com.aliyun.alink.linksdk.tmp.device.panel.linkselection;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.tmp.device.panel.data.PanelMethodExtraData;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.ConnectListenerWrapper;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback;
import com.aliyun.alink.linksdk.tmp.device.payload.property.BatchSetPropRequest;
import com.aliyun.alink.linksdk.tmp.device.payload.service.BatchInvokeServiceRequest;
import com.aliyun.alink.linksdk.tmp.device.payload.service.DeviceItem;
import com.aliyun.alink.linksdk.tmp.device.payload.service.GroupInvokeServiceRequest;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tools.ALog;
import com.facebook.react.modules.dialog.AlertFragment;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CloudGroup {
    private static final String TAG = "[Tmp]CloudGroup";
    protected String mGroupId;

    public CloudGroup(String str) {
        this.mGroupId = str;
    }

    public void invokeBatchService(List<DeviceItem> list, String str, PanelMethodExtraData panelMethodExtraData, IPanelCallback iPanelCallback) {
        JSONObject object = JSON.parseObject(str);
        BatchInvokeServiceRequest batchInvokeServiceRequest = new BatchInvokeServiceRequest();
        batchInvokeServiceRequest.deviceList = list;
        batchInvokeServiceRequest.args = (Map) object.get("args");
        batchInvokeServiceRequest.identifier = (String) object.get("identifier");
        batchInvokeServiceRequest.sendRequest(batchInvokeServiceRequest, iPanelCallback);
    }

    public void invokeGroupService(String str, PanelMethodExtraData panelMethodExtraData, IPanelCallback iPanelCallback) {
        GroupInvokeServiceRequest groupInvokeServiceRequest = new GroupInvokeServiceRequest();
        JSONObject object = JSON.parseObject(str);
        groupInvokeServiceRequest.args = (Map) object.get("args");
        groupInvokeServiceRequest.identifier = (String) object.get("identifier");
        groupInvokeServiceRequest.controlGroupId = (String) object.get("controlGroupId");
        groupInvokeServiceRequest.sendRequest(groupInvokeServiceRequest, iPanelCallback);
    }

    public void setBatchDeviceProperties(List<DeviceItem> list, String str, PanelMethodExtraData panelMethodExtraData, IPanelCallback iPanelCallback) {
        ALog.d(TAG, "setBatchDeviceProperties params:" + str + " deviceItemList:" + list + " callback:" + iPanelCallback);
        BatchSetPropRequest batchSetPropRequest = new BatchSetPropRequest();
        batchSetPropRequest.deviceList = list;
        batchSetPropRequest.items = JSON.parseObject(str).get(AlertFragment.ARG_ITEMS);
        batchSetPropRequest.sendRequest(batchSetPropRequest, iPanelCallback);
    }

    public void setGroupProperties(String str, PanelMethodExtraData panelMethodExtraData, IPanelCallback iPanelCallback) {
        ALog.d(TAG, "setGroupProperties params:" + str + " callback:" + iPanelCallback);
        CloudUtils.setGroupProperties(JSON.parseObject(str), new ConnectListenerWrapper(null, null, iPanelCallback));
    }
}
