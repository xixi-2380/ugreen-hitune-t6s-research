package com.aliyun.alink.linksdk.tmp.device.panel.linkselection;

import D0.c;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr;
import com.aliyun.alink.linksdk.tmp.device.panel.data.LocalConnectParams;
import com.aliyun.alink.linksdk.tmp.device.panel.data.PanelMethodExtraData;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelDeviceLocalInitListener;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelEventCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.SerializePropCallback;
import com.aliyun.alink.linksdk.tmp.device.request.DeviceExtended.GetDeviceExtendRequest;
import com.aliyun.alink.linksdk.tmp.device.request.other.GetDeviceNetTypesSupportedRequest;
import com.aliyun.alink.linksdk.tmp.error.CommonError;
import com.aliyun.alink.linksdk.tmp.listener.IProcessListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MultipleChannelDevice {
    private static final String TAG = "[Tmp]MultipleChannelDevice";
    private CloudChannelDevice mCloudChannelDevice;
    private String mIotId;
    private LocalChannelDevice mLocalChannelDevice;
    private WeakReference<IPanelEventCallback> mPanelEventCallback;
    private PanelMethodExtraData mPanelMethodExtraData;

    public MultipleChannelDevice(String str, PanelMethodExtraData panelMethodExtraData) {
        d.C(c.s("MultipleChannelDevice iotId:", str, " extraData:"), panelMethodExtraData == null ? TmpConstant.GROUP_ROLE_UNKNOWN : panelMethodExtraData.toString(), TAG);
        this.mIotId = str;
        if (panelMethodExtraData == null) {
            this.mPanelMethodExtraData = new PanelMethodExtraData(TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST);
        } else {
            this.mPanelMethodExtraData = panelMethodExtraData;
        }
        this.mPanelEventCallback = new WeakReference<>(null);
        this.mCloudChannelDevice = new CloudChannelDevice(str, this, null);
        this.mLocalChannelDevice = new LocalChannelDevice(str, null);
    }

    private boolean isIniting() {
        boolean z10 = this.mCloudChannelDevice.isIniting() && this.mLocalChannelDevice.isLocalIniting();
        ALog.d(TAG, "isIniting :" + z10);
        return z10;
    }

    private boolean isLocalIniting() {
        boolean zIsLocalIniting = this.mLocalChannelDevice.isLocalIniting();
        ALog.d(TAG, "isLocalIniting :" + zIsLocalIniting);
        return zIsLocalIniting;
    }

    public void getCachedWifiStatus(IPanelCallback iPanelCallback) {
        if (iPanelCallback == null) {
            ALog.e(TAG, "getWifiStatus callback empty");
            return;
        }
        String deviceWifiStatus = DeviceShadowMgr.getInstance().getDeviceWifiStatus(getIotId());
        if (TextUtils.isEmpty(deviceWifiStatus)) {
            iPanelCallback.onComplete(false, new CommonError(new ErrorInfo(-200, "getDeviceWifiStatus error")));
            return;
        }
        String strValueOf = String.valueOf(TmpEnum.DeviceWifiStatus.DeviceWifiStatus_NotSupport.getValue());
        try {
            strValueOf = (String) ((GetDeviceExtendRequest.DeviceExtendGetResponse) JSON.parseObject(deviceWifiStatus, GetDeviceExtendRequest.DeviceExtendGetResponse.class)).data;
        } catch (Exception e10) {
            ALog.e(TAG, "getWifiStatus parseObject e:" + e10.toString());
            iPanelCallback.onComplete(false, new CommonError(new ErrorInfo(-200, "getDeviceWifiStatus error")));
        }
        iPanelCallback.onComplete(true, strValueOf);
    }

    public String getDeviceName() {
        return this.mLocalChannelDevice.getDeviceName();
    }

    public void getDeviceNetTypesSupported(final IPanelCallback iPanelCallback) {
        if (iPanelCallback == null) {
            ALog.e(TAG, "getWifiStatus callback empty");
        } else {
            DeviceShadowMgr.getInstance().getDeviceSupportedNetTypesByIotId(getIotId(), new IProcessListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice.7
                @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
                public void onFail(ErrorInfo errorInfo) {
                    IPanelCallback iPanelCallback2 = iPanelCallback;
                    if (iPanelCallback2 != null) {
                        iPanelCallback2.onComplete(false, new CommonError(errorInfo));
                    }
                }

                @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
                public void onSuccess(Object obj) {
                    GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse getDeviceNetTypesSupportedResponse;
                    if (iPanelCallback != null) {
                        try {
                            getDeviceNetTypesSupportedResponse = (GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse) JSON.parseObject((String) obj, GetDeviceNetTypesSupportedRequest.GetDeviceNetTypesSupportedResponse.class);
                        } catch (Exception e10) {
                            d.w(e10, new StringBuilder("getDeviceNetTypesSupported e:"), MultipleChannelDevice.TAG);
                            getDeviceNetTypesSupportedResponse = null;
                        }
                        String strValueOf = String.valueOf(TmpEnum.DeviceNetType.NET_UNKNOWN.getValue());
                        if (getDeviceNetTypesSupportedResponse != null) {
                            strValueOf = String.valueOf(TmpEnum.DeviceNetType.formatDeviceNetType((List) getDeviceNetTypesSupportedResponse.data));
                        }
                        iPanelCallback.onComplete(true, strValueOf);
                    }
                }
            });
        }
    }

    @Deprecated
    public void getEvents(IPanelCallback iPanelCallback) {
        getLastEvent(iPanelCallback);
    }

    public String getIotId() {
        return this.mIotId;
    }

    public void getLastEvent(IPanelCallback iPanelCallback) {
        this.mCloudChannelDevice.getLastEvent(iPanelCallback);
    }

    public void getLocalConnectionState(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "getLocalConnectionState islocaliniting:" + isLocalIniting() + " isIniting:" + isIniting());
        if (iPanelCallback != null) {
            this.mLocalChannelDevice.getLocalConnectionState(iPanelCallback);
            return;
        }
        ALog.e(TAG, "stopLocalConnect callback:" + iPanelCallback);
    }

    public IPanelEventCallback getPanelEventCallback() {
        return this.mPanelEventCallback.get();
    }

    public String getProductKey() {
        return this.mLocalChannelDevice.getProductKey();
    }

    public void getProperties(final IPanelCallback iPanelCallback, PanelMethodExtraData panelMethodExtraData) {
        StringBuilder sb2 = new StringBuilder("getProperties callback:");
        sb2.append(iPanelCallback);
        sb2.append(" extraData:");
        d.C(sb2, panelMethodExtraData == null ? "" : panelMethodExtraData.toString(), TAG);
        if (iPanelCallback == null) {
            ALog.e(TAG, "getProperties callback null");
            return;
        }
        if (panelMethodExtraData == null) {
            ALog.w(TAG, "getProperties extraData null");
            panelMethodExtraData = new PanelMethodExtraData(TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST);
        }
        TmpEnum.ChannelStrategy channelStrategy = TmpEnum.ChannelStrategy.CLOUD_CHANNEL_ONLY;
        TmpEnum.ChannelStrategy channelStrategy2 = panelMethodExtraData.channelStrategy;
        if (channelStrategy == channelStrategy2) {
            this.mCloudChannelDevice.getProperties(iPanelCallback);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_ONLY == channelStrategy2) {
            this.mLocalChannelDevice.getProperties(iPanelCallback, true);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST == channelStrategy2) {
            this.mLocalChannelDevice.getProperties(new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice.2
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z10, Object obj) {
                    if (z10) {
                        iPanelCallback.onComplete(z10, obj);
                    } else {
                        MultipleChannelDevice.this.mCloudChannelDevice.getProperties(iPanelCallback);
                    }
                }
            }, true);
        }
    }

    public void getStatus(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "getStatus callback:" + iPanelCallback);
        if (iPanelCallback == null) {
            ALog.e(TAG, "getStatus callback  null");
        } else {
            this.mCloudChannelDevice.getStatus(iPanelCallback);
        }
    }

    public void getWifiStatus(final IPanelCallback iPanelCallback) {
        if (iPanelCallback == null) {
            ALog.e(TAG, "getWifiStatus callback empty");
        } else {
            DeviceShadowMgr.getInstance().getDeviceWifiStatus(getIotId(), new IProcessListener() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice.6
                @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
                public void onFail(ErrorInfo errorInfo) {
                    IPanelCallback iPanelCallback2 = iPanelCallback;
                    if (iPanelCallback2 != null) {
                        iPanelCallback2.onComplete(false, new CommonError(errorInfo));
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
                public void onSuccess(Object obj) {
                    if (iPanelCallback != null) {
                        String strValueOf = String.valueOf(TmpEnum.DeviceWifiStatus.DeviceWifiStatus_NotSupport.getValue());
                        try {
                            strValueOf = (String) ((GetDeviceExtendRequest.DeviceExtendGetResponse) JSON.parseObject((String) obj, GetDeviceExtendRequest.DeviceExtendGetResponse.class)).data;
                        } catch (Exception e10) {
                            d.w(e10, new StringBuilder("getWifiStatus parseObject e:"), MultipleChannelDevice.TAG);
                            IPanelCallback iPanelCallback2 = iPanelCallback;
                            if (iPanelCallback2 != null) {
                                iPanelCallback2.onComplete(false, new CommonError(new ErrorInfo(-200, "getDeviceWifiStatus error")));
                            }
                        }
                        iPanelCallback.onComplete(true, strValueOf);
                    }
                }
            });
        }
    }

    public void init(IPanelCallback iPanelCallback) {
        init(null);
    }

    public void invokeService(final String str, final IPanelCallback iPanelCallback, final PanelMethodExtraData panelMethodExtraData) {
        StringBuilder sb2 = new StringBuilder("invokeService params:");
        sb2.append(str);
        sb2.append("callback:");
        sb2.append(iPanelCallback);
        sb2.append(" extraData:");
        d.C(sb2, panelMethodExtraData == null ? "" : panelMethodExtraData.toString(), TAG);
        if (iPanelCallback == null) {
            ALog.e(TAG, "invokeService callback null");
            return;
        }
        if (panelMethodExtraData == null) {
            ALog.w(TAG, "invokeService extraData null");
            panelMethodExtraData = new PanelMethodExtraData(TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST);
        }
        panelMethodExtraData.build(JSON.parseObject(str));
        TmpEnum.ChannelStrategy channelStrategy = TmpEnum.ChannelStrategy.CLOUD_CHANNEL_ONLY;
        TmpEnum.ChannelStrategy channelStrategy2 = panelMethodExtraData.channelStrategy;
        if (channelStrategy == channelStrategy2) {
            this.mCloudChannelDevice.invokeService(str, panelMethodExtraData, iPanelCallback);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_ONLY == channelStrategy2) {
            this.mLocalChannelDevice.invokeService(str, panelMethodExtraData, iPanelCallback, true);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST == channelStrategy2) {
            this.mLocalChannelDevice.invokeService(str, panelMethodExtraData, new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice.4
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z10, Object obj) {
                    if (z10) {
                        iPanelCallback.onComplete(z10, obj);
                    } else {
                        MultipleChannelDevice.this.mCloudChannelDevice.invokeService(str, panelMethodExtraData, iPanelCallback);
                    }
                }
            }, true);
        }
    }

    public boolean isInit() {
        boolean zIsInit;
        TmpEnum.ChannelStrategy channelStrategy = TmpEnum.ChannelStrategy.CLOUD_CHANNEL_ONLY;
        TmpEnum.ChannelStrategy channelStrategy2 = this.mPanelMethodExtraData.channelStrategy;
        if (channelStrategy == channelStrategy2) {
            zIsInit = this.mCloudChannelDevice.isInit();
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_ONLY == channelStrategy2) {
            zIsInit = this.mLocalChannelDevice.isInit();
        } else {
            zIsInit = this.mCloudChannelDevice.isInit() && this.mLocalChannelDevice.isInit();
        }
        ALog.d(TAG, "isInit :" + zIsInit);
        return zIsInit;
    }

    public boolean isLocalConnected() {
        boolean zIsLocalConnected = this.mLocalChannelDevice.isLocalConnected();
        ALog.d(TAG, "isLocalInited :" + zIsLocalConnected);
        return zIsLocalConnected;
    }

    public void setProperties(final String str, final IPanelCallback iPanelCallback, final PanelMethodExtraData panelMethodExtraData) {
        d.C(c.s("setProperties params:", str, " extraData:"), panelMethodExtraData == null ? "" : panelMethodExtraData.toString(), TAG);
        if (iPanelCallback == null) {
            ALog.e(TAG, "setProperties callback null");
            return;
        }
        if (panelMethodExtraData == null) {
            ALog.w(TAG, "setProperties extraData null");
            panelMethodExtraData = new PanelMethodExtraData(TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST);
        }
        panelMethodExtraData.build(JSON.parseObject(str));
        TmpEnum.ChannelStrategy channelStrategy = TmpEnum.ChannelStrategy.CLOUD_CHANNEL_ONLY;
        TmpEnum.ChannelStrategy channelStrategy2 = panelMethodExtraData.channelStrategy;
        if (channelStrategy == channelStrategy2) {
            this.mCloudChannelDevice.setProperties(str, panelMethodExtraData, iPanelCallback);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_ONLY == channelStrategy2) {
            this.mLocalChannelDevice.setProperties(str, panelMethodExtraData, iPanelCallback, true);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST == channelStrategy2) {
            this.mLocalChannelDevice.setProperties(str, panelMethodExtraData, new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice.3
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z10, Object obj) {
                    if (z10) {
                        iPanelCallback.onComplete(z10, obj);
                    } else {
                        MultipleChannelDevice.this.mCloudChannelDevice.setProperties(str, panelMethodExtraData, iPanelCallback);
                    }
                }
            }, true);
        }
    }

    public void setPropertyAlias(String str, IPanelCallback iPanelCallback) {
        DeviceShadowMgr.getInstance().setPropertyAlias(str, iPanelCallback);
    }

    public void startLocalConnect(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "startLocalConnect callback:" + iPanelCallback + " mLocalChannelDevice:" + this.mLocalChannelDevice);
        if (iPanelCallback != null) {
            this.mLocalChannelDevice.startLocalConnect(iPanelCallback);
            return;
        }
        ALog.e(TAG, "startLocalConnect callback:" + iPanelCallback);
    }

    public void stopLocalConnect(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "stopLocalConnect callback:" + iPanelCallback);
        if (iPanelCallback != null) {
            this.mLocalChannelDevice.stopLocalConnect(iPanelCallback);
            return;
        }
        ALog.e(TAG, "stopLocalConnect callback:" + iPanelCallback);
    }

    public void subAllEvents(IPanelEventCallback iPanelEventCallback, IPanelCallback iPanelCallback) {
        subAllEvents(iPanelEventCallback, iPanelCallback, this.mPanelMethodExtraData);
    }

    public void uninit() {
        d.C(new StringBuilder("uninit iotid:"), this.mIotId, TAG);
        this.mCloudChannelDevice.uninit();
        this.mLocalChannelDevice.uninit();
    }

    public void init(final IPanelCallback iPanelCallback, IPanelDeviceLocalInitListener iPanelDeviceLocalInitListener) {
        ALog.d(TAG, "init  mIotId:" + this.mIotId + " callback:" + iPanelCallback + " mIsIniting:" + isIniting() + " localInitListener:" + iPanelDeviceLocalInitListener);
        TmpEnum.ChannelStrategy channelStrategy = TmpEnum.ChannelStrategy.LOCAL_CHANNEL_ONLY;
        TmpEnum.ChannelStrategy channelStrategy2 = this.mPanelMethodExtraData.channelStrategy;
        if (channelStrategy == channelStrategy2) {
            this.mLocalChannelDevice.init(new LocalConnectParams(), iPanelCallback, iPanelDeviceLocalInitListener);
        } else if (TmpEnum.ChannelStrategy.CLOUD_CHANNEL_ONLY == channelStrategy2) {
            this.mCloudChannelDevice.init(iPanelCallback);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST == channelStrategy2) {
            this.mLocalChannelDevice.init(new LocalConnectParams(), new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice.1
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(boolean z10, Object obj) {
                    MultipleChannelDevice.this.mCloudChannelDevice.init(iPanelCallback);
                }
            }, iPanelDeviceLocalInitListener);
        }
    }

    public void subAllEvents(IPanelEventCallback iPanelEventCallback, final IPanelCallback iPanelCallback, PanelMethodExtraData panelMethodExtraData) {
        StringBuilder sb2 = new StringBuilder("subAllEvents listener:");
        sb2.append(iPanelEventCallback);
        sb2.append(" callback:");
        sb2.append(iPanelCallback);
        sb2.append(" extraData:");
        d.C(sb2, panelMethodExtraData == null ? "" : panelMethodExtraData.toString(), TAG);
        if (iPanelEventCallback == null) {
            ALog.e(TAG, "subAllEvent callback null");
            return;
        }
        final SerializePropCallback serializePropCallback = new SerializePropCallback(iPanelEventCallback);
        this.mPanelEventCallback = new WeakReference<>(serializePropCallback);
        if (panelMethodExtraData == null) {
            ALog.w(TAG, "subAllEvents extraData null");
            panelMethodExtraData = new PanelMethodExtraData(TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST);
        }
        TmpEnum.ChannelStrategy channelStrategy = TmpEnum.ChannelStrategy.CLOUD_CHANNEL_ONLY;
        TmpEnum.ChannelStrategy channelStrategy2 = panelMethodExtraData.channelStrategy;
        if (channelStrategy == channelStrategy2) {
            this.mCloudChannelDevice.subAllEvents(serializePropCallback, iPanelCallback);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_ONLY == channelStrategy2) {
            this.mLocalChannelDevice.subAllEvents(serializePropCallback, iPanelCallback, true);
        } else if (TmpEnum.ChannelStrategy.LOCAL_CHANNEL_FIRST == channelStrategy2) {
            this.mCloudChannelDevice.subAllEvents(serializePropCallback, new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice.5
                @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                public void onComplete(final boolean z10, @Nullable Object obj) {
                    MultipleChannelDevice.this.mLocalChannelDevice.subAllEvents(serializePropCallback, new IPanelCallback() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice.5.1
                        @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
                        public void onComplete(boolean z11, @Nullable Object obj2) {
                            boolean z12 = z11 || z10;
                            ALog.d(MultipleChannelDevice.TAG, "subAllEvents onComplete ret:" + z12);
                            IPanelCallback iPanelCallback2 = iPanelCallback;
                            if (iPanelCallback2 != null) {
                                iPanelCallback2.onComplete(z12, null);
                            }
                        }
                    }, true);
                }
            });
        }
    }
}
