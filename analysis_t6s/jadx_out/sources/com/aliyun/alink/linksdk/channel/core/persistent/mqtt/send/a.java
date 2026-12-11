package com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttPublishRequest;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IMqttMessageListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, b> f15338a;

    public a(String str, b bVar) {
        if (f15338a == null) {
            f15338a = new HashMap();
        }
        if (bVar == null || TextUtils.isEmpty(str) || bVar.getRequest() == null || !(bVar.getRequest() instanceof MqttPublishRequest) || TextUtils.isEmpty(((MqttPublishRequest) bVar.getRequest()).msgId)) {
            return;
        }
        Map<String, b> map = f15338a;
        StringBuilder sbR = D0.c.r(str, ",id=");
        sbR.append(((MqttPublishRequest) bVar.getRequest()).msgId);
        map.put(sbR.toString(), bVar);
    }

    @Override // org.eclipse.paho.client.mqttv3.IMqttMessageListener
    public void messageArrived(String str, MqttMessage mqttMessage) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttRpcMessageCallback", "messageArrived()");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strA = com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.a.a(mqttMessage.toString());
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        if (f15338a.containsKey(str + ",id=" + strA)) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttRpcMessageCallback", androidx.media3.common.d.i("messageArrived(), match Id = <", str, ",id=", strA, ">"));
            f15338a.get(str + ",id=" + strA).a(str, mqttMessage);
            f15338a.remove(str + ",id=" + strA);
        }
    }
}
