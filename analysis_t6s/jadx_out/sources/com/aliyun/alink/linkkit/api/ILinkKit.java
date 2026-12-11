package com.aliyun.alink.linkkit.api;

import android.content.Context;
import com.aliyun.alink.dm.api.IApiClient;
import com.aliyun.alink.dm.api.IDeviceCOTA;
import com.aliyun.alink.dm.api.IDeviceLabel;
import com.aliyun.alink.dm.api.IDeviceShadow;
import com.aliyun.alink.dm.api.IGateway;
import com.aliyun.alink.dm.api.IOta;
import com.aliyun.alink.dm.api.ITask;
import com.aliyun.alink.dm.api.IThing;
import com.aliyun.alink.dm.api.LogManager;
import com.aliyun.alink.h2.stream.api.IStreamSender;
import com.aliyun.alink.linksdk.channel.core.base.IOnCallListener;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttInitParams;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSubscribeListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectUnscribeListener;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ILinkKit {
    void deinit();

    void deviceDynamicRegister(Context context, MqttInitParams mqttInitParams, IOnCallListener iOnCallListener);

    void deviceRegister(Context context, LinkKitInitParams linkKitInitParams, ARequest aRequest, IConnectSendListener iConnectSendListener);

    void disconnect(IMqttActionListener iMqttActionListener);

    IDeviceCOTA getDeviceCOTA();

    IDeviceLabel getDeviceLabel();

    IDeviceShadow getDeviceShadow();

    IThing getDeviceThing();

    IGateway getGateway();

    IStreamSender getH2StreamClient();

    IApiClient getIoTApiClient();

    IOta getOta();

    String getSDKVersion();

    ITask getTask();

    String getToSignString(Map<String, String> map);

    void init(Context context, LinkKitInitParams linkKitInitParams, ILinkKitConnectListener iLinkKitConnectListener);

    void postLog(LogManager.RecLog recLog, IConnectSendListener iConnectSendListener);

    void publish(ARequest aRequest, IConnectSendListener iConnectSendListener);

    int reconnect();

    void registerOnPushListener(IConnectNotifyListener iConnectNotifyListener);

    void reset(IConnectSendListener iConnectSendListener);

    void setLevel(int i3);

    void stopDeviceDynamicRegister(long j, Object obj, IMqttActionListener iMqttActionListener) throws Exception;

    void subscribe(ARequest aRequest, IConnectSubscribeListener iConnectSubscribeListener);

    @Deprecated
    void subscribeRRPC(ARequest aRequest, IConnectRrpcListener iConnectRrpcListener);

    void unRegisterOnPushListener(IConnectNotifyListener iConnectNotifyListener);

    void unsubscribe(ARequest aRequest, IConnectUnscribeListener iConnectUnscribeListener);
}
