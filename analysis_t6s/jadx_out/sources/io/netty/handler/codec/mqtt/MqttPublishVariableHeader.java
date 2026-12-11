package io.netty.handler.codec.mqtt;

import D0.c;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MqttPublishVariableHeader {
    private final int packetId;
    private final String topicName;

    public MqttPublishVariableHeader(String str, int i3) {
        this.topicName = str;
        this.packetId = i3;
    }

    @Deprecated
    public int messageId() {
        return this.packetId;
    }

    public int packetId() {
        return this.packetId;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(StringUtil.simpleClassName(this));
        sb2.append("[topicName=");
        sb2.append(this.topicName);
        sb2.append(", packetId=");
        return c.m(sb2, this.packetId, ']');
    }

    public String topicName() {
        return this.topicName;
    }
}
