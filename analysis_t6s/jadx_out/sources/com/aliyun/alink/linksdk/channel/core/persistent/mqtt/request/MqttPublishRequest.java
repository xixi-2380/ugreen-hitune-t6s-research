package com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request;

import com.aliyun.alink.linksdk.channel.core.persistent.PersistentRequest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MqttPublishRequest extends PersistentRequest {
    public boolean isRPC = false;
    public String msgId = "";
    public int qos = 0;
    public String replyTopic;
    public String topic;
}
