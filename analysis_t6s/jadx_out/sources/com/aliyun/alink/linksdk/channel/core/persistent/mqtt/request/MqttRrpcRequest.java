package com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentRequest;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MqttRrpcRequest extends PersistentRequest {
    public String replyTopic;
    public String topic;

    public void setTopic(String str) {
        this.topic = str;
        this.replyTopic = o.m(str, TmpConstant.URI_TOPIC_REPLY_POST);
    }
}
