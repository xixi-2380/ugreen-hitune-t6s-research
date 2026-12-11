package com.aliyun.alink.linksdk.tmp.device.panel.linkselection;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.connect.b.a.b;
import com.aliyun.alink.linksdk.tmp.device.panel.data.PanelMethodExtraData;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.AsyncConnectListenerWrapper;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.CloudStatusSubListenerWrapper;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.ConnectListenerWrapper;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.DoubleDataListenerWrapper;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.EventNotifyListener;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelEventCallback;
import com.aliyun.alink.linksdk.tmp.device.panel.listener.SubsListenerWrapper;
import com.aliyun.alink.linksdk.tmp.service.TmpUTPointEx;
import com.aliyun.alink.linksdk.tmp.service.UTPoint;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CloudChannelDevice {
    private static final String TAG = "[Tmp]CloudChannelDevice";
    private String mIotId;
    private WeakReference<MultipleChannelDevice> mMultipleChannelDeviceWeakReference;

    public CloudChannelDevice(String str, MultipleChannelDevice multipleChannelDevice, TmpEnum.ChannelStrategy channelStrategy) {
        this.mIotId = str;
        this.mMultipleChannelDeviceWeakReference = new WeakReference<>(multipleChannelDevice);
    }

    public void getLastEvent(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "getEvents callback:" + iPanelCallback);
        if (iPanelCallback == null) {
            ALog.e(TAG, "getEvents callback null");
        } else {
            CloudUtils.getEvents(this.mIotId, new ConnectListenerWrapper(iPanelCallback));
        }
    }

    public void getProperties(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "getProperties callback:" + iPanelCallback);
        CloudUtils.getProperties(this.mIotId, new ConnectListenerWrapper(iPanelCallback));
    }

    public void getStatus(IPanelCallback iPanelCallback) {
        ALog.d(TAG, "getStatus callback:" + iPanelCallback);
        if (iPanelCallback == null) {
            ALog.e(TAG, "getStatus callback null");
        } else {
            CloudUtils.getStatus(this.mIotId, new ConnectListenerWrapper(iPanelCallback));
        }
    }

    public void init(IPanelCallback iPanelCallback) {
        if (iPanelCallback != null) {
            iPanelCallback.onComplete(true, null);
        }
    }

    public void invokeService(String str, PanelMethodExtraData panelMethodExtraData, IPanelCallback iPanelCallback) {
        JSONObject object;
        ALog.d(TAG, "invokeServiceCloud params:" + str + " callback:" + iPanelCallback);
        if (iPanelCallback == null) {
            ALog.e(TAG, "invokeService callback null");
            return;
        }
        IConnectSendListener doubleDataListenerWrapper = new DoubleDataListenerWrapper(iPanelCallback);
        try {
            object = JSON.parseObject(str);
            if (object != null) {
                try {
                    Object objRemove = object.remove(TmpConstant.SERVICE_CALLTYPE);
                    if (objRemove != null) {
                        String strValueOf = String.valueOf(objRemove);
                        if (!TextUtils.isEmpty(strValueOf) && "async".equalsIgnoreCase(strValueOf)) {
                            doubleDataListenerWrapper = new AsyncConnectListenerWrapper(iPanelCallback);
                        }
                    }
                } catch (Exception e10) {
                    e = e10;
                    d.w(e, new StringBuilder("invokeService error:"), TAG);
                }
            }
        } catch (Exception e11) {
            e = e11;
            object = null;
        }
        CloudUtils.invokeService(object, doubleDataListenerWrapper);
    }

    public boolean isInit() {
        return true;
    }

    public boolean isIniting() {
        return false;
    }

    public void setProperties(String str, PanelMethodExtraData panelMethodExtraData, IPanelCallback iPanelCallback) {
        ALog.d(TAG, "setProperties params:" + str + " callback:" + iPanelCallback);
        JSONObject object = JSON.parseObject(str);
        UTPoint uTPointCreateUTPoint = UTPoint.createUTPoint(object, "/thing/properties/set");
        CloudUtils.setProperties(object, new ConnectListenerWrapper(uTPointCreateUTPoint, new TmpUTPointEx(this.mIotId, uTPointCreateUTPoint == null ? "" : uTPointCreateUTPoint.getPerformanceId(), "cloud"), iPanelCallback));
    }

    public void subAllEvents(IPanelEventCallback iPanelEventCallback, IPanelCallback iPanelCallback) {
        if (iPanelEventCallback == null) {
            ALog.e(TAG, "subAllEvents callback null");
            return;
        }
        SubsListenerWrapper subsListenerWrapper = new SubsListenerWrapper(this.mIotId, iPanelEventCallback);
        SubsListenerWrapper subsListenerWrapper2 = new SubsListenerWrapper(this.mIotId, iPanelEventCallback);
        CloudStatusSubListenerWrapper cloudStatusSubListenerWrapper = new CloudStatusSubListenerWrapper(this.mIotId, this.mMultipleChannelDeviceWeakReference.get(), iPanelEventCallback);
        EventNotifyListener eventNotifyListener = new EventNotifyListener(this.mIotId, iPanelEventCallback);
        ALog.d(TAG, "subAllEvents callback:" + iPanelCallback + " listener:" + iPanelEventCallback + " subsListener:" + subsListenerWrapper + " cloudStatusSubListenerWrapper:" + cloudStatusSubListenerWrapper);
        b.a().a(hashCode(), TmpConstant.LINK_DEFAULT_CONNECT_ID, TmpConstant.THING_WIFI_STATUS_NOTIFY, subsListenerWrapper2);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_PROPERTIES, subsListenerWrapper2);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_EVENTS, subsListenerWrapper);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_STATUS, cloudStatusSubListenerWrapper);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_NOTIFY, eventNotifyListener);
        if (iPanelCallback != null) {
            iPanelCallback.onComplete(true, null);
        }
    }

    public void uninit() {
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_EVENTS);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_PROPERTIES);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_STATUS);
        b.a().a(hashCode(), ConnectSDK.getInstance().getPersistentConnectId(), TmpConstant.MQTT_TOPIC_NOTIFY);
    }
}
