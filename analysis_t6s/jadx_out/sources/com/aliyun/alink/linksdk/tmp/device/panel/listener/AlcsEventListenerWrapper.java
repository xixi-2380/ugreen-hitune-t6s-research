package com.aliyun.alink.linksdk.tmp.device.panel.listener;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.device.panel.data.EventNotifyPayload;
import com.aliyun.alink.linksdk.tmp.device.panel.data.LocalConnectionChangePayload;
import com.aliyun.alink.linksdk.tmp.device.panel.linkselection.LocalChannelDevice;
import com.aliyun.alink.linksdk.tmp.error.CommonError;
import com.aliyun.alink.linksdk.tmp.listener.IDevStateChangeListener;
import com.aliyun.alink.linksdk.tmp.listener.IEventListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.ResponseUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;
import com.facebook.react.modules.dialog.AlertFragment;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsEventListenerWrapper implements IDevStateChangeListener, IEventListener {
    protected static final String TAG = "[Tmp]AlcsEventListenerWrapper";
    protected AtomicBoolean mAtomicBoolean = new AtomicBoolean(false);
    protected DeviceBasicData mBasicData;
    protected IPanelEventCallback mCallback;
    protected IPanelCallback mListener;
    protected WeakReference<LocalChannelDevice> mLocalChannellDeviceRef;

    public AlcsEventListenerWrapper(LocalChannelDevice localChannelDevice, DeviceBasicData deviceBasicData, IPanelCallback iPanelCallback, IPanelEventCallback iPanelEventCallback) {
        this.mCallback = iPanelEventCallback;
        this.mBasicData = deviceBasicData;
        this.mListener = iPanelCallback;
        this.mLocalChannellDeviceRef = new WeakReference<>(localChannelDevice);
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevStateChangeListener
    public void onDevStateChange(final TmpEnum.DeviceState deviceState) {
        TmpSdk.mHandler.post(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.device.panel.listener.AlcsEventListenerWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                LocalChannelDevice localChannelDevice = AlcsEventListenerWrapper.this.mLocalChannellDeviceRef.get();
                LocalConnectionChangePayload localConnectionChangePayload = new LocalConnectionChangePayload();
                localConnectionChangePayload.localConnectionState = deviceState.getValue();
                if (localChannelDevice != null) {
                    localConnectionChangePayload.type = localChannelDevice.getLocalConnectTypeFromConnectType();
                } else {
                    localConnectionChangePayload.type = 0;
                }
                String json = GsonUtils.toJson(localConnectionChangePayload);
                ALog.d(AlcsEventListenerWrapper.TAG, "onDevStateChange deviceState:" + deviceState + " mCallback:" + AlcsEventListenerWrapper.this.mCallback + " data:" + json + " localChannelDevice:" + localChannelDevice);
                if (TmpEnum.DeviceState.DISCONNECTED == deviceState) {
                    AlcsEventListenerWrapper.this.stopLocalConnect();
                }
                AlcsEventListenerWrapper alcsEventListenerWrapper = AlcsEventListenerWrapper.this;
                IPanelEventCallback iPanelEventCallback = alcsEventListenerWrapper.mCallback;
                if (iPanelEventCallback != null) {
                    iPanelEventCallback.onNotify(alcsEventListenerWrapper.mBasicData.getIotId(), "BoneThingLocalConnectionChange", json);
                }
            }
        });
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onFail(Object obj, ErrorInfo errorInfo) {
        if (this.mListener == null || !this.mAtomicBoolean.compareAndSet(false, true)) {
            return;
        }
        this.mListener.onComplete(false, new CommonError(errorInfo));
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IEventListener
    public void onMessage(String str, String str2, OutputParams outputParams) {
        String json;
        String str3;
        StringBuilder sbO = d.o("onMessage identifier:", str, " topic:", str2, " mCallback:");
        sbO.append(this.mCallback);
        ALog.d(TAG, sbO.toString());
        if (this.mCallback == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.contains(TmpConstant.EVENT_PROPERTY_URI_PRE)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TmpConstant.DEVICE_IOTID, (Object) this.mBasicData.getIotId());
            jSONObject.put("productKey", (Object) this.mBasicData.getProductKey());
            jSONObject.put("deviceName", (Object) this.mBasicData.getDeviceName());
            jSONObject.put(AlertFragment.ARG_ITEMS, (Object) outputParams.get("params"));
            json = GsonUtils.toJson(jSONObject);
            str3 = TmpConstant.MQTT_TOPIC_PROPERTIES;
        } else {
            EventNotifyPayload eventNotifyPayload = new EventNotifyPayload();
            EventNotifyPayload.EventParams eventParams = new EventNotifyPayload.EventParams();
            eventParams.iotId = this.mBasicData.getIotId();
            eventParams.productKey = this.mBasicData.getProductKey();
            eventParams.deviceName = this.mBasicData.getDeviceName();
            eventParams.identifier = str;
            eventParams.value = outputParams;
            eventParams.time = System.currentTimeMillis();
            eventNotifyPayload.params = eventParams;
            eventNotifyPayload.method = "thing.events";
            json = GsonUtils.toJson(eventParams);
            str3 = TmpConstant.MQTT_TOPIC_EVENTS;
        }
        d.z("onMessage  boneTopic:", str3, " data:", json, TAG);
        this.mCallback.onNotify(this.mBasicData.getIotId(), str3, json);
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onSuccess(Object obj, OutputParams outputParams) {
        if (this.mListener == null || !this.mAtomicBoolean.compareAndSet(false, true)) {
            return;
        }
        this.mListener.onComplete(true, ResponseUtils.getSuccessRspJson(new org.json.JSONObject()));
    }

    public void stopLocalConnect() {
        LocalChannelDevice localChannelDevice = this.mLocalChannellDeviceRef.get();
        if (localChannelDevice != null) {
            localChannelDevice.stopLocalConnect(null);
        }
    }
}
