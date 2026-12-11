package io.netty.handler.codec.mqtt;

import D0.c;
import androidx.appcompat.widget.d1;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MqttMessageIdVariableHeader {
    private final int messageId;

    private MqttMessageIdVariableHeader(int i3) {
        this.messageId = i3;
    }

    public static MqttMessageIdVariableHeader from(int i3) {
        if (i3 < 1 || i3 > 65535) {
            throw new IllegalArgumentException(d1.m(i3, "messageId: ", " (expected: 1 ~ 65535)"));
        }
        return new MqttMessageIdVariableHeader(i3);
    }

    public int messageId() {
        return this.messageId;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(StringUtil.simpleClassName(this));
        sb2.append("[messageId=");
        return c.m(sb2, this.messageId, ']');
    }
}
