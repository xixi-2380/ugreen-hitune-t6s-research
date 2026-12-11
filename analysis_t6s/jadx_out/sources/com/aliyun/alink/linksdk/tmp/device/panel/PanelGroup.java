package com.aliyun.alink.linksdk.tmp.device.panel;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentConnectState;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentNet;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.device.panel.data.PanelMethodExtraData;
import com.aliyun.alink.linksdk.tmp.device.panel.data.group.GroupLocalStatePayload;
import com.aliyun.alink.linksdk.tmp.device.panel.linkselection.CloudGroup;
import com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalGroup;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelGroupEventCallback;
import com.aliyun.alink.linksdk.tmp.device.payload.service.DeviceItem;
import com.aliyun.alink.linksdk.tmp.error.ParamsError;
import com.aliyun.alink.linksdk.tmp.network.NetworkManager;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PanelGroup {
    public static final String TAG = "[Tmp]PanelGroup";
    private CloudGroup mCloudGroup;
    private String mGroupId;
    private LocalGroup mLocalGroup;

    public PanelGroup(String str) {
        if (d.D("new PanelGroup groupId:", str, TAG, str)) {
            ALog.w(TAG, "PanelGroup groupId empty");
            return;
        }
        this.mGroupId = str;
        this.mCloudGroup = new CloudGroup(str);
        this.mLocalGroup = new LocalGroup(str);
    }

    private boolean choseCloudChannel(GroupLocalStatePayload.DeviceLocalStatus deviceLocalStatus) {
        int i3 = deviceLocalStatus.status;
        if (i3 == 3) {
            return true;
        }
        return i3 == 1 && deviceLocalStatus.localOnLineSubStatus == TmpEnum.DeviceNetType.NET_BT.getValue();
    }

    public CloudGroup getCloudGroup() {
        return this.mCloudGroup;
    }

    public LocalGroup getLocalGroup() {
        return this.mLocalGroup;
    }

    public void getLocalState(IPanelCallback iPanelCallback) {
        LocalGroup localGroup = this.mLocalGroup;
        if (localGroup != null) {
            localGroup.getLocalState(iPanelCallback);
            return;
        }
        ALog.e(TAG, "getLocalState mLocalGroup empty");
        if (iPanelCallback != null) {
            iPanelCallback.onComplete(false, new ParamsError());
        }
    }

    public void invokeGroupService(final String str, final IPanelCallback iPanelCallback, final PanelMethodExtraData panelMethodExtraData) {
        ALog.d(TAG, "invokeGroupService params:" + str + " extraData:" + panelMethodExtraData + " callback:" + iPanelCallback);
        if (panelMethodExtraData == null) {
            panelMethodExtraData = new PanelMethodExtraData(TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST);
        }
        panelMethodExtraData.build(JSON.parseObject(str));
        TmpEnum.ChannelStrategy channelStrategy = TmpEnum.ChannelStrategy.CLOUD_CHANNEL_ONLY;
        TmpEnum.ChannelStrategy channelStrategy2 = panelMethodExtraData.channelStrategy;
        if (channelStrategy == channelStrategy2) {
            CloudGroup cloudGroup = this.mCloudGroup;
            if (cloudGroup != null) {
                cloudGroup.invokeGroupService(str, panelMethodExtraData, iPanelCallback);
                return;
            } else {
                ALog.e(TAG, "invokeGroupService mCloudGroup empty");
                iPanelCallback.onComplete(false, new ParamsError());
                return;
            }
        }
        if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_ONLY == channelStrategy2) {
            LocalGroup localGroup = this.mLocalGroup;
            if (localGroup != null) {
                localGroup.invokeGroupService(null, str, iPanelCallback, panelMethodExtraData);
                return;
            }
            ALog.e(TAG, "invokeGroupService mLocalGroup empty");
            if (iPanelCallback != null) {
                iPanelCallback.onComplete(false, new ParamsError());
                return;
            }
            return;
        }
        if (this.mLocalGroup == null) {
            CloudGroup cloudGroup2 = this.mCloudGroup;
            if (cloudGroup2 != null) {
                cloudGroup2.invokeGroupService(str, panelMethodExtraData, iPanelCallback);
                return;
            } else {
                ALog.e(TAG, "invokeGroupService mLocalGroup&mCloudGroup empty ");
                iPanelCallback.onComplete(false, new ParamsError());
                return;
            }
        }
        int networkType = NetworkManager.getNetworkType(TmpSdk.getContext());
        ALog.d(TAG, "getNetworkType networkType:" + networkType);
        if (networkType == 0) {
            this.mCloudGroup.invokeGroupService(str, panelMethodExtraData, iPanelCallback);
        } else {
            this.mLocalGroup.isAllDeviceLocalOnlineAndConnected(new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.PanelGroup.2
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z10, @Nullable Object obj) {
                    ALog.d(PanelGroup.TAG, "invokeGroupService isAllDeviceLocalOnlineAndConnected isSuccess:" + z10 + " data:" + obj);
                    GroupLocalStatePayload groupLocalStatePayload = (!z10 || obj == null) ? null : (GroupLocalStatePayload) JSON.parseObject(String.valueOf(obj), GroupLocalStatePayload.class);
                    if (groupLocalStatePayload == null || groupLocalStatePayload.getData() == null || !(groupLocalStatePayload.getData().groupLocalStatus == 1 || groupLocalStatePayload.getData().groupLocalStatus == 0)) {
                        ALog.d(PanelGroup.TAG, "PersistentConnectState connectState :" + PersistentNet.getInstance().getConnectState() + " networkType:" + NetworkManager.getNetworkType(TmpSdk.getContext()));
                        if (PanelGroup.this.mCloudGroup != null) {
                            PanelGroup.this.mCloudGroup.invokeGroupService(str, panelMethodExtraData, iPanelCallback);
                            return;
                        }
                        ALog.e(PanelGroup.TAG, "invokeGroupService mCloudGroup empty");
                        IPanelCallback iPanelCallback2 = iPanelCallback;
                        if (iPanelCallback2 != null) {
                            iPanelCallback2.onComplete(false, new ParamsError());
                            return;
                        }
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (GroupLocalStatePayload.DeviceLocalStatus deviceLocalStatus : groupLocalStatePayload.getData().deviceLocalStatus) {
                        if (deviceLocalStatus != null) {
                            if (deviceLocalStatus.status == 3) {
                                arrayList.add(new DeviceItem(deviceLocalStatus.iotId));
                            }
                            if (deviceLocalStatus.status == 1 && deviceLocalStatus.localOnLineSubStatus == TmpEnum.DeviceNetType.NET_BT.getValue()) {
                                if (PersistentNet.getInstance().getConnectState() == PersistentConnectState.CONNECTED) {
                                    arrayList.add(new DeviceItem(deviceLocalStatus.iotId));
                                } else {
                                    arrayList2.add(new DeviceItem(deviceLocalStatus.iotId));
                                }
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        PanelGroup.this.mCloudGroup.invokeBatchService(arrayList, str, panelMethodExtraData, iPanelCallback);
                    }
                    PanelGroup.this.mLocalGroup.invokeGroupService(arrayList2, str, iPanelCallback, panelMethodExtraData);
                }
            });
        }
    }

    public void setGroupId(String str) {
        if (!TextUtils.isEmpty(this.mGroupId)) {
            ALog.w(TAG, "setGroupId groupId not empty");
            return;
        }
        this.mGroupId = str;
        this.mLocalGroup = new LocalGroup(str);
        this.mCloudGroup = new CloudGroup(str);
    }

    public void setGroupProperties(final String str, final IPanelCallback iPanelCallback, final PanelMethodExtraData panelMethodExtraData) {
        ALog.d(TAG, "setGroupProperties params:" + str + " extraData:" + panelMethodExtraData + " callback:" + iPanelCallback);
        if (iPanelCallback == null) {
            ALog.e(TAG, "setGroupProperties callback empty");
            return;
        }
        if (panelMethodExtraData == null) {
            panelMethodExtraData = new PanelMethodExtraData(TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST);
        }
        panelMethodExtraData.build(JSON.parseObject(str));
        TmpEnum.ChannelStrategy channelStrategy = TmpEnum.ChannelStrategy.CLOUD_CHANNEL_ONLY;
        TmpEnum.ChannelStrategy channelStrategy2 = panelMethodExtraData.channelStrategy;
        if (channelStrategy == channelStrategy2) {
            CloudGroup cloudGroup = this.mCloudGroup;
            if (cloudGroup != null) {
                cloudGroup.setGroupProperties(str, panelMethodExtraData, iPanelCallback);
                return;
            } else {
                ALog.e(TAG, "setGroupProperties mCloudGroup empty");
                iPanelCallback.onComplete(false, new ParamsError());
                return;
            }
        }
        if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_ONLY == channelStrategy2) {
            LocalGroup localGroup = this.mLocalGroup;
            if (localGroup != null) {
                localGroup.setGroupProperties(null, str, iPanelCallback, panelMethodExtraData);
                return;
            } else {
                ALog.e(TAG, "setGroupProperties mLocalGroup empty");
                iPanelCallback.onComplete(false, new ParamsError());
                return;
            }
        }
        if (this.mLocalGroup == null) {
            CloudGroup cloudGroup2 = this.mCloudGroup;
            if (cloudGroup2 != null) {
                cloudGroup2.setGroupProperties(str, panelMethodExtraData, iPanelCallback);
                return;
            } else {
                ALog.e(TAG, "setGroupProperties mLocalGroup&mCloudGroup empty ");
                iPanelCallback.onComplete(false, new ParamsError());
                return;
            }
        }
        int networkType = NetworkManager.getNetworkType(TmpSdk.getContext());
        ALog.d(TAG, "getNetworkType networkType:" + networkType);
        if (networkType == 0) {
            this.mCloudGroup.setGroupProperties(str, panelMethodExtraData, iPanelCallback);
        } else {
            this.mLocalGroup.isAllDeviceLocalOnlineAndConnected(new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.PanelGroup.1
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z10, @Nullable Object obj) {
                    ALog.d(PanelGroup.TAG, "isAllDeviceLocalOnlineAndConnected isSuccess:" + z10);
                    GroupLocalStatePayload groupLocalStatePayload = (!z10 || obj == null) ? null : (GroupLocalStatePayload) JSON.parseObject(String.valueOf(obj), GroupLocalStatePayload.class);
                    if (groupLocalStatePayload == null || groupLocalStatePayload.getData() == null || !(groupLocalStatePayload.getData().groupLocalStatus == 1 || groupLocalStatePayload.getData().groupLocalStatus == 0)) {
                        ALog.d(PanelGroup.TAG, "PersistentConnectState connectState :" + PersistentNet.getInstance().getConnectState() + " networkType:" + NetworkManager.getNetworkType(TmpSdk.getContext()));
                        if (PanelGroup.this.mCloudGroup != null) {
                            PanelGroup.this.mCloudGroup.setGroupProperties(str, panelMethodExtraData, iPanelCallback);
                            return;
                        }
                        ALog.e(PanelGroup.TAG, "setGroupProperties mCloudGroup empty");
                        IPanelCallback iPanelCallback2 = iPanelCallback;
                        if (iPanelCallback2 != null) {
                            iPanelCallback2.onComplete(false, new ParamsError());
                            return;
                        }
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (GroupLocalStatePayload.DeviceLocalStatus deviceLocalStatus : groupLocalStatePayload.getData().deviceLocalStatus) {
                        if (deviceLocalStatus != null) {
                            if (deviceLocalStatus.status == 3) {
                                arrayList.add(new DeviceItem(deviceLocalStatus.iotId));
                            }
                            if (deviceLocalStatus.status == 1 && deviceLocalStatus.localOnLineSubStatus == TmpEnum.DeviceNetType.NET_BT.getValue() && PersistentNet.getInstance().getConnectState() == PersistentConnectState.CONNECTED) {
                                arrayList2.add(new DeviceItem(deviceLocalStatus.iotId));
                                arrayList.add(new DeviceItem(deviceLocalStatus.iotId));
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        PanelGroup.this.mCloudGroup.setBatchDeviceProperties(arrayList, str, panelMethodExtraData, iPanelCallback);
                    }
                    PanelGroup.this.mLocalGroup.setGroupProperties(arrayList2, str, iPanelCallback, panelMethodExtraData);
                }
            });
        }
    }

    public void subAllEvents(IPanelGroupEventCallback iPanelGroupEventCallback, IPanelCallback iPanelCallback, PanelMethodExtraData panelMethodExtraData) {
        LocalGroup localGroup = this.mLocalGroup;
        if (localGroup != null) {
            localGroup.subAllEvents(iPanelGroupEventCallback, iPanelCallback, panelMethodExtraData);
            return;
        }
        ALog.e(TAG, "subAllEvents mLocalGroup empty");
        if (iPanelCallback != null) {
            iPanelCallback.onComplete(false, new ParamsError());
        }
    }

    public void unsubAllEvents(IPanelCallback iPanelCallback, PanelMethodExtraData panelMethodExtraData) {
        LocalGroup localGroup = this.mLocalGroup;
        if (localGroup != null) {
            localGroup.unsubAllEvents(iPanelCallback, panelMethodExtraData);
            return;
        }
        ALog.e(TAG, "subAllEvents mLocalGroup empty");
        if (iPanelCallback != null) {
            iPanelCallback.onComplete(false, new ParamsError());
        }
    }
}
