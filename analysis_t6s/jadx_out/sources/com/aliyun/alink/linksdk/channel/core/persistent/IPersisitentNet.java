package com.aliyun.alink.linksdk.channel.core.persistent;

import android.content.Context;
import com.aliyun.alink.linksdk.channel.core.base.INet;
import com.aliyun.alink.linksdk.channel.core.base.IOnCallListener;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.PersisitentNetParams;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IPersisitentNet extends INet {
    void destroy();

    void destroy(long j, Object obj, Object obj2);

    void disconnect(IMqttActionListener iMqttActionListener);

    void dynamicRegister(Context context, PersistentInitParams persistentInitParams, IOnCallListener iOnCallListener);

    PersistentConnectState getConnectState();

    void init(Context context, PersistentInitParams persistentInitParams);

    boolean isDeiniting();

    void openLog(boolean z10);

    void reconnect();

    void subscribe(String str, IOnSubscribeListener iOnSubscribeListener);

    void subscribe(String str, PersisitentNetParams persisitentNetParams, IOnSubscribeListener iOnSubscribeListener);

    void subscribeRrpc(String str, IOnSubscribeRrpcListener iOnSubscribeRrpcListener);

    void unSubscribe(String str, IOnSubscribeListener iOnSubscribeListener);
}
